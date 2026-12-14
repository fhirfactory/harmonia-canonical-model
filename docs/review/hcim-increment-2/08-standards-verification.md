# Corrective standards correspondence

Downloaded [HL7 profiles-types.json](https://hl7.org/fhir/R5/profiles-types.json) independently. Bundle `types` contains 71 definitions at 5.0.0, 3,004,087 bytes, SHA-256 `0665193eff0bc0b9e773c0422afb8d7831b9653ce75060902f7bca5e3e5ef97b`. The [TSVs](../../../src/test/resources/net/fhirfactory/harmonia/model/cim/datatypes) were comparison subjects. The executable comparison below reads the published JSON directly.

## Results

* `fhir-r5-datatypes.tsv` has 65 native, seven profiled and nine local rows. All 72 published path, cardinality and type mappings agree, allowing FHIR type annotations and the value choice. Verified repeating names, both Element groups, Extension.id annotated id, Extension.url annotated uri and both new choice alternatives. Range bounds and Ratio.denominator profile Quantity as SimpleQuantity. **Line 79** still calls local Canonical.url 1..1. It is nullable for `#lab`. Document 0..1 with the fragment-only condition.
* `fhir-r5-snapshot-extract.tsv` has 81 data rows. 79 match across every compared column. **Lines 40 and 56** put Organization under `profiles` for ExtendedContactDetail.organization and Identifier.assigner. Both snapshots specify `type[0].targetProfile` with no `profile`. Organization constrains the target, not the Reference object. Move each URL to column seven and test both columns. No severity, cardinality or binding mismatch found.
* `fhir-r5-invariants.tsv` has 12 published keys and one local label. cod-1 is a warning, the other 11 published constraints are errors. `unit-match` represents [Range prose](https://hl7.org/fhir/R5/datatypes.html#Range). The enforced ext-1, qty-3, sqty-1, rat-1, cpt-2, av-1 and ref-2 checks correspond to the selected structures. ele-1 remains partial. ref-1 requires the root and current resource. The two PARTIAL boundary labels understate the risk of false rejection.
* The [comparator CodeSystem](https://hl7.org/fhir/R5/codesystem-quantity-comparator.json) lists <, <=, >=, > and ad. SimpleQuantity.comparator has maximum zero. The [reference rules](https://hl7.org/fhir/R5/references.html#canonical-fragments) support fragment-only canonical targets.
* `integer.value` permits `[0]|[-+]?[1-9][0-9]*` within signed 32-bit limits. `positiveInt.value` requires `[1-9][0-9]*`. PrimitiveValue.java:18 and CorrectiveI2_07PrimitiveFidelityTest accept `+1` for both. Label the latter as permissive intake or reject it in strict validation. It is not a published positiveInt example.

## Boundary interpretation

[Published R5 FHIRPath](https://hl7.org/fhir/R5/fhirpath.html#fn-lowBoundary) expressly includes Quantity and gives 0.95 and 1.05 for decimal 1.0. Identical populated system/code pairs are comparable. rng-2 compares low.lowBoundary() with high.highBoundary() when applicable. Range prose also describes arbitrarily precise inclusive endpoints for membership. The review applies the explicit invariant to validation and the prose to membership. It does not widen a clinical range. If the Architect adopts a stricter nominal-order policy, distinguish that policy from base validation and preserve source bounds separately.

per-1 uses start.lowBoundary() and end.highBoundary() when both have values. [Period prose](https://hl7.org/fhir/R5/datatypes.html#Period) includes any matching end time. The leap example applies that precision rule, with an ordinary-second control. Date-only R5 examples use +14:00 and −12:00. The local calendar comparison implements the original requested adjacent-day rejection even though global envelopes may overlap. Record this as HCIM calendar policy. For mixed bounds the code uses −14:00 for the upper limit, admitting an extra two hours relative to the published example. See [observations](09-corrective-test-assessment.md). These conclusions follow the published expressions and examples. No independent FHIRPath engine was run.

## Reproduction

Run from a copy of the repository with the hash-checked download saved as `types.json`. The script emits the two discrepancies and prints the rule expressions for inspection.

```python
import json,glob,collections
ds={x['resource']['id']:x['resource'] for x in json.load(open('types.json'))['entry']}
print(len(ds),set(x['version'] for x in ds.values()))
def rows(n):
 return [l.rstrip('\n').split('\t') for l in open(glob.glob('src/test/resources/**/fhir-r5-'+n+'.tsv',recursive=True)[0]) if not l.startswith('#')]
E={(k,e['path']):e for k,r in ds.items() for e in r['snapshot']['element']}
for k,p,*row in rows('snapshot-extract')[1:]:
 e=E[k,p]; t=e.get('type',[]); b=e.get('binding',{})
 actual=[str(e['min'])+'..'+e['max'],';'.join(x['code'] for x in t),';'.join(x['code']+'='+y['valueUrl'] for x in t for y in x.get('extension',[]) if y['url'].endswith('structuredefinition-fhir-type')),*[';'.join(v for x in t for v in x.get(f,[])) for f in ['profile','targetProfile']],b['strength']+'|'+b.get('valueSet','') if b else '', ';'.join(sorted(c['key']+':'+c['severity'] for c in e.get('constraint',[])))]
 if row!=actual: print(k,p,row,actual)
print(len(rows('snapshot-extract'))-1)
for k,a,c,t,j,p,kind,q in rows('datatypes'):
 if kind=='local-projection':continue
 root,*g=k.split('.')
 assert p=='.'.join(['Quantity' if root=='SimpleQuantity' else root]+[x[0].lower()+x[1:] for x in g]+['value[x]' if k=='Extension' and a=='value' else a])
 e=E[root,p]
 assert c==str(e['min'])+'..'+e['max'] and (t in [x['code'] for x in e['type']] or t in [z.get('valueUrl') for x in e['type'] for z in x.get('extension',[])] or t=='choice' and len(e['type'])>1)
print(collections.Counter(row[6] for row in rows('datatypes')))
for k,key,*_ in rows('invariants'):
 print(key,set((c['severity'],c.get('expression')) for e in ds[k]['snapshot']['element'] for c in e.get('constraint',[]) if c['key']==key))
```
