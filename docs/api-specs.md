# API Specifications
API Specification: A list of endpoints (e.g., POST /api/auth/register, GET /api/todos) including expected payloads.
# Todo List API Spec

> **Note:** All `/api/todos` endpoints require a Bearer JWT in the `Authorization` header:  
> `Authorization: Bearer <jwt>`

---

## Auth

### `POST /api/auth/register`
Register a new user.

- **Request body:**
  ```json
  { "username": "rainFrog", "password": "secretPassword123" }
  ```
- **Response `201 Created`:**
  ```json
  {
    "user_id": 1,
    "username": "rainFrog",
    "token": "<jwt>"
  }
  ```
- **Error responses:**
  - `400 Bad Request` — missing/invalid username or password
  - `409 Conflict` — username already taken

### `POST /api/auth/login`
Authenticate an existing user.

- **Request body:**
  ```json
  { "username": "rainFrog", "password": "myPassword123" }
  ```
- **Response `200 OK`:**
  ```json
  {
    "user_id": 1,
    "username": "rainFrog",
    "token": "<jwt>"
  }
  ```
- **Error responses:**
  - `400 Bad Request` — missing username or password
  - `401 Unauthorized` — invalid username or password

---

## Todos

### `POST /api/todos`
Create a new todo.

- **Auth:** Bearer JWT required
- **Request body:**
  ```json
  { "title": "Pick up groceries" }
  ```
  ```json
  { "title": "Pick up groceries", "notes": "Milk, eggs, and bread" }
  ```
- **Response `201 Created`:**
  ```json
  {
    "todo_id": 12,
    "title": "Pick up groceries",
    "notes": "Milk, eggs, and bread",
    "is_completed": false,
    "subtasks": []
  }
  ```
- **Error responses:**
  - `400 Bad Request` — missing/empty title or invalid field types
  - `401 Unauthorized` — missing or invalid token

### `GET /api/todos`
Retrieve all todos for the authenticated user.

- **Auth:** Bearer JWT required
- **Request body:** None
- **Response `200 OK`:**
  ```json
  [
    {
      "todo_id": 1,
      "title": "Learn JavaScript",
      "notes": "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",
      "is_completed": false,
      "subtasks": [
        {
          "title": "Understand Async calls",
          "notes": "Lorem ipsum",
          "todo_id": 1,
          "subtask_id": 1,
          "is_completed": false
        },
        {
          "title": "Understand DOM manipulation",
          "notes": "Lorem ipsum",
          "todo_id": 1,
          "subtask_id": 2,
          "is_completed": true
        }
      ]
    }
  ]
  ```
- **Error responses:**
  - `401 Unauthorized` — missing or invalid token

### `GET /api/todos/{todo_id}`
Retrieve a specific todo by ID.

- **Auth:** Bearer JWT required
- **Request body:** None
- **Response `200 OK`:**
  ```json
  {
    "todo_id": 1,
    "title": "Learn JavaScript",
    "notes": "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",
    "is_completed": false,
    "subtasks": [
      {
        "title": "Understand Async calls",
        "notes": "Lorem ipsum",
        "todo_id": 1,
        "subtask_id": 1,
        "is_completed": false
      }
    ]
  }
  ```
- **Error responses:**
  - `400 Bad Request` — invalid `todo_id` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo not found or not owned by user

### `PATCH /api/todos/{todo_id}`
Edit a specific todo by ID.

- **Auth:** Bearer JWT required
- **Example payloads:**
  ```json
  { "is_completed": true }
  ```
  ```json
  { "title": "Buy coffee beans" }
  ```
  ```json
  { "notes": "Whole bean, medium roast" }
  ```
- **Response `200 OK`:**
  ```json
  {
    "todo_id": 1,
    "title": "Buy coffee beans",
    "notes": "Whole bean, medium roast",
    "is_completed": true,
    "subtasks": []
  }
  ```
- **Error responses:**
  - `400 Bad Request` — empty/invalid payload or invalid `todo_id` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo not found or not owned by user

### `DELETE /api/todos/{todo_id}`
Delete a specific todo by ID.

- **Auth:** Bearer JWT required
- **Request body:** None
- **Response `204 No Content`:** (empty body)
- **Error responses:**
  - `400 Bad Request` — invalid `todo_id` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo not found or not owned by user

---

## Subtasks

### `POST /api/todos/{todo_id}/subtasks`
Create a subtask under a specific todo.

- **Auth:** Bearer JWT required
- **Example payload:**
  ```json
  { "title": "Read async/await docs", "notes": "Try two small examples" }
  ```
- **Response `201 Created`:**
  ```json
  {
    "subtask_id": 3,
    "todo_id": 1,
    "title": "Read async/await docs",
    "notes": "Try two small examples",
    "is_completed": false
  }
  ```
- **Error responses:**
  - `400 Bad Request` — missing/empty title, invalid field types, or invalid `todo_id` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — parent todo not found or not owned by user

### `PATCH /api/todos/{todo_id}/subtasks/{subtask_id}`
Edit a specific subtask.

- **Auth:** Bearer JWT required
- **Example payloads:**
  ```json
  { "is_completed": true }
  ```
  ```json
  { "title": "Summarize async/await examples", "notes": "Write two short snippets" }
  ```
- **Response `200 OK`:**
  ```json
  {
    "subtask_id": 3,
    "todo_id": 1,
    "title": "Summarize async/await examples",
    "notes": "Write two short snippets",
    "is_completed": true
  }
  ```
- **Error responses:**
  - `400 Bad Request` — empty/invalid payload or invalid `todo_id`/`subtask_id` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo or subtask not found, mismatched IDs, or not owned by user

### `DELETE /api/todos/{todo_id}/subtasks/{subtask_id}`
Delete a specific subtask.

- **Auth:** Bearer JWT required
- **Request body:** None
- **Response `204 No Content`:** (empty body)
- **Error responses:**
  - `400 Bad Request` — invalid `todo_id` or `subtask_id` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo or subtask not found, or not owned by user
