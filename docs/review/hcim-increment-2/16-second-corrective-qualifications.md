# Outstanding qualifications and downstream obligations

None of the following blocks Increment 2 under the [previous reconsideration criteria](11-corrective-recommendation.md). Ownership is proposed for Architect disposition.

| Qualification | Remaining behaviour and risk | Owner and required action |
|---|---|---|
| per-1 · documented local policy | Two date-only bounds use earliest and latest calendar dates. 14 Dec through 13 Dec fails even though global timezone envelopes can overlap. Mixed bounds use +14:00 and −12:00. A possible overlap cannot establish chronology in the actual source zone. | Architect to affirm the calendar policy. Intake and profile validation must apply known source timezone rules and preserve original input for policy conflicts. |
| Leap-second calendar | The model orders and retains second 60. Even 2024-01-01T12:34:60Z constructs. An invented leap could be mistaken for a real event. | Temporal validation owner to check offset-adjusted UTC events against an authoritative leap history before relying on elapsed time or civil validity. Define treatment of unknown future events. |
| ref-1 · contextual membership | A standalone Reference preserves unresolved `#id` and `#`. A missing target or illegal root back-reference may therefore reach the enclosing object. | Enclosing-resource validator to require named membership in %rootResource.contained.id and allow bare `#` only where %resource differs from %rootResource. Check applicable target profiles before use. |

## Why partial per-1 is acceptable

For date-only inputs the original finding required rejection of reversed calendar days. This remains a deliberate restriction on intake. If sources require independently zoned date-only endpoints, that policy can refuse their representation and must be revisited before admitting such sources. Within the agreed policy, the earlier loss of valid, explicitly offset leap bounds is resolved. No supplied timezone or fractional precision is removed by comparison.

For mixed bounds, year 2024 begins at 2023-12-31T10:00:00Z under the lower envelope. An end one nanosecond earlier fails. February 2024 as an end admits 1 March 11:59:59.999999999Z and excludes noon. These are comparison limits only. No timezone is attached to a stored partial date. An actual leap schedule and resource membership both require information beyond a standalone datatype.

## Continuing obligations

* The Architect and CIM consumers must account for the [Period migration](15-second-corrective-tests.md#compatibility) and extended Coding record shape. Recompile and adapt typed callers. Use lexical bounds where spelling matters.
* Intake and profile owners retain the [earlier validation obligations](10-qualifications.md) for string and decimal constraints, over-nine-digit fractions, modifier handling, metadata consistency and release context. Clinical validators must check denominator suitability. The positiveInt lexical issue is closed.
* The Architect and terminology owners retain Aspect vocabulary governance and clinical fixture qualification. Increment 1 F01–F05 keep their [existing dispositions](../hcim-increment-1/06-acceptance-closure.md). Semantic validation remains responsible for relationship qualification and historical binding.
