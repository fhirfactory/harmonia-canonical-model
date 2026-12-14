# Second corrective findings disposition

All seven [original findings](04-findings.md) are technically resolved for Increment 2. Evidence combines [independent executions](15-second-corrective-tests.md), inspection of the [datatype sources](../../../src/main/java/net/fhirfactory/harmonia/model/cim/datatypes) and the [published constraints](14-second-corrective-standards.md).

| Finding | Proposed disposition | Evidence |
|---|---|---|
| I2-01 Coding | Close | System/version, display-only and extension-only code occurrences survive. Empty Coding fails. Duplicate occurrences survive. An independently constructed partial Coding fails specifically at the Aspect meaning.code check. |
| I2-02 Contact names | Close | A, B, A survived input-list mutation, reconstruction and Extension inspection with shared organization and indexed given-name metadata. Empty detail fails. |
| I2-03 References | Close | Literal `#`, named contained ids and unresolved paths survive. Canonical and primitive `#lab` retain their form. Root membership remains contextual. |
| I2-04 Primitive occurrences and extensions | Close in supported choices | Extension-only display, system and comparator-associated value work. Misindexed and orphan keys fail. Weekday gaps, nested ids, repeated children and both added choices survive. Each metadata-only time independently fails for all-day availability. Mixed and empty extension alternatives remain excluded. |
| I2-05 Quantities and Range | Close | Precision comparison passes the signed grid below. Matching fields remain mandatory. R5 ad, R4 exclusion, comparator without scalar value and SimpleQuantity and denominator comparator restrictions retain regression coverage. |
| I2-06 Temporal fidelity | Close under documented calendar policy | Leap seconds have their own ordering position. Coarse ends cover matching fractions. Ordinary, partial and offset cases pass with retained source strings. See the [limits on per-1](16-second-corrective-qualifications.md). |
| I2-07 Primitive fidelity | Close | Integer +1 survives exactly. PositiveInt +1 fails. Extension-only absence differs from false, zero and explicit 1. Signed limits pass, overflow and -0 fail. All six wrong-choice reads throw IllegalStateException. |

## I2-05 · Observed construction with identical UCUM mg

| Low | High | Lower and upper boundaries | Result |
|---|---|---|---|
| 1.04 | 1.0 | 1.035 ≤ 1.05 | Retained at scales 2 and 1 |
| 1.04 | 1.00 | 1.035 > 1.005 | Rejected |
| 1.04 | 0.99 | 1.035 > 0.995 | Rejected |
| 1 | 0 | 0.5 = 0.5 | Retained |
| -1.0 | -1.04 | -1.05 ≤ -1.035 | Retained |
| -1.00 | -1.04 | -1.005 > -1.035 | Rejected |

Range subtracts half the low value’s ulp and adds half the high value’s ulp for comparison. It stores the original quantities. Equal nominal values at different scales and open bounds pass. Changing only unit, system or code fails even with increasing numbers. Neither 9 mg through 2 g nor 1 mg through 10 g triggers conversion.

## I2-06 · Observed ordering

FhirDateTime compares the UTC epoch second of the ordinary second (59 for a leap), then the leap flag, then the exact decimal fraction. Period compares the start with an exclusive end advanced one unit of the supplied precision. The flag keeps a fractional upper limit of 1 in second 59 distinct from the beginning of second 60.

On 2016-12-31 UTC, `23:59:60.550Z` through `23:59:60.5Z` passes with both spellings intact. The same start through `23:59:59.999999999Z` fails. An unqualified second 60 also fails against that end. Midnight is strictly later. At end precision .5, .599999999 passes and .600 fails across equivalent offsets. Second 59 passes the original ordinary overlap control.

The lexical FhirDateTime path retains partial precision, offset spelling and trailing zeros. Leap, partial and over-nine-digit values have no OffsetDateTime projection. A caller supplying only a Java OffsetDateTime has already lost source spelling and fractional scale.
