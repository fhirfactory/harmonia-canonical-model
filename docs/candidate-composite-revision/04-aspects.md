# 4 · DataConceptAspect

An Element, including a Relationship, may carry several simultaneous assertions. The candidate minimum is one governed Coding. The element carrying the aspect is its subject by default. A simple assertion requires no local key, evidence record or clock.

```java
public class DataConceptAspect {
    private final Coding meaning;
    private InternalReference context;
    private Period effective;
    private InternalReference evidence;

    public DataConceptAspect(Coding meaning) {
        this.meaning = Objects.requireNonNull(meaning);
    }

    public void setContext(InternalReference context) { this.context = context; }
    public void setEffective(Period effective) { this.effective = effective; }
    public void setEvidence(InternalReference evidence) { this.evidence = evidence; }
}
```

Illustrative construction methods only. The three optional fields start absent. Expose assertions in occurrence order through Element.aspects(), preserving separate claims even when codes coincide. Validate qualifications against the vocabulary for the intended use.

## Three uses of the same class

Assume the Coding values below come from pinned vocabularies. The caller supplies the local keys, period and exact core reference.

```java
// A report describes itself.
var report = new DataConceptAspect(reportCode);

// A request concerns a particular service in this root.
var request = new DataConceptAspect(requestCode);
request.setContext(new Local(serviceKey));

// Actor A covered a role during a specific shift.
var past = new DataConceptAspect(wasFulfilledCode);
past.setContext(new Local(assignmentKey));
past.setEffective(yesterdayShift);
past.setEvidence(new Snapshot(completionReportRevision));
```

A single context can identify a qualified Association or Assignment that already identifies the parties, role, site and mandate. Put the aspect on the relevant subject or relationship. Where the claimant describes another subject, retain that explicit subject in the cited claim. Preserve multiple sources, external References, assessment and assertion times on the supporting domain record when needed. A snapshot can cite that record without copying its contents. A Current lookup cannot substantiate past work. Reuse core information context for IU provenance and audit.

A governed vocabulary defines system, version, code, eligible subjects, required qualifications and allowed combinations. For example, a report classification may need only its meaning, while past fulfilment requires time and evidence. Preserve unknown source codes without asserting an interpretation. Use existing Topic naming where equivalent and retain the exact Coding. Definition, instance, request and report can use a vocabulary separate from fulfilment. No global enum is required.

## One authorised view at 10:00 on 13 December 2026 in Sydney

Illustrative role fulfilment vocabulary, with actor A as subject and each row anchored to a distinct role at clinic O. Times below are local with offset +11:00. All four claims coexist on A. Each context cites its own relationship in the applicable PractitionerRole arrangement. Adding a historical claim does not replace a current one.

| Candidate code | Role and relationship context | Effective scope and evidence | Limit |
|---|---|---|---|
| CAN_BE_FULFILLED | A eligible for sonography, qualification association Q | December, credentials assessment snapshot 6 | No site access grant or roster |
| SHOULD_BE_FULFILLED | A allocated to evening intake, planned Assignment R | Today 17:00–20:00, roster snapshot 9 | No attendance |
| IS_BEING_FULFILLED | A performing triage, Assignment T with observed activity | Observed at 09:58, explicitly confirmed through 10:00 by activity report 3 | No claim beyond observation scope |
| WAS_FULFILLED | A covered reception, historical Assignment H | Yesterday 08:00–12:00, signed completion report 2 received today | No inference of present work |

Period describes validity. Preserve precision, offset, open bounds and boundary semantics under the governing type. When supplied, the assessment time identifies the instant being evaluated and the assertion time records when the source made the statement. Neither is IU receipt time or Managed Revision. Require time support for current and past assertions. A missing end cannot establish continued performance. An expired roster cannot generate a historical performance claim. A later report can support a new historical assertion while the earlier as-of view remains reproducible. Contradictory claims retain their bases for Ergon adjudication. Absence means unknown unless the contract specifies otherwise.

## Reuse across concepts

| Subject | Independent assertions and prohibited inference |
|---|---|
| Encounter | Planned participation may coexist with observed arrival. An active encounter alone cannot establish which clinician is working. |
| CarePlan | Intended therapy and a historical session can coexist. Link each to the relevant activity and evidence without promoting the plan to completed. |
| ServiceRequest | A proposal, authorised order in the source domain and observed delivery have distinct bases. Preserve intent and doNotPerform. Never derive a positive expectation from a prohibition. |
| HealthcareService | A service offer and eligibility window support potential provision. A booked slot may support expectation, with delivery requiring separate evidence. |
| Resource allocation | Pump suitability, reservation for ward W, observed use and prior return refer to different scope and periods. Link the specific asset, beneficiary and allocation terms. Availability alone cannot allocate it. |

Use domain-specific terms where fulfilment does not fit. A general service capability is insufficient evidence for a named practitioner's eligibility. Native clinical and administrative states, IU lifecycle and Themis decisions remain independent. HCIM records evidence. Ponos, Praxis and Ergons retain execution.
