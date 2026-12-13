# HCIM class model

[Candidate architecture](hcim-candidate-architecture.md) · Logical types for review

## Small common contract

```mermaid
classDiagram
  class Element {
    <<abstract>>
    Topic kind
    String label [0..1]
  }
  Element <|-- Entity
  Element <|-- Assertion
  Assertion <|-- Relationship
  Entity <|-- ApplicationInterface
  Entity <|-- NativeRecord
  Entity <|-- Role
  Entity <|-- Twin
  Entity "1" o-- "0..*" Identifier
  Assertion "1" *-- "1" Attribution
  Assertion --> Reference : about or endpoints
  Relationship "1" *-- "2" Endpoint
  Endpoint *-- Reference
  Reference o-- "1..*" Identifier
  Reference --> "0..1" ApplicationInterface
  Element --> "0..*" Alignment : qualified view
```

**Element** denotes domain information. Require its semantic kind (possibly derived from the definition) and retain the exact definition release in context. Label is descriptive. No common instance identifier, timestamps, status vocabulary, extension map, serialization base or universal equality. Datatypes are values. Even an Element nested in a document can be meaningful only there.

**Entity** describes a distinguishable subject or record. A definition specifies identity criteria, allowed Identifier schemes, optional native version and descriptive attributes. Require an addressable key before independent reference. A scoped local key can suffice. A family of possible definitions follows.

| Family | Examples and defining facts |
|---|---|
| Party and capacity | Person, Organisation, Team, Role with issuing organisation, function and scope. Patient and practitioner records describe participation or qualification. One human can be both. |
| Place and asset | Site, Ward, DeviceInstance (model, serial, issuer), DeviceModel, stock lot. Location occupancy is a time-qualified assertion. |
| Service and system | ServiceOffering (provider, scope), ApplicationInterface (interaction specification), ComponentDefinition, WorkflowDefinition (released steps and roles). Availability and actual performance need evidence. |
| Clinical and administrative record | ObservationRecord, EncounterRecord, AccountRecord, Agreement. Compose measurements, participants, monetary details or terms. Distinguish an order, an occurrence and a report of it. |
| Representation and context | Twin (context and stable referent binding), NativeRecord (typed external record view with source context), SemanticDefinition (owner, release, constraints). A record can describe many subjects. |

**Assertion** states a proposition. Require a subject Reference or relationship endpoints, predicate (kind), typed content and Attribution. Attribution identifies the accountable source, asserted time or explicit unknown, source locator and evidence standing. Preserve author, recorder, confidence, applicable period, native revision, supporting references and correction lineage when supplied or required. Unknown authority can be recorded as such in a provisional interpretation, never silently promoted. Independently cited assertions need a scoped assertion key. A contained statement may use record key plus exact version and path. **Relationship** specialises Assertion because its proposition connects endpoints and has all the same attribution obligations. See [relationship invariants](hcim-relationships.md).

## Identity questions

| Question | Example and decision rule |
|---|---|
| Which entity? | Pump in asset register A, non-reused asset key 71. Cross-register identity requires an evidenced match assertion, itself challengeable. |
| Which business identifier? | Issued asset tag 003, valid for an interval. Reassignment does not merge pumps. Keep issuer, namespace, use and period. |
| Which native record? | Server S, tenant C, Device/39. Store base and type even if the local number matches a hospital record. |
| Which native version? | S history token v7 or manufacturer revision B, each scoped to its own object. A firmware version describes a component and need not version the record. |
| Which relationship? | A's duty allocation D4. The assigning authority defines continuity of this arrangement and its scope. |
| Which assertion? | A's statement S9 corrects S8 about D4. Another organisation's report about D4 has its own key and authority. |
| Which managed object and state? | IU UUID U with Managed Revision 12. A separately transformed IU V may also describe S9. Neither 12 nor V identifies v7. |
| Which model concept? | Architecture canonicalId or a version-qualified kind Topic identifies a definition under its own conventions. Neither identifies pump 71. |

No generic merge by matching fields. Distinguish same subject, same record version, same assertion and equal value. A claim of equivalence retains issuer, method, interval, evidence and reversal history. New subjects or incompatible key scopes require new bindings. References never follow a later merge silently.

## Primary historical comparison

Inspected local Java working trees under `/home/mhunter/Development/code/scratchpad/`. HEADs locate the projects. EIS includes local edits and additions including FHIR classes, so these observations are about the available sources, without attributing them all to commits. No running behaviour inferred.

**EIS** · `eis-service` c969426, relative to `eis-service-model/src/main/java/net/fhirfactory/eis/model/`.

* `archimate/common/ElementBase.java` is serializable with string id, name, documentation, version, status, property references, metadata, DistributionInfo and creation date. ElementReference has targetId and targetType. `archimate/{business,application,technology,physical,strategy,motivation,implementation}` supply abstract layer bases (BusinessElement etc.) under ElementBase. BusinessActor and ApplicationInterface carry reference lists. Technology Device and Physical Equipment have separate branches. This gives discoverability but the layer alone tells little about aspect, identity or validity.
* `archimate/relationship/Relationship.java` also extends ElementBase with source, target, type and strength. Assignment and Association are subclasses. Junction extends Relationship with AndJunction and OrJunction. Edge lists on actors plus first-class edges would need consistency rules. Prefer one assertion and derived navigation. A branching connector needs graph semantics beyond a binary edge.
* `fhir/individuals/Person → Practitioner, Patient` starts at BusinessActor. PractitionerRole extends Association with period, specialties, locations and endpoints. `fhir/entities/Organisation` and Location extend BusinessActor. HealthcareService extends BusinessService. Preserve rich role context, avoid requiring a place to act or every role record to supply two known endpoints. `fhir/Identifier.java` has string use/type/system/value and assigner reference. Restore coded type and period in a full boundary mapping. These examples supply no R5 conformance proof.

**DRICATS** · `dricats-platform` 9f26bc4, relative to `model/core/src/main/java/net/fhirfactory/dricats/`.

* `internals/common/object/ManagedObject.java` extends SerialisableObject. Its default name derives from instance identity. It holds a primary identifier, URI-keyed alternatives, ObjectMetadata and SecurityLabels. `internals/common/identifiers/ElementIdentifier.java` carries uniqueness, rank, DistinguishedName and EffectiveDate. ElementReference separates identifier, instance ID, description, type and specialisation. Retain identifier scope and time. A single map slot per URI cannot naturally describe successive assignments under one scheme.
* `reference/archimate/common/{ElementBase,RelationshipBase}.java` are sibling ManagedObjects with specialisation, maps and enum typing. RelationshipBase has two references. `layers/business/BusinessActor` under that archimate directory extends ElementBase directly with category, roles and contacts. `internals/datatypes/CodeableConcept` groups coding, display and system. A concept-wide system is too narrow for multilingual, multi-system assertions. String extensions lack governed modifier semantics.

**Comparison with Calliope** ([inventory](calliope-inventory.md), S010–014). Qualified naming, explicit links and specialised values recur. Calliope uses composition, final snapshots, dedicated operational references and limited policy inheritance. Use its Naming contract for governed classifications. Keep managed identity, distribution, security metadata and revisions with IU management. Neither prototype's broad base is needed. Candidate Java expression, if later authorised, could use a small Element interface, an Assertion subinterface, concrete immutable values and composed Alignment descriptors. No requirement to subclass an existing final type or generate a class for every diagram symbol.
