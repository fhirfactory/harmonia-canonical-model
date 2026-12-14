# HCIM Increment 2 acceptance recommendation

**REJECT**

The current candidate cannot preserve several legal R5 values within its selected scope. For example, a single contact with two names cannot be represented, and a legitimate system-only Coding fails at construction. Neither a later resolver nor a terminology service can recover an occurrence the model could not store.

## Evidence required for reconsideration

1. Address [I2-01 through I2-07](04-findings.md). Preserve partial codings, repeated contact names, contained designations, primitive extensions, supported choice types, R5 comparators, valid leap-second intervals and signed integer spellings. Check Range structure and prevent wrong-type boolean coercion.
2. Add positive and negative regression tests for each counterexample in [the probe record](03-test-assessment.md). Correct the TSV cardinality, distinguish local projections from native fields and reconcile claimed enforcement with [the definitions](02-standards-correspondence.md). Rerun the complete Java 21 suite and verify baseline coverage and core compatibility again.
3. Obtain explicit disposition of I2-08 through I2-11 covering Period migration and comparison limits, validation scope, first Aspect vocabulary evidence and clinical fixture accuracy. Keep the lossless temporal type. I2-12 and I2-13 are optional engineering improvements.

The current 476 passing tests establish a useful regression baseline. No architectural redesign, production resource model, conversion service, runtime resolver or timezone configuration is required for the corrections.

## Continuing obligations

Retain Increment 1 F01 and F02 as mandatory downstream semantic gates. Keep F03 and F04 open with the progress in the [review report](01-review-report.md). F05 has sufficient evidence for recommended closure within Maven's exploded-directory scope. All closure and acceptance decisions remain with the Solution Architect.

Only review documentation was added. No corrections, permanent tests, branch changes, release operations or Increment 3 work were undertaken. Review stops here for Solution Architect consideration.
