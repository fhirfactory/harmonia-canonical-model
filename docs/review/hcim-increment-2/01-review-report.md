# HCIM Increment 2 independent review

13 December 2026 · Codex for Solution Architect review · [Recommendation](05-acceptance-recommendation.md)

**REJECT.** A green build establishes regression coverage. It cannot establish preservation when the same incorrect cardinality appears in the Java record, mapping table and test. A directory contact with two names is one concrete counterexample.

## Review basis

Reviewed the working tree on `feature/hcim-candidate-model` at `4b69ecd8d3a7db0de6fa20c7a52918c139d10b9f`, including untracked sources, against [Increment 1 closure](../hcim-increment-1/06-acceptance-closure.md) and snapshot `f1c8f8a`. The [implementation report](../../hcim-increment-2-implementation.md) supplied claims to check. The [composite architecture](../../candidate-composite-revision/README.md) expressly carries forward the [datatype decisions](../../candidate-revision/03-datatypes.md). I applied those preservation rules to the implemented subset, with [examples](../../candidate-composite-revision/03-examples.md), [aspects](../../candidate-composite-revision/04-aspects.md), [correspondence](../../candidate-composite-revision/05-correspondence.md) and [readiness](../../candidate-composite-revision/09-readiness.md) defining context. Resource dispositions are design hypotheses. No requirement for the entire catalogue, runtime resolution, transformations or production composites was assumed.

## Inventory and area dispositions

`model.cim.datatypes` contains 37 top-level Java files. **35 additions** comprise 23 records, ten enums, one sealed interface and the package-private Checks helper. Coding and Period are revised records. Availability adds two nested records. Thus 35 counts new source types, including support types, and overstates the number of new FHIR datatypes. Values remain independent of semantic Element inheritance and IU lifecycle.

| Area and inventory | Disposition | Evidence |
|---|---|---|
| Inventory, hierarchy, dependencies and core | PASS | Ordinary Java 21 records, enums and immutable ordered collections. No new dependencies or core changes. |
| PrimitiveValue, PrimitiveType, PositiveInt, UnsignedInt | FAIL | Signed lexical gap and unsafe cross-type reads. Integer bounds largely work. |
| DataValue, PrimitiveMetadata, ElementMetadata, Extension, Checks | FAIL | Ordered nested extensions and primitive alignment work in part. Missing ids, choice alternatives and inconsistent occurrence checks. |
| FhirDate, FhirDateTime, FhirInstant, FhirTime, TemporalPrecision, Period | FAIL | Normal partial dates and offsets survive. A valid leap-second interval cannot be constructed. |
| Coding, CodeableConcept | FAIL | Ordered duplicates and text survive. Partial Coding is impossible. |
| Identifier, IdentifierUse | PASS | Separate system, lexical value, type, use, period and assigner. No inferred join. |
| Quantity, QuantityComparator, SimpleQuantity, Range, Ratio, FhirRelease | FAIL | Exact scale and bounded results survive. Comparator set incomplete and Range checks incomplete. Ratio profile distinction works for ordinary values. |
| HumanName, NameUse, Address, AddressUse, AddressType | PASS | Typed qualifiers, periods, ordered repeated primitives, immutable copies. Shared metadata limitations apply across types. |
| ContactPoint, ContactPointSystem, ContactPointUse, ExtendedContactDetail, Availability | FAIL | Rank and time groups work. Contact names collapse to a single slot. Extension-only occurrences expose defects. |
| Reference and Canonical | FAIL | Unresolved external and logical targets survive. Legal contained forms rejected. |
| Local, Snapshot, Current and Element mechanics | PASS WITH QUALIFICATION | Unchanged separation and hooks. F01 and F02 still gate semantic use. |
| Laboratory fixture | PASS WITH QUALIFICATION | Structural demonstration passes. Glucose code and unit describe different dimensions. |
| Directory fixture | PASS WITH QUALIFICATION | Repeats and identities demonstrated. Only one address in the fixture and no multi-name contact group. |
| Java usability and compatibility | PASS WITH QUALIFICATION | Simple construction for common cases. Period migration and primitive accessor hazards documented below and in findings. |
| Test execution and baseline | PASS | 454 retained plus 22, all green. |
| Standards evidence | FAIL | Pin verified. Correspondence and enforcement assertions exceed the tested guarantees. |

## Java access and migration

Use `value()` as source evidence. For both FhirDateTime and FhirInstant, `toOffsetDateTime().map(OffsetDateTime::toInstant)` is the existing exact Java route for representable full times. No zone selection is needed. Map the resulting Instant with `i -> i.atZone(zoneId)` to project the same point into a named zone. An offset alone does not identify a region. Neither direct public Instant nor ZonedDateTime helpers exist. Small optional convenience methods would suffice. Do not default a partial birth date to midnight or require deployment configuration.

In `net.fhirfactory.harmonia.model.cim.datatypes.Period` both `OffsetDateTime start()` and `OffsetDateTime end()` became `FhirDateTime start()` and `FhirDateTime end()`. Both JVM descriptors change. Existing binaries calling either old accessor require recompilation and typed source callers require adaptation. The old `Period(OffsetDateTime, OffsetDateTime)` constructor still links. The additional `Period(FhirDateTime, FhirDateTime)` overload conflicts for two untyped nulls. The canonical constructor is now `Period(FhirDateTime, FhirDateTime, ElementMetadata)`. An empty interval without children now fails even if disambiguated. A single typed bound resolves ordinary open intervals. Keep the faithful accessors and document migration. If ambiguity matters, replace the new two-argument overload with a named factory. No core contract changed.

Coding retains its original four-string constructor and accessors. The record shape now includes userSelected and metadata. Record patterns, reflection and structural equality need review for both records. Stricter URI and code checks can also change behaviour. Keep source evidence separate from interpreted meaning. String-indexed metadata and long positional constructors are the main usability costs. Prefer small checked helpers over infrastructure.

## Continuing Increment 1 obligations

| Finding | Recommendation |
|---|---|
| F01 | Keep mandatory downstream gate. Validate required endpoint roles and explicit meaning before relying on a governed relationship. No engine required here. |
| F02 | Keep mandatory downstream gate. Snapshot revision 7 is separate from subject and external history. Current still fits InternalReference evidence slots. Reject Current alone for historical proof at semantic validation. |
| F03 | Keep open. DirectoryRoot resolves two distinct keyed actors by identity. Distinct roles, aliases, named edges and separate aspect targets remain untested together. |
| F04 | Keep open with progress. Element Javadoc covers order, root validation and datatype exclusion. DirectoryRoot illustrates collectChildren. Add explicit once-only inherited hook guidance and a named-reference example. Relationship.collectReferences remains final. |
| F05 | Recommend closure for exploded-directory Maven verification. Independent bound assertions and the URI path fix are verified, including the space-path control in [test evidence](03-test-assessment.md). Packaged JAR scanning was outside that finding. |

The [findings](04-findings.md) distinguish the proposed first vocabulary milestone from the authorised datatype review. No governance finding is closed by this report.
