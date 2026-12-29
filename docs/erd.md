# ERD

## Entity Relationship Diagram

```mermaid
flowchart TD
  USER[USER]
  TODO[TODO]
  SUBTASK[SUBTASK]

  OWNS{OWNS}
  CONTAINS{CONTAINS}

  USER --- OWNS
  OWNS --- |N| TODO
  TODO --- CONTAINS
  CONTAINS --- |N| SUBTASK

  U1(["<u>user_id</u>"])
  U2(["username"])
  U3(["password"])

  T1(["<u>todo_id</u>"])
  T2(["title"])
  T3(["notes"])

  S1(["<u>todo_id</u>"])
  S2(["<u>id</u>"])
  S3(["title"])
  S4(["notes"])

  USER --- U1
  USER --- U2
  USER --- U3

  TODO --- T1
  TODO --- T2
  TODO --- T3

  SUBTASK --- S1
  SUBTASK --- S2
  SUBTASK --- S3
  SUBTASK --- S4
```

## Relationship Explanation
- USER - OWNS - TODO: a single User can own many (N) Todos
- TODO - HAS - SUBTASK: a single Todo can have many (N) Subtasks
