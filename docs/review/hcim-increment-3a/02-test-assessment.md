# HCIM Increment 3A · Independent verification

**Codex · 14 December 2026 · OpenJDK 21.0.13.1 · Apache Maven 3.9.12**

The underlying commit is `7a12016a1295c9e9d23d6137a4ec44e0c560d9c8`. The candidate includes all untracked source inputs. Fresh temporary directories excluded existing build output.

| Offline run | Tests | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| Accepted baseline · test | 500 | 0 | 0 | 0 |
| Candidate · test | 518 | 0 | 0 | 0 |
| Candidate · ElementDigest*Test only | 18 | 0 | 0 | 0 |
| Candidate · verify including JAR packaging | 518 | 0 | 0 | 0 |

Surefire class/name multisets confirm all 500 baseline identities and exactly the 18 focused additions. Entry contributed 4 tests, Digest 5, matching 4 and integration 5. Repeat runs are not additive. The [comparison script](compare.py) also compared core file paths and bytes and used javap to check declarations and constructors. All 135 core classes matched. The sole POM is unchanged, including test-scoped JUnit Jupiter 5.10.2 and all plugins.

| Input | SHA-256 |
|---|---|
| Accepted src | `353d15b7dcb3053e3f4368faf2f47d308c965e7fa17e77178d4a6dd541773be8` |
| Candidate src | `b9b6d0dc48f8948072fde349b7c2ec4925102ab731f4db20c8ab5abf4391e73d` |
| Both pom.xml | `23b9188a66d6b753229f06e9286b000a3f7bf84c6742667d0b579e86e66dd488` |
| Both sorted core class checksum manifests | `3a182575369d2e7c2503d4de3e7f5ef66cdaf3a9da391c28b94a0115e787183e` |

## Independent probes outside Maven totals

[Review.java](Review.java) passed all assertions. It reports the two negative inputs separately for architectural disposition. Synthetic Topics have no vocabulary standing.

| Exercise | Observed |
|---|---|
| Rebuild fresh entries in every permutation of five inputs via versioned Topic canonical strings | 120/120 exposed 0, 4, 91, 1000, 2147483647 in that order. Complete Topic entries including absent versions, payloads, equality and hashes survived source clearing. Identical content at both extremes survived. |
| Collision, lookup and equality | Same object repeated and different content at the same number both failed with the specified reason. Gap lookup was empty. Renumbering, removing a repeat and changing 5.00 to 5.0 changed equality. Zero and maximum succeeded. −1 and minimum int failed at entry construction. |
| Payload and mutation | Leading and trailing whitespace, CRLF, tab, decomposed accent, 400 supplementary characters and empty text survived. Null fields and null collection member failed. Ordered and selected lists rejected mutation. The marker was absent from default rendering and collision diagnostics. |
| Cross-occurrence test | Sequence 0 has qualifier version 7 and structure leaf version 2. Sequence 91 has absent qualifier version and structure leaf version 3. Each mask alone selected its respective entry. Version 7 AND version 3 selected none from the pair. Adding a joint match at 1000 selected only 1000 from all five. |
| Calliope semantics | Exact-depth prefix failed, containment-enabled prefix selected all five, unconstrained structure retained qualifier hits 0, 1000 and 2147483647. Text matching only a payload selected nothing. A version-only successor retained equal hashes and changed mask outcomes. |
| Structural compatibility | Discovered types from baseline class files independently of HierarchyTest. Exercised both constructor families, endpoint identity, directed Association, null rejection, distinct actor and role lookup, root validation and independent composite ownership. |

This exercises Java reconstruction and Topic canonical parsing only. No Digest wire round trip was executed.

## Reproduction from the reviewed working tree

Run from the repository root with Maven dependencies cached and Python 3.10+ available. The script writes the type inventory beside the temporary builds.

```sh
set -eu
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
d=$(mktemp -d)
r=docs/review/hcim-increment-3a
mkdir "$d/base" "$d/work" "$d/only"
git archive 7a12016a1295c9e9d23d6137a4ec44e0c560d9c8 | tar -x -C "$d/base"
cp -r src docs pom.xml "$d/work"
cp -r src docs pom.xml "$d/only"
(cd "$d/base" && mvn -o test)
(cd "$d/work" && mvn -o test && mvn -o verify)
(cd "$d/only" && mvn -o -Dtest='ElementDigest*Test' test)
for tree in base work
do
  (cd "$d/$tree"
   find src -type f -print0 | sort -z | xargs -0 sha256sum | sha256sum
   sha256sum pom.xml
   find target/classes/net/fhirfactory/harmonia/model/core -name '*.class' | sort | xargs sha256sum | sha256sum)
done
python3 "$r/compare.py" "$d/base" "$d/work" "$d/only"
java -ea -cp "$d/work/target/classes" "$r/Review.java" "$d/types"
```
