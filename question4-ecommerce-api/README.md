# Question 4: E-Commerce Product API

## Endpoints
- `GET /api/products`: All products
- `GET /api/products/{productId}`: Product by ID
- `GET /api/products/category/{category}`: Products by category
- `GET /api/products/brand/{brand}`: Products by brand
- `GET /api/products/search?keyword={keyword}`: Search keyword
- `GET /api/products/price-range?min={min}&max={max}`: Price filter
- `GET /api/products/in-stock`: In stock products
- `POST /api/products`: Add product
- `PUT /api/products/{productId}`: Update product
- `PATCH /api/products/{productId}/stock?quantity={quantity}`: Update stock
- `DELETE /api/products/{productId}`: Delete product

## How to run
`mvn spring-boot:run`
