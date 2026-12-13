# 9 · Implementation readiness

[Architecture](README.md) · [Decisions](07-decisions.md)

**Ready for candidate review.** The hierarchy and pure mechanics are sufficiently specified for a bounded first increment after authorisation. Full R5 support, durable binding and consumer substitution are unproven. The following sequence is a proposal for later consideration, independent of the software roadmap.

| Order | Future increment | Exit evidence |
|---|---|---|
| 1 | Establish the additive cim package, EIS abstract bases and concrete branches, local identifiers, references and aspects. | Parent inventory matches [1](01-hierarchy.md). Validate detached reuse, duplicate and out-of-scope keys, containment cycles, link cycles and deterministic traversal. Existing core API and tests unchanged. |
| 2 | Add the [datatype subset](03-datatypes.md) for a lab Observation and directory actors. Publish exact profiles and vocabulary bindings. | Validate required primitive codes, partial dates, choices, precision, repeat groups, extensions and R4/R5 discrimination against pinned definitions. Confirm short-name decision. |
| 3 | Add [first-class edges and duties](04-relationships.md) for one device and one service. | Demonstrate endpoint restrictions, C/C2 performer difference, retained oversight, shift transfer, observer history and disputed identities without executing work. |
| 4 | Specify a portable representation and exercise a mixed-root mapping with the IU owners. | Prove schema release correspondence, exact revision binding, authorised snapshots, provenance, partial-write recovery and output cardinality. Resolve applicable D03 dependencies before durable use. |
| 5 | Qualify one ingress and one independently selected egress contract with Pylai owners. | Reproduce [assurance evidence](06-assurance.md), including negative mutations, withheld results and unavailable originals. Admit further profiles only on equivalent evidence. |
| 6 | Consider any consumer integration separately. | Complete [compatibility gates](08-compatibility.md), agree migration and rollback, obtain separate Themis and integration authorisation. |

## Review focus

1. Confirm the corrected resource placements and the distinction between an ArchiMate DataObject and an arbitrary represented root. Verify that profiles needing a human actor can establish that fact.
2. Confirm the duty fields and mandate scope with a domain owner. The example assumes job delegation leaves accountability in place.
3. Confirm omission of the short-name convenience and the anchored Current convention. Demonstrate real revision availability before promising independently managed cyclic references.
4. Select the first preservation contract and its actual custody window. The laboratory example supplies test criteria only.

No Java, runtime, Maven, Continuum or roadmap changes are proposed for execution in this assignment. Stop for Solution Architect review.
