// Standalone review probe. All Topic paths are synthetic test inputs.
import java.util.*;
import java.lang.reflect.Modifier;
import net.fhirfactory.harmonia.model.cim.*;
import net.fhirfactory.harmonia.model.cim.archimate.business.*;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.*;
import net.fhirfactory.harmonia.model.core.naming.*;

class Review {
    static final String marker = "private-731";
    static Topic topic(String text) { return Topic.fromCanonicalNameWithVersion(text); }
    static TopicMask mask(String text) { return TopicMask.fromCanonicalExpression(text, false); }
    static void expect(Class<? extends RuntimeException> type, Runnable action) {
        try { action.run(); }
        catch (RuntimeException e) {
            assert type.isInstance(e) && !e.toString().contains(marker) : e;
            if (e instanceof ElementValidationException v)
                assert v.reason() == ElementValidationException.Reason.DUPLICATE_DIGEST_SEQUENCE;
            return;
        }
        throw new AssertionError(type);
    }

    static int permutations;
    static void permute(List<ElementDigestEntry> order, int i, ElementDigest reference) {
        if (i < order.size()) {
            for (int j = i; j < order.size(); j++) {
                Collections.swap(order, i, j);
                permute(order, i + 1, reference);
                Collections.swap(order, i, j);
            }
            return;
        }
        var input = new LinkedList<ElementDigestEntry>();
        for (var e : order)
            input.add(new ElementDigestEntry(e.sequence(), topic(e.qualifier().getCanonicalNameWithVersion()),
                topic(e.structure().getCanonicalNameWithVersion()), e.value()));
        var copy = ElementDigest.of(input);
        input.clear();
        assert copy.equals(reference) && copy.hashCode() == reference.hashCode();
        for (var e : reference.entries()) {
            var actual = copy.entry(e.sequence()).orElseThrow();
            assert actual.qualifier().getEntries().equals(e.qualifier().getEntries());
            assert actual.structure().getEntries().equals(e.structure().getEntries());
            assert actual.value().equals(e.value());
        }
        permutations++;
    }

    public static void main(String[] args) throws Exception {
        if (!Review.class.desiredAssertionStatus()) throw new AssertionError("Use -ea");
        var q = topic("Q:7=Blue.Part=X");
        var s = topic("S=Red.Part:2=Y");
        var otherQ = topic("Q=Blue.Part=X");
        var otherS = topic("S=Red.Part:3=Y");
        String value = " \r\n\t" + marker + " 5.00 e\u0301 " + "🎵".repeat(400) + "  ";
        var a = new ElementDigestEntry(0, q, s, value);
        var b = new ElementDigestEntry(91, otherQ, otherS, "Q=Payload");
        var c = new ElementDigestEntry(Integer.MAX_VALUE, q, s, value);
        var d = new ElementDigestEntry(4, otherQ, s, "");
        var e = new ElementDigestEntry(1000, q, otherS, "5.00");
        var all = ElementDigest.of(c, b, a, e, d);
        assert all.entries().equals(List.of(a, d, b, e, c));
        assert all.entry(1).isEmpty() && !a.equals(c) && !ElementDigest.of(a).equals(ElementDigest.of(c));
        assert !all.equals(ElementDigest.of(a, d, b, e));
        assert a.value().equals(value) && !e.equals(new ElementDigestEntry(1000, q, otherS, "5.0"));
        assert !all.toString().contains(marker) && !a.toString().contains(marker);
        permute(new ArrayList<>(all.entries()), 0, all);
        assert permutations == 120;
        expect(ElementValidationException.class, () -> ElementDigest.of(a, b, a));
        expect(ElementValidationException.class, () -> ElementDigest.of(a, new ElementDigestEntry(0, otherQ, otherS, "")));
        expect(UnsupportedOperationException.class, () -> all.entries().remove(0));
        expect(NullPointerException.class, () -> ElementDigest.of(Arrays.asList(a, null)));
        expect(NullPointerException.class, () -> new ElementDigestEntry(0, null, s, value));
        expect(NullPointerException.class, () -> new ElementDigestEntry(0, q, null, value));
        expect(NullPointerException.class, () -> new ElementDigestEntry(0, q, s, null));
        for (int n : new int[]{-1, Integer.MIN_VALUE}) {
            try { System.out.println("Retained " + new ElementDigestEntry(n, q, s, value).sequence()); }
            catch (IllegalArgumentException ex) { System.out.println(n + " rejected " + ex); }
        }

        var qm = mask("Q:7=Blue.Part=X");
        var sm = mask("S=Red.Part:3=Y");
        var any = TopicMask.all();
        var pair = ElementDigest.of(b, a);
        assert pair.select(qm, any).equals(List.of(a));
        assert pair.select(any, sm).equals(List.of(b));
        assert pair.select(qm, sm).isEmpty();
        assert all.select(qm, sm).equals(List.of(e));
        assert all.select(mask("Q=Payload"), any).isEmpty();
        assert all.select(mask("Q=Blue"), any).isEmpty();
        assert all.select(TopicMask.fromCanonicalExpression("Q=Blue", true), any).equals(all.entries());
        assert all.select(qm, any).equals(List.of(a, e, c));
        expect(UnsupportedOperationException.class, () -> all.select(any, any).clear());
        var changed = ElementDigest.of(new ElementDigestEntry(0, otherQ, otherS, value));
        var first = new BusinessActor(ElementDigest.of(a));
        var next = new BusinessActor(changed);
        assert first.digest().equals(next.digest()) && first.digest().hashCode() == next.digest().hashCode();
        assert next.digest().entry(0).orElseThrow().qualifier().getEntries().equals(otherQ.getEntries());
        assert next.digest().entry(0).orElseThrow().structure().getEntries().equals(otherS.getEntries());
        assert next.digest().select(qm, any).isEmpty() && first.digest().select(any, sm).isEmpty();

        var left = new LocalIdentifier("review", "key", "left");
        var right = new LocalIdentifier("review", "key", "right");
        first.addLocalIdentifier(left);
        var role = new BusinessRole(all);
        role.addLocalIdentifier(right);
        var from = new Local(left);
        var to = new Local(right);
        var edge = new Association(from, to, true, changed);
        var root = new CompositeBusinessElement(pair) {
            protected void collectChildren(List<Element> out) { out.addAll(List.of(first, role, edge)); }
        };
        root.validate();
        assert root.digest() == pair && first.digest().size() == 1 && role.digest() == all;
        assert root.resolveLocal(from).orElseThrow() == first && root.resolveLocal(to).orElseThrow() == role;
        assert root.referencesInSubtree().equals(List.of(from, to)) && root.relationships().equals(List.of(edge));
        assert edge.directed() && new Association(from, to, true).directed();
        expect(NullPointerException.class, () -> new Association(null, to, all));
        expect(NullPointerException.class, () -> new Association(from, null, all));
        expect(NullPointerException.class, () -> new BusinessRole(null));
        int types = 0, concrete = 0;
        for (String name : java.nio.file.Files.readAllLines(java.nio.file.Path.of(args[0]))) {
            var type = Class.forName(name).asSubclass(Element.class);
            types++;
            if (Modifier.isAbstract(type.getModifiers())) continue;
            concrete++;
            if (Relationship.class.isAssignableFrom(type)) {
                var ref = InternalReference.class;
                assert type.getConstructor(ref, ref).newInstance(from, to).digest().isEmpty();
                var link = (Relationship) type.getConstructor(ref, ref, ElementDigest.class).newInstance(from, to, all);
                assert link.digest() == all && link.source() == from && link.target() == to;
                assert link.internalReferences().equals(List.of(from, to));
            } else {
                assert type.getConstructor().newInstance().digest().isEmpty();
                assert type.getConstructor(ElementDigest.class).newInstance(all).digest() == all;
            }
        }
        assert types == 81 && concrete == 71;
        System.out.println("Passed 120 permutations, masks, ownership and 71 concrete types");
    }
}
