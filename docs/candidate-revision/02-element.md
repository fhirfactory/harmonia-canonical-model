# 2 · Element mechanical foundation

[Hierarchy](01-hierarchy.md) · [Managed binding](05-boundary.md)

Use net.fhirfactory.harmonia.model.cim.Element as the abstract replacement for EIS ElementBase. A detached element gives the same inspection results in two IUs. Keep names and documentation where meaningful on the relevant domain types. Drop the universal status, version, creation date, property bag, distribution and mutable parent. No global equality, free-text label fallback or second identity service.

## Candidate signatures

Illustrative Java contracts, with immutable collections and optional values. Local, Snapshot and Current are cases of one small navigation interface. InformationUnitReference is the existing core.operations.entity.datatypes record.

~~~java
record LocalIdentifier(String scope, String qualifier, String value) {}
enum DataConceptAspect { DEFINITION, INSTANCE, REPORT, REQUEST }

sealed interface InternalReference permits Local, Snapshot, Current {}
record Local(LocalIdentifier target) implements InternalReference {}
record Snapshot(InformationUnitReference target) implements InternalReference {}
record Current(InformationUnitReference anchor) implements InternalReference {}

abstract class Element {
    private final List<LocalIdentifier> localIdentifiers;
    private final List<InternalReference> internalReferences;
    private final Set<DataConceptAspect> aspects;

    public final List<LocalIdentifier> localIdentifiers();
    public final List<LocalIdentifier> identifiersIn(String scope, String qualifier);
    public final List<InternalReference> internalReferences();
    public final Set<DataConceptAspect> aspects();
    public abstract List<Element> children();
    public final List<Element> descendants();
    public final Optional<Element> findLocal(LocalIdentifier key);
    public final List<InternalReference> referencesInSubtree();
}
~~~

Bodies elided. Concrete leaves return empty children. Derive structural classification from the actual class and superclass chain. Expose any additional governed classification via the domain field that defines it, for example Observation.code. A fixed release mapping can derive aspects at construction. Allow zero or more distinct aspects, such as DeviceDefinition as DEFINITION, a particular pump as INSTANCE, DiagnosticReport as REPORT and ServiceRequest as REQUEST. A report about a request need not itself request anything. Reject unsupported combinations under the type definition. These values cannot replace intent, clinical status, motivation, layer, or IU quality.

## Inspection rules

1. The caller supplies one already authorised composite snapshot. Within it a scope names a particular containing context, such as panel A within report R. Require three nonblank, case-sensitive parts and exact tuple comparison. The same tuple in a different root has no cross-root meaning. Assign zero keys to unaddressed children, one to a navigation target and more only for documented local aliases, such as a panel slot and a graph node. Reject duplicate tuples across the root, even if values look identical.
2. Children are **owned** elements in declared field and occurrence order. Require finite acyclic containment with a single parent per occurrence. Repeated uses are separate occurrences or Local links. Traverse depth first, pre-order, excluding self for descendants. Never traverse references. Permit cycles of links. Validate depth and size against the input contract before traversal.
3. Direct getters return immutable values in declaration order (enum order for aspects). identifiersIn filters exactly. referencesInSubtree includes self first and retains repetitions. findLocal searches self and owned descendants, returning empty if outside that subtree. Validate uniqueness before use, never choose the first duplicate. A Local target must resolve exactly once in the complete root. After authorised redaction validate a new view independently, withholding links and counts that would reveal hidden parts.
4. Snapshot pins the independently governed state represented by this occurrence. Current means **ask for current state of the same IU as this known anchor**. The anchor remains exact evidence, never an assertion of currency. A host with permission must check identity, concept compatibility and freshness and return the actual exact revision or an explicit unavailable/uncertain outcome. Without a known revision leave the request to the host's ordinary IU lookup. Never fabricate revision zero, substitute the anchor for a failed read or advance a snapshot. A managed URI alone does not pin a revision.
5. Helpers perform no I/O, authorisation, lifecycle transition or domain inference. Explicitly attach Snapshot on the embedded copy when a constituent is independently managed. A Local link to that copy still returns the embedded value. A Current link can coexist for comparison. Cross-IU navigation requires a fresh authorised read.

## Identity questions

| Question | Example and representation |
|---|---|
| Which business designation? | Asset tag 003, issuer, namespace, use and period in Identifier. Reuse after expiry need not identify the same pump. |
| Which application key? | Tenant A, maintenance database, pump row 71 in its allocation epoch. Keep the application's typed key and scope. |
| Which external DataObject? | Server S, tenant C, Device/39, optional history v7. Preserve native base, type and version separately from business identifiers. |
| Which local occurrence? | (panel-A, slot, 2) in this snapshot. Native #p remains scoped to its FHIR container. Bind explicitly if needed. |
| What is asserted? | Observation.subject uses a domain Reference. An Assignment connects actor and role. A reference to either supplies no evidence of responsibility. |
| Where else can I look? | Local, Snapshot or Current for processing. No domain predicate, merge or access grant. |
| Which managed information? | Existing IU UUID and concept under the governing designation contract. A managed relationship uses existing typed target URI facilities. |
| Which state? | Managed Revision 12 on that IU. Exact operational reference includes concept entries with versions, UUID and positive revision. Native v7 and firmware revision B are independent. |

A label for pump 71 and a scan for pump 72 remain two reported clues. Preserve both, source, time and unresolved participation. A verified association requires authority, scoped evidence, method and applicable time. A correction retains earlier evidence. No implied aliases, automatic dereference or destructive join.
