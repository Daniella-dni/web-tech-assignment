# Question 3: Restaurant Menu API

## Endpoints
- `GET /api/menu`: All items
- `GET /api/menu/{id}`: Item by ID
- `GET /api/menu/category/{category}`: Items by category
- `GET /api/menu/available?available=true`: Availability filter
- `GET /api/menu/search?name={name}`: Search by name
- `POST /api/menu`: Add item
- `PUT /api/menu/{id}/availability`: Toggle availability
- `DELETE /api/menu/{id}`: Remove item

## How to run
`mvn spring-boot:run`
