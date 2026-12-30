# API Specifications
API Specification: A list of endpoints (e.g., POST /api/auth/register, GET /api/todos) including expected payloads.
POST /api/auth/register

\- Request body:

  { "username": "rainFrog", "password": "secretPassword123" }

\- Response 201 Created:

  {

    "user\_id": 1,

    "username": "rainFrog",

    "token": "\<jwt\>"

  }

\- Error responses:

  \- 400 Bad Request (missing/invalid username or password)

  \- 409 Conflict (username already taken)

POST /api/auth/login

\- Request body:

  { "username": "rainFrog", "password": "myPassword123" }

\- Response 200 OK:

  {

    "user\_id": 1,

    "username": "rainFrog",

    "token": "\<jwt\>"

  }

\- Error responses:

  \- 400 Bad Request (missing username or password)

  \- 401 Unauthorized (invalid username or password)

POST /api/todos (server creates a new todo)

\- Auth: Bearer JWT required

\- Request body:

  { "title": "Pick up groceries" }

  { "title": "Pick up groceries", "notes": "Milk, eggs, and bread" }

\- Response 201 Created:

  {

    "todo\_id": 12,

    "title": "Pick up groceries",

    "notes": "Milk, eggs, and bread",

    "is\_completed": false,

    "subtasks": \[\]

  }

\- Error responses:

  \- 400 Bad Request (missing/empty title or invalid field types)

  \- 401 Unauthorized (missing or invalid token)

GET /api/todos (retrieve all todos)

\- Auth: Bearer JWT required (Authorization: Bearer \<jwt\>)

\- Request body: None

\- Response 200 OK:

  \[

    {

      "todo\_id": 1,

      "title": "Learn JavaScript",

      "notes": "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",

      "is\_completed": false,

      "subtasks": \[

        {

          "title": "Understand Async calls",

          "notes": "Lorem ipsum",

          "todo\_id": 1,

          "subtask\_id": 1,

          "is\_completed": false

        },

        {

          "title": "Understand DOM manipulation",

          "notes": "Lorem ipsum",

          "todo\_id": 1,

          "subtask\_id": 2,

          "is\_completed": true

        }

      \]

    }

  \]

\- Error responses:

  \- 401 Unauthorized (missing or invalid token)

GET /api/todos/{todo\_id} (retrieve information from todo with given id)

\- Auth: Bearer JWT required (Authorization: Bearer \<jwt\>)

\- Request body: None

\- Response 200 OK:

  {

    "todo\_id": 1,

    "title": "Learn JavaScript",

    "notes": "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",

    "is\_completed": false,

    "subtasks": \[

      {

        "title": "Understand Async calls",

        "notes": "Lorem ipsum",

        "todo\_id": 1,

        "subtask\_id": 1,

        "is\_completed": false

      }

    \]

  }

\- Error responses:

  \- 400 Bad Request (invalid todo\_id format)

  \- 401 Unauthorized (missing or invalid token)

  \- 404 Not Found (todo not found or not owned by user)

PATCH /api/todos/{todo\_id} (to edit specific todo with given id):

\- Auth: Bearer JWT required (Authorization: Bearer \<jwt\>)

\- Example payload:

  { "is\_completed": true }

  { "title": "Buy coffee beans" }

  { "notes": "Whole bean, medium roast" }

\- Response 200 OK:

  {

    "todo\_id": 1,

    "title": "Buy coffee beans",

    "notes": "Whole bean, medium roast",

    "is\_completed": true,

    "subtasks": \[\]

  }

\- Error responses:

  \- 400 Bad Request (empty/invalid payload or invalid todo\_id format)

  \- 401 Unauthorized (missing or invalid token)

  \- 404 Not Found (todo not found or not owned by user)

DELETE /api/todos/{todo\_id} (to delete specific todo with given id):

\- Auth: Bearer JWT required (Authorization: Bearer \<jwt\>)

\- Request body: None

\- Response 204 No Content:

  (empty body)

\- Error responses:

  \- 400 Bad Request (invalid todo\_id format)

  \- 401 Unauthorized (missing or invalid token)

  \- 404 Not Found (todo not found or not owned by user)

POST /api/todos/{todo\_id}/subtasks:

\- Auth: Bearer JWT required (Authorization: Bearer \<jwt\>)

\- Example payload:

  { "title": "Read async/await docs", "notes": "Try two small examples" }

\- Response 201 Created:

  {

    "subtask\_id": 3,

    "todo\_id": 1,

    "title": "Read async/await docs",

    "notes": "Try two small examples",

    "is\_completed": false

  }

\- Error responses:

  \- 400 Bad Request (missing/empty title, invalid field types, or invalid todo\_id format)

  \- 401 Unauthorized (missing or invalid token)

  \- 404 Not Found (parent todo not found or not owned by user)

PATCH /api/todos/{todo\_id}/subtasks/{subtask\_id}:

\- Auth: Bearer JWT required (Authorization: Bearer \<jwt\>)

\- Example payload:

  { "is\_completed": true }

  { "title": "Summarize async/await examples", "notes": "Write two short snippets" }

\- Response 200 OK:

  {

    "subtask\_id": 3,

    "todo\_id": 1,

    "title": "Summarize async/await examples",

    "notes": "Write two short snippets",

    "is\_completed": true

  }

\- Error responses:

  \- 400 Bad Request (empty/invalid payload or invalid todo\_id/subtask\_id format)

  \- 401 Unauthorized (missing or invalid token)

  \- 404 Not Found (todo or subtask not found, mismatched IDs, or not owned by user)

DELETE /api/todos/{todo\_id}/subtasks/{subtask\_id}

\- Auth: Bearer JWT required (Authorization: Bearer \<jwt\>)

\- Request body: None

\- Response 204 No Content:

  (empty body)

\- Error responses:

  \- 400 Bad Request (invalid subtask\_id format)

  \- 401 Unauthorized (missing or invalid token)

  \- 404 Not Found (subtask not found or not owned by user)
- DELETE /api/todos/{todo\_id}/subtasks/{subtask\_id}
