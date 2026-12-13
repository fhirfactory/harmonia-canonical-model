# 5 · R5 resource correspondence

**Candidate choices for review.** Each row selects a useful default reading of a supported source. D means one direct semantic element suffices, even with nested values or links. C recommends a named composite to preserve distinct, jointly useful perspectives. I defers a semantic choice until the stated question is answered. Opaque carriage may remain possible. A composite can have sparse constituents. A D record can describe many people without asserting those actors. No row mandates a class per resource.

Read with the [R5 5.0.0 inventory](../hcim-fhir-r5.md) for each name's official link, native structure, target paths and preservation risks only. Its universal record inheritance is superseded. Apply the [datatype rules](../candidate-revision/03-datatypes.md) to **every** field. The last value column highlights discriminating examples, including nested types. Preserve occurrence order, groups, choice tags, primitive metadata, units, precision, absent values, extensions, modifiers, native references and release/profile bindings. For publication definitions preserve canonical identity, version and dependencies where supplied. Unknown consequential semantics block affected interpretations.

A = BusinessActor, R = BusinessRole, B = BusinessObject, S = BusinessService, E = BusinessEvent, P = BusinessProcess, DObj = DataObject, L = spatial Location. The letters after C describe constituents. Terms like offer, report and intent indicate candidate aspects, and verbs describe qualified links subject to [endpoint checks](06-relationships.md). Do not infer execution from a record. **Extra root** names a possible additional output only with distinct evidence, custody need and a governed mapping. “No” proposes one result for this reading, “Hold” defers splitting. Existing references alone never create outputs. No unresolved structural conflict is claimed unless indicated. Profile and terminology checks still apply.

| R5 resource | Fit | Semantic basis, aspect and link | FHIR fidelity focus | Extra root |
|---|---|---|---|---|
| Account | C | B ledger separates owner A from guarantor R and covered subjects | Identifier, coverage priority and Period | guarantee B |
| ActivityDefinition | D | DObj activity template binds participant kinds without assigning staff | canonical, Expression and Timing | No |
| ActorDefinition | D | DObj specification defines a participant kind in an exchange | type code, reference url and derivedFrom canonical | No |
| AdministrableProductDefinition | D | B dose form definition links source products and routes | CodeableConcept and route Quantity limits | No |
| AdverseEvent | C | B safety report distinguishes potential harm from E occurrence and contributing A | actuality code, occurrence[x], suspect groups | event E |
| AllergyIntolerance | D | B scoped sensitivity assertion links patient and reported reactions | verification CodeableConcept and onset[x] | No |
| Appointment | C | B booking coordinates R participants, S and slots with separate acceptance | participant status codes, instant and recurrence | participation B |
| AppointmentResponse | D | B one participant replies to a booking, possibly proposing changes | Reference, participantStatus code and instant | No |
| ArtifactAssessment | D | DObj assessment targets one artifact with attributed comments | artifact[x], nested content and markdown | No |
| AuditEvent | D | DObj reported access links agents to entities independently of IU audit | occurred[x], recorded instant, agent roles | No |
| Basic | I | DObj carrier only until profile explains what code and extensions assert | CodeableConcept, Reference and Extension | Hold |
| Binary | D | DObj opaque payload refers to security context | contentType code and base64Binary | No |
| BiologicallyDerivedProduct | D | B traceable product description links parent products and collection | Identifier, expirationDate dateTime and collection source | No |
| BiologicallyDerivedProductDispense | C | E issue connects product B, performer R and recipient with matching evidence | Reference, matchStatus CodeableConcept and Quantity | issue B |
| BodyStructure | D | B patient anatomy description scopes included and excluded sites | CodeableConcept and Attachment | No |
| Bundle | D | DObj exchange envelope relates entries by scoped resolution, independent of business grouping | type code, fullUrl uri, Resource and Signature | mapped entry |
| CapabilityStatement | D | DObj declared interface capabilities link supported profiles without runtime proof | kind code, canonical and rest interactions | No |
| CarePlan | C | B intent connects goals, R custodians and planned versus performed work P | intent code, Period and activity CodeableReference | goal B |
| CareTeam | C | BusinessCollaboration groups A in R with qualified membership | participant Reference and coverage[x] | membership edge |
| ChargeItem | D | B charge occurrence refers to service and performers without settling payment | occurrence[x], Quantity and price components | No |
| ChargeItemDefinition | D | DObj pricing rule scopes applicability to a code | CodeableConcept, Expression and MonetaryComponent | No |
| Citation | D | DObj bibliographic description identifies cited artifact and contributors | Identifier and summary markdown | No |
| Claim | D | B financial submission links provider, patient and item evidence | use code, sequence positiveInt and Money | No |
| ClaimResponse | D | B adjudication report links decisions to request lines | outcome code, itemSequence and Money | No |
| ClinicalImpression | D | B assessment ties findings to subject and prior impressions | effective[x] and finding CodeableReference | No |
| ClinicalUseDefinition | D | B product advice distinguishes indications and contraindications | type code and grouped CodeableReference | No |
| CodeSystem | D | DObj vocabulary defines concepts under one publication context | url uri, content code and property value[x] | No |
| Communication | C | E transmission connects sender A, recipient R and message B | sent and received dateTime, content[x] | message B |
| CommunicationRequest | D | B communication intent addresses recipients without transmission | doNotPerform boolean and occurrence[x] | No |
| CompartmentDefinition | D | DObj membership rule links resource kinds to search paths | code and repeated param strings | No |
| Composition | D | B attested document structure relates ordered sections to entries | author Reference, attester groups and Narrative | No |
| ConceptMap | D | DObj directional mapping qualifies source to target correspondence | relationship code, system uri and dependsOn values | No |
| Condition | D | B problem assertion links subject and supporting evidence | clinicalStatus CodeableConcept and onset[x] | No |
| ConditionDefinition | D | DObj condition template links questionnaires and preconditions | CodeableConcept and questionnaire.reference Reference | No |
| Consent | C | B directive distinguishes grantor A, grantee R and conditional access claims | decision code, Period and nested provisions | directive B |
| Contract | C | Contract terms bind A parties in R to scoped obligations B | legalState CodeableConcept, term groups and signature data | duty B |
| Coverage | C | B entitlement separates subscriber, beneficiary R and payer A | kind code, Period and paymentBy groups | payer relationship |
| CoverageEligibilityRequest | D | B inquiry targets coverage for a patient and purpose | purpose codes and serviced[x] | No |
| CoverageEligibilityResponse | D | B dated answer links inquiry to benefit limits | inforce boolean and allowed[x] | No |
| DetectedIssue | D | B warning connects implicated items and mitigation evidence | identified[x] and mitigation CodeableConcept | No |
| Device | I | B description retained, which profile distinguishes Equipment, technology Device or software? | udiCarrier groups, Identifier and CodeableReference | Hold |
| DeviceAssociation | C | Association links device to subject while separate A operators have scoped use | Reference, status CodeableConcept and operation Period | operator edge |
| DeviceDefinition | D | DObj design description links manufacturer and device kinds | UDI groups and classification CodeableConcept | No |
| DeviceDispense | C | E handover couples device B, supplier A and receiving R | device CodeableReference and handover dateTime | handover B |
| DeviceMetric | D | B metric descriptor links device and calibration assertions | type and unit CodeableConcept, calibration time | No |
| DeviceRequest | D | B device order links requester to desired product without allocation | code CodeableReference and occurrence[x] | No |
| DeviceUsage | D | B reported use relates patient and device independently of ownership | timing[x] and device CodeableReference | No |
| DiagnosticReport | D | B clinical report references observations without assuming ownership | effective[x], result Reference and Attachment | included observation B |
| DocumentReference | D | DObj index entry links subject and alternative content locations | Attachment and profile value[x] | document DObj |
| Encounter | C | P or E care context separates participant R, L stays and record B | class CodeableConcept repeats, actualPeriod and participant Period | stay B |
| EncounterHistory | D | B historical assertion qualifies encounter status at a time | class CodeableConcept and actualPeriod Period | No |
| Endpoint | D | ApplicationInterface addressable connection offered by managing organisation | connectionType CodeableConcept and address url | No |
| EnrollmentRequest | D | B application relates candidate to coverage | candidate and coverage Reference, created dateTime | No |
| EnrollmentResponse | D | B disposition refers to application without proving active cover | outcome code and request Reference | No |
| EpisodeOfCare | C | B longitudinal responsibility joins patient, managing A and care R across periods | statusHistory Period and diagnosis groups | responsibility DObj |
| EventDefinition | D | DObj trigger definition describes conditions for an event | TriggerDefinition with timing[x] | No |
| Evidence | D | B research finding relates variables to statistical claims | variable Reference, statistic groups and certainty groups | No |
| EvidenceReport | D | B synthesis groups evidence by section and subject | subject characteristic value[x] and Narrative | No |
| EvidenceVariable | D | DObj variable definition relates inclusion criteria and exclusions | characteristic definition alternatives and exclude boolean | No |
| ExampleScenario | D | DObj illustrative sequence relates example actors and instances | actor keys and process steps with alternatives | No |
| ExplanationOfBenefit | D | B benefit statement ties adjudication to services and patient | item sequence, Money and benefit balances | No |
| FamilyMemberHistory | D | B attributed history describes relative in relation to patient | relationship CodeableConcept, born[x] and deceased[x] | No |
| Flag | D | B scoped alert concerns a subject for an effective window | code CodeableConcept and Period | No |
| FormularyItem | D | B formulary listing expresses coded membership only | Identifier, CodeableConcept and status code | No |
| GenomicStudy | C | B investigation coordinates analysis P, performer R and inputs and outputs | analysis Identifier, specimen Reference and dateTime | analysis B |
| Goal | D | B subject objective ties desired measures to targets without organisational inference | achievementStatus CodeableConcept, detail[x] and due[x] | No |
| GraphDefinition | D | DObj traversal specification links permitted node targets | canonical profiles and link cardinalities | No |
| Group | I | B cohort description retained, does membership establish a collaborating collective or only selection criteria? | membership code, characteristic value[x] and member Period | Hold |
| GuidanceResponse | D | B recommendation outcome refers to module and supporting results | module[x], status code and outputParameters Reference | No |
| HealthcareService | D | S offer links provider and sites, eligibility qualifies access without confirming capacity | eligibility CodeableConcept and Availability | offer terms B |
| ImagingSelection | D | B selection points to study subsets without transferring images | studyUid id and instance subsets | No |
| ImagingStudy | D | B acquisition index relates series and endpoints | Identifier, modality CodeableConcept and instance uid | No |
| Immunization | C | B distinguishes non-performance from administration E by performer R for patient | occurrence[x], doseQuantity and statusReason | administration B |
| ImmunizationEvaluation | D | B assessment relates dose validity to target disease | doseStatus CodeableConcept and event Reference | No |
| ImmunizationRecommendation | D | B forecast links patient to proposed doses | forecastStatus CodeableConcept and date criteria | No |
| ImplementationGuide | D | DObj release specification groups artifacts and dependencies | packageId id and dependency uri | No |
| Ingredient | D | B formulation component links product and functional role | role CodeableConcept and strength ratio choices | No |
| InsurancePlan | C | Product packages coverage B with distinct owning and administering A | Period, coverage benefit limits and plan costs | coverage terms B |
| InventoryItem | D | B stock description relates responsible organisations and units | code CodeableConcept and netContent Quantity | No |
| InventoryReport | D | B count report relates inventory to locations and time | countType code, reportingPeriod and item Quantity | No |
| Invoice | D | B billing document relates debtor and itemised charges | price components and totalGross Money | No |
| Library | D | DObj knowledge artifact references dependencies without invoking them | RelatedArtifact and content Attachment | No |
| Linkage | D | B attributed identity claim relates source and alternates without merging | item type code and resource Reference | No |
| List | D | B curated collection links ordered entries including removals | mode code, deleted boolean and item Reference | No |
| Location | C | L may coexist with operational A and hosted S, use L alone for place only | mode code, operationalStatus Coding and decimal coordinates | unit A or S |
| ManufacturedItemDefinition | D | B manufactured form description relates ingredients to components | manufacturedDoseForm CodeableConcept and property value[x] | No |
| Measure | D | DObj quality definition binds populations to criteria | library canonical and criteria Expression | No |
| MeasureReport | D | B computed result relates measure release to subject populations | measure canonical, Period and population counts | No |
| Medication | D | B medicinal preparation description relates ingredient and batch | ingredient CodeableReference and strength[x] | No |
| MedicationAdministration | C | E dose occurrence joins performer R, product B and subject when performed | occurence[x], medication CodeableReference and dosage rate[x] | dose report B |
| MedicationDispense | C | E supply separates dispenser R, recipient and medication B from authorising order | Quantity, whenPrepared and whenHandedOver dateTime | supply B |
| MedicationKnowledge | D | B product guidance links monographs and associated medication | CodeableConcept and RelatedArtifact | No |
| MedicationRequest | D | B prescription expresses intent for requester and subject without asserting dispensing | intent code, medication CodeableReference and Dosage | No |
| MedicationStatement | D | B attributed use history relates informant and subject | effective[x], informationSource Reference and Dosage | No |
| MedicinalProductDefinition | D | B product specification relates names to jurisdictions | Identifier and name countryLanguage groups | No |
| MessageDefinition | D | DObj event contract defines allowable focus resources | event[x] and focus min and max | No |
| MessageHeader | D | DObj routing envelope relates sender, destinations and focus | event[x], endpoint[x] and response Identifier | No |
| MolecularSequence | D | B sequence description ties specimen to coordinate systems | literal string, formatted Attachment and relative groups | No |
| NamingSystem | D | DObj namespace declaration qualifies preferred identifiers by time | uniqueId type code, value and Period | No |
| NutritionIntake | D | B reported consumption links subject to consumed items | occurrence[x], amount Quantity and notConsumed boolean | No |
| NutritionOrder | D | B dietary intent relates subject to grouped feeding instructions | intent code, Timing and administration rate[x] | No |
| NutritionProduct | D | B nutritional composition relates nutrients to constituents | CodeableConcept and nutrient Ratio | No |
| Observation | D | B measured assertion relates subject and components under one observation context | value[x], comparator, unit and dataAbsentReason | No |
| ObservationDefinition | D | DObj measurement definition scopes allowed results to populations | permittedDataType codes and qualified Range | No |
| OperationDefinition | D | DObj operation contract relates input and output parameters | use code, min integer and max string | No |
| OperationOutcome | D | DObj diagnostic report identifies affected expression paths | issue severity and code, details CodeableConcept | No |
| Organization | D | A organisational participant with separate parent affiliation | Identifier, partOf Reference and ExtendedContactDetail | No |
| OrganizationAffiliation | C | A parties exercise distinct R across networks, sites and S | Period, specialty CodeableConcept and network Reference | affiliation edge |
| PackagedProductDefinition | D | B package description relates nested containers to products | packageFor Reference and containedItemQuantity Quantity | No |
| Parameters | I | DObj argument envelope, which operation and direction define independent business results? | parameter name, value[x], resource or recursive part | Hold |
| Patient | C | A person where supported, R patient and B administrative record retain separate links | Identifier, HumanName, deceased[x] and link groups | person A |
| PaymentNotice | D | B notification relates payment to request without confirming settlement | paymentDate date and amount Money | No |
| PaymentReconciliation | C | E payment evidence and B allocations relate issuer A to multiple obligations | allocation Identifier, date and Money | allocation B |
| Permission | D | B declarative policy relates rules to activities, no access decision | combining code and rule data groups | No |
| Person | D | A human subject with qualified links to other records | HumanName and link assurance code | No |
| PlanDefinition | D | DObj reusable plan relates actions by explicit dependencies | relatedAction offsets, Expression and definition[x] | No |
| Practitioner | D | A professional participant with attributed qualifications independent of appointments | qualification Identifier, issuer Reference and Period | qualification B |
| PractitionerRole | C | R position relates optional A parties, S and L with separate fulfilment evidence | specialty CodeableConcept, Availability and Period | Association |
| Procedure | C | P work or E occurrence distinguishes performer R from documented outcome B | occurrence[x], performer groups and statusReason | outcome B |
| Provenance | D | DObj external attribution relates agents and targets independently of IU derivation | occurred[x], recorded instant and Signature | No |
| Questionnaire | D | DObj form definition binds nested questions and display conditions | linkId string, enableWhen answer[x] and options | No |
| QuestionnaireResponse | D | B response ties repeated answers to definition and respondent | questionnaire canonical and nested answer value[x] | No |
| RegulatedAuthorization | D | B regulatory claim links holder and subject within jurisdiction | validityPeriod Period and region CodeableConcept | No |
| RelatedPerson | C | A identity and patient-relative R differ across patient relationships | relationship CodeableConcept, patient Reference and Period | person A |
| RequestOrchestration | C | B intent coordinates requested P with explicit dependency and selection conditions | action selectionBehavior code, condition Expression and timing[x] | action request B |
| Requirements | D | DObj specification relates statements and satisfaction evidence | statement key id and requirement markdown | No |
| ResearchStudy | C | P investigation separates sponsor A, associated R and protocol B | protocol Reference, recruitment groups and Period | protocol B |
| ResearchSubject | C | R participation links subject and study, planned and actual groups differ | Period, consent Reference and progress groups | participation B |
| RiskAssessment | D | B prediction relates subject and evidence to potential outcomes | probability[x] and when[x] | No |
| Schedule | D | B availability framework links actors to planning horizon without booking | actor Reference and planningHorizon Period | No |
| SearchParameter | D | DObj query definition scopes expression to resource types | base codes and expression string | No |
| ServiceRequest | C | B order qualifies intended S, performer R and requested L without starting work | code CodeableReference, intent code and occurrence[x] | requested service specification B |
| Slot | D | B bounded availability assertion refers to schedule without allocating staff | start and end instant, status code and overbooked boolean | No |
| Specimen | D | B specimen description records lineage and collection context without custody inference | accessionIdentifier Identifier, collected[x] and Quantity | No |
| SpecimenDefinition | D | DObj acceptance definition links specimen types to handling criteria | typeCollected CodeableConcept and minimumVolume[x] | No |
| StructureDefinition | D | DObj conformance definition specialises a base through constraints | baseDefinition canonical and ElementDefinition slices | No |
| StructureMap | D | DObj mapping specification relates source and target groups without execution | structure canonical, mode code and rule parameters | No |
| Subscription | D | DObj subscription declaration binds filters to a topic without granting disclosure | topic canonical, filter operators and end instant | No |
| SubscriptionStatus | D | DObj delivery report relates events to subscription | eventNumber integer64, timestamp instant and focus Reference | No |
| SubscriptionTopic | D | DObj notification definition relates triggers to allowed filters | resource uri and query criteria groups | No |
| Substance | I | B description retained, is there a specific Material instance or only a kind? | instance boolean, code CodeableReference and Quantity | Hold |
| SubstanceDefinition | D | B substance specification links classifications and structural evidence | Identifier, classification CodeableConcept and molecular weight | No |
| SubstanceNucleicAcid | D | B molecular description relates numbered subunits and linkages | sequenceType CodeableConcept and sequence string | No |
| SubstancePolymer | D | B polymer description groups monomers and repeat units | class CodeableConcept and nested repeat groups | No |
| SubstanceProtein | D | B protein description relates chains and bonds | sequenceType CodeableConcept and subunit length integer | No |
| SubstanceReferenceInformation | D | B scientific reference groups genes and target associations | gene CodeableConcept and source Reference | No |
| SubstanceSourceMaterial | D | B origin description relates organism to geographic source | organismId Identifier and countryOfOrigin CodeableConcept | No |
| SupplyDelivery | C | E handover relates supplier A, recipient R, item B and destination L | occurrence[x], suppliedItem Quantity and item[x] | delivery B |
| SupplyRequest | D | B requisition identifies desired item and destination without reservation | item CodeableReference, Quantity and occurrence[x] | No |
| Task | C | B work request distinguishes accountable R, actual A and work P with outputs | intent and status codes, businessStatus CodeableConcept and value[x] | output B |
| TerminologyCapabilities | D | DObj capability declaration links supported systems and versions | codeSystem uri canonical and version string | No |
| TestPlan | D | DObj assurance plan relates cases to scope and dependencies | scope Reference and testCase sequence integer | No |
| TestReport | D | DObj execution evidence ties outcomes to script and participants | testScript canonical, result code and score decimal | No |
| TestScript | D | DObj scenario specification relates fixtures and assertions | fixture Reference and action operator code | No |
| Transport | C | P movement distinguishes intended L from current L, carrier R and request B | location References, intent code and completionTime dateTime | transfer E |
| ValueSet | D | DObj set definition distinguishes included systems from expansion results | compose canonical imports and expansion timestamp dateTime | No |
| VerificationResult | D | B attestation links validators and targets with temporal scope | target Reference, frequency Timing and statusDate dateTime | No |
| VisionPrescription | D | B optical order links prescriber and patient to eye-specific terms | eye code, prism decimal amount and base code | No |

**158 distinct concrete names** comprise 120 D, 33 C and 5 I. Resource, DomainResource, CanonicalResource and MetadataResource supply external constraints only. R5 MedicationAdministration uses the spelling `occurence[x]`. All occurrence claims above require affirmative evidence including applicable status. A cancelled procedure or omitted dose supports a record of that fact without asserting performance.
