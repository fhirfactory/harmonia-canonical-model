# HCIM Increment 2 · Corrective acceptance recommendation

**REJECT** · 14 December 2026 · Independent recommendation to the Solution Architect

Five original blockers are resolved within scope. [I2-05 and I2-06](07-findings-closure.md) remain open because construction can discard otherwise representable bounds. [490 passing tests](09-corrective-test-assessment.md) and unchanged core bytecode establish regression evidence.

## Evidence required for reconsideration

1. Preserve UCUM mg `1.04` through `1.0` with both scales intact under the published boundary comparison. Demonstrate rejection of disjoint `1.04` through `1.00`, obvious reversals and mismatched unit fields. Retain open and equal bounds. Document any stricter local eligibility rule separately.
2. Preserve `2016-12-31T23:59:60.550Z` through `2016-12-31T23:59:60.5Z` with both lexical values intact. Reject the same start through `23:59:59.999999999Z`. Retain leap-to-midnight and ordinary controls. Test the mixed date/time upper boundary and document calendar policy.
3. Add permanent regressions, correct the [correspondence discrepancies](08-standards-verification.md), distinguish permissive positiveInt intake and rerun Java 21 verification with baseline identities and 135 core class comparisons.

The Architect retains formal disposition, including the [migration, validation and vocabulary decisions](10-qualifications.md). Membership belongs to the future enclosing-resource validator. The [ElementDigest decision](../../candidate-composite-revision/08-decisions.md) remains in force for Increment 3. No Increment 3 implementation is proposed here.

Review stops pending Solution Architect disposition.
