# Recommended Corrections

[Review report](README.md) · [Decision dispositions](06-decision-register.md)

These are proposed criteria for the next candidate discussion. They require no implementation, architecture amendment or migration. An explicit exclusion is a defensible answer when the excluded capability is not required by an applicable contract.

## Resolve before accepting the affected claims

| Priority and decisions | Smallest correction | Evidence the Solution Architect can inspect |
|---|---|---|
| 1 · D09 | State what internal consumers can safely conclude, independently of output fidelity. Name the exact contract, operation and purpose. | A result of “below 5” remains distinguishable from 5 even when both originals replay. An unknown modifier prevents affected interpretation. |
| 2 · D02, D07, D09 | Limit each replay promise to defined bytes, custody, availability and time. For edits state correspondence, group completeness, authority, change intent and stale-baseline handling. | With the source withdrawn, distinguish reference preservation from unavailable document replay. With a reordered panel, locate the right comment or refuse. With two registers, reject untargeted write-back. |
| 3 · D08, D10 | Define when two codings may be treated as the same and which release evidence survives. Preserve grouping where release shapes differ. | Changing code meaning without changing the Topic path does not silently match. Two Encounter classes remain distinguishable. R4 Patient permission cannot grant R5 access by name. |
| 4 · D05–D07, D12 | Distinguish assertion, verified link and unresolved report. Make duty capacity and mandate explicit for the claimed responsibility use case. | Keep disputed pump labels separate. Identify who owes attendance and who remains accountable during handover. Reproduce both historical answers with the observer named. |
| 5 · D01, D02, D04 | State where type and authorisation context are required. Keep shared semantic inspection independent of attached lifecycle state. | A pump record cannot satisfy a physical equipment operation by classification alone. A C-only caller sees no L-derived evidence through navigation or labels. |

## Leave room for architectural judgment

The Solution Architect should decide which contracts require exact replay, which internal uses must work without source access, who can authorise a conflict resolution, and which mandates require exclusive coverage. The standards do not supply those local decisions. For each unsupported operation, specify whether the correct outcome is opaque custody, partial interpretation with explicit limitations, or refusal.

**Optional improvements.** For heavily used concepts document the standard definition, supported subset and one example of an unsafe inference together. This helps humans and agents distinguish an HCIM promise from a familiar name. Defer a universal superclass, exhaustive native catalogue, new Responsibility type or exact extension count until a concrete consumer justifies each.

**Separate integration decision.** Preserve D03 reconciliation and D11 isolation. Require the [compatibility evidence](02-architecture-boundaries.md) before changing providers or existing contracts. Absence of a migration trial does not prevent discussion of a revised semantic candidate.

Stop for Solution Architect review.
