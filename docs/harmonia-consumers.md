# Direct consumer evidence

See the [investigation](hcim-initial-analysis.md) for scope, dependency paths and indirect risks. Paths start at Harmonia. Each row records explicit model package mentions in one Java file, including imports, static imports, inline qualifications and generator text. Names resolve through the [inventory](calliope-inventory.md). A mention shows coupling potential, not execution. Kybernetes is local work in progress.

## echo/echo-central/src/main (7)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/echo/central/launch/LogCentralThemisServices.java` | SignedPassport |
| `net/fhirfactory/harmonia/echo/central/retrieval/LogEventQueryRepository.java` | RoleRetrievalScope |
| `net/fhirfactory/harmonia/echo/central/retrieval/LogEventQueryService.java` | RoleRetrievalScope |
| `net/fhirfactory/harmonia/echo/central/retrieval/LogRetrievalHttpServer.java` | Passport, SignedPassport |
| `net/fhirfactory/harmonia/echo/central/retrieval/RetrievalScopeIntersection.java` | RoleRetrievalScope |
| `net/fhirfactory/harmonia/echo/central/security/ThemisOperationGate.java` | DecisionOutcome, GroupedAuthorisationDecision, RoleRetrievalScope, SignedPassport |
| `net/fhirfactory/harmonia/echo/central/transport/LogCentralEventAdmission.java` | SignedPassport |

## echo/echo-central/src/test (9)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/echo/central/persistence/LogCentralPostgreSQLHaLiveIT.java` | RoleRetrievalScope |
| `net/fhirfactory/harmonia/echo/central/retrieval/LogEventProvenanceMigrationIT.java` | RoleRetrievalScope |
| `net/fhirfactory/harmonia/echo/central/retrieval/LogEventQueryServicePostgreSQLBoundaryTest.java` | RoleRetrievalScope |
| `net/fhirfactory/harmonia/echo/central/retrieval/LogEventQueryServiceTest.java` | RoleRetrievalScope |
| `net/fhirfactory/harmonia/echo/central/retrieval/LogRetrievalHttpServerTest.java` | AuthorisationDecision, AuthorisationRequest, DecisionOutcome, GroupedAuthorisationDecision, Passport, ReasonCode, RepositoryRevision, RoleRetrievalScope, ScopedAuthorisationDecision, SignedPassport |
| `net/fhirfactory/harmonia/echo/central/retrieval/LogRetrievalThemisPostgreSQLLiveIT.java` | DecisionOutcome, SignedPassport |
| `net/fhirfactory/harmonia/echo/central/retrieval/LogRetrievalThemisPostgreSQLLiveSupport.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, LocationBoundary, NamedPolicy, PolicyRepositoryContent, Role, RoleRetrievalScope, SignedSnapshot, TemporalBoundary, TopicMask |
| `net/fhirfactory/harmonia/echo/central/retrieval/RetrievalScopeIntersectionTest.java` | RoleRetrievalScope |
| `net/fhirfactory/harmonia/echo/central/transport/LogCentralEventAdmissionTest.java` | AuthorisationDecision, DecisionOutcome, GroupedAuthorisationDecision, Passport, ReasonCode, RepositoryRevision, SignedPassport |

## echo/echo-satellite/src/main (1)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/echo/satellite/security/ThemisOperationAuthoriser.java` | GroupedAuthorisationDecision, SignedPassport |

## echo/echo-satellite/src/test (1)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/echo/satellite/security/ThemisOperationAuthoriserTest.java` | AuthorisationDecision, AuthorisationRequest, DecisionOutcome, GroupedAuthorisationDecision, Passport, ReasonCode, RepositoryRevision, SignedPassport |

## experiments/iu-core-object-poc/src/jmh (1)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/experiment/iu/Stage1Benchmarks.java` | InformationUnit |

## experiments/iu-core-object-poc/src/main (3)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/experiment/iu/IuCodec.java` | ContainerMetadata, Content, ContentDetail, ContentMetadata, InformationMetadata, InformationQuality, InformationRepresentation, InformationUnit, InformationUnitRelationship, InformationVocabulary, QualityGrade, RelationshipRole, RelationshipType, Relationships, Topic |
| `net/fhirfactory/harmonia/experiment/iu/IuRepresentations.java` | InformationUnit, InformationUnitRelationship, RelationshipRole |
| `net/fhirfactory/harmonia/experiment/iu/Measurements.java` | InformationUnit |

## experiments/iu-core-object-poc/src/stage2 (3)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/experiment/iu/Stage2EnduranceWorker.java` | InformationUnit |
| `net/fhirfactory/harmonia/experiment/iu/Stage2Fixtures.java` | InformationUnit |
| `net/fhirfactory/harmonia/experiment/iu/Stage2Xml.java` | InformationUnit, InformationUnitRelationship, RelationshipRole, RelationshipType |

## experiments/iu-core-object-poc/src/stage2-test (1)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/experiment/iu/Stage2XmlTest.java` | PersistenceLifecycleMetadata |

## experiments/iu-core-object-poc/src/test (1)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/experiment/iu/RepresentationTest.java` | InformationCoordinates, InformationUnit, PersistenceLifecycleMetadata, RelationshipRole, Topic |

## kybernetes/kybernetes-agent/src/main (1)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/kybernetes/agent/control/ThemisProcessingAuthorizer.java` | AuthorisationRequest, SignedPassport |

## kybernetes/kybernetes-agent/src/test (1)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/kybernetes/agent/control/HostProcessingGateTest.java` | SoftwareComponentInstanceReference, Topic |

## kybernetes/kybernetes-api/src/main (5)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/kybernetes/api/domain/ComponentIdentity.java` | SoftwareComponentInstanceReference |
| `net/fhirfactory/harmonia/kybernetes/api/domain/CurrentStateSnapshot.java` | SoftwareComponentInstanceReference |
| `net/fhirfactory/harmonia/kybernetes/api/security/KybernetesOperationCatalogue.java` | AuthorisationRequest, AuthorisationRequestItem, Topic |
| `net/fhirfactory/harmonia/kybernetes/api/security/KybernetesThemisAuthorizer.java` | GroupedAuthorisationDecision, SignedPassport |
| `net/fhirfactory/harmonia/kybernetes/api/security/SignedPassportHeaderCodec.java` | Passport, SignedPassport |

## kybernetes/kybernetes-api/src/test (2)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/kybernetes/api/domain/KybernetesContractTest.java` | SoftwareComponentInstanceReference, Topic |
| `net/fhirfactory/harmonia/kybernetes/api/security/SignedPassportHeaderCodecTest.java` | Passport, SignedPassport |

## kybernetes/kybernetes-central/src/main (4)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/kybernetes/central/http/ComponentEvidenceQualifier.java` | SignedPassport |
| `net/fhirfactory/harmonia/kybernetes/central/http/KybernetesHttpApiServer.java` | SignedPassport, SoftwareComponentInstanceReference, Topic |
| `net/fhirfactory/harmonia/kybernetes/central/repository/JdbcCurrentStateQueries.java` | SoftwareComponentInstanceReference, Topic |
| `net/fhirfactory/harmonia/kybernetes/central/repository/JdbcCurrentStateStore.java` | SoftwareComponentInstanceReference |

## kybernetes/kybernetes-central/src/test (3)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/kybernetes/central/control/PermissionAuthorityTest.java` | SoftwareComponentInstanceReference, Topic |
| `net/fhirfactory/harmonia/kybernetes/central/repository/TargetRevisionStoreLiveIT.java` | SoftwareComponentInstanceReference, Topic |
| `net/fhirfactory/harmonia/kybernetes/central/synkrisis/SynkrisisReconcilerTest.java` | SoftwareComponentInstanceReference, Topic |

## themis/themis-api/src/main (12)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/themis/api/authorisation/GovernedOperationEnforcer.java` | GroupedAuthorisationDecision |
| `net/fhirfactory/harmonia/themis/api/authorisation/LocalAuthoriser.java` | AuthorisationRequest, GroupedAuthorisationDecision, SignedPassport |
| `net/fhirfactory/harmonia/themis/api/authorisation/OperationNotPermittedException.java` | GroupedAuthorisationDecision |
| `net/fhirfactory/harmonia/themis/api/authorisation/ScopedLocalAuthoriser.java` | AuthorisationRequest, ScopedAuthorisationDecision, SignedPassport |
| `net/fhirfactory/harmonia/themis/api/context/AuthorisationContext.java` | Topic |
| `net/fhirfactory/harmonia/themis/api/facts/InformationUnitFacts.java` | InformationUnitReference, Topic |
| `net/fhirfactory/harmonia/themis/api/facts/RequestContextFacts.java` | Topic |
| `net/fhirfactory/harmonia/themis/api/facts/TrustedInformationUnitFacts.java` | InformationUnitReference |
| `net/fhirfactory/harmonia/themis/api/facts/TrustedRequestContextFactsProvider.java` | AuthorisationRequestItem |
| `net/fhirfactory/harmonia/themis/api/passport/PassportAuthority.java` | Passport, Role, SignedPassport |
| `net/fhirfactory/harmonia/themis/api/repository/PolicyRepositoryManagement.java` | PolicyRepositoryContent, RepositoryRevision, SignedPassport, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/api/vocabulary/AuthorisationDictionary.java` | AuthorisationRequest, AuthorisationRequestItem, FhirR4ResourceType, InformationUnitReference, InformationVocabulary, Topic |

## themis/themis-api/src/test (3)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/themis/api/ThemisApiPackageBoundaryTest.java` | Package allowlist |
| `net/fhirfactory/harmonia/themis/api/authorisation/GovernedOperationEnforcerTest.java` | AuthorisationDecision, DecisionOutcome, GroupedAuthorisationDecision, ReasonCode, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/api/authorisation/HostGuardPlanTest.java` | AuthorisationDecision, DecisionOutcome, GroupedAuthorisationDecision, ReasonCode, RepositoryRevision |

## themis/themis-central/src/main (37)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/themis/central/bootstrap/BootstrapAuthority.java` | AuthorisationRequest, GroupedAuthorisationDecision, PolicyRepositoryContent, RepositoryRevision, Role |
| `net/fhirfactory/harmonia/themis/central/bootstrap/BootstrapOperationRequestFactory.java` | AuthorisationRequest, AuthorisationRequestItem, Topic |
| `net/fhirfactory/harmonia/themis/central/bootstrap/BootstrapOutcomeUncertainException.java` | RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/bootstrap/BootstrapRoleEligibilityProvisioner.java` | AuthorisationRequest, PolicyRepositoryContent, Role |
| `net/fhirfactory/harmonia/themis/central/bootstrap/BootstrapRoleEligibilityUncertainException.java` | Role |
| `net/fhirfactory/harmonia/themis/central/bootstrap/ThemisBootstrapRepositoryLoader.java` | AuthorisationRequest, PolicyRepositoryContent, RepositoryRevision, Role |
| `net/fhirfactory/harmonia/themis/central/bootstrap/datatypes/BootstrapAuthorizationResult.java` | GroupedAuthorisationDecision |
| `net/fhirfactory/harmonia/themis/central/distribution/CentralAuthoritySnapshotReader.java` | Passport |
| `net/fhirfactory/harmonia/themis/central/distribution/JGroupsCentralNode.java` | PolicyRepositoryContent, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/central/distribution/JdbcCentralAuthoritySnapshotReader.java` | Passport, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/distribution/PolicyBasedSatelliteControlAuthorizer.java` | DecisionOutcome, PolicyRepositoryContent, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/distribution/SatelliteControlAuthorizer.java` | PolicyRepositoryContent, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/distribution/SatelliteRegistrationAuthorizer.java` | PolicyRepositoryContent |
| `net/fhirfactory/harmonia/themis/central/distribution/datatypes/AuthorityCurrencySnapshot.java` | Passport |
| `net/fhirfactory/harmonia/themis/central/distribution/datatypes/CentralAuthorityStateSnapshot.java` | Passport |
| `net/fhirfactory/harmonia/themis/central/eligibility/IdentityRoleAssignmentService.java` | DecisionOutcome, GroupedAuthorisationDecision, Passport, PolicyRepositoryContent, Role, SignedPassport |
| `net/fhirfactory/harmonia/themis/central/eligibility/IdentityRoleEligibility.java` | PolicyRepositoryContent, Role |
| `net/fhirfactory/harmonia/themis/central/eligibility/JdbcIdentityRoleEligibility.java` | Passport, PolicyRepositoryContent, Role |
| `net/fhirfactory/harmonia/themis/central/eligibility/RoleAssignmentAuditUnconfirmedException.java` | Role |
| `net/fhirfactory/harmonia/themis/central/launch/CentralAssembly.java` | PolicyRepositoryContent, RepositoryRevision, SignedPassport, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/central/management/CentralManagementEndpoint.java` | DecisionOutcome, PolicyRepositoryContent, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/management/JGroupsCentralManagementClient.java` | PolicyRepositoryContent, RepositoryRevision, SignedPassport, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/central/operation/CentralOperationPolicy.java` | AuthorisationRequest, AuthorisationRequestItem, Topic |
| `net/fhirfactory/harmonia/themis/central/operation/RepositoryAuthorityProbe.java` | PolicyRepositoryContent |
| `net/fhirfactory/harmonia/themis/central/passport/JdbcPassportLedger.java` | Passport, Role |
| `net/fhirfactory/harmonia/themis/central/passport/PassportAuditUnconfirmedException.java` | Passport |
| `net/fhirfactory/harmonia/themis/central/passport/PassportLedger.java` | Passport |
| `net/fhirfactory/harmonia/themis/central/passport/PassportService.java` | Passport, PolicyRepositoryContent, Role, SignedPassport |
| `net/fhirfactory/harmonia/themis/central/repository/EligibilityCorrelationException.java` | RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/repository/JdbcPolicyRepositoryStore.java` | RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/repository/PolicyBasedRepositoryOperationAuthorizer.java` | GroupedAuthorisationDecision, Passport, PolicyRepositoryContent, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/repository/PolicyRepositoryManagementService.java` | DecisionOutcome, GroupedAuthorisationDecision, Passport, PolicyRepositoryContent, RepositoryRevision, SignedPassport, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/central/repository/PolicyRepositoryStore.java` | RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/repository/RepositoryAuditUnconfirmedException.java` | RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/repository/RepositoryOperationAuthorizer.java` | GroupedAuthorisationDecision, Passport, PolicyRepositoryContent, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/repository/datatypes/StoredPolicyRevision.java` | RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/repository/factory/RepositoryOperationRequestFactory.java` | AuthorisationRequest |

## themis/themis-central/src/test (16)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/themis/central/bootstrap/BootstrapAuthorityTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, AuthorisationRequestItem, InformationUnitReference, LocationBoundary, NamedPolicy, PolicyRepositoryContent, RepositoryRevision, Role, RoleRetrievalScope, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/central/bootstrap/BootstrapJournalReconciliationLiveIT.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, LocationBoundary, NamedPolicy, PolicyRepositoryContent, RepositoryRevision, Role, TemporalBoundary, TopicMask |
| `net/fhirfactory/harmonia/themis/central/distribution/CentralBootstrapProcessSupport.java` | RepositoryRevision, SignedPassport |
| `net/fhirfactory/harmonia/themis/central/distribution/CentralProcessCrashSupport.java` | PolicyRepositoryContent, RepositoryRevision, SignedPassport |
| `net/fhirfactory/harmonia/themis/central/distribution/CentralProcessHaSupport.java` | NamedPolicy, Passport, PolicyRepositoryContent, RepositoryRevision, SignedPassport |
| `net/fhirfactory/harmonia/themis/central/distribution/CentralProcessPlanLiveIT.java` | PolicyRepositoryContent, RepositoryRevision, SignedPassport |
| `net/fhirfactory/harmonia/themis/central/distribution/ThemisCentralManagementTestSupport.java` | GroupedAuthorisationDecision, PolicyRepositoryContent, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/distribution/ThemisCentralSatelliteIntegritySupport.java` | PolicyRepositoryContent, RepositoryRevision, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/central/distribution/ThemisCentralSatelliteLiveIT.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, InformationUnitReference, LocationBoundary, NamedPolicy, Passport, PolicyRepositoryContent, ReasonCode, RepositoryRevision, Role, RoleRetrievalScope, SignedPassport, SignedSnapshot, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/central/distribution/ThemisCentralSatelliteSupport.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, AuthorisationRequestItem, InformationUnitReference, LocationBoundary, NamedPolicy, PolicyRepositoryContent, Role, SignedPassport, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/central/identity/KeycloakAuthenticationLiveIT.java` | AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, FhirR4ResourceType, InformationUnitReference, InformationVocabulary, PolicyRepositoryContent, SignedPassport, Topic |
| `net/fhirfactory/harmonia/themis/central/identity/KeycloakLiveTestSupport.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, DecisionOutcome, InformationUnitReference, LocationBoundary, NamedPolicy, PolicyRepositoryContent, Role, SignedPassport, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/central/operation/CentralOperationalGateTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, InformationUnitReference, LocationBoundary, NamedPolicy, PolicyRepositoryContent, RepositoryRevision, Role, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/central/repository/PostgresHaTestSupport.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, LocationBoundary, NamedPolicy, PolicyRepositoryContent, RepositoryRevision, Role, SignedPassport, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/central/repository/RepositoryCommitFailurePlan.java` | PolicyRepositoryContent, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/central/repository/ThemisPostgresHaLiveIT.java` | AuthorisationRequest, AuthorisationRequestItem, InformationUnitReference, Passport, PolicyRepositoryContent, RepositoryRevision, SignedPassport, Topic |

## themis/themis-core/src/main (31)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/themis/core/adjudication/CompleteItemAdjudicator.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequestItem, DecisionOutcome, ReasonCode, SecurityContext, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/core/adjudication/PolicyAdjudicator.java` | AuthorisationDecision, AuthorisationProfileItem, AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, GroupedAuthorisationDecision, PolicyRepositoryContent, ReasonCode, RepositoryRevision, Role |
| `net/fhirfactory/harmonia/themis/core/adjudication/RequestValidator.java` | AuthorisationRequest, AuthorisationRequestItem, ReasonCode, Topic |
| `net/fhirfactory/harmonia/themis/core/adjudication/datatypes/ItemEvaluation.java` | DecisionOutcome, ReasonCode |
| `net/fhirfactory/harmonia/themis/core/adjudication/datatypes/RequestValidationResult.java` | ReasonCode |
| `net/fhirfactory/harmonia/themis/core/composition/RoleCompositionResolver.java` | AuthorisationProfile, AuthorisationProfileItem, PolicyRepositoryContent, Role |
| `net/fhirfactory/harmonia/themis/core/context/InMemoryAuthorisationContextRegistry.java` | Topic |
| `net/fhirfactory/harmonia/themis/core/context/RegisteredRequestContextFactsProvider.java` | AuthorisationRequestItem, Topic |
| `net/fhirfactory/harmonia/themis/core/distribution/SatelliteControlChannel.java` | RepositoryRevision, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/core/distribution/SatelliteControlMessage.java` | RepositoryRevision, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/core/distribution/factory/SatelliteControlMessageCodec.java` | RepositoryRevision, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/core/heartbeat/CentralAuthorityHeartbeat.java` | Passport, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/core/heartbeat/CentralHeartbeatSigner.java` | Passport |
| `net/fhirfactory/harmonia/themis/core/heartbeat/factory/CentralHeartbeatCodec.java` | Passport, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/core/management/CentralManagementMessage.java` | PolicyRepositoryContent, RepositoryRevision, SignedPassport, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/core/management/CentralManagementMessageCodec.java` | RepositoryRevision, SignedPassport, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/core/passport/PassportCurrency.java` | Passport |
| `net/fhirfactory/harmonia/themis/core/passport/PassportSigner.java` | Passport, SignedPassport |
| `net/fhirfactory/harmonia/themis/core/passport/PassportVerifier.java` | Passport, SignedPassport |
| `net/fhirfactory/harmonia/themis/core/passport/datatypes/PassportVerificationResult.java` | Passport |
| `net/fhirfactory/harmonia/themis/core/passport/factory/PassportCodec.java` | Passport |
| `net/fhirfactory/harmonia/themis/core/passport/valuesets/PassportCurrencyStatus.java` | Passport |
| `net/fhirfactory/harmonia/themis/core/passport/valuesets/PassportVerificationStatus.java` | Passport |
| `net/fhirfactory/harmonia/themis/core/repository/factory/PolicyRepositoryCodec.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, BoundaryKind, LocationBoundary, NamedPolicy, PolicyRepositoryContent, Role, RoleRetrievalScope, SecurityContext, TemporalBoundary, TopicMask |
| `net/fhirfactory/harmonia/themis/core/snapshot/CryptographicSnapshotVerifier.java` | PolicyRepositoryContent, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/core/snapshot/SnapshotSignaturePayload.java` | RepositoryRevision |
| `net/fhirfactory/harmonia/themis/core/snapshot/SnapshotSigner.java` | PolicyRepositoryContent, RepositoryRevision, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/core/snapshot/SnapshotVerifier.java` | PolicyRepositoryContent, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/core/validation/PolicyValidator.java` | AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, PolicyRepositoryContent, Role, SecurityContext |
| `net/fhirfactory/harmonia/themis/core/vocabulary/AuthorisationDictionaryGenerator.java` | AuthorisationRequest, AuthorisationRequestItem, FhirR4ResourceType, InformationUnitReference, InformationVocabulary, PolicyRepositoryContent, Topic, TopicEntry |
| `net/fhirfactory/harmonia/themis/core/vocabulary/InfrastructureOperationCatalogue.java` | AuthorisationRequest, AuthorisationRequestItem, Topic |

## themis/themis-core/src/test (10)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/themis/core/adjudication/PolicyAdjudicationPlanTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, InformationUnitReference, LocationBoundary, NamedPolicy, PolicyRepositoryContent, RepositoryRevision, Role, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/core/adjudication/ThemisPolicyCoreTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, InformationUnitReference, LocationBoundary, NamedPolicy, PolicyRepositoryContent, ReasonCode, RepositoryRevision, Role, RoleRetrievalScope, SecurityContext, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/core/adjudication/TrustedFactsPlanTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, GroupedAuthorisationDecision, InformationUnitReference, LocationBoundary, NamedPolicy, PolicyRepositoryContent, ReasonCode, RepositoryRevision, Role, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/core/context/RegisteredRequestContextFactsProviderTest.java` | AuthorisationRequestItem, InformationUnitReference, Topic |
| `net/fhirfactory/harmonia/themis/core/management/CentralManagementMessageCodecTest.java` | Passport, RepositoryRevision, SignedPassport, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/core/repository/factory/PolicyRepositoryCodecTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, LocationBoundary, NamedPolicy, PolicyRepositoryContent, Role, RoleRetrievalScope, TemporalBoundary, TopicMask |
| `net/fhirfactory/harmonia/themis/core/snapshot/CryptographicAuthorityTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, LocationBoundary, NamedPolicy, Passport, PolicyRepositoryContent, RepositoryRevision, Role, SignedPassport, SignedSnapshot, TemporalBoundary, TopicMask |
| `net/fhirfactory/harmonia/themis/core/vocabulary/AuthorisationDictionaryGeneratorTest.java` | AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, GroupedAuthorisationDecision, InformationUnitReference, PolicyRepositoryContent, RepositoryRevision, Topic |
| `net/fhirfactory/harmonia/themis/core/vocabulary/DictionaryRequestPlanTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, GroupedAuthorisationDecision, InformationUnitReference, LocationBoundary, PolicyRepositoryContent, RepositoryRevision, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/core/vocabulary/VocabularyPlanTest.java` | DecisionOutcome, PolicyRepositoryContent, RepositoryRevision |

## themis/themis-satellite/src/main (5)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/themis/satellite/SatelliteAgent.java` | AuthorisationRequest, GroupedAuthorisationDecision, SignedPassport, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/satellite/SatelliteLocalAuthoriser.java` | AuthorisationDecision, AuthorisationRequest, DecisionOutcome, GroupedAuthorisationDecision, ReasonCode, RepositoryRevision, RoleRetrievalScope, ScopedAuthorisationDecision, SignedPassport |
| `net/fhirfactory/harmonia/themis/satellite/authority/LocalPolicyAuthority.java` | PolicyRepositoryContent, RepositoryRevision |
| `net/fhirfactory/harmonia/themis/satellite/authority/SatelliteAuthorityState.java` | Passport, PolicyRepositoryContent, RepositoryRevision, SignedSnapshot |
| `net/fhirfactory/harmonia/themis/satellite/distribution/JGroupsSatelliteControlChannel.java` | RepositoryRevision |

## themis/themis-satellite/src/test (4)

| File below `java/` | Referenced types or package check |
|---|---|
| `net/fhirfactory/harmonia/themis/satellite/authority/RepresentativeGovernedHost.java` | AuthorisationRequest, GroupedAuthorisationDecision, SignedPassport |
| `net/fhirfactory/harmonia/themis/satellite/authority/RepresentativeGovernedHostTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, GroupedAuthorisationDecision, InformationUnitReference, LocationBoundary, NamedPolicy, PolicyRepositoryContent, ReasonCode, RepositoryRevision, Role, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/satellite/authority/SatelliteAuthorityPlanTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, DecisionOutcome, LocationBoundary, NamedPolicy, PolicyRepositoryContent, RepositoryRevision, Role, SignedSnapshot, TemporalBoundary, Topic, TopicMask |
| `net/fhirfactory/harmonia/themis/satellite/authority/SatelliteAuthorityStateTest.java` | AuthorisationConcern, AuthorisationPrivilege, AuthorisationProfile, AuthorisationProfileItem, AuthorisationProfileItemAdjudicationStrategy, AuthorisationRequest, AuthorisationRequestItem, DecisionOutcome, InformationUnitReference, LocationBoundary, NamedPolicy, Passport, PolicyRepositoryContent, ReasonCode, RepositoryRevision, Role, RoleRetrievalScope, ScopedAuthorisationDecision, SignedPassport, SignedSnapshot, TemporalBoundary, Topic, TopicMask |

