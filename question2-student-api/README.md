# Question 2: Student Registration API

## Endpoints
- `GET /api/students`: All students
- `GET /api/students/{studentId}`: Student by ID
- `GET /api/students/major/{major}`: Students by major
- `GET /api/students/filter?gpa={minGpa}`: GPA filter
- `POST /api/students`: Register student
- `PUT /api/students/{studentId}`: Update student

## How to run
`mvn spring-boot:run`
