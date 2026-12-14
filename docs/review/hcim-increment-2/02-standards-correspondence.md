# FHIR R5 correspondence

**FAIL** for lossless correspondence within the selected types. **PASS** for artefact identity.

## Provenance and method

Fetched [HL7 R5 profiles-types.json](https://hl7.org/fhir/R5/profiles-types.json) directly over HTTPS. The 3,004,087-byte Bundle `types` contains 71 StructureDefinitions, each version 5.0.0. Both the independent download and Junie's temporary copy hash to `0665193eff0bc0b9e773c0422afb8d7831b9653ce75060902f7bca5e3e5ef97b`. Reproduce from the repository root with Python 3 and curl.

```sh
tmp=$(mktemp -d)
curl -fsSL https://hl7.org/fhir/R5/profiles-types.json -o "$tmp/types.json"
sha256sum "$tmp/types.json"
python3 - "$tmp/types.json" <<'PY'
import json,sys,glob
b=json.load(open(sys.argv[1]))
defs={i['resource']['id']:i['resource'] for i in b['entry']
      if i['resource']['resourceType']=='StructureDefinition'}
assert len(defs)==71 and {r['version'] for r in defs.values()}=={'5.0.0'}
rows=open(glob.glob('src/test/resources/**/fhir-r5-datatypes.tsv',recursive=True)[0])
for line in rows:
    if line.startswith('#') or not line.strip(): continue
    k,a,c,t,*_=line.split('\t')
    if k.startswith(('PrimitiveValue','Canonical','Fhir')): continue
    root,_,group=k.partition('.')
    path=['Quantity' if root=='SimpleQuantity' else root]
    if group: path.append(group[0].lower()+group[1:])
    path.append('value[x]' if (k,a)==('Extension','value') else a)
    e,=[x for x in defs[root]['snapshot']['element'] if x['path']=='.'.join(path)]
    actual=f"{e['min']}..{e['max']}"
    if c!=actual or t not in [u['code'] for u in e['type']]:
        print(e['path'],c,t,actual,e['type'])
PY
```

Of 80 rows, 71 map to snapshot paths after normalising Java group names, the SimpleQuantity profile and Extension.value[x]. **70 of 71 cardinalities match on paper**. ExtendedContactDetail.name is 0..*, recorded as 0..1. The other seven emitted differences are explainable type labels. Range bounds and Ratio.denominator are Quantity profiled as SimpleQuantity. Both Availability groups are Element. Extension.url uses a FHIRPath system type annotated uri and value[x] lists concrete alternatives.

The remaining nine rows describe Java projections. PrimitiveValue.type and lexicalValue are local. Canonical decomposes one primitive into three fields. The four temporal wrappers require a lexical value where the native primitive value child is 0..1. An extension-only primitive needs an alternate representation such as PrimitiveValue or aligned owner metadata. Labelling wrapper constraints as FHIR cardinality is misleading. The TSV omits inherited paths such as Extension.id.

## Normative rules and observed differences

Read snapshot constraints alongside [R5 datatype prose](https://hl7.org/fhir/R5/datatypes.html), [references](https://hl7.org/fhir/R5/references.html) and the [required comparator codes](https://hl7.org/fhir/R5/codesystem-quantity-comparator.html).

| R5 definition | Implementation assessment |
|---|---|
| Coding fields all 0..1. cod-1 warns about display without code. CodeableConcept.coding 0..*. | Mandatory code is local. System plus version alone violates no cod-1 warning. HCIM explicitly preserves partial occurrences. A governed Aspect may require a usable code. Versions, userSelected, text-only concepts, order and duplicates otherwise survive. |
| Identifier system uri and value string optional. Reference carries independent literal, type, identifier and display. | Partial identifiers and simultaneous logical/literal references work. Terminology version is distinct from FHIR release, profile version, canonical business version and managed revision. |
| ref-1 allows `#id` with a contained target and `#` when the referencing resource differs from the root. ref-2 tests existence of reference, identifier, display or extension. | Target membership and type validation legitimately require context. Rejecting `#` destroys a legal back-reference. Primitive display extensions can satisfy existence even without a scalar. [Canonical fragments](https://hl7.org/fhir/R5/references.html#canonical-fragments) include fragment-only targets. Both Canonical and PrimitiveValue(CANONICAL) reject them. |
| ele-1 requires value or children beyond id. ext-1 requires nested extensions xor value[x]. | Exclusive alternatives work. Extension lacks id. Availability and ExtendedContactDetail are listed choices excluded from DataValue. Empty ExtendedContactDetail succeeds. Indexed nulls require extensions, yet orphan metadata and id-only entries can masquerade as child content. |
| Modifier placement follows each snapshot. Quantity.comparator is a modifier element. | Ordinary extensions and modifier extensions have separate ordered lists. These selected datatype snapshots do not grant universal modifierExtension slots. Enforce placement at the boundary and block interpretation of unknown modifiers. A generic storage list alone establishes neither rule. |
| cpt-2, qty-3 and av-1 use element existence. SimpleQuantity prohibits comparator, including comparator occurrences without scalar values. | Scalar checks work for normal examples. Parent maps are ignored for occurrence tests. Extension-only system may be rejected, extension-only code without system may pass, and metadata can bypass comparator or all-day restrictions. |
| date, dateTime, instant and time retain precision. Time-bearing dateTime requires offset by definition. Fractions in the three time-bearing regexes have 1–9 digits. per-1 compares low/high boundaries when both have values. | Normal offsets, partial dates, seconds and fractions retained. More than nine digits are a permissive local extension. Leap-second comparison aliases the next minute. ±14 hour envelopes allow reversed adjacent calendar dates. Do not claim complete per-1 validation. |
| integer regex permits `+1` and excludes `-0`. string requires nonempty content. Decimal prose limits digits to 18. | PrimitiveValue rejects `+1`, accepts `-0`, empty strings and 19 integer digits as decimal. Signed int limits, positiveInt and unsignedInt common boundaries work. Snapshot decimal regex includes an exponent branch with a stray closing brace (`{1,9}}`). Treat the test forbidding `1e3` as local policy pending explicit format clarification. BigDecimal preserves scale but cannot preserve every spelling such as negative zero. |
| Quantity comparator is optional with five required-binding alternatives including `ad`, sufficient to achieve the total. qty-3 requires system when code exists. | Four enum values omit R5 ad. Requiring a scalar number whenever comparator exists is additional policy. Preserve supplied qualifiers without asserting a usable measurement. |
| [Range](https://hl7.org/fhir/R5/datatypes.html#Range) prose requires matching unit and code/system across bounds. rng-2 compares comparable low/high boundaries. Missing ends are unknown. | Identical tuples get a raw BigDecimal comparison. Different tuples bypass both structural matching and ordering. Raw comparison is not an implementation of all precision boundary semantics. Retain both original bounds for evidence, flag mismatches before treating as R5 valid. No conversion service required. |
| rat-1 requires both parts or neither with extension. R5 denominator has SimpleQuantity profile. [R4 4.0.1](https://hl7.org/fhir/R4/ratio.profile.json) has unprofiled Quantity. | Pair check and R5 scalar comparator exclusion work. R4 permits comparator. Outer release defaults to R5 and can disagree with nested Quantity labels. simpleDenominator() projects away release. A zero denominator passes rat-1. Guard division in use. No invented base invariant. |
| ExtendedContactDetail.name and telecom both repeat. Availability groups and weekdays repeat. | Singular name prevents faithful grouping. Repeating contacts would invent independent groups. Weekday null slots survive storage but daysOfWeekCodes() dereferences them. |

## Architecture and boundary

HCIM Local, Current and Snapshot, indexed metadata, release tags, immutable records and Java temporal views are internal representations. No native reference creates IU identity. The architecture requires structural preservation before governed interpretation. A partial code, unknown modifier or unresolved target cannot justify a business assertion by itself. Exact release/profile and language context still need source binding at the boundary. No claim of automatic cross-release equivalence follows from shared enums. Unimplemented catalogue types, complete resource constraints, actual containment checks, terminology translation, serialization and runtime resolution remain outside this assessment.
