# HCIM Increment 3A — ElementDigest Implementation Report

**Status: Implementation complete; independent review and Solution Architect acceptance remain outstanding.**

## Implementation summary

Added immutable `ElementDigestEntry` and `ElementDigest` values and made every HCIM `Element` own a non-null digest from construction. Digest entries retain an explicit non-negative sequence, `Topic` qualifier and structure, and an unmodified `String` payload. Digests sort by sequence, reject duplicate sequence numbers, allow gaps and repeated content, and expose an immutable sequence-ordered view.

Digest selection delegates to `TopicMask.matches` for qualifier and structure on the same entry occurrence. It does not match payloads. Entry equality uses sequence, `Topic.equals` and exact `String.equals`; Topic versions are retained by the stored Topics, while matching continues to use the existing version-sensitive `TopicMask` contract.

Each Element has a final digest field and final `digest()` accessor. Existing no-argument construction supplies the shared empty digest; explicit digest constructors were added through the Element hierarchy. No setter, child aggregation, IU Digest propagation, composite healthcare model, Element version field or new versioning framework was introduced.

## Classes created and modified

- Created `model.cim.ElementDigestEntry` and `model.cim.ElementDigest`.
- Modified `model.cim.Element`, `model.cim.ElementValidationException` and `model.cim.CompositeBusinessElement`.
- Added digest-forwarding constructors to the seven ArchiMate layer bases: `StrategyElement`, `MotivationElement`, `BusinessElement`, `ApplicationElement`, `TechnologyElement`, `PhysicalElement` and `ImplementationElement`.
- Added explicit empty and digest constructors to all 60 concrete, non-relationship ArchiMate Element classes, including `Grouping` and `Location`.
- Added digest overloads to `Relationship` and its eleven concrete specializations: `Composition`, `Aggregation`, `Assignment`, `Realization`, `Serving`, `Access`, `Influence`, `Association`, `Triggering`, `Flow` and `Specialization`. Existing endpoint and direction constructors remain available.
- Added four regression test classes: `ElementDigestEntryTest`, `ElementDigestTest`, `ElementDigestMatchingTest` and `ElementDigestIntegrationTest`. `HierarchyTest` exposes its accepted type list to the integration test.

## Architectural requirements and boundaries

- Sequence ordering is independent of constructor input order; gaps and identical content at distinct sequences remain valid. Duplicate sequences raise `ElementValidationException` with `DUPLICATE_DIGEST_SEQUENCE`.
- Entry fields and Digest collection state are immutable. Collection construction takes a defensive snapshot, and reconstruction from `entries()` preserves order and sequence.
- Qualifier and structure are existing Calliope `Topic` values, held without rewriting their exact version information. Matching uses the existing `TopicMask` API on the same occurrence and does not conflate Topic equality with mask matching.
- `structure` is represented as a governed `Topic`, not a Java implementation-class name. The canonical vocabulary bindings for FHIR datatypes, HCIM datatypes and JSON representation have not yet been established. No production identifiers have been invented; test-only Topic values are explicitly illustrative. Those bindings remain an architectural follow-up.
- No ElementDigest interchange or serialization adapter was introduced. Sequence is retained during construction and deterministic reconstruction from the immutable entries, but an actual interchange pathway remains out of scope for this foundation increment.
- Native FHIR extensions, semantic Digest projections and `DataConceptAspect` remain distinct. This increment adds no extension transformation. Existing `DigestEntry`, `InformationUnitDigest` and IU matching implementations were not changed.
- Increment 1 and Increment 2 acceptance qualifications remain in force; this implementation does not claim to resolve them.

## Tests and verification

- Environment: OpenJDK `21.0.13.1`, Apache Maven `3.9.12`.
- `mvn -o -Dtest='ElementDigest*Test' test`: 18 tests, 0 failures, 0 errors, 0 skipped.
- `mvn -o test`: 518 tests, 0 failures, 0 errors, 0 skipped. The 500 pre-existing tests remain present and passing; the increment adds 18 tests.
- All 135 compiled `model.core` classes match their pre-change SHA-256 fingerprints byte-for-byte. The existing model-core/CIM package boundary test also passes.
- No dependencies were added. Existing public no-argument Element constructors and relationship endpoint constructors remain available; reflective integration tests confirm digest constructors across the concrete hierarchy.

## Git and governance

- The Git index is unchanged. No commit, push, merge or tag was performed.
- This report records implementation evidence only; it does not declare Increment 3A accepted. Independent Codex review and Solution Architect acceptance are required before Increment 3B.