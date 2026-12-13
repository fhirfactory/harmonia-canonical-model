# Independent build and test assessment

**PASS WITH QUALIFICATION.** The permanent suite covers the principal mechanics. It needs stronger examples to protect the same behaviour when named fields replace generic fixture lists.

## Reproduction and results

On 13 December 2026 I selected `JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64` because the shell default was Java 25. Maven 3.9.12 reported Ubuntu OpenJDK 21.0.13.1. The POM sets release 21. javap confirmed Element class-file major 65.

1. Ran `mvn clean test` at f1c8f8a. Clean compilation and Surefire succeeded.
2. Exported only pom.xml and src from 7fb8b94 into a temporary directory via read-only archive. Ran `mvn -o -f "$baseline/pom.xml" clean test` there with the same JDK. No checkout switch.
3. Parsed Surefire TEST XML by package, summed suite attributes, counted testcase elements and compared sorted core class and test names. All 433 names matched. The first row is a separate run.

| Run | Suites | Tests | Failures | Errors | Skips |
|---|---:|---:|---:|---:|---:|
| Parent | 35 | 433 | 0 | 0 | 0 |
| Candidate core | 35 | 433 | 0 | 0 | 0 |
| Candidate CIM | 6 | 21 | 0 | 0 | 0 |
| Candidate total | 41 | 454 | 0 | 0 | 0 |

Recursive comparison of core production and test class directories found no differences. `jdeps -s target/classes` reported only java.base and java.xml. Class-level jdeps with filtering disabled showed no core → CIM reference. Inspection of CIM imports, bytecode and protected/public API found no resolution service or external runtime library. JUnit Jupiter 5.10.2 is test scoped. No coverage percentage or runtime integration claim follows.

## Permanent suite

| Test class | Count | What it proves and what it misses |
|---|---:|---|
| HierarchyTest | 4 | Direct parents, flags, package inventory and core constant-pool check. A copied expected list can repeat transcription errors. Independent §02 and EIS comparison addresses that risk. |
| ElementInspectionTest | 6 | Traversal, search, duplicate and missing keys, containment cycle, shared occurrence, reuse, link cycle, Assignment and selected read-only lists. Shared child appears twice in one list. The nominal role is another BusinessActor. The outside target is never attached. |
| InternalReferenceTest | 3 | Exact object retention, revisions 7 and 8, order and local-only resolution. No independent wrong-Topic-version case. No service call is inferred from inspection of code and dependencies as well as behaviour. |
| DataConceptAspectTest | 3 | Empty, minimal, repeated, four simultaneous meanings, timestamps and duplicate qualification references. Four keys alias the same fixture. The repeat test has no distinct contexts. |
| DatatypesTest | 2 | Code retention and null/blank rejection, reversed interval rejection. Comparing two identically constructed periods cannot detect a constructor discarding both bounds. Assert supplied start, end, offset and missing bound separately. |
| RelationshipTest | 3 | All eleven constructors, direction, one qualified Assignment and two associations. Class list reflects the objects just constructed. Checking two Local types and count would miss swapped ends. Three purported service/site keys address one object. |

## Independent diagnostic results

A temporary default-package client was compiled with `javac --release 21 -cp target/classes` and run with Java 21 and `-ea`. It checked that assertions were enabled. These probes ran separately from Surefire. The following recipes record their inputs and outcomes for permanent regression design.

**P1 — scope and ownership.** Put actor A and role B under sibling boxes with reciprocal Local links. A second root reused A with a different B under the same tuple. Both validated, each root returned its own B, and A's containing branch alone could neither find B nor validate. Putting A under two parents in one tree produced SHARED_CONTAINMENT. Removing A from the first branch invalidated that root alone. A self-child produced CONTAINMENT_CYCLE. Case differences in scope or value remained distinct. Adding the identical key twice to one object produced DUPLICATE_LOCAL_IDENTIFIER. A chain of 20,000 child levels validated and returned 20,000 descendants. This exercises traversal depth without establishing a resource limit.

**P2 — PractitionerRole fixture.** A test-only CompositeBusinessElement exposed a BusinessActor, four BusinessRoles, four keyed edges and a reference inside a value record. The actor carried the following ordered assertions on 13 December 2026 at 10:00 Sydney time (+11:00). Each cited a separate evidence UUID.

| Meaning | Resolved context | Effective time | Snapshot revision |
|---|---|---|---:|
| CAN_BE_FULFILLED | Association e0 → role 0 | December | 6 |
| SHOULD_BE_FULFILLED | Assignment e1 → role 1 | 17:00–20:00 | 9 |
| IS_BEING_FULFILLED | Assignment e2 → role 2 | 09:58–10:00 | 3 |
| WAS_FULFILLED | Assignment e3 → role 3 | Previous day 08:00–12:00 | 2 |

Root validation, ordered codes, periods, all eight qualification references and context/target object identity passed. A fifth occurrence repeated the first meaning under e1 without loss. Missing Local evidence and a missing grouped value reference each produced UNRESOLVED_LOCAL_REFERENCE. Restoring a valid field reference put it first in repeated subtree inspections. These are synthetic evidence bindings.

**P3 — all eleven edges.** Construct each subtype with a Snapshot source and Local A target. Source identity, target equality and ordered reference list matched. Each edge alone failed local validation. Each validated inside a root containing A. A nested edge and a direct Snapshot contributed no direct relationship to the outer root.

**P4 — validation limits.** An Assignment with two Snapshot ends and no roles or meaning validated. An Association with Current source and Snapshot target validated. Replacing historical evidence in P2 with Current also validated. These observations establish the limitations in F01 and F02. No lookup or inference occurred.

## Recommended permanent assertions

Prioritise the typed fixture and distinct resolutions from P2, then mixed ordered endpoints and nested filtering from P3. Add P1's two-parent and same-key cases, null endpoints in both positions, null reference payloads, blank tuple parts, wrong qualifier, same UUID/revision with different Topic versions, and missing Local context. Verify saved lists retain their membership after additions and reject mutation. Exercise both open interval directions. Once the architect selects the qualification boundary, test each missing role and meaning independently there. Preserve the separation between structural checks and future business evaluation.
