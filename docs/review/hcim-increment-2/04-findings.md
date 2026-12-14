# Findings and recommended dispositions

Identifiers are local to Increment 2. Source locations are relative to [the datatype package](../../../src/main/java/net/fhirfactory/harmonia/model/cim/datatypes). See [standards](02-standards-correspondence.md) and [executed probes](03-test-assessment.md). These recommendations leave the implementation untouched.

## Blockers

### I2-01 · BLOCKER · Partial Coding

Coding.java:10–11 requires a scalar code for every occurrence. The probe with system and version alone throws NullPointerException. A missing code with its own extension is equally impossible. This contradicts the accepted partial-occurrence rule. Retain the four-argument entry point, validate code when supplied and reject genuinely empty elements. Require usable meaning at the governed assertion boundary, preserving any existing Aspect precondition. Test partial, warning-only display, extension-only, empty and duplicated occurrences separately.

### I2-02 · BLOCKER · Contact names

ExtendedContactDetail.java:6 and the TSV both substitute one HumanName for 0..*. NamesContactsTest asserts that singular shape. Keep an immutable ordered list under one contact with its shared purpose, telecom, address, organisation and period. Test two names and duplicates without splitting the group. Also reject a genuinely empty detail under ele-1.

### I2-03 · BLOCKER · Contained designations

Reference.java:14–15 rejects the literal `#` even where the source is contained. Canonical.java:8–10 rejects fragment-only `#lab`. Preserve each in its own type, retaining the distinction between a root back-reference and a named fragment. Replace the unconditional negative test. Leave target checks to an enclosing context that knows the root, current resource and contained ids.

### I2-04 · BLOCKER · Primitive occurrence and extension fidelity

Reference.java:21–23 rejects an extension-only display. ContactPoint, Quantity and SimpleQuantity test scalar system presence rather than element existence. Quantity additionally rejects a comparator with an extension-only value. The reverse checks can miss extension-only constrained children. Extension lacks its own id and DataValue excludes two implemented R5 choices, Availability and ExtendedContactDetail.

Preserve the id and supported choices. Use consistent presence checks for supported scalar fields and their metadata, distinguishing exists() from hasValue(). Reject orphan field keys and invalid indices. Exercise both directions of qty-3, cpt-2, ref-2, av-1 and comparator exclusion. Make Availability.java:42–43 preserve aligned weekday gaps without throwing. Retain the working nested extension exclusivity and ordered primitive slots.

### I2-05 · BLOCKER · Quantity and Range

QuantityComparator cannot express R5 `ad`. Substitution with equality would change the meaning. Support it under the correct release. Quantity.java:21–22 also adds a local comparator/value rule. Preserve incomplete source evidence separately from eligibility for quantitative use.

Range.java:10–23 silently accepts 9 mg to 2 milligrams with the same UCUM code, and 9 mg to 2 g. R5 requires matching unit fields even when conversion could establish an order. Check this structurally for populated bounds and test clearly reversed comparable values. If retaining inconsistent input, distinguish it from a validated R5 Range. Test open ends and matching equal bounds. No automatic conversion or clinical normalisation.

### I2-06 · BLOCKER · Leap-second interval lost

FhirDateTime.java:100,128 maps second 60 into the following minute when comparing Period bounds. The real 2016 leap second at `23:59:60.500Z` precedes `2017-01-01T00:00:00.000Z`. Period rejects this pair. Preserve the lexical values and avoid declaring reversal from a lossy projection. A conservative indeterminate comparison for unsupported Java boundaries is preferable to discarding this evidence. Test both sides of midnight and ordinary reversals.

### I2-07 · BLOCKER · Signed primitive and type-safe access

PrimitiveValue rejects the valid R5 integer spelling `+1` and its test requires rejection. Preserve legal lexical forms with range checks. PrimitiveValue.java:38–39 returns Optional[false] for CODE `unknown`. A caller can silently manufacture a clinical boolean from a different choice. Guard typed accessors by discriminator, define wrong-type behaviour consistently and test that absent, unknown and explicit false remain distinct.

## Qualifications

### I2-08 · QUALIFICATION · Temporal comparison and compatibility

The ±14 hour envelope can admit 14 December through 13 December when both have day precision. Treat like-precision calendar dates in their own domain where comparable. Narrow the per-1 enforcement claim until verified. Explicitly accept the experimental CIM source and binary migration described in [the report](01-review-report.md). Two-null ambiguity is minor because an empty Period cannot pass ele-1. Keep the lossless bounds.

### I2-09 · QUALIFICATION · Validation and release boundaries

The constructors are partial validators. Document or check oversized decimals, empty strings, negative integer zero, excess fractional precision, modifier placement and inconsistent nested release labels before claiming conformance. Separate preservation of permissive input from validated use. No terminology, unit or runtime service is needed. Membership, target type, profile bindings and modifier interpretation remain contextual. Preserve F01 and F02.

### I2-10 · QUALIFICATION · Readiness evidence

The proposed readiness row also names a first Aspect vocabulary and evidence/context checks for four claims. Existing DataConceptAspectTest supplies illustrative version 1 codes and four claims using aliases on one fixture. DataConceptAspect only requires a non-null Coding. No new vocabulary binding or negative qualification checks were found. Record explicit scope disposition before claiming the full readiness row. This review treats the assigned foundational datatype subset as the acceptance target. It does not assume authorisation for a relationship engine or relax the historical evidence gate.

### I2-11 · QUALIFICATION · Clinical demonstration

LaboratoryObservationFixtureTest pairs a mass concentration code with a molar unit. Use a release-verified molar code for mmol/L or label this as disputed source evidence. The public index suggests 14749-6. Assert compatible dimensions in the positive fixture. Distinguish the directory closure interval from the whole effective period if presenting realistic availability.

## Improvements

### I2-12 · IMPROVEMENT · Java conveniences

Offer optional Instant and explicit ZoneId projection methods if useful. Do not infer a region or precision. Document constructor migration, metadata indexing and which primitive representation to use when metadata exists. No default-zone framework.

### I2-13 · IMPROVEMENT · Standards regression protection

Regenerate or compare a compact reviewed snapshot extract offline, including profiles, cardinalities, binding codes and invariant severity. Make the local mapping labels explicit. Cover the blockers permanently and correct the current TSV and enforcement claims as part of their fixes. Automating future extraction is optional. Keep ordinary test execution offline.
