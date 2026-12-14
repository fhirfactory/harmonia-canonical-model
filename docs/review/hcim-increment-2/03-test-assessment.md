# Independent test and diagnostic evidence

**PASS** for execution and baseline retention. **FAIL** for evidence of complete correspondence within the claimed subset.

## Reproduction

OpenJDK 21.0.13.1, Maven 3.9.12, Linux. The shell default was Java 25. I explicitly selected Java 21. Compiler release 21, compiler plugin 3.13.0, Surefire 3.2.5 and JUnit Jupiter 5.10.2 test scope. No POM or dependency delta. The clean build compiled 245 main and 53 test sources.

```sh
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
mvn -v
mvn clean test
tmp=$(mktemp -d)
mkdir "$tmp/base" "$tmp/base tree" "$tmp/current tree"
git archive f1c8f8a | tar -x -C "$tmp/base"
git archive f1c8f8a | tar -x -C "$tmp/base tree"
cp -r src pom.xml "$tmp/current tree/"
(cd "$tmp/base" && mvn -o clean test)
(cd "$tmp/current tree" && mvn -o clean test)
core=target/classes/net/fhirfactory/harmonia/model/core
diff -qr "$tmp/base/$core" "$core"
# Expected negative control
(cd "$tmp/base tree" && mvn -o clean test)
```

| Run | Tests | Failures | Errors | Skips |
|---|---:|---:|---:|---:|
| Accepted snapshot, normal path | 454 | 0 | 0 | 0 |
| Working tree, clean build | 476 | 0 | 0 | 0 |
| Current copy, space in path | 476 | 0 | 0 | 0 |
| Accepted snapshot, space in path | 454 | 0 | 2 | 0 |

Only the negative control failed. Both HierarchyTest walks attempted a literal `%20` path and threw NoSuchFileException. The URI conversion resolves this under exploded Maven classes. All 135 core class files compared identical. DatatypesTest now reads individual bounds and checks null for open end. HierarchyTest changes path handling only. The baseline is retained by test identity with those two source files adjusted.

Compared multisets of Surefire XML testcase (classname, name) from `target/surefire-reports/TEST*.xml`. None disappeared. Both runs include 433 core and 21 earlier CIM tests. The 22 additions in ten classes match the source annotations. PrimitiveValueTest, TemporalTest and FhirR5CorrespondenceTest contribute three each. MetadataTest, NamesContactsTest, QuantityTest, ReferenceTest, TerminologyTest and HealthcareDirectoryFixtureTest contribute two each. LaboratoryObservationFixtureTest contributes one.

## Fixtures and coverage

* LaboratoryObservationFixtureTest constructs private test records. The LOINC and local codings, unresolved Patient, `< 5.00 mmol/L`, UCUM system, `.120-05:00` effective time, final status, low interpretation and Snapshot revision 7 coexist. The choice wrapper accepts a concept and rejects direct decimal. QuantityTest separately compares equality against a point result. The fixture never verifies clinical consistency. The [NLM entry for 2345-7](https://clinicaltables.nlm.nih.gov/api/loinc_items/v3/search?terms=2345-7&df=LOINC_NUM,LONG_COMMON_NAME) returned Glucose [Mass/volume] in Serum or Plasma. [14749-6](https://clinicaltables.nlm.nih.gov/api/loinc_items/v3/search?terms=14749-6&df=LOINC_NUM,LONG_COMMON_NAME) returned Glucose [Moles/volume] in Serum or Plasma. Direct LOINC pages returned HTTP 403. This checks dimensions against the public index, without certifying release 2.77 or clinical thresholds.
* HealthcareDirectoryFixtureTest exercises official identifiers 000731 and 001204, official and usual names, ordered given names, one work address with two lines, work email and phone ranked 1 and 2, Tuesday 09:00–17:00 and a closure. The same 2024 through 2028-12-31 period covers active details and the entire “Annual closure”. This demonstrates storage, not a realistic annual schedule. NamesContactsTest separately constructs two addresses and checks periods, prefixes and immutable lists. No production Location or Observation is introduced. Separate root validation checks practitioner and organisation identity. No permanent test exercises two names within the same ExtendedContactDetail.
* FhirR5CorrespondenceTest checks hard-coded header strings, component names, List for starred rows and at least 60 rows. It never hashes the source, reads a StructureDefinition, checks singular cardinality against HL7, validates generic element types or evaluates FHIRPath. Its invariant method compares selected labels. Its enum test omits QuantityComparator. ReferenceTest requires rejection of `#` and PrimitiveValueTest requires rejection of `+1`. Green results therefore reinforce some incorrect assumptions. See [independent comparison](02-standards-correspondence.md).

## Temporary Java 21 probes

Save the following as `$tmp/Probe.java` outside the repository and run `java -cp target/classes "$tmp/Probe.java"`. These are diagnostic observations, excluded from the 476.

```java
import net.fhirfactory.harmonia.model.cim.datatypes.*;
import java.util.*;
import java.time.DayOfWeek;
import java.math.BigDecimal;
import java.util.function.Supplier;
class Probe {
 static void check(String key, Supplier<?> f) {
  try { System.out.println(key+" "+f.get()); }
  catch(RuntimeException e){System.out.println(key+" "+e.getClass().getSimpleName());}
 }
 static ElementMetadata meta(String k){
  var e=new Extension("https://example.org/reason",new PrimitiveValue(PrimitiveType.CODE,"unknown"));
  return new ElementMetadata(null,List.of(),List.of(),
    Map.of(k,new PrimitiveMetadata("p",List.of(e))));
 }
 static SimpleQuantity q(String v,String unit,String code){
  return new SimpleQuantity(new BigDecimal(v),unit,"http://unitsofmeasure.org",code);
 }
 public static void main(String[] args){
  for(String s:List.of("2026","2026-12","2026-12-13","2026-12-13T14:30:00+11:00",
     "2026-12-13T14:30:00","2026-12-13T14:30:00.1234567890Z","2016-12-31T23:59:60Z"))
   check(s,()->new FhirDateTime(s).toOffsetDateTime().map(x->x.toInstant()));
  check("leap",()->new Period(new FhirDateTime("2016-12-31T23:59:60.500Z"),
      new FhirDateTime("2017-01-01T00:00:00.000Z")));
  check("days",()->new Period(new FhirDateTime("2026-12-14"),new FhirDateTime("2026-12-13")).start().value());
  check("partial",()->new Coding("urn:x","1",null,null));
  var c=new Coding("urn:x",null,"A",null);
  check("duplicates",()->new CodeableConcept(List.of(c,c),null).coding().size());
  check("empty",()->new CodeableConcept(List.of(),null));
  check("text",()->new CodeableConcept(List.of(),"free").text());
  for(String s:List.of("#","#lab","Patient/unresolved")) check(s,()->new Reference(s,null,null,null).reference());
  check("canonical",()->new Canonical("#lab"));
  check("display",()->new Reference(null,null,null,null,meta("display")));
  check("system",()->new ContactPoint(null,"123",null,null,null,meta("system")));
  check("dayCodes",()->new Availability.AvailableTime(Arrays.asList(DayOfWeek.MONDAY,null),
     false,null,null,meta("daysOfWeek[1]")).daysOfWeekCodes());
  check("emptyContact",()->new ExtendedContactDetail(null,null,List.of(),null,null,null).name());
  var exact=q("5.00","mmol/L","mmol/L").asQuantity();
  var lt=new Quantity(exact.value(),QuantityComparator.LESS_THAN,exact.unit(),exact.system(),exact.code());
  check("readings",()->List.of(lt,exact,lt).stream().map(x->x.comparator()+"/"+x.value()).toList());
  check("noSystem",()->new Quantity(BigDecimal.ONE,"mg",null,"mg"));
  check("noNumber",()->new Quantity(null,lt.comparator(),"mg",null,null,meta("value"),FhirRelease.R5));
  var low=q("9","mg","mg");
  for(var high:List.of(q("2","mg","mg"),q("2","milligrams","mg"),q("2","g","g")))
   check("to "+high.unit(),()->new Range(low,high).high().code());
  check("zero",()->new Ratio(exact,q("0","mL","mL")).denominator().value());
  for(String s:List.of("+1","-0","-2147483648","2147483648"))
   check(s,()->new PrimitiveValue(PrimitiveType.INTEGER,s).integerValue());
  for(String s:List.of("-0.00700","1e3","1234567890123456789"))
   check(s,()->new PrimitiveValue(PrimitiveType.DECIMAL,s).decimalValue());
  check("wrongType",()->new PrimitiveValue(PrimitiveType.CODE,"unknown").booleanValue());
 }
}
```

Observed output follows.

```text
2026 Optional.empty
2026-12 Optional.empty
2026-12-13 Optional.empty
2026-12-13T14:30:00+11:00 Optional[2026-12-13T03:30:00Z]
2026-12-13T14:30:00 IllegalArgumentException
2026-12-13T14:30:00.1234567890Z Optional.empty
2016-12-31T23:59:60Z Optional.empty
leap IllegalArgumentException
days 2026-12-14
partial NullPointerException
duplicates 2
empty IllegalArgumentException
text free
# IllegalArgumentException
#lab #lab
Patient/unresolved Patient/unresolved
canonical IllegalArgumentException
display IllegalArgumentException
system IllegalArgumentException
dayCodes NullPointerException
emptyContact null
readings [LESS_THAN/5.00, null/5.00, LESS_THAN/5.00]
noSystem IllegalArgumentException
noNumber IllegalArgumentException
to mg IllegalArgumentException
to milligrams mg
to g g
zero 0
+1 IllegalArgumentException
-0 Optional[0]
-2147483648 Optional[-2147483648]
2147483648 IllegalArgumentException
-0.00700 Optional[-0.00700]
1e3 IllegalArgumentException
1234567890123456789 Optional[1234567890123456789]
wrongType Optional[false]
```

The first three dates retain their supplied precision without Java instants. The leap interval should span half a second. The reversed calendar days pass. The two equal-code mg labels demonstrate that a spelling change disables the comparison. The different g code remains intact but fails the prose matching rule. A non-boolean code becomes false when read through the wrong accessor.

## Compatibility probe

Save as `$tmp/Client.java`.

```java
import net.fhirfactory.harmonia.model.cim.datatypes.Period;
import java.time.OffsetDateTime;
class Client {
 public static void main(String[] a){
  OffsetDateTime t=new Period(OffsetDateTime.parse("2026-12-13T00:00:00Z"),null).start();
 }
 Period empty(){return new Period(null,null);}
}
```

```sh
javac -cp "$tmp/base/target/classes" "$tmp/Client.java"
java -cp "target/classes:$tmp" Client
javac -cp target/classes "$tmp/Client.java"
```

Baseline compilation succeeded. Current execution produced NoSuchMethodError for OffsetDateTime Period.start(). Current compilation reported incompatible FhirDateTime to OffsetDateTime and ambiguous Period constructors. The same return descriptor change applies to end() by source inspection.
