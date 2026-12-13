# 5 · IU and transformation boundary

[Architecture and authority](README.md) · [Element](02-element.md) · [Assurance](06-assurance.md)

**Every managed HCIM object is encapsulated in an IU.** One IU governs one InformationRepresentation. A composite root may own many elements. A transient transform result has no independent custody. The pattern below records the Solution Architect's processing direction. It is neither a new Pylai design nor evidence of deployed behaviour.

~~~text
External-DataObject
  → Pylai Ingress validation and RAW encapsulation
  → Mneme / Mnemosyne durable RAW IU R
  → Petasos subscription → authorised Transform-Model reads R
  → [report with embedded result, result, practitioner]
  → [IU A, IU B, IU C] each derived from R
       ├─ subscriptions → Ergons → purpose-specific processing
       └─ configured egress subscriptions → Pylai adapter
             → outbound Transform-Model → External-DataObject
~~~

1. Validate under the ingress protocol. Preserve the governed original, including meaningful envelope, signatures and native identifiers. Persist RAW durably. Acknowledgement follows the applicable persistence and processing contract. No universal ACK point, assumption of business completion or invented success after uncertain persistence.
2. Petasos handles subscription, retry and replay. The subscribed Transform-Model accesses the original under Themis authorisation. Ponos/Ergon execute applicable activities. Preserve the native representation and exact source state. A by-reference exception must be permitted by the governing contract. Receipt of a URL does not imply custody of an external image.
3. Conceptually `List<HCIMObject> transform(ExternalDataObject source)`. HCIMObject here means an eligible Element root. The transform developer declares the result relationships and correspondence. For a completed transformation with n entries there are exactly n resulting IUs, one per position, whether individual, composite or mixed. RAW is excluded. Equal values do not collapse positions. A permitted empty list gives zero derivatives. A refused transform is a distinct outcome. No extra IU for the list, an embedded occurrence or bookkeeping. A relationship deliberately returned as a fourth root gives four IUs.
4. Each derivative has its own information concept, custody, policy and provenance to RAW. Preserve the transform release and parameters, source occurrence to output correspondence and exact revisions in authorised evidence. Use core InformationUnitRelationship with DERIVED_FROM for the managed link. Its URI target alone does not establish the input revision. Never replace RAW content or add alternate representations to its IU.
5. Ergons subscribe to relevant IUs. They can assess origin, source, authority, qualifications, purpose and security. Existing InformationQuality contains owner, grade and certifications. ANECDOTAL, INFORMATIONAL and CANONICAL describe qualifications. A canonical shape need not have CANONICAL quality. A technician may reliably identify a unit while lacking authority to clear clinical use. No universal precedence, conflict resolution or business action in the mapping.
6. Pylai Egress Adapters select by configured subscription and apply applicable authorisation. The outbound transform constructs and validates the target interaction, possibly combining several IUs or issuing a new message. Subscription neither grants disclosure nor implies inverse ingress mapping.

## Binding the example

A represents a LaboratoryReport and contains result slot 2, also returned as B. The developer identifies that correspondence before IU allocation, for example by output position and exact occurrence path in the transform evidence. B receives a real IU identity and Managed Revision through ordinary management. Bind the slot's Snapshot to B's exact core reference when finalising A. Validate the represented fields against B at that revision. A Local link finds slot 2 within A. A governed domain reference identifies the clinical result where required. These three statements answer different questions.

If B advances from revision 3 to 4, A retains its value and reference to 3. A separately requested Current read may return 4 under fresh authority. Reproducing A cannot depend on reading 4. If A changes, preserve its previous state. Independently managed constituents require explicit links even if the values happen to match.

**Integration prerequisite.** Demonstrate that the host can supply exact references in time, for example by persisting B before finalising A. No reservation or atomic group API is assumed. For mutual pins without known revisions, refuse that mapping until supported. Never patch a persisted snapshot in place. On partial completion distinguish durable entries, uncertain writes and missing entries. Reconcile by the host's replay contract before completing or retrying. Require evidence that a retry cannot accidentally create a second result for the same logical entry. Do not claim group completeness from counts alone.

## Custody and representation

The extracted [InformationRepresentation](../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/datatypes/InformationRepresentation.java) requires ContainerMetadata, ContentMetadata and Content. Preserve envelope context, structure identity, media type and portable content respectively. Content supports inline bytes, text and URI reference. A Java object graph alone supplies no durable encoding. Specify the schema, structure release and decoding rules per mapping. Keep native version inside native content, event time separate from receipt and Managed Revision separate from active/cache state. [D03](07-decisions.md) reserves outstanding layout questions.

For a report derived from clinic C and restricted lab L, require authority to derive, store and disclose the aggregate including its existence, flags and links. A C-only caller cannot see L's contribution through labels, counts, error differences or navigation. If permitted, a separately governed C-only result can be an explicit output. Otherwise withhold. Do not use an embedded copy to bypass a constituent's restrictions. An allowed historical copy and permission to read the current independent IU are separate decisions.
