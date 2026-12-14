# HCIM Increment 2 — Foundational FHIR Datatypes

## Outcome

Implemented a bounded, ordinary-Java datatype subset for the laboratory Observation and healthcare-directory examples. These values are canonical information structures; no FHIR runtime, resource classes, serialization adapter, terminology service, or network resolution was added.

## Implemented inventory

- **Primitive values:** `FhirDate`, `FhirDateTime`, `FhirInstant`, `FhirTime`, `TemporalPrecision`, `PrimitiveType`, `PrimitiveValue`, `PositiveInt`, and `UnsignedInt`. The temporal wrappers retain their lexical forms and optional primitive metadata. `PrimitiveValue` retains exact lexical text for typed primitive and choice positions.
- **Metadata and choices:** `DataValue`, `PrimitiveMetadata`, `ElementMetadata`, and `Extension`. Element metadata carries `id`, extensions, modifier extensions, and primitive metadata indexed by field name or occurrence (for example `given[1]`). Extensions enforce ext-1.
- **Terminology:** `Coding`, `CodeableConcept`, `Identifier`, `Canonical`, `FhirRelease`, and their use/system/type qualifiers. Coding systems, versions, displays, user-selected flags, alternatives, identifier systems, and lexical identifier values remain separate. Unknown codes remain source codes; no terminology interpretation is inferred.
- **Quantities:** `Quantity`, `SimpleQuantity`, `QuantityComparator`, `Range`, and `Ratio`. Decimal values use `BigDecimal`; comparator, unit text, unit system, unit code, and R4/R5 release semantics are retained. R5 Ratio denominators are constrained to SimpleQuantity semantics; R4 denominator quantities may retain a comparator.
- **Names and contacts:** `HumanName`, `Address`, `ContactPoint`, `Period`, `ExtendedContactDetail`, and `Availability`, including nested availability groups. Repeated fields are immutable ordered lists; contact rank and use, effective periods, address lines, and weekday codes are retained.
- **References:** `Reference` represents FHIR domain references, including unresolved external references, literal history paths, contained designations, logical identifiers, type, and display. Canonical definitions use `Canonical`; local HCIM and managed IU references continue to use accepted Increment 1 types (`Local`, `Snapshot`, and `Current`). No new managed-reference framework was added.

## FHIR R5 correspondence

FHIR R5 5.0.0 `profiles-types.json` is pinned at `https://hl7.org/fhir/R5/profiles-types.json`; its verified SHA-256 is:

`0665193eff0bc0b9e773c0422afb8d7831b9653ce75060902f7bca5e3e5ef97b`

The correspondence resource `src/test/resources/net/fhirfactory/harmonia/model/cim/datatypes/fhir-r5-datatypes.tsv` records 81 selected element-to-record-component mappings, cardinalities, snapshot paths, and explicit `native`, `profiled`, or `local-projection` mapping kinds. `fhir-r5-snapshot-extract.tsv` is a compact offline extract from the pinned 71-definition bundle; it includes selected profile paths, cardinalities, types, bindings, and invariant severities. `FhirR5CorrespondenceTest` compares every native/profiled mapping to that extract and verifies key profile and invariant details. The companion `fhir-r5-invariants.tsv` records implementation disposition separately from published severity.

The implemented R5 semantics include partial date precision, date/time offsets and fractional precision, lossless leap-second bounds, required `instant` offsets, exact decimal scale, signed integer lexical forms, strict positiveInt lexical constraints, code and URI distinctions, primitive occurrence metadata, extension identifiers and value choices, partial codings, alternative codings, release-aware unit comparators, structurally matched quantity bounds, R5 SimpleQuantity denominator restrictions, repeated contact names, name/address occurrence order, contact qualifiers, and the applicable invariant rules.

## Second corrective pass

- `Range.rng-2` compares the scale-aware `BigDecimal` lower boundary of `low` with the upper boundary of `high`, rejecting only a definite reversal. Original decimal scales remain stored, unit/system/code matching is unchanged, and no unit conversion is performed.
- `Period.per-1` compares the exact lexical start point with the exclusive upper precision boundary of `end`. Its UTC comparison key distinguishes second 60 from the preceding second and carries arbitrary fractional precision without converting the retained `FhirDateTime` values to `Instant` or rounding them.
- Date-only pairs retain the HCIM calendar reversal policy. Mixed date/time boundaries use the published R5 date-only examples: +14:00 for the lower bound and −12:00 for the exclusive upper bound. Contextual timezone policy and leap-second calendar validity remain qualified.
- `PrimitiveValue` retains signed `integer` syntax while `positiveInt` now requires `[1-9][0-9]*` and the signed 32-bit value range.
- The pinned correspondence now places both Organization constraints in `target-profiles`, maps fragment-only Canonical values to nullable `url`, and tests these distinctions against the R5 5.0.0 snapshot. Regression tests cover precision overlap, disjoint boundaries, leap-second neighbors, partial dates, positiveInt lexical forms, and absent versus explicit values.

This remains a targeted corrective pass for independent re-review; Increment 2 is not declared accepted.

### Explicit qualifications and unsupported semantics

- `Coding` permits valid partial occurrences, including extension-only primitives, and rejects genuinely empty elements. `cod-1` remains a warning for display without code; the governed `DataConceptAspect` boundary still requires `meaning.code()`.
- `Period` retains `FhirDateTime` bounds and supplied lexical offsets. Temporal ordering uses exact precision intervals and a leap-aware key; date-only pairs retain the HCIM calendar policy, and mixed date/time boundaries use the R5 +14:00/−12:00 examples. Contextual timezone policy remains partial, so `per-1` is not claimed as fully enforced.
- `Range` requires equal unit, system, and code fields when both bounds exist, then compares the scale-aware `BigDecimal` precision boundaries required by `rng-2`. No unit conversion is performed.
- `Reference.ref-2` uses FHIR element existence, including primitive extensions. Contained `#` back-references and canonical `#fragment` values are preserved. `Reference.ref-1` contained-target membership requires enclosing-resource context and remains deferred; no reference is resolved over a network.
- Primitive metadata keys are checked against scalar/list shapes and occurrence bounds. Value-less primitive occurrences require extensions; this local indexed-metadata model does not add an `ElementDigest` layer.
- Quantity supports `ad` only in R5, and a comparator may exist without a numeric value. `SimpleQuantity` rejects comparator values or comparator metadata. Range and Ratio bounds retain their profile distinctions without conversion.
- `ele-1` validation is applied to implemented structures where the local value can determine emptiness. This is not a general FHIR validator.
- `Ratio.denominator()` has the shared Java type `Quantity`; R5 instances reject comparator values and comparator metadata, while R4 may retain a comparator. `simpleDenominator()` exposes the typed R5 view. Separate complete R4 and R5 datatype hierarchies are not implemented.
- `PrimitiveValue` preserves a source primitive's exact lexical form. A `Quantity` created from `BigDecimal` preserves numeric value and scale, not a separately supplied textual spelling; use `PrimitiveValue` where lexical preservation is required.
- This increment does not implement full FHIR R5 datatype coverage or R4-specific trees. Examples of deferred datatypes include `CodeableReference`, `SampledData`, `Timing`, `Attachment`, `Narrative`, `Meta`, `Age`, and `Duration`. FHIR resources, adapters, serialization, terminology resolution, server behavior, persistence, and networking are excluded.

## Demonstration fixtures and tests

- `LaboratoryObservationFixtureTest` pairs LOINC `14749-6` (glucose molar concentration) with UCUM `mmol/L`, and constructs local coding, an unresolved subject reference, `< 5 mmol/L`, offset effective time, status, interpretation, and a distinct pinned `Snapshot`. It checks the code/unit dimension pairing, comparator, and managed revision 7.
- `HealthcareDirectoryFixtureTest` constructs practitioner and organization identifiers (including leading zeroes), two names under one `ExtendedContactDetail`, ordered address lines, ranked contacts, and grouped availability. The annual-closure period is distinct from the contact’s effective period; directory actors are independently resolved through local identifiers.
- The new datatype package tests cover primitive fidelity and constraints, terminology alternatives and versions, quantity comparators/ranges/ratios, names and contacts, reference preservation, metadata/extensions, and the correspondence/invariant tables.

## Increment 1 findings and compatibility

- **F01 — Relationship qualification:** remains a mandatory downstream semantic-validation gate. No relationship engine or relationship qualification was added; the finding is not closed.
- **F02 — Historical reference binding:** remains a mandatory downstream gate. The fixture verifies exact `Snapshot` revision evidence alongside a separate domain `Reference`; the finding is not closed.
- **F03 — Distinct-participant testing:** strengthened by independently identifying and resolving practitioner and organization fixture elements; no finding closure is proposed.
- **F04 — Subclass inspection contracts:** `Element` documentation now clarifies that actual contained `Element` values and HCIM internal references are exposed by their respective hooks, while ordinary datatype fields are not implicitly traversed or treated as local bindings. No behavior or relationship engine changed.
- **F05 — Datatype and test portability:** `HierarchyTest` converts the classpath URL using `toURI()` before `Path.of()`. `DatatypesTest` compares individual `Period` bounds with the expected values. The full suite was executed with Java 21; no finding closure is proposed without governance review.
- `Coding` retains its four-argument constructor and now accepts a missing code when the occurrence is otherwise meaningful. `Period.start()` and `end()` continue to return `FhirDateTime` so partial precision remains representable; this return-type change is confined to `model.cim`, and typed source/binary callers still require recompilation/migration. The two-argument `OffsetDateTime` constructor remains; `Period.of(FhirDateTime, FhirDateTime)` is the named factory, eliminating the ambiguous two-null constructor call.
- Existing Calliope `Topic` equality and versioning behavior is unchanged.

## Verification

Executed the complete Maven verification using the installed Java 21 toolchain:

```text
mvn verify
Tests run: 500, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

This run retains the prior 490-test suite and adds ten permanent precision and lexical regression tests. Production compilation covered 245 source files and test compilation covered 63 source files. No tests were removed, skipped, or weakened. All 135 compiled `model.core` classes match the `f1c8f8a` baseline build byte for byte.

## Review disposition

Implementation and verification are complete for the authorized corrective scope. The work stops here for independent Codex acceptance review; Increment 2 is not declared accepted. F01–F05 remain governance findings (with the implementation evidence above); qualifications and deferred semantics are explicit. No commits, pushes, merges, tags, or Increment 3 work were performed.