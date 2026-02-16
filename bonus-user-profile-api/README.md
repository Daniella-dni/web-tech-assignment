# Bonus Question: User Profile Management API

## Endpoints
- `GET /api/users`: All users (wrapped)
- `GET /api/users/{userId}`: User by ID
- `POST /api/users`: Create user
- `PUT /api/users/{userId}`: Update user
- `DELETE /api/users/{userId}`: Delete user
- `GET /api/users/search`: Search by username, country, age
- `PATCH /api/users/{userId}/status?active={true/false}`: Toggle active

## Response Wrapper
```json
{
  "success": true,
  "message": "...",
  "data": { ... }
}
```

## How to run
`mvn spring-boot:run`
