# 7 · Worked ingress contracts

```java
List<HCIMObject> transform(ExternalDataObject source);
```

The agreed signature uses HCIMObject as a conceptual eligible Element root. No new class is implied. For every completed call **n list entries yield n derivative IUs**, excluding RAW. A permitted empty list yields zero. Refusal is distinct. No wrapper IU, implicit edge IU, automatic child promotion or value-based deduplication.

Pylai validates ingress and captures the original envelope and native content in RAW. Mneme / Mnemosyne retain it under the custody contract. Petasos delivers the subscription to an authorised Transform-Model. Follow the [processing boundary](../candidate-revision/05-boundary.md) for acknowledgement, exact state, retry, disclosure and separately governed egress. Each case below assumes one independently retained RAW source. Hypothetical profiles add only the explicitly described evidence.

## FHIR Location → two results

Profile W describes Location/W7 in instance mode with an address, form and decimal position. Its governed extensions identify a budgeted unit U7 with distinct administrative custody and a local clinic service S7 with a hosting interval. The profile explicitly connects U7 to S7 as operator. Ordinary type, managingOrganization and opening hours alone would be insufficient.

1. Return `[cim.Location W, BusinessActor U]`. Manage U separately for the unit directory. W owns spatial.Location P and classified BusinessService S. Local keys (W, place, 1) and (W, service, 1) identify their occurrences.
2. Include an authorised actor copy in W.operationalUnits[0] with local key (W, unit, 1) and Snapshot(U revision 3) once allocated. Within W, hosted-at connects Local S to Local P. Operated-by connects Local S to the local copy of U. Keep the source managing organisation Reference distinct.
3. **2 results → 2 IUs.** W and U each derive from RAW W7 at its exact revision. Record position precision, source extension paths, code versions and the operating versus hosting scopes for reconstruction. No separate service, spatial or edge IU.

With just the place evidence, return `[spatial.Location P]` for **1 IU**. With an independent service contract, S can also be an explicit third root and W pins it. Never infer exclusive ownership or a single site.

## FHIR Patient → one result

Patient/007 carries issuer-specific Identifier 007, a replacement link, two names, a partial birth date, managingOrganization and generalPractitioner. A permitted, independently adjudicated crosswalk resolves the person to an existing BusinessActor A revision 8. The crosswalk is a governed input dependency, external to the Patient content.

1. Return `[Patient P]`. Own demographics D, administration M and role R. Local(P, role, 1) targets R. The registration supports Assignment from Snapshot(A revision 8) to R in this scope. Retain the GP and administrator References including unresolved forms. The replacement link retains its direction and type.
2. **1 result → 1 IU.** Existing A adds zero outputs. P derives from the exact Patient RAW. Cite the particular crosswalk decision and actor revision used in authorised evidence. Preserve original spelling, name periods, absent active versus false and identifier formatting. Issue Patient fields from their recorded occurrences, never by substituting newer actor data.
3. Without a supported match, omit the binding and Assignment. Preserve registration without merging, duplicating identities or asserting that a replacement link resolves the person. If the contract requires a resolved actor, refuse that use.

## FHIR PractitionerRole → two results

PractitionerRole/42 identifies practitioner A, organisation O, one role code, specialties, two locations, one service and Tuesday availability. Its directory profile attests affiliation for a Period and requires the affiliation to be independently citable. Authorised bindings already identify A revision 4, O revision 6 and service S revision 2.

1. Return `[PractitionerRole K, Association F]`. F relates the two actor Snapshots with the affiliation qualification and period. K owns the professional role at Local(K, role, 1), cites F via Snapshot(F revision 1) and retains the service binding and both location References. Keep the exact reference to F in K.internalReferences() with the affiliation meaning fixed by this mapping. Leave the local affiliation field absent. No per-site roster or current performance follows.
2. **2 results → 2 IUs.** Both cite RAW 42. Map the practitioner, organisation and period occurrences to F and K. Retain Identifier, code and specialty coding order, availability exceptions, named parties and service/location grouping in K. Reissue the unpaired lists without deriving a service-by-site product.
3. With only the organisation, code and availability, return `[PractitionerRole K]` for **1 IU** if allowed. No F, invented practitioner, Assignment or vacancy inference from omission alone.

## Binding and assurance

Use the existing core InformationUnitReference(Topic concept, UUID id, long managedRevision). Local keys are exact scoped tuples, unique within one root. Containment traversal is finite, single-parent and acyclic. Links may cycle without recursive traversal. Snapshot fixes an independent revision. Current(anchor) requests a fresh authorised read of that same IU without replacing historical evidence. No invented revision, silent fallback or lookup in cim.

Declare output position and occurrence correspondence before persistence. Where repeated domain References have independent bindings, preserve the mapping from each source path and occurrence to its specific reference in the governed correspondence evidence. Never guess from equal values or a parallel list index. Use a named endpoint or grouped domain field when that distinction must be directly readable in HCIM. The host can finalise U or F first, then bind the dependent root. Require real exact revisions before publication. Unsupported mutual pins block that mapping. Reconcile durable, missing and uncertain entries on retry under the host contract. Demonstrate no duplicate results and no false group completion. Recheck disclosure of embedded content and links under Themis.

Each IU has one InformationRepresentation with its existing container metadata, content metadata and content. Use core InformationUnitRelationship DERIVED_FROM plus authorised evidence of exact source revisions, transform release, configuration, profile, source-to-field correspondence and other inputs. A URI alone cannot pin a revision. Quality and certification remain independent of canonical shape.

Apply the [four assurance claims](../candidate-revision/06-assurance.md) independently. Test interpretation without RAW where required, byte replay within authorised retention, semantic reconstruction of supported distinctions and valid new issuance against the target profile. Remove an extension, swap issuer, or pair unrelated sites and services to demonstrate failure. Withhold any dependent operation when a required baseline, signature, authority or occurrence is unavailable. Egress may combine multiple IUs via a separately governed Pylai mapping.
