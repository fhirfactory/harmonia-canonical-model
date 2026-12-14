# Second corrective test and compatibility evidence

14 December 2026 · Ubuntu OpenJDK 21.0.13.1 · Maven 3.9.12 · compiler release 21

Ran the [record 09 reproduction](09-corrective-test-assessment.md#reproduction) with fresh temporary source copies, explicit Java 21 and offline Maven verify. Both builds succeeded. Candidate src digest using that procedure was `353d15b7dcb3053e3f4368faf2f47d308c965e7fa17e77178d4a6dd541773be8`.

| Run | Main / test sources | XML suites | Tests | Failures | Errors | Skips |
|---|---|---|---|---|---|---|
| Accepted f1c8f8a | 210 / 43 | 41 | 454 | 0 | 0 | 0 |
| Working candidate | 245 / 63 | 61 | 500 | 0 | 0 | 0 |

Summed Surefire XML counts independently. Multiset subtraction by testcase classname and name found zero baseline losses (433 core and 21 CIM). The 46 additions comprise 22 earlier datatype and fixture tests, one Aspect method, 13 first corrective tests and ten new methods. The latter cover Range precision (3), leap and mixed precision (4) and positiveInt (3). The previous uncommitted 490-test tree has no separate snapshot here. Counts agree with record 09. Exact preservation of every previous assertion cannot be certified.

## Compatibility

Recursive comparisons found identical core source directories and all 135 compiled core class files byte for byte. The POM is unchanged. Relative to f1c8f8a, tracked production differences are Element documentation, the DataConceptAspect code guard, Coding and Period. The 35 added production files are in CIM datatypes. Hierarchy, containment, traversal, IU lifecycle and Local/Current/Snapshot relationship contracts retain their implementation and baseline tests. No new dependency, structural redesign or ElementDigest implementation was found.

Replayed the [record 03 compatibility client](03-test-assessment.md#compatibility-probe). Baseline compilation succeeded. Candidate execution failed with NoSuchMethodError for OffsetDateTime Period.start(). Recompilation failed on the typed assignment. The earlier two-null ambiguity is gone. The same descriptor change applies to end(). This qualifies experimental CIM compatibility.

## Probe replay and test quality

Ran [Probe.java](03-test-assessment.md#temporary-java-21-probes) using Period.of for FhirDateTime pairs and List.of() for empty names, then [Review.java](09-corrective-test-assessment.md#additional-diagnostics) unchanged with assertions enabled. Inspected printed admissions and exceptions separately. The original failures remain corrected. Review now accepts 1.04 through 1.0 and leap .550 through .5, and rejects positiveInt +1, leap through the preceding nanosecond and 14 Dec 13:00Z through 13 Dec. Oversized decimal and zero denominator still construct.

The new tests check exact spellings, scales, leap neighbors, exclusive cutoffs and overflow. The correspondence test skips the header and checks both profile columns and local URL optionality. It still relies on local source metadata. Record 14 verifies the download independently. Permanent unit mismatch cases also reverse the numbers, and the all-day negative combines two triggers. The supplemental probe isolates those checks. It also constructs temporal inputs before testing order, avoiding false success from a parse exception. Retain negative quantities and isolated triggers in future regression coverage.

## Supplemental probe

Save as Boundary.java in the temporary candidate and run `java -ea -cp target/classes Boundary.java` with Java 21. All diagnostics are outside Maven totals. The grid uses integer arithmetic in units of 0.0005, independent of BigDecimal. Each mantissa spans −110 through 110 at each scale 0 through 3. All 781,456 outcomes agreed, with 393,446 admissions checked by scale-sensitive equality and 388,010 expected rejections. The second output line gives cumulative counts 393453 and 388024. The unlisted leap at 12:34 demonstrates the calendar qualification.

```java
import net.fhirfactory.harmonia.model.cim.datatypes.*;
import java.math.BigDecimal;
import java.util.*;
class Boundary {
 static final String U="http://unitsofmeasure.org";
 static int pass,fail;
 static void expect(boolean ok,Runnable r){
  try { r.run(); } catch(IllegalArgumentException e){
   if(ok) throw e;
   fail++; return;
  }
  if(!ok) throw new AssertionError("unexpected admission");
  pass++;
 }
 static SimpleQuantity q(int m,int s){
  return new SimpleQuantity(BigDecimal.valueOf(m,s),"mg",U,"mg");
 }
 static void period(boolean ok,String a,String b){
  var x=new FhirDateTime(a);
  var y=new FhirDateTime(b);
  expect(ok,()->{
   var p=Period.of(x,y);
   assert p.start().value().equals(a) && p.end().value().equals(b);
  });
 }
 public static void main(String[] args){
  int[] factor={1000,100,10,1};
  for(int i=-110;i<=110;i++) for(int s=0;s<=3;s++)
   for(int t=0;t<=3;t++) for(int j=-110;j<=110;j++){
    var a=q(i,s); var b=q(j,t);
    expect((2*i-1)*factor[s]<=(2*j+1)*factor[t],()->{
     var r=new Range(a,b);
     assert a.value().equals(r.low().value()) && b.value().equals(r.high().value());
    });
   }
  System.out.println(pass+" "+fail);
  for(var h:List.of(new SimpleQuantity(BigDecimal.TEN,"mg",U,"g"),
      new SimpleQuantity(BigDecimal.TEN,"mg","urn:other","mg"),
      new SimpleQuantity(BigDecimal.TEN,"milligrams",U,"mg"),
      new SimpleQuantity(BigDecimal.TEN,"g",U,"g")))
   expect(false,()->new Range(q(1,0),h));
  String l="2016-12-31T23:59:60";
  period(true,l+".599999999Z","2017-01-01T10:59:60.5+11:00");
  period(false,l+".600Z","2016-12-31T18:59:60.5-05:00");
  period(false,l+"Z","2016-12-31T23:59:59.999999999Z");
  period(true,l+".999999999Z","2017-01-01T00:00:00+00:00");
  period(false,"2017-01-01T00:00:00Z",l+"Z");
  period(true,"2024-01-01T00:00:00.1200+11:00","2023-12-31T13:00:00.12Z");
  period(false,"2024-01-01T00:00:00.1300+11:00","2023-12-31T13:00:00.12Z");
  period(true,"2024-02-29","2024");
  period(false,"2024-03","2024-02-29");
  period(true,"2024","2023-12-31T10:00:00Z");
  period(false,"2024","2023-12-31T09:59:59.999999999Z");
  period(true,"2024-03-01T11:59:59.999999999Z","2024-02");
  period(false,"2024-03-01T12:00:00Z","2024-02");
  period(true,"2024-01-01T12:34:60Z","2024-01-01T12:35:00Z");
  assert new FhirDateTime(l+"Z").toOffsetDateTime().isEmpty();
  var ext=new Extension("urn:x",new PrimitiveValue(PrimitiveType.INTEGER,"+1"));
  var m=new PrimitiveMetadata(null,List.of(ext));
  for(String k:List.of("availableStartTime","availableEndTime")){
   var meta=new ElementMetadata(null,List.of(),List.of(),Map.of(k,m));
   expect(false,()->new Availability.AvailableTime(List.of(),true,null,null,meta));
  }
  expect(false,()->new PrimitiveValue(PrimitiveType.POSITIVE_INT,null));
  assert new PrimitiveValue(PrimitiveType.INTEGER,null,m).integerValue().isEmpty();
  assert new PrimitiveValue(PrimitiveType.INTEGER,"0",m).integerValue().orElseThrow()==0;
  System.out.println(pass+" "+fail);
 }
}
```
