# API Specifications
API Specification: A list of endpoints (e.g., POST /api/auth/register, GET /api/todos) including expected payloads.
API Specification: 

- POST /api/auth/register (register new user information):   
  - Example:

    { 
  
    “email”: "partner@example.com", 
  
    “password”: "secretPassword123",
  
    “username”: “rainFrog”
  
    }

- POST /api/auth/login (sends login credentials):  
  - Example:  
    { "email": "alex@example.com", "password": "myPassword123" }  
- POST /api/todos (server creates a new todo)  
  - Example:  
    { "title": "Pick up groceries" }  
    { "title": "Pick up groceries", "notes": "Milk, eggs, and bread"}  
- GET /api/todos/{todo\_id} (retrieve information from todo with given id)  
- GET /api/todos:   
  - Example:

    {  
    “todo\_id”: 1,  
    “title”: “Learn JavaScript”,  
    “notes”: “Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua”,  
    “is\_completed”: false,  
    “subtasks”: 

    \[  
    0:{“title”: “Understand Async calls”, “notes”: “Lorem ipsum”, “todo\_id”: 1, “subtask\_id”: 1, “is\_completed”: false},  
    1:{“title”: “Understand DOM manipulation”, “notes”: “Lorem ipsum”, “todo\_id”: 1, “subtask\_id”: 2, “is\_completed”: true}  
    \],

    }  
- PATCH /api/todos/{todo\_id} (to edit specific todo with given id):  
  - Example:  
    {"is\_completed": true}  
    {"title": "Buy coffee beans"}  
    {"notes": "Whole bean, medium roast"}  
- DELETE /api/todos/{todo\_id} (to delete specific todo with given id):  
- POST /api/todos/{todo\_id}/subtasks  
  - Example:  
    { "title": "Read async/await docs", "notes": "Try two small examples" }  
- PATCH /api/todos/{todo\_id}/subtasks/{subtask\_id}  
  - Example:

    {"is\_completed": true}

    {"notes": "Whole bean, medium roast", "title": "Buy coffee beans"}

- DELETE /api/todos/{todo\_id}/subtasks/{subtask\_id}
