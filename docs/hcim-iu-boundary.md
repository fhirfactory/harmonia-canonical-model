# HCIM and IU boundary assessment

[Candidate architecture](hcim-candidate-architecture.md) · [Authority and observed differences, §§2,6](hcim-initial-analysis.md)

I, P, G06 and AX-05/06/13–15 establish independent information management. An IU retains one managed identity and one InformationRepresentation. A native Bundle may contain multiple statements. Several managed representations in separate IUs may concern the same device. An external party may retain sole custody. None of these cases sets a universal Element-to-IU cardinality.

| Concern | HCIM meaning proposed | Existing responsibility retained |
|---|---|---|
| Addressability | Source-scoped subject, record and assertion keys | Persistent IU UUID and managed access. No Element registry mandated. |
| Time | Effective period, asserted instant, source record version, correction | G06 A15 PersistenceService maps principal Data Version when applicable. Mnemosyne governs durable Managed Revision. Mneme governs operational revision and Active Generation. |
| State | Active appointment, discontinued order, superseded duty | Lifecycle, holds, retention, disposal, cache and distribution. Ending a role never instructs deletion. |
| Origin | Author, witness, mandate, evidence, conflicting sources | Managed provenance, entry component and transformation lineage. Kleio evidence obligations remain separate from application logging. |
| Custody | Subject classification and source restrictions | IU informationAuthority and quality remain distinct. Origin, owner, reporter and current custodian may differ. |
| Structure | Semantic definition, native payload and mapping version | InformationRepresentation container and content metadata, schema, media, bytes or referenced content. Digest selects characteristics and cannot override content. |
| Links | Qualified assertion with roles and effective evidence | Supplied IU links (BASED_ON, ALTERNATE_REPRESENTATION, PART_OF, DERIVED_FROM) express management associations at their own scope. Exact operational references select a managed state. |
| Security | Preserve native labels, consent statements and relationship sensitivity | T and 1.1.29 infrastructure contribution require concrete version-qualified requirement Topics on IU side. Themis verifies trusted facts and adjudicates, host enforces, Krites adjudicates proposed security metadata changes. |
| Work | Definition, requested purpose, participant and reported result | Deltion, Pragma, common Outcome contracts and workflow services govern operational exchange and progression. Parcel remains transport. No scheduling methods on Element. |

## When to separate information

* Retain native content even where opaque. Use independent management when authority, access, correction, retention or citation must vary independently. A single native assertion embedded in a record need not acquire a separate IU merely to support navigation.
* For a governed transformation create a **new IU** with managed provenance referencing the exact inputs, applicable transformation and outcome evidence. Retain domain attribution per statement. Neither a clone helper nor a DERIVED_FROM URI alone supplies the entire provenance. Do not update source content through an inverse projection.
* A composite with different disclosure rules must be protected as a whole unless an authorised projection can enforce the required distinctions. Split independently governed outputs when necessary. A single metadata authority cannot erase the individual authors. Deny unsafe disclosure including identifiers and relationship existence when independent verification fails. An unavailable decision remains indeterminate even when access is withheld.
* For example device state at 09:00, reported at 09:07 in native version rB, may be managed at revision 5 and interpreted under schema 2. Neither ordering by revision across IUs nor a cache generation establishes event order. As-known queries need evidence of availability at the cutoff and current permission. If retention prevents reconstruction report the gap.

## Existing reconciliation matters — reserved

| Issue | Architecture evidence | Software evidence | HCIM consequence |
|---|---|---|---|
| IU designation | InformationUnit Class records own Topic and harmonia.mneme.iu compressed UUID form | S011 DR-1 uses informationConcept.getName() plus id without separator | Preserve each contract. Never parse either form as a domain identifier. |
| Cache and Active Generation | I assigns peer OperationalMetadata | S011 DR-2 and extraction place facts within InformationMetadata | Consume neither for domain time or eligibility. |
| Managed Revision | Conceptual string version and governed revision distinctions | Persistence lifecycle Long and exact operational positive numeric revision | Carry existing exact reference unchanged. No string or native version coercion. |
| Structure version | I distinguishes structure version | ContentMetadata schema Topic and media type lack a separate mandatory version slot | Require evidence of mapping for each exchange including RAW. No default native version. |

S011 DR-8 reserves architectural incorporation. These are existing questions for the competent owners. No layout, reconciliation or amendment follows from this design.
