# 01 · HCIM Increment 3B.1 consolidated reconciliation

**16 December 2026 · Investigation submitted for Solution Architect review · No acceptance or implementation decision**

## Executive assessment

Retain the accepted foundations and selected 3B evidence. **The current four-class candidate is unsuitable for acceptance against the agreed notes.** Patient and Encounter have the right composite base but organise evidence at different scopes from those now required. PractitionerRole needs durable BusinessRole identity. CarePlan becomes a governed classification of generic Plan. Three proposed digest specialisations cannot compile against the accepted final classes. The notes also assume inherited metadata and Java Task types that the checkout does not supply.

The principal risk is loss of the association between a fact and its original subject, record, time or group during decomposition. The existing 537 passing tests establish a useful regression baseline. They cannot demonstrate either direction of lossless correspondence. The findings support planning 3B.2 after separate authorisation. No later activity is commenced.

## Checkout and scope

Repository `https://github.com/fhirfactory/harmonia-canonical-model.git`, working directory `/home/mhunter/Development/code/projects/github/harmonia-canonical-model` (physical path `/usr/vm/devel/code/projects/github/harmonia-canonical-model`). Verified with pwd, git remote -v, git status --short --branch and git rev-parse HEAD before investigation. Branch `feature/hcim-candidate-model` tracked the same origin branch with no divergence shown. HEAD `aea3517de827462a23f689a0795f071d0b49ac78` records Increment 3A completion.

No tracked edits or staged changes at entry. **26 pre-existing untracked files** included docs/hcim-increment-3b-implementation.md, both proposal sets under docs/proposals/{digital-twin-participant,hcim-participant}, Patient, PractitionerRole, Encounter and CarePlan Java sources, and seven composite test/fixture sources. Thus HEAD alone cannot reproduce 537. Initial untracked file checksum aggregate `2618e4a344f28861fcc846267b477a46648299c834d8eb68db40c921adbd9f4e` using sorted git ls-files --others --exclude-standard paths and SHA-256 checksum lines. All are retained.

No AGENTS.md was found in the checkout. The [README](../../../README.md) gives the Java 21 root build and describes the earlier extraction. Current scope follows the accepted closures and subsequent notes. Numbered Markdown under docs/proposals follows the [ElementDigest precedent](../hcim-element-digest/01-architecture-investigation.md). No review closure, implementation source, test, adjacent repository or Git state was edited. The requested Maven verification regenerated ignored target outputs.

## Source register

All four agreed candidate notes were read in full from adjacent `/home/mhunter/Development/code/projects/github/harmonia/docs/design/`. Harmonia HEAD was `623eeee9b3f8e04c5d8e848352b60a575f9a1676`. Hashes identify the files read independently of commit status. Section references throughout use these keys.

| Key | December 2026 | File | SHA-256 |
|---|---|---|---|
| P | 15 | DesignNote-HCIM-Patient-Composite-Element.md | 112d0bd5e49ff0dc27e3437ab28f62dd348e8757d03e6f6a7c1436c0bdccd398 |
| R | 15 | DesignNote-HCIM-PractitionerRole-Composite-Element.md | 2b989d0decf992fcf9e0d51a94514c359402f5047ad6c1436f9d878acfe8b1da |
| E | 16 | DesignNote-HCIM-Encounter-Composite-Element.md | cc53bb9bae4d7f236da4e8329449a057a26c82cfaeb7e98617c7018fd6a58ce4 |
| L | 16 | DesignNote-HCIM-Plan-Composite-Element.md | 9bace409794f31d507badba2d9bb1a9f01ff7548f41b9e3976b5877e44ed405d |

Accepted Increment 1, 2 and 3A provisions remain binding. The notes govern 3B conceptual direction. Earlier [composite examples](../../candidate-composite-revision/03-examples.md), [Participant reassessment](../hcim-participant/02-increment-3b-composite-reassessment.md), [Twin separation proposal](../digital-twin-participant/06-hcim-implications.md) and [3B implementation record](../../hcim-increment-3b-implementation.md) are comparison evidence. They confer no authority to change the accepted foundations.

## Baseline verification

Default java -version and mvn -version reported Ubuntu OpenJDK 25.0.5.1 and Maven 3.9.12. Selected the documented JDK for the actual build. From the checkout root the verification commands were

```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
"$JAVA_HOME/bin/java" -version
mvn -version
set -o pipefail
mvn -o -B clean verify | tail -18
```

Ubuntu OpenJDK 21.0.13.1, Maven 3.9.12, offline cached dependencies. **BUILD SUCCESS**, 7.596 seconds, JAR produced. Surefire XML independently totalled by class family. F/E/S means failures, errors and skipped.

| Population | Added | Cumulative passed / run | F/E/S | Evidence |
|---|---:|---:|---|---|
| Extraction | 433 | 433 / 433 | 0/0/0 | README and current core suites |
| Increment 1 | 21 | 454 / 454 | 0/0/0 | [Accepted with qualification](../../review/hcim-increment-1/06-acceptance-closure.md), f1c8f8a |
| Increment 2 | 46 | 500 / 500 | 0/0/0 | [Closure](../../review/hcim-increment-2/18-acceptance-closure.md) and [test identities](../../review/hcim-increment-2/15-second-corrective-tests.md) |
| Increment 3A | 18 | 518 / 518 | 0/0/0 | [Closure](../../review/hcim-increment-3a/04-acceptance-closure.md) and four ElementDigest suites |
| Working 3B | 19 | 537 / 537 | 0/0/0 | Current clean verification and [retained report](../../hcim-increment-3b-implementation.md), unaccepted |

Only the current checkout was executed. Historical totals use independent retained runs, corroborated by current counts. The six original CIM suites now have 22 tests. Comparing 4b69ecd to 7a12016 confirms Increment 2 added DataConceptAspectTest.governedMeaningRequiresACodeEvenWhenPartialCodingIsPreserved alongside 45 datatype-package tests. The 19 composite tests comprise Patient 3, PractitionerRole 4, Encounter 3, CarePlan 3, ownership 4 and correspondence 2. No unexpected failure or population discrepancy remains.

Using the [review checksum procedure](../../review/hcim-increment-3a/02-test-assessment.md), sorted source paths and SHA-256 lines, the source tree at 7a12016 reproduces Increment 2 hash `353d15b7dcb3053e3f4368faf2f47d308c965e7fa17e77178d4a6dd541773be8`. Tracked source reproduces 3A `b9b6d0dc48f8948072fde349b7c2ec4925102ab731f4db20c8ab5abf4391e73d`. Full working src including 3B gives `8abfee7e4cf80ced1f6e8d6f598f373280ad0630d9d94d63a21926d863d80eba`. POM `23b9188a66d6b753229f06e9286b000a3f7bf84c6742667d0b579e86e66dd488` matches both closures. Historical probes, external consumers, transport round trips and integration were not run. Findings about the proposed shapes are static analysis.

## Reconciliation and earlier conflicts

| Family | Reusable evidence | Required change or conflict |
|---|---|---|
| P | Composite base, keyed construction, domain values, independent-person pin fixture | Earlier example used patientDisposition as BusinessRole and registration Assignment. Java owns actor, role and demographics. Earlier Participant proposal recommended Patient specialise Participant. P3–11 instead require an independent Person, multiple enduring collaborations, scoped related roles, requirements, preferences and derived summaries. Neither registration nor operational participation defines Patient. |
| R | BusinessActor, DataObject, BusinessRole, relationship endpoints, contact and period values, vacancy fixture | Earlier directory composite, single practitioner, allocation edges and intrinsic availability conflict with durable role, reusable position, concurrent Fulfiller and independent context. Earlier services example is absent in Java. Keep availability with deferred Roster. |
| E | Composite base, status evidence, time values, Participation and Stay grouping | E3 explicitly supersedes P5.5's BusinessInteraction Encounter. Individual continuous interactions carry context. Earlier visit-level event and role lists cannot express recursive independent encounters, overlapping interactions, coordination, scoped responsibility or separate summaries. |
| L | Ten Motivation and five Implementation types, Composition, qualified links and native planning evidence | Earlier CarePlan class and mandatory work per Activity conflict with generic Plan and work-optional intent. Earlier example includes performed and progress groups omitted in Java. Preserve those requirements while reassessing Task and WorkPackage bindings. |

HCIM retains canonical information only. No Twin dependency, authorisation engine, operational orchestration or clinical, workforce or financial processing follows. No suitable Consent implementation was found in the inspected sources. The adjacent Task Topics establish conceptual semantics only. See [04](04-cross-model-consistency-assessment.md) for scope and limitations.

## Review package and recommendation

* [02 · Source-backed inventory](02-existing-model-inventory.md) records constructors, inheritance, identity, constraints and tests.
* [03 · Disposition matrix](03-candidate-disposition-matrix.md) counts **283 review rows** including 81 R5 claims. Existing conformant 27, adaptation 66, semantic conflict 20, new required 103, inherited conformant 5, redundant 3, deferred 26 and unresolved 33. New rows include fields and information needs, not a class count.
* [04 · Cross-model assessment](04-cross-model-consistency-assessment.md) identifies verification boundaries and external dependencies.
* [05 · Baseline impact](05-accepted-baseline-impact-assessment.md) separates additive options from breaking changes.
* [06 · Decisions](06-outstanding-architectural-decisions.md) groups related issues into 17 open requests for disposition. Prioritise digest composition, identity, effective time, qualification and graph closure. No recommendation records approval.
* [07 · FHIR readiness](07-fhir-correspondence-readiness.md) scopes the next analysis. Specify both directions after authorisation in 3B.2, resolve corrective design in 3B.3, reserve implementation for authorised 3B.4 and independent round-trip verification for 3B.5.
