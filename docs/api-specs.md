# API Specifications
API Specification: A list of endpoints (e.g., POST /api/auth/register, GET /api/todos) including expected payloads.
# Todo List API Spec

> **Note:** All `/api/todos` endpoints require a Bearer JWT in the `Authorization` header:  
> `Authorization: Bearer <jwt>`  
> **Naming convention:** JSON fields and path placeholders use `camelCase`.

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
    "userId": 1,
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
    "userId": 1,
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
    "todoId": 12,
    "title": "Pick up groceries",
    "notes": "Milk, eggs, and bread",
    "isCompleted": false,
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
      "todoId": 1,
      "title": "Learn JavaScript",
      "notes": "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",
      "isCompleted": false,
      "subtasks": [
        {
          "title": "Understand Async calls",
          "notes": "Lorem ipsum",
          "todoId": 1,
          "subtaskId": 1,
          "isCompleted": false
        },
        {
          "title": "Understand DOM manipulation",
          "notes": "Lorem ipsum",
          "todoId": 1,
          "subtaskId": 2,
          "isCompleted": true
        }
      ]
    }
  ]
  ```
- **Error responses:**
  - `401 Unauthorized` — missing or invalid token

### `GET /api/todos/{todoId}`
Retrieve a specific todo by ID.

- **Auth:** Bearer JWT required
- **Request body:** None
- **Response `200 OK`:**
  ```json
  {
    "todoId": 1,
    "title": "Learn JavaScript",
    "notes": "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",
    "isCompleted": false,
    "subtasks": [
      {
        "title": "Understand Async calls",
        "notes": "Lorem ipsum",
        "todoId": 1,
        "subtaskId": 1,
        "isCompleted": false
      }
    ]
  }
  ```
- **Error responses:**
  - `400 Bad Request` — invalid `todoId` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo not found or not owned by user

### `PATCH /api/todos/{todoId}`
Edit a specific todo by ID.

- **Auth:** Bearer JWT required
- **Example payloads:**
  ```json
  { "isCompleted": true }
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
    "todoId": 1,
    "title": "Buy coffee beans",
    "notes": "Whole bean, medium roast",
    "isCompleted": true,
    "subtasks": []
  }
  ```
- **Error responses:**
  - `400 Bad Request` — empty/invalid payload or invalid `todoId` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo not found or not owned by user

### `DELETE /api/todos/{todoId}`
Delete a specific todo by ID.

- **Auth:** Bearer JWT required
- **Request body:** None
- **Response `204 No Content`:** (empty body)
- **Error responses:**
  - `400 Bad Request` — invalid `todoId` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo not found or not owned by user

---

## Subtasks

### `POST /api/todos/{todoId}/subtasks`
Create a subtask under a specific todo.

- **Auth:** Bearer JWT required
- **Example payload:**
  ```json
  { "title": "Read async/await docs", "notes": "Try two small examples" }
  ```
- **Response `201 Created`:**
  ```json
  {
    "subtaskId": 3,
    "todoId": 1,
    "title": "Read async/await docs",
    "notes": "Try two small examples",
    "isCompleted": false
  }
  ```
- **Error responses:**
  - `400 Bad Request` — missing/empty title, invalid field types, or invalid `todoId` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — parent todo not found or not owned by user

### `PATCH /api/todos/{todoId}/subtasks/{subtaskId}`
Edit a specific subtask.

- **Auth:** Bearer JWT required
- **Example payloads:**
  ```json
  { "isCompleted": true }
  ```
  ```json
  { "title": "Summarize async/await examples", "notes": "Write two short snippets" }
  ```
- **Response `200 OK`:**
  ```json
  {
    "subtaskId": 3,
    "todoId": 1,
    "title": "Summarize async/await examples",
    "notes": "Write two short snippets",
    "isCompleted": true
  }
  ```
- **Error responses:**
  - `400 Bad Request` — empty/invalid payload or invalid `todoId`/`subtaskId` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo or subtask not found, mismatched IDs, or not owned by user

### `DELETE /api/todos/{todoId}/subtasks/{subtaskId}`
Delete a specific subtask.

- **Auth:** Bearer JWT required
- **Request body:** None
- **Response `204 No Content`:** (empty body)
- **Error responses:**
  - `400 Bad Request` — invalid `todoId` or `subtaskId` format
  - `401 Unauthorized` — missing or invalid token
  - `404 Not Found` — todo or subtask not found, or not owned by user
