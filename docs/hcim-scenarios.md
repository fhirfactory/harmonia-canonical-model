# Candidate validation scenarios

[Candidate architecture](hcim-candidate-architecture.md) · Worked reasoning with fictitious keys and UTC times. These are expected results for review, without implementation or test execution.

## A · Community centre to regional hospital

**Question** — Can the hospital present two measurements and still return what the clinic actually sent? R1–5, R8–11, AX-03, AX-07.

1. Centre C supplies a native R5 Observation/o8, meta.versionId 4, under a declared exchange profile. Identifier C-lab/008, subject Patient/23 relative to C, final status, effective 08:00, issued 08:12, LOINC 718-7, quantity 13.20 g/dL (UCUM), performer and a permitted local extension identifying analyser mode. Retain text, extension definition, profile version, source base and native reference. Assume the receiver understands applicable modifiers. Preserve this source in IU U1 if taken into custody.
2. A separate laboratory L supplies a native non-FHIR result L/99 at 08:05, code HB-local in release 6, 130 g/L, specimen method unspecified. L owns its assertion. The hospital owns its interpretation. No forced FHIR staging. The centre and hospital have independent patient registers. The same number 23 at the hospital is insufficient. Resolve C's patient key and L's local identifier through authorised crosswalk assertions to hospital H/84. If either match is ambiguous, withhold that join. Do not manufacture a shared patient.
3. Hypothetical map M3 retains both source paths and terminology releases. Convert C's value to 132.0 g/L for comparison using factor 10 and preserve the input scale. Map L's code only to a broader haemoglobin category pending sample confirmation. Keep both times and results. No averaging, deduplication or implied coding equivalence. Store a governed longitudinal derivative as U3 with its own authority and provenance to U1 and the versioned L source, including M3 and match evidence.
4. Themis checks the actual revisions and applicable security facts for the operation. The host presents an authorised clinician two separately labelled results with the method uncertainty. A user allowed C alone gets only a permitted projection without L identifiers, counts or inferred flags. Denial or uncertain facts prevent disclosure.

**Expected checks.** An unchanged authorised C round trip restores 13.20, original code, patient path, extension and profile semantics. A normalised summary alone loses original scale and analyser detail. L's missing method cannot be recovered and an exact LOINC equivalent cannot be asserted. Withhold an export requiring that precision. Unknown modifier meaning blocks interpretation of the affected source. R4 Patient policy remains R4.

## B · One practitioner, two organisations

**Question** — Who could cover a duty on 10 June, and what did each organisation know? R2–4, R7–9, HistoricalAssociationInterpretability.

* A and B independently assert memberships A/M1 and B/M8 for directory records A/17 and B/56. A qualified link supported by registration authority R/92 relates both to the same practitioner. Registration as a nurse is professional evidence. A appoints the practitioner to ward lead and B to outreach nurse. Neither appointment assigns a Themis policy Role.
* A/M1 runs from 1 January 2026 until further notice. B/M8 covers 1 May through 31 August. Both cite their own mandates. A's roster places A/17 on ward lead duty on 10 June [08:00,16:00). B's independent shift is [17:00,21:00). B also cites external supervisor X/4. That directory is unavailable. The supervisor link is UNRESOLVED. The separately verified membership remains VALID.
* A states in S1 that ward lead carries escalation duty D1. On 12 June A records S2 ending D1 and opening D2 for site manager effective 10 June at noon. Retain the original statement and mandate, successor link, effective boundary and recorded evidence. The incumbent's ward role continues. B has made no such change.

| Effective query | Knowledge cutoff | Expected authorised answer |
|---|---|---|
| 10 June 13:00 | 11 June | Under S1 ward lead, roster A/17. Label as then known. |
| 10 June 11:59 | 13 June | Ward lead under corrected interval. |
| 10 June 12:00 | 13 June | Site manager. Require separate roster evidence for the individual. |
| 10 June 16:00 | 13 June | A/17 shift ended. No B duty until 17:00. |
| 10 June 18:00 | 13 June | B outreach duty if visible. Supervisor still unverified. |

**Expected checks.** An authorised cross-site reviewer can see both attributed schedules. A-only users cannot infer B's membership from hidden references. Corrections cannot overwrite B's statements. If the registration match is withdrawn preserve the earlier basis and re-evaluate current joins. A later tombstone can support past identity, never present eligibility. A roster end before its start is INVALID irrespective of directory availability.

## C · Pump maintenance and Digital Twin

**Question** — What supports a repair request and what survives a change of fulfiller? R5–9, AX-08/16, TwinReferentDistinction, ReferentAssociationStable.

| Time | Semantic evidence | External work and authority |
|---|---|---|
| 08:00 | Register A binds pump 71 to manufacturer serial M/901 and native Device/39 history v7. Ward record PA2 associates it with patient H/84 for a documented interval. Location assertion L1 names bay 3. | Ward controls patient association. Asset office controls identity. Twin T7 refers to pump 71 for maintenance. A separate telemetry Twin has a different context. |
| 08:12 | Practitioner P reports a service indicator and cites the scanned tag. Sensor S places the tag near bay 3 with time and uncertainty. | Proximity corroborates L1. Neither shared room nor proximity establishes PA2, operator identity or responsibility. A conflicting bay 4 reading remains separate evidence for review. |
| 08:14 | Cite the [six duty allocations](hcim-relationships.md), maintenance definition v4, fault triage v2 and the currently available booking service via its ApplicationInterface. | Host checks authority and clinical context before initiation. Clinical staff retain operational decisions. Engineering receives only the authorised asset and fault context. |
| 08:16 | Record request W1 citing the report and exact input IU reference (versioned concept, U8, revision 3). Associate W1 with T7 and pump 71 separately. | Workflow initiates work, correlates its operational references and delegates W2 to technician J under engineering duty D4. No automatic conversion to Pragma or FHIR Task. |
| 08:25 | A further alarm arrives while W2 is outstanding. Preserve its own source time and evidence. | Twin coordination orders local activity, accepts the independent stimulus and reconciles later responses. Timeout leaves acceptance uncertain. No inferred completion or duplicate dispatch. |
| 09:00 | Shift changes to K. Retain J's partial report, end J's fulfilment association and cite successor W3 delegated to K by the workflow. | D4 remains with engineering. Confirm transfer, reconcile any late W2 response and keep T7 bound to the same pump. A replacement pump needs a distinct referent association. |
| 10:00 | K supplies inspection report R6, binary standing and outcome reference O3 against W3. | Workflow reconciles W1, W2 and W3 before reporting completion. A separate authorised assessment governs return to service. Repair completion does not close PA2 implicitly. |

**Expected checks.** At 08:30 an authorised historian sees J's delegation and pending evidence, at 09:30 K's transfer, at 10:00 the report with provenance. A late message retains both event and knowledge time. Unknown outcome stays uncertain. A contractor may see repair evidence without the patient link. No authority follows from the Twin, interface, capability or location. The semantic record explains progression without executing it.
