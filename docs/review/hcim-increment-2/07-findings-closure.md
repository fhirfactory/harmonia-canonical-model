# Corrective findings closure assessment

Proposed technical dispositions against [I2-01 through I2-07](04-findings.md). See the [independent probes](09-corrective-test-assessment.md) and [published rules](08-standards-verification.md). Locations refer to the [datatype package](../../../src/main/java/net/fhirfactory/harmonia/model/cim/datatypes).

| Finding | Assessment | Evidence |
|---|---|---|
| I2-01 Coding | Resolved | System/version, warning-only display, extension-only code and duplicate partial codings survive. Empty Coding fails. Passing an already constructed partial Coding to DataConceptAspect fails at `meaning.code`. A code remains necessary for assertion, with vocabulary governance separate. |
| I2-02 Contact names | Resolved | `List<HumanName>` implements 0..*. Clearing the input list after construction and rebuilding from inspection through an Extension retained A, B, A, indexed metadata and the shared organization. Empty detail fails. No external transformation layer exists to certify. |
| I2-03 References | Resolved | Literal `#` has a distinct back-reference flag. `#lab` retains a contained id or a fragment-only Canonical, including the primitive choice. Versioned absolute canonicals, history paths, logical and unresolved references survive. Membership requires context. |
| I2-04 Primitive and extension fidelity | Resolved for supported choices | Checks distinguishes occurrence from scalar value, rejects orphan, misindexed and unsupported keys and requires extensions for null slots. Display, system and comparator/value cases now work. Weekday projection retains the gap. Extension ids and duplicate children survive nesting, ext-1 excludes mixed and empty alternatives. Availability and ExtendedContactDetail are permitted choices. No silent omission found in the tested paths. |
| I2-05 Quantities and Range | **Open** | R5 `ad` survives, R4 rejects it. Comparator without a number survives. SimpleQuantity excludes comparator fields and metadata, as does the R5 denominator. Unequal unit text, mg/g and clear reversals fail. Equal and open ends work. The raw comparison still loses precision-overlap cases. |
| I2-06 Temporal fidelity | **Open** | The original leap-to-midnight case passes. Partial dates, leap day, offset spelling and fractional trailing zeros survive without fabricated Java instants. Calendar reversals fail. The special leap fraction comparison rejects a matching inclusive end and the projection aliases the preceding second. |
| I2-07 Primitive fidelity | Resolved with lexical qualification | Integer `+1` and signed limits survive, overflow and `-0` fail. An extension-only boolean yields empty, explicit false yields false. All six wrong-choice reads throw IllegalStateException. Metadata survives. Separately, permissive positiveInt syntax exceeds R5. |

## I2-05 · Precision comparison

`Range.java:11–17` checks unit tuples correctly, then applies `BigDecimal.compareTo`. For identical UCUM mg, low `1.04` and high `1.0`, the low boundary is 1.035 and the high boundary is 1.05. The published rng-2 comparison succeeds. Java throws. Tightening the high spelling to `1.00` gives 1.005 and a genuine reversal. Java rejects both. This is a construction barrier even though each SimpleQuantity retains scale individually. Preserve both spellings and reject only established reversals. See the [prose qualification](08-standards-verification.md).

## I2-06 · Leap-second comparison

On 2016-12-31 UTC, `23:59:60.550` falls within the end tenth `23:59:60.5`. `Period.java:40–44` compares .550 to .5 as points before considering end precision. The equivalent pair in second 59 passes. In the opposite direction `FhirDateTime.java:98–103,123–125` maps the leap second onto `59.999999999`. A start in second 60 and an end at that preceding nanosecond pass incorrectly. Keep lexical precision, order second 60 after 59 and before midnight, and compare the full end precision. Where ordering is indeterminate, preserve the evidence without asserting validity.
