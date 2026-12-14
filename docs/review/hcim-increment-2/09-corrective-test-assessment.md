# Independent corrective test assessment

14 December 2026 · Linux · Apache Maven 3.9.12 · Ubuntu OpenJDK 21.0.13.1 · release 21

The default Java 25.0.5.1 invocation failed before tests with `release version 21 not supported`. Selecting installed JDK 21 resolved it. Fresh temporary copies excluded the repository target directory. Candidate compilation covered 245 production and 60 test sources.

| Run or subset | Tests | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| Accepted `f1c8f8a` verify | 454 | 0 | 0 | 0 |
| Candidate verify | 490 | 0 | 0 | 0 |
| Candidate existing core | 433 | 0 | 0 | 0 |
| Candidate existing CIM | 21 | 0 | 0 | 0 |
| Ten earlier Increment 2 classes | 22 | 0 | 0 | 0 |
| Added DataConceptAspectTest method | 1 | 0 | 0 | 0 |
| CorrectiveI2_01CodingTest | 1 | 0 | 0 | 0 |
| CorrectiveI2_02ContactNameTest | 2 | 0 | 0 | 0 |
| CorrectiveI2_03ReferenceTest | 1 | 0 | 0 | 0 |
| CorrectiveI2_04MetadataTest | 3 | 0 | 0 | 0 |
| CorrectiveI2_05QuantityRangeTest | 2 | 0 | 0 | 0 |
| CorrectiveI2_06TemporalTest | 2 | 0 | 0 | 0 |
| CorrectiveI2_07PrimitiveFidelityTest | 2 | 0 | 0 | 0 |

The seven classes add 13 tests. Surefire XML multisets of (classname, name) retain all 454 baseline identities. The other 22 match the historical class counts. The rejected untracked iteration is unavailable as a separate Git snapshot, so exact assertion retention across those 22 cannot be independently certified. All 135 core class files matched by recursive binary comparison.

## Quality

DatatypesTest checks actual Period accessors and the revised empty Coding exception. HierarchyTest uses URI-aware paths. ReferenceTest and PrimitiveValueTest reverse the old incorrect negatives. NamesContactsTest and the directory fixture inspect both names. The laboratory fixture checks a molar code and unit pairing. Corrective tests exercise duplicates, immutability, occurrence alignment, both new choices, comparator metadata and all wrong-type accessors.

Remaining gaps include mixed-scale quantities, unequal leap fraction precision, the previous nanosecond and a true cross-unit pair. The av-1 negative combines start metadata with a scalar end, so the scalar alone can make it pass. Isolate each trigger. The Aspect negative constructs Coding inside the exception assertion. The independent probe constructs it first. FhirR5CorrespondenceTest compares local tables, treats the extract header as a row and misses the two swapped target profiles. Its hash checks read strings. They cannot verify the source bytes.

## Reproduction

```sh
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
d=$(mktemp -d)
mkdir "$d/base"
git archive f1c8f8a src pom.xml | tar x -C "$d/base"
cp -a src pom.xml "$d/"
(cd "$d/base" && mvn -o verify)
(cd "$d" && mvn -o verify)
core=target/classes/net/fhirfactory/harmonia/model/core
diff -qr "$d/base/$core" "$d/$core"
(cd "$d" && find src -type f -print0 | sort -z | xargs -0 sha256sum | sha256sum)
```

Reviewed source tree digest `a633ba6eb050fa8bec53c6a954246d1175204ba8034f259a88bc093a3dd5bbd1`. The [original probe](03-test-assessment.md) also ran with `Period.of` for FhirDateTime pairs and `List.of()` for empty contact names. All seven original failure examples changed as intended. Oversized decimal and zero denominator remain accepted.

## Additional diagnostics

Save as `$d/Review.java` and run `(cd "$d" && java -ea -cp target/classes Review.java)`. These probes are excluded from Maven totals. All assertions passed. The harness prints constructor outcomes so unexpected refusals and admissions remain visible.

| Input | Observed |
|---|---|
| Partial Aspect, CODE read as boolean | NullPointerException at meaning.code, IllegalStateException respectively |
| positiveInt +1 | Accepted |
| UCUM mg 1.04 through 1.0, 1.00 or 0.99 | All rejected with the same rng-2 exception |
| 9 mg through 2 g | Rejected for mismatched units |
| Open and equal-scale-independent bounds | Accepted |
| Leap .550 to midnight | Accepted |
| Leap .550 to .5 within second 60 | Rejected as reversed |
| Leap .550 to previous 59.999999999 | Accepted |
| Ordinary .550 to .5 within second 59 | Accepted |
| 14 Dec 13:00Z through 13 Dec | Accepted, beyond 11:59:59.999Z on 14 Dec using the R5 −12:00 example |
| 14 Dec through 13 Dec | Rejected under the calendar rule |
| Leap day through February, year through offset dateTime | Accepted with lexical forms intact |

```java
import net.fhirfactory.harmonia.model.cim.*;
import net.fhirfactory.harmonia.model.cim.datatypes.*;
import java.math.BigDecimal;
import java.util.*;
class Review {
 static void probe(String label, Runnable action) {
  try {action.run(); System.out.println(label+" accepted");}
  catch (RuntimeException e) {System.out.println(label+" "+e);}
 }
 static SimpleQuantity q(String v,String u) {
  return new SimpleQuantity(new BigDecimal(v),u,"http://unitsofmeasure.org",u);
 }
 static void interval(String a,String b) {
  probe(a+" to "+b,()->{
   var p=Period.of(new FhirDateTime(a),new FhirDateTime(b));
   assert p.start().value().equals(a) && p.end().value().equals(b);
  });
 }
 public static void main(String[] args) {
  var c=new Coding("urn:x","1",null,null);
  probe("aspect",()->new DataConceptAspect(c));
  assert new CodeableConcept(List.of(c,c),null).coding().size()==2;
  var leaf=new Extension("leaf","note",new PrimitiveValue(PrimitiveType.INTEGER,"+1"));
  var group=new Extension("grp","https://example.org/group",null,List.of(leaf,leaf));
  var pm=new PrimitiveMetadata("p",List.of(group,group));
  var meta=new ElementMetadata(null,List.of(),List.of(),Map.of("given[1]",pm));
  var n=new HumanName(null,null,null,Arrays.asList("A",null),List.of(),List.of(),null,meta);
  var b=new HumanName(null,"B",null,List.of(),List.of(),List.of(),null);
  var names=new ArrayList<>(List.of(n,b,n));
  var ref=new Reference("#",null,null,null);
  var detail=new ExtendedContactDetail(null,names,List.of(),null,ref,null);
  names.clear();
  var copy=new ExtendedContactDetail(detail.purpose(),detail.name().stream().toList(),
      detail.telecom(),detail.address(),detail.organization(),detail.period(),detail.metadata());
  var value=(ExtendedContactDetail)new Extension("https://example.org/detail",copy).value();
  assert value.name().equals(List.of(n,b,n)) && value.organization().isContainedBackReference();
  var nested=value.name().get(2).metadata().primitiveMetadata().get("given[1]");
  assert nested.extensions().get(1).extensions().get(1).id().equals("leaf");
  assert new Canonical("#lab").url()==null;
  assert new PrimitiveValue(PrimitiveType.BOOLEAN,null,pm).booleanValue().isEmpty();
  assert !new PrimitiveValue(PrimitiveType.BOOLEAN,"false",pm).booleanValue().orElseThrow();
  assert new PrimitiveValue(PrimitiveType.INTEGER,"+2147483647",pm).metadata()==pm;
  probe("wrong type",()->new PrimitiveValue(PrimitiveType.CODE,"false").booleanValue());
  probe("positiveInt",()->new PrimitiveValue(PrimitiveType.POSITIVE_INT,"+1"));
  for(String high:List.of("1.0","1.00","0.99"))
   probe("1.04 to "+high,()->new Range(q("1.04","mg"),q(high,"mg")));
  probe("cross-unit",()->new Range(q("9","mg"),q("2","g")));
  probe("open",()->new Range(q("2","mg"),null));
  probe("equal",()->new Range(q("2.0","mg"),q("2.00","mg")));
  String l="2016-12-31T23:59:60.550Z";
  interval(l,"2017-01-01T00:00:00.000Z");
  interval(l,"2016-12-31T23:59:60.5Z");
  interval(l,"2016-12-31T23:59:59.999999999Z");
  interval("2016-12-31T23:59:59.550Z","2016-12-31T23:59:59.5Z");
  interval("2026-12-14T13:00:00Z","2026-12-13");
  interval("2026-12-14","2026-12-13");
  interval("2024-02-29","2024-02");
  interval("2024","2024-01-01T00:00:00.1200+11:00");
 }
}
```
