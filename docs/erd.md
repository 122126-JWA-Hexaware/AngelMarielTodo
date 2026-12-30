# ERD

## Database Schema
Below shows the schema of the database of our todo application. There are 3 data entities we will use: User, Todo, and Subtask. Below are the listed attributes of each entity.  
- Each User has a userId, username, and password. Every User owns a list of Todos that they created and can alter (CRUD functionality).
- Each Todo has a userId, todoId, title, notes, an isCompleted boolean, and contains a list of Subtasks.
- Each Subtask contains similar information to a Todo: a userId, todoId, todoId, a subtaskId, title, notes, and an isCompleted boolean.

## Entity Relationship Diagram

```mermaid
erDiagram
  USER ||--o{ TODO: OWNS
  TODO ||--o{ SUBTASK: CONTAINS
  

  USER{
    int userId
    string username
    string password
  }

  TODO {
    int userId
    int todoId
    string title
    string notes
    boolean isCompleted
  }

  SUBTASK {
    int userId
    int todoId
    int subtaskId
    string title
    string notes
    boolean isCompleted
  }

```

## Relationship Explanation
- USER - OWNS - TODO: a single User can own many (N) Todos. It is a one to many relationship for the User; it is a many to one relationship for the Todos.
- TODO - HAS - SUBTASK: a single Todo can have many (N) Subtasks. It is a one to many relationship for the Todo; it is a many to one relationship for the Subtask.
