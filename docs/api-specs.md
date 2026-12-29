# API Specifications
- POST /api/auth/register (register new user information):   
- POST /api/auth/login (sends login credentials):  
- POST /api/todos (server creates a new todo)  
- GET /api/todos/{todo\_id} (retrieve information from todo with given id)  
- GET /api/todos:   
  - Example To Do

    {

    todo\_id: 1,

    title: “Learn JavaScript”,

    notes: “Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua”,

    is\_completed: false,

    subtasks: 

    \[

    0:{title: “Understand Async calls”, notes: “Lorem ipsum”, todo\_id: 1, subtask\_id: 1, is\_completed: false},

    1:{title: “Understand DOM manipulation”, notes: “Lorem ipsum”, todo\_id: 1, subtask\_id: 2, is\_completed: true}

    \],

    }

- PATCH /api/todos/{todo\_id} (to edit specific todo with given id):  
- DELETE /api/todos/{todo\_id} (to delete specific todo with given id):  
- POST /api/todos/{todo\_id}/subtasks  
- PATCH /api/todos/{todo\_id}/subtasks/{subtask\_id}  
- DELETE /api/todos/{todo\_id}/subtasks/{subtask\_id}
