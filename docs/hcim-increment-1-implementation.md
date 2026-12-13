# HCIM Increment 1 implementation notes

This document records the deliberately small implementation choices for the
standalone HCIM structural foundation. It does not authorise or describe later
increments.

## Structural model

- `Element` owns local identifier, internal-reference and aspect occurrences;
  subclasses contribute ordinary contained fields and reference fields through
  protected collection hooks.
- Containment is traversed iteratively in declared depth-first pre-order. An
  identity repeated on the active path is a containment cycle; an identity
  already completed is shared containment. A detached element has no mutable
  parent and can be inspected under separate roots.
- Local identifiers are exact `(scope, qualifier, value)` tuples, unique in the
  inspected root. `findLocal` searches only its receiver's contained subtree.
  Validation rejects unresolved local references; resolution does not follow
  `Snapshot` or `Current` and performs no I/O.
- `Snapshot` retains the supplied exact `InformationUnitReference`; `Current`
  retains its exact anchor. Neither causes retrieval or changes existing core
  identity/version semantics.
- ArchiMate hierarchy declarations follow the accepted candidate's layer tree,
  with `ValueStream`, `Grouping` and `archimate.Location` included. Healthcare
  production composites, specialised `DataObject` records and Junction remain
  excluded.

## Qualifications and validation boundary

- `DataConceptAspect` is an occurrence-based assertion with required `Coding`
  meaning and optional local/external context, evidence, effective period,
  assertion time and assessment time. Repeated meanings are retained in list
  order; the model does not supply a universal vocabulary.
- Relationship source and target are required `InternalReference` values.
  Roles, meaning and effective period are optional because endpoint-kind,
  direction, cardinality, temporal compatibility, evidence sufficiency and
  vocabulary rules require domain-specific contracts outside this foundation.
  Association is undirected by default and can explicitly be directed.
- `Period` uses optional `OffsetDateTime` bounds and rejects reversed bounds.
  FHIR partial precision and richer boundary semantics are deferred.
- The four fulfilment codes in tests are examples of governed vocabulary
  values, not an enum or an implementation of authorisation, workflow, business
  truth, provenance or IU lifecycle.

## Source and verification note

The accepted candidate's hierarchy and readiness documents record a comparison
of 76 EIS direct-subclass declarations and abstract flags. The EIS Java source
tree referenced by those documents is not present in this repository, so the
implementation and hierarchy tests are checked against the accepted retained
candidate documentation; this is not a new independent source comparison.