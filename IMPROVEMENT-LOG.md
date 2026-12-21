# Improvement log

## Local process notes

- Check the test provider and executed test count when verifying Maven test commands.

## Parked observations

| First seen | Times | Observation | What it would change |
|---|---|---|---|

## Change log

| Date | Observation | File changed | Why |
|---|---|---|---|
| 2026-12-21 | A targeted Maven invocation compiled with JDK 21 but ran zero TestNG tests. | `AGENTS.md` | Avoid treating a successful command with no executed tests as validation. |
