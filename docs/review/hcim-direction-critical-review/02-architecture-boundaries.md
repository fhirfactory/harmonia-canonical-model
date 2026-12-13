# Architecture Boundary Assessment

[Review report](README.md) · F5–F7 · [Candidate IU boundary](../../hcim-iu-boundary.md)

## The decisive question is who can change a fact

The package split is coherent if the same word can have different owners at different scopes. A clinician can correct a diagnosis, an information manager can change disclosure requirements, and an external server can advance a version independently. A shared getter called “current” cannot tell a consumer which changed.

| Concern | model.cim | model.core | Governed Transform-Model | Runtime |
|---|---|---|---|---|
| Identity and time | Subject, appointment, effective and asserted facts | Existing IU identity, metadata and exact operational reference values | Native version, base, paths, grouping and correspondence | Resolve under authority, obtain authoritative revision and record availability |
| Authority | Who made which claim, mandate and limits | IU authority, quality and security values | Interpret source labels and field precedence under approved rules | Verify trusted facts, adjudicate and enforce access, govern changes |
| Relationships | Pump maintained by engineering | IU derivation and operational references | Which inputs support the association | Validate endpoints, authorise traversal, reconcile work |
| Representation | Meaning and declared limits of interpretation | Representation and lifecycle structures | Codec rules, residual data requirements and allowed loss | Execute transformation, secure storage and retrieval, enforce retention |
| Failure | Preserve unknown or conflicting clinical meaning | Reuse applicable existing outcome contracts | Specify unsupported cases and refusal conditions | Report operation outcome and handle retry, denial or unavailability |

**Counterexample.** A ward can end a patient–pump association without changing the asset register. An access denial cannot end either fact. Conversely a retained maintenance duty gives no right to see the patient. Treating all three as IU relationships loses the predicate and the separate authorities. Treating security as a clinical property lets a copied fact carry an obsolete decision. Keep the qualified assertion and ask for a decision on the actual operation and managed inputs.

## F5 · Substantial Element is safe only for context-independent behaviour

**Engineering trade-off with a security boundary.** A common discovery surface helps tooling and agents. The [candidate base](../../hcim-class-model.md) also deserves challenge. Even kind and label become liabilities if kind disagrees with the concrete type or label exposes a patient name in generic logging. Compare these cases before choosing a base.

| Proposed convenience | Concrete failure and significance | Smallest safe treatment |
|---|---|---|
| LocalIdentifier on every value | Two equal quantities in different panels acquire unrelated identities. Copying a panel now requires undocumented rekeying. | Scope a key to addressable occurrences only. Exclude incidental handles from domain equality. |
| LocalReference or InternalReference as a back-pointer | One result occurs in a source and a derivative at different revisions. Whichever parent is attached last wins. Traversal can recurse through patient and device. | Pass the selected snapshot and graph explicitly. Keep an exact core reference where an operation needs one. |
| Mutable current IU or security state | Reader A caches an authorised patient name. Reader B sees it through the same object after a role change. A mutable field in a hash key can also strand map entries. | Use stable values for shared reads. Keep authorisation and caches in the scoped caller. |
| DataConceptAspect and type discovery | A pump record describes equipment. A universal aspect getter can classify the record as the machine or force a dummy aspect on a date. | Derive invariant kind once. Ask for a named perspective when classification depends on use. |
| Automatic navigation or pretty label | Rendering a list triggers network calls, leaks hidden neighbour counts or changes when a directory is offline. | Permit pure inspection of supplied, already authorised data. Make resolution and sensitive display explicit operations. |
| Inherited public getters and concrete parent | A bean serializer may emit internal identifiers or traverse cycles. A generated resource may already extend DomainResource. | Specify payload fields positively and test actual schemas. Consider an interface or external helper for pure behaviour. Neither alone guarantees exclusion from serialization. |

A useful test is whether two callers can inspect the same detached value concurrently with no service access and no change to either payload or authority. Pure classification, declared field inspection and local iteration can pass. A rich library of such operations need not force every object to store processing state. No general immutability mandate follows.

## F6 · Reuse can become a second management contract

**Architectural contradiction if adopted.** The [IU BusinessObject](../../continuum-sources.md) (10284034) has one governed identity and exactly one InformationRepresentation. It explicitly distinguishes represented identity and leaves physical layout open. One lab panel can have many interpreted members. A mapping group may also span multiple IUs. Group completion cannot confer a common lifecycle, atomic persistence or disclosure permission.

If a hospital derivative combines restricted L with unrestricted C, a C-only reader must not infer L from a count, reference or “disagreement” flag. Independently governed derivatives require their own managed boundary and input evidence. Protect inseparable composites as a whole. Permit a narrower output only under authorised derivation and disclosure rules. An opaque source can be outside custody. Its availability is a contract condition. Avoid a universal “retain everything” interpretation of the candidate.

**Verified extraction**, paths under `src/main/java/net/fhirfactory/harmonia/model/core/`:

- `information/entity/InformationUnit.java:78–84,144–145,202–325,358–418` exposes distinct metadata, representation, revision-related copy operations and successor operations. Its designation concatenates concept name and UUID. Equality includes metadata, digest and representation. Neither display name nor full value equality answers “same real-world patient?”.
- `operations/entity/datatypes/InformationUnitReference.java:19–41,69–79` requires a positive long revision and compares complete concept entries. Constructing a well-formed reference cannot establish that revision's existence. The IU BusinessObject assigns persisted revision establishment to Mnemosyne.

Leave designation, cache and Active Generation allocation, revision representation and structure-version evidence in [the existing reconciliation](../../hcim-iu-boundary.md). An Element field mirroring any one software allocation would make future reconciliation a domain migration.

## F7 · Source compatibility is too weak a release criterion

**Integration blocker, separate from conceptual review.** The following Harmonia files were inspected under `themis/` at the revision in the report. These consequences are inferred risks, with proposed checks for any future integration.

| Direct evidence | Failure if reused loosely | Evidence required before substitution |
|---|---|---|
| themis-core RequestValidator.java:60–153 resolves revision facts and uses versioned canonical names. | A Topic-keyed map merges protected inputs before adjudication. | Exercise stale revision, version-only difference, denial and unavailable facts through host enforcement. |
| themis-core PassportCodec.java:32–47 encodes six claims including selectedRoleId and authorityEpoch. | Adding a domain role or changing string encoding changes signed bytes. | Verify retained signed bytes and reject altered claims. A fresh sign/verify cycle misses historical breakage. |
| themis-core PolicyRepositoryCodec.java:60–71,129–164 encodes enum names and masks. themis-central JdbcPolicyRepositoryStore.java:20–45,83–96 stores digest and canonical content and distinguishes eligible revisions. | A renamed strategy fails decode. Rewriting equivalent JSON can invalidate a digest. Latest head can be pending. | Read historical bytes, verify digest and applicable signatures, restore eligible state through restart and rollback. |
| themis-api themis-foundation-vocabulary.json:16–22,48–51 separates R4 Patient schema and synthetic PatientRecord. themis-core AuthorisationDictionaryGenerator.java:158–163 checks factory, enum and exact canonical form. | A shared Patient class silently widens a policy or breaks generation. | Regenerate and compile unchanged R4 callers. Demonstrate independent R5 decision and denial without a binding. |
| Local naming/Topic.java:261–286,321–382 implements version-insensitive equality and a validating serialization proxy. [Candidate inventory](../../hcim-compatibility.md) identifies overlapping package names in distinct artifacts. | Same fully qualified type from two JARs may load the wrong method descriptor. New serialized state may fail old readers. | Require one provider per class, descriptor comparison, previously compiled clients and retained serial fixtures across supported upgrade and rollback combinations. |

No change to core, policy, signing, Maven or release arrangements follows. These checks have not been run.
