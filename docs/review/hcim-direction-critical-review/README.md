# HCIM independent critical review

**Recommendation to the Solution Architect · Continue the direction and withhold acceptance of the current candidate.** The separation of responsibilities is defensible. The strongest unresolved issue is that Harmonia could reproduce a source perfectly while making a clinically wrong decision from its canonical interpretation. Approve specific semantic and fidelity claims only when the counterexamples below have explicit answers.

This assessment challenges the clarified direction and the local [candidate](../../hcim-candidate-architecture.md) independently. It records recommendations only. Architectural decisions remain with the Solution Architect.

## Principal strengths

- Governed Transform-Models are the right place for contract-specific inverses, grouping, native forms and accepted loss. This keeps a vendor's representation choices out of unrelated clinical objects and is consistent with AX-02.
- FHIR offers meaningful reusable structures for observations, quantities and references. ArchiMate distinguishes roles, behaviour, services and physical assets. Together they reduce vocabulary invention. Their usefulness does not establish a percentage of coverage.
- Separating IU custody, subject identity and runtime authority is consistent with the conceptual IU and AX-07. The candidate already protects several important distinctions, including historical corrections, unresolved endpoints and independent Twin identity. Preserve them.
- Familiar APIs can benefit people and agents when a familiar name carries predictable constraints. Whether these APIs improve actual usability remains untested.

## Findings and significance

These are review judgments. A conditional contradiction describes an outcome to exclude, not a claim that the proposed architecture already mandates it.

| ID | Assumption challenged and observed or predicted failure | Disposition and minimum correction |
|---|---|---|
| [F1](03-transformation-and-fidelity.md) | An inverse proves correctness. A replayable result can lose its less-than comparator internally. | **Acceptance blocker.** Separately specify forward meaning, prohibited conclusions and each output obligation. Collapsing clinically significant states would contradict AX-14. |
| [F2](03-transformation-and-fidelity.md) | A mapping and the original determine reconstruction. An external-only source may disappear. An edit to a merged address has no unique target. | **Acceptance blocker for unconditional guarantees.** Bound replay by lawful availability and require an authorised update target or refusal. |
| [F3](04-fhir-archimate-modelling.md) | Resource and layer coverage imply semantic sufficiency. Identical pump and service descriptions can conceal different obligations. | **Evidence gap.** Retain the standards as a starting point. Test required questions and count governed departures before asserting few extensions. |
| [F4](04-fhir-archimate-modelling.md) | Unique Topic values can safely drive interpretation. Changed meanings can share a version-insensitive path. | **Acceptance blocker for shared coding rules.** Define use-specific comparison and preserve material release and occurrence distinctions. |
| [F5](02-architecture-boundaries.md) | A rich parent always simplifies use. The same result can appear in two managed contexts. | **Engineering choice.** Permit pure helpers. Exclude implicit current authority, mutable parentage and hidden resolution. |
| [F6](02-architecture-boundaries.md) | A mapping group can stand in for custody. A restricted source leaks through an aggregate flag. | **Boundary condition.** Preserve governed IU scope and authorised derivation. Competing IU identity or bypassed enforcement would contradict established architecture. |
| [F7](02-architecture-boundaries.md) | Shared vocabulary or successful compilation assures compatibility. Signed bytes, durable policies and exact-version decisions can still change. | **Integration blocker only.** Keep the baseline isolated pending explicit compatibility evidence. |
| [F8](05-identity-and-relationships.md) | Several target keys establish co-reference. A stale label and a serial can identify different pumps. | **Acceptance condition for joins.** Separate reported keys, scoped references and validated matches. |
| [F9](05-identity-and-relationships.md) | One accountable party captures operational responsibility. Different vendors may owe attendance under otherwise identical facts. | **Reopen D06 before accepting the scenario.** Distinguish performance, retained accountability and scoped delegation. Leave the type choice open. |

## Evidence and limits

**Directly inspected.** The canonical repository was on `feature/hcim-candidate-model` at `7fb8b9492b1f0585b4e36239b846cbfe775a32d4`. The ten candidate Markdown files were already untracked. The commit alone therefore does not reproduce the review inputs. The adjacent Harmonia repository was read at `a8a4436a83f05727d61859a57ed8a4223dc03f69`. Code locations and observed behaviours are cited in the individual assessments. The [Continuum register](../../continuum-sources.md) supplies full paths and standing for the following inspected records under `enterprise-architecture/continuum/`.

| Source and ID prefix | Evidence used |
|---|---|
| Canonical AX-02 eee8c378 and accepted CST-EXT-003 cad6d413 | Applicable external contracts govern exchange. Harmonia may augment information internally and keeps operational semantics private. |
| Canonical AX-06 952c3b61 and AX-07 5de2ae2c | Authority and credibility require explicit treatment. Themis owns security policy evaluation. |
| Canonical AX-14 d3fc6025 and AX-15 ef8abbae | Preserve material distinctions and uncertain operational outcomes. |
| Established Information Unit BusinessObject 10284034 | One governed unit, distinct represented identity and authoritative persisted revision. Downstream layout remains open. |
| Accepted Twin capabilities 3eeeccee and 7a97e45e | Preserve referent association separately from fulfiller and reconcile delegated work across independent stimuli. Implementation satisfaction is unverified. |

**Interpretation and limits.** Historical R5 material and pending architecture increments are not used as mandates. External standard links identify the applicable definitions for review. They were not independently retrieved in this pass. No formal ArchiMate endpoint, derivation or exchange conformance is asserted. The counterexamples are analytical, except for the four small Python checks in the fidelity assessment. No Java tests, FHIR validator, live transformation, migration or signature replay was run. The scenarios establish failure possibilities, not production defect rates.

## Review package

1. Independent Review Report (this document)
2. [Architecture Boundary Assessment](02-architecture-boundaries.md)
3. [Transformation and Fidelity Challenge](03-transformation-and-fidelity.md)
4. [FHIR/ArchiMate Modelling Assessment](04-fhir-archimate-modelling.md)
5. [Identity and Relationship Assessment](05-identity-and-relationships.md)
6. [Decision Register Review, D01–D12](06-decision-register.md)
7. [Recommended Corrections and acceptance examples](07-recommended-corrections.md)

**Stop for Solution Architect review.** No design change or implementation is authorised by this assessment.
