# API Specifications
API Specification: 
POST /api/auth/register (register new user information): 
POST /api/auth/login (sends login credentials):
POST /api/auth/todos (server creates a new todo)
GET /api/todos/{todo_id} (retrieve information from todos with given id)
GET /api/todos: 
Example To Do
{
  “title”: “Learn JavaScript”,
  “notes”: “Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua”,
  “subtask”: 
  [
  {“title”: “Understand Async calls”, “notes”: “Lorem ipsum”, “todo_id”: 1, “id”: 1},
  {“title”: “Understand DOM manipulation”, “notes”: “Lorem ipsum”, “todo_id”: 1, “id”: 2}
],
  “todo_id”: 1
}
POST /api/todos (to add a new todos):
PATCH /api/todos/{todo_id} (to edit specific todo with given id):
DELETE /api/todos/{todo_id} (to delete a specific todo with given id):
POST /api/todos/{todo_id}/subtask
PATCH /api/todos/{todo_id}/subtask/{subtasksid}
DELETE /api/todos/{todo_id}/subtask/{subtasksid}
