# Element Digest investigation

**Investigation complete.** The Solution Architect resolved [DR-1 through DR-5](04-open-decisions.md). The [amendment](02-proposed-amendment.md) received [formal acceptance](../../candidate-composite-revision/08-decisions.md#elementdigest-architectural-acceptance), closing the architectural decision process.

## Consequences of the decisions

DR-3 supersedes the three-Topic proposal. The accepted entry contains an explicit `int sequence`, two governed Topics (`qualifier` and `structure`) and a serialised `String value`. The 256-code-point probe below explains the change. Naming limits still apply to the two identifiers. They impose no limit on the payload String. The probe measured the former Topic encoding only.

DR-1 requires unique sequence numbers within each Digest, permits gaps and preserves duplicate content at different numbers. Sequence determines order. Interchange must preserve exact Topic versions despite Topic's version-independent path equality. Version data still governs interpretation under DR-4. The IU Digest still uses versioned canonical strings for exact keys and equality. The earlier recommendation to reuse that comparison for Element entries is superseded. Element entry equality uses ordinary Topic equality. TopicMask applies to the two identifiers on the same occurrence. There is no implicit payload mask.

DR-2 fixes ownership at construction. DR-5 places this work first in Increment 3 after the [Increment 2 prerequisites](03-increment-impact.md). The separate IU contracts described below remain unchanged.

---

## Historical investigation · 13 December 2026

The following findings and probes are retained as evidence. All recommendations about the three-Topic design, payload matching and equality in this historical section are superseded by the decision record.

`feature/hcim-candidate-model` at `4b69ecd` with the existing Increment 2 working tree. This investigation concerns semantic characteristics, separate from content checksums.

**Finding.** Use Calliope Topic directly for bounded serialised values. The existing mechanism round-trips eligible JSON exactly. It cannot carry arbitrary JSON in a single value. Reuse Naming and keep separate Element and IU containers. See the [proposed amendment](02-proposed-amendment.md), [increment impact](03-increment-impact.md) and [decision record](04-open-decisions.md).

### What Topic actually preserves

Inspected [Topic](../../../src/main/java/net/fhirfactory/harmonia/model/core/naming/Topic.java), TopicEntry, TopicBuilder, canonical parsing and [validation](../../../src/main/java/net/fhirfactory/harmonia/model/core/naming/validation). Each Topic owns an immutable ordered path of 1–16 segments. The three Topics of a proposed entry are independent paths. A TopicEntry qualifier inside one path is distinct from the semantic qualifier Topic of the proposed entry.

| Contract | Consequence |
|---|---|
| NamingLimits and TopicFieldRules | Each completed qualifier and each present version takes 1–64 printable ASCII characters, no edge spaces. A builder can generate omitted qualifiers and treats empty versions as absent. Supply explicit qualifiers for interchange. |
| TopicEntry value | 1–256 Unicode code points per segment. Letters, numbers, punctuation, symbols, marks and interior ASCII spaces are permitted. Edge whitespace, literal tabs or line breaks, non-breaking space, format controls and unpaired surrogates fail. No JSON parsing or normalisation occurs. |
| CanonicalPathSyntax and TopicCanonicalParser | The outer syntax escapes period, colon, equals and backslash. Pass raw serialised text to the builder. Use getCanonicalNameWithVersion() and fromCanonicalNameWithVersion() for full interchange. The unversioned pair discards versions. Canonical Topic input limit is 32 KiB UTF-8. |
| NamingXmlCodec and NamingXmlFormat | UTF-8 XML records have a 256 KiB limit and escape XML text separately. Neither transport ceiling increases the field limit. Java Topic serialisation uses a validating proxy. No Element wire format follows from it. |
| Equality | Topic.equals, hashCode and compareTo use case-sensitive qualifier/value paths without versions. TopicEntry equality includes version. Compare getEntries() lists or full versioned canonical forms to distinguish releases. Topic.toString() exposes data. |

A compact object may include nested objects, arrays, escaped JSON newlines, punctuation and significant decimal spelling. Preserve the exact accepted string via `getEntries().getFirst().getValue()` for a one-segment payload. `getName()` joins path values with periods and `getFriendlyName()` returns only the last. Neither defines a multi-segment encoding. Splitting JSON over path entries would invent framing and change mask semantics. Escaping a non-breaking space as JSON or removing formatting can produce another valid spelling. It cannot recover the original bytes. Acceptance by Naming alone proves neither valid JSON nor a recognised datatype.

### Matching and reuse

[TopicMask](../../../src/main/java/net/fhirfactory/harmonia/model/core/naming/TopicMask.java) delegates to MaskEvaluator, FieldPattern and VersionConstraint. Ordinary masks match qualifier and value patterns positionally at equal depth unless includeContainedElements permits extra trailing Topic segments. This flag never traverses HCIM children. Omitted version constraints ignore versions. A supplied constraint requires a present matching version. Literal and numeric comparisons differ. TopicMask.all() is explicit. Use addLiterals for payload text containing wildcard characters. A match selects text, not JSON members, clinical meaning or access rights.

The [IU datatype implementations](../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/datatypes) establish the following contracts.

* DigestEntry is a final immutable pair. Both Topics are required. Equality and hashing use both versioned canonical strings. InformationUnitDigestEntryNames supplies standard bindings such as INGRESS_INTERFACE without closing the key vocabulary.
* InformationUnitDigest is final and stores an immutable map keyed by exact versioned qualifier. Construction rejects duplicate keys, add upserts, remove uses exact keys and edit rejects duplicate targets atomically. Equality ignores insertion order. Separate qualifier and value filters exist. Readable maps can contain sensitive information. Diagnostics are redacted.
* DigestMaskCriterion ANDs qualifier and value on the same pair. InformationUnitDigestMask ORs named criteria. Empty masks select nothing. Filtering returns the union, while the explicit two-mask overload ignores stored criteria. No structure role exists.
* [InformationUnit](../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/InformationUnit.java) and its builders use the concrete IU type. Same-identity Digest edits preserve representation and create revision candidates only for effective changes. Clone and minimum-metadata inheritance differ as detailed in the amendment.

Subclassing the final types would require changing core. Adapting a triple to a pair would discard structure or change existing keys and selector results. Reusing the IU map would reject or overwrite repeated qualifications. Share Topic, TopicMask and the version-sensitive equality convention. No common base, new mask language or IU routing change is necessary. This repository implements selection primitives. No live router was exercised.

### Local evidence

In an isolated copy of src and pom.xml, OpenJDK 21 and Maven 3.9.12 ran 70 tests with zero failures, errors or skips across 11 classes.

```sh
mvn -o -Dtest='Topic*Test,InformationUnitDigest*Test,NamingXmlCodecTest,HierarchyTest,ElementInspectionTest,DataConceptAspectTest' test
```

A temporary Java 21 probe used `Topic.builder().addEntry("Payload", s, "1").build()`. It compared s to the raw final value, compared complete entry lists after versioned canonical and NamingXmlCodec write/read round trips, and applied `TopicMask.builder().addLiterals("Payload", s, "1").build()` to the decoded Topic.

| Probe input | Observed |
|---|---|
| `{"k":[{"x":"A.B=C:D\\*<&> 😃"},null,true,5.00],"n":"\n"}` | All four checks passed, 55 code points. |
| `{"x":"…"}` with 248 then 249 copies of 😃 replacing the ellipsis | 256 passed. 257 failed at TOPIC_BUILD with LIMIT_EXCEEDED. |
| Literal newline after opening brace, leading space before `{}`, or literal U+00A0 inside a string | Each failed at TOPIC_BUILD with INVALID_FIELD. |
| `{"a":"\u00a0"}` and malformed `{bad}` | Both round-tripped. JSON validation belongs to the encoding contract. |

A second check built Payload=Q with versions 1 and 2. Topic equality returned true, entry-list equality false and DigestEntry equality false for the same value. Both keys coexisted in one IU Digest. A literal version-1 mask excluded version 2. Pairing that mask with a value found only under version 2 returned false. These observations concern existing contracts only.
