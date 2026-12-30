# ERD

## Data Base Schema
Below shows the schema of the database of our to do application. Each User has a user_id, username, and password. Every User owns a list of Todos that they created and can alter (CRUD functionality). Each Todo has a user_id, todo_id, title, notes, an isCompleted boolean, and contains a list of Subtasks. Each Subtask contains similar information to a Todo: a user_id, todo_id, todo_id, a subtask_id, title, notes, and an isCompleted boolean.

## Entity Relationship Diagram

```mermaid
erDiagram
  USER ||--o{ TODO: OWNS
  TODO ||--o{ SUBTASK: CONTAINS
  

  USER{
    int user_id
    string username
    string password
  }

  TODO {
    int user_id
    int todo_id
    string title
    string notes
    boolean isCompleted
  }

  SUBTASK {
    int user_id
    int todo_id
    int subtask_id
    string title
    string notes
    boolean isCompleted
  }

```

## Relationship Explanation
- USER - OWNS - TODO: a single User can own many (N) Todos. It is a one to many relationship for the User; it is a many to one relationship for the Todos.
- TODO - HAS - SUBTASK: a single Todo can have many (N) Subtasks. It is a one to many relationship for the Todo; it is a many to one relationship for the Subtask.
