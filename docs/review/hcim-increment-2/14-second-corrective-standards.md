# Second corrective standards comparison

Downloaded [HL7 R5 profiles-types.json](https://hl7.org/fhir/R5/profiles-types.json) independently. The 3,004,087 bytes hash to SHA-256 `0665193eff0bc0b9e773c0422afb8d7831b9653ce75060902f7bca5e3e5ef97b`. All 71 definitions report 5.0.0.

Re-executed the [record 08 Python comparison](08-standards-verification.md#reproduction) with the download as types.json. All 81 [extract](../../../src/test/resources/net/fhirfactory/harmonia/model/cim/datatypes/fhir-r5-snapshot-extract.tsv) data rows agreed on cardinality, types, annotations, profiles, targets, bindings and invariant keys with severities. All 65 native and seven profiled mappings passed the path, cardinality and type assertions. Nine projections are local. Twelve published invariant keys were found. The additional unit-match label reflects prose.

## Three repairs verified

* ExtendedContactDetail.organization and Identifier.assigner each have type Reference, empty profile and targetProfile `http://hl7.org/fhir/StructureDefinition/Organization`. Extract lines 40 and 56 now put the URL in column seven and leave six empty.
* R5 canonical is a primitive. The [fragment rules](https://hl7.org/fhir/R5/references.html#canonical-fragments) allow a contained target by fragment alone. The local decomposition now describes Canonical.url as 0..1 on line 79. The Java constructor requires a fragment and forbids a version when URL is absent. `#lab` round-trips. R5 defines no separate Canonical.url element.
* The regex extensions on integer.value and positiveInt.value are respectively `[0]|[-+]?[1-9][0-9]*` and `[1-9][0-9]*`. PrimitiveValue now separates these patterns and checks numeric range. Signed +1 is legal only for integer in this pair. The positiveInt tests also reject 0, 01, -1, leading whitespace and 2147483648.

To reproduce the lexical check, append this to record 08's script.

```python
for k in ('integer', 'positiveInt', 'dateTime'):
    print(k, [x['valueString'] for t in E[k,k+'.value']['type']
              for x in t.get('extension', []) if x['url'].endswith('/regex')])
```

## Interpretation

The snapshot's rng-2 bypasses absent values and incomparable boundaries. Otherwise it requires `low.lowBoundary() <= high.highBoundary()`. [R5 FHIRPath](https://hl7.org/fhir/R5/fhirpath.html#fn-lowBoundary) includes Quantity and illustrates 0.95 and 1.05 for 1.0. The [Range text](https://hl7.org/fhir/R5/datatypes.html#Range) separately requires matching unit and code/system. Inclusive clinical membership uses the supplied endpoints. Passing the invariant gives no authority to widen them.

For valued bounds per-1 requires `start.lowBoundary() <= end.highBoundary()`. The [Period text](https://hl7.org/fhir/R5/datatypes.html#Period) includes every matching end time. The date examples use +14:00 and −12:00. The implementation extends that principle to exact fractions and retains a local calendar rule for two date-only bounds. The dateTime regex admits second 60 and one to nine fractional digits. Longer fractions are a permissive preservation feature. These checks use published expressions and worked examples without executing a separate FHIRPath engine.
