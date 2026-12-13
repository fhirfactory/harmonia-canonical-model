# Decision register for Solution Architect review

[Candidate architecture](hcim-candidate-architecture.md) · All recommendations pending. Ordering expresses review dependencies only.

**Fixed investigation constraints.** Preserve the JAR and Calliope behavior. Keep Harmonia read-only. Retain Naming, IU, Themis, Outcome and workflow boundaries. Accepted authority and implementation evidence are distinguished in the [source register](continuum-sources.md) and [initial analysis](hcim-initial-analysis.md). No proposal below changes standing.

| ID | Alternatives and recommendation | Question or evidence for authority |
|---|---|---|
| D01 | Common managed superclass versus minimal [Element](hcim-class-model.md). Prefer kind and optional label with scoped identity. | Approve entity, record, assertion and arrangement distinctions. Which keys may be reused or merged by each authority? |
| D02 | One IU per fact versus independent custody when governance differs. Prefer the latter with governed derivatives in new IUs. | Confirm composite disclosure, source retention and evidence granularity with IU and security owners under [I and T](hcim-iu-boundary.md). |
| D03 | Adopt software layout universally or preserve scoped allocations. Preserve pending reconciliation. | Refer IU designation, cache and Active Generation placement, Managed Revision type and schema version evidence separately to architecture and software owners under S011 DR-8. |
| D04 | EIS-style layer hierarchy versus optional typed views. Prefer [Alignment](hcim-archimate.md). | Confirm classification families, multiple perspectives, ArchiMate 3.2 endpoint and derivation rules. Is formal model exchange needed? |
| D05 | Embedded pointers versus [attributed relationships](hcim-relationships.md). Use assertions where authority, time, evidence or change matters. | Approve continuity keys, tombstone eligibility, knowledge cutoffs, unknown periods, version selection and per-purpose validation. Reconstruct scenario B. |
| D06 | Assignment plus Serving, qualified Association or distinct Responsibility. Trial the qualified Association conceptually. | Does scenario C require independent duty constraints, delegation or exclusivity beyond profiles? Determine the mandate owner. Responsibility remains unapproved. |
| D07 | Literal-only pointer versus [multi-identifier Reference](hcim-datatypes.md). Prefer scoped identifiers and optional interface, preserving native exceptions. | Approve scheme registry, local scopes, versioned keys, ambiguity handling and export selection when only one identifier fits. |
| D08 | Collapse coding variants versus preserve native occurrences and project unique Topic values. Prefer preservation. | Confirm stored versus effective authority in equality, release collision handling and who governs mappings. Naming owner must resolve absent Topic.getShortName before literal delegation. |
| D09 | Universal entity bijection versus one [native view per R5 resource](hcim-fhir-r5.md). Prefer views and conditional domain projections. | Select applicable profiles, interaction versions, extension support, inverse rules, validation owner and acceptable loss. Require scenario A plus Bundle, Basic, Parameters and signed content cases. |
| D10 | Shared R4/R5 vocabulary versus separate versioned releases. Preserve R4 and govern new bindings explicitly. | Confirm terminology and Themis policy ownership. Require distinct Patient decisions and generated source compatibility. |
| D11 | Implicit artifact substitution versus [reviewed integration](hcim-compatibility.md). Retain standalone separation. | Identify supported APIs, external consumers, retained encodings, adjacent releases and signed history obligations before any migration. |
| D12 | Infer authority from proximity or work state versus independent evidence. Require explicit qualified bindings. | Validate Twin context, authority transfer, late outcomes and disclosure with operational owners in [scenario C](hcim-scenarios.md). |

## Recommended review sequence

1. **Boundaries and identity** — D01–03. Settle which facts must be independently addressable and which issues remain separate Continuum matters.
2. **Associations and roles** — D04–07 and D12. Walk through the backdated duty change and Twin handover with directory, clinical and operations owners.
3. **Exchange and coding** — D08–10. Review representative native inputs, unsupported modifiers and loss criteria with terminology, interoperability and policy owners.
4. **Compatibility** — D11 with Themis, Echo, IU and release owners. Decide what evidence would justify a later integration proposal.

**Stop for Solution Architect review.** No implementation, migration, roadmap change or architectural amendment is authorised by this register.
