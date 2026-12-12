# Harmonia Canonical Model

This standalone Java 21 JAR preserves the Calliope implementation from Harmonia
commit `a8a4436a83f05727d61859a57ed8a4223dc03f69`. It is the extraction baseline
for Solution Architect review. No HCIM, ArchiMate or FHIR changes are included.

## Build and test

Run `mvn clean verify` from this directory with JDK 21. Maven produces
`target/harmonia-canonical-model-1.0-SNAPSHOT.jar` and writes test reports to
`target/surefire-reports/`. Several structure tests read the source tree and
POM, so run them from the project checkout.

## Source correspondence

Every file under Harmonia's `calliope/src/` maps to the same relative path
under `src/`. A recursive comparison of relative file names and bytes found
162 identical files, with no additions or omissions.

| Harmonia path | Standalone path | Contents |
| --- | --- | --- |
| `calliope/src/main/java/` | [src/main/java/](src/main/java/) | 99 top-level types and 21 package descriptors |
| `calliope/src/test/java/` | [src/test/java/](src/test/java/) | 35 test classes plus InformationFixtures and OperationalFixtures |
| `calliope/src/test/resources/` | [src/test/resources/](src/test/resources/) | Five naming XML fixtures |
| `calliope/pom.xml` and parent `pom.xml` | [pom.xml](pom.xml) | Standalone build with the relevant inherited settings |
| `LICENSE` | [LICENSE](LICENSE) | Original GPL text, with source headers preserved in the Java files |

Calliope has no production resources. The source module and its POM matched
the recorded commit. An unrelated local addition of `kybernetes` to Harmonia's
parent module list did not affect the extracted configuration.

## Inventory and test evidence

All packages remain under `net.fhirfactory.harmonia.model.core`. The 99
top-level types comprise 59 classes, 21 records, 16 enums and 3 interfaces.
Counts include implementation details and package-private types. The supported
naming API remains limited to `naming` and `naming.valuesets`.

| Package subtree | Representative contents | Types | package-info.java | Test classes | Tests passed |
| --- | --- | ---: | ---: | ---: | ---: |
| information | InformationUnit, builders, metadata, digests, relationships, vocabulary | 32 | 4 | 13 | 248 |
| naming | Topic, TopicMask, builders, canonical parsing, matching, validation, XML codec | 35 | 6 | 15 | 91 |
| operations | Deltion, activity metadata and references | 6 | 2 | 2 | 42 |
| security | Authorisation, passports, policy, boundaries and repository snapshots | 24 | 8 | 2 | 9 |
| workflow | Pragma and PragmaAssembly | 2 | 1 | 2 | 39 |
| core | CalliopePackageBoundaryTest | 0 | 0 | 1 | 4 |
| **Total** | | **99** | **21** | **35** | **433** |

Maven 3.9.12 with OpenJDK 21.0.13.1 completed `mvn -o -B clean verify`
successfully using cached build and test artifacts. Surefire reported 433
tests, zero failures, zero errors and zero skipped. JAR inspection confirmed
all 99 top-level types were present and test classes and fixtures were absent.

## Dependencies and compatibility

- The JAR needs only JDK modules `java.base` and `java.xml`, verified with
  `jdeps --print-module-deps target/harmonia-canonical-model-1.0-SNAPSHOT.jar`.
  It requires no Harmonia checkout, parent POM, sibling artifacts or external
  runtime libraries. JUnit Jupiter 5.10.2 remains test-scoped.
- The standalone POM keeps release 21, UTF-8, Compiler 3.13.0, Surefire 3.2.5
  with the original fork timeouts, and JAR Plugin 3.4.1.
- Maven coordinates change from `net.fhirfactory.harmonia:calliope:0.1.0-SNAPSHOT`
  to `net.fhirfactory.harmonia:harmonia-canonical-model:1.0-SNAPSHOT`. This
  corrects the scaffold's `hamornia` group spelling and retains its artifact
  ID and version. Java package names, signatures and implementations are unchanged.
- No extraction blockers remain. A future consumer migration must avoid
  putting both JARs on the same classpath because they define the same classes.
  Harmonia integration and consumer compatibility have not been tested.
