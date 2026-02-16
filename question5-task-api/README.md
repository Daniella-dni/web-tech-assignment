# Question 5: Task Management API

## Endpoints
- `GET /api/tasks`: All tasks
- `GET /api/tasks/{taskId}`: Task by ID
- `GET /api/tasks/status?completed={true/false}`: Status filter
- `GET /api/tasks/priority/{priority}`: Priority filter
- `POST /api/tasks`: Create task
- `PUT /api/tasks/{taskId}`: Update task
- `PATCH /api/tasks/{taskId}/complete`: Mark completed
- `DELETE /api/tasks/{taskId}`: Delete task

## How to run
`mvn spring-boot:run`
