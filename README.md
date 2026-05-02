# FSAD End Exam - Spring Boot Booking Application

This is a Spring Boot application for managing Booking entities using JPA.

## Features

- Add Booking (POST /api/bookings)
- Delete Booking (DELETE /api/bookings/{id})

## Booking Entity

- id: String (manual, not null)
- name: String
- date: LocalDate
- status: String
- phone: String

## Database

- Name: fsadendexam
- Uses H2 in-memory database

## How to Run

1. Ensure Java 17 and Maven are installed.
2. Run the HQL demo with:
   - `mvn spring-boot:run -Dspring-boot.run.main-class=com.klef.fsad.exam.ClientDemo`
3. To start the web API, run `mvn spring-boot:run`.
4. The app will start on port 8080.

## API Endpoints

### Add Booking
- POST /api/bookings
- Body: JSON with id, name, date, status, phone
- Example:
```json
{
  "id": "B001",
  "name": "John Doe",
  "date": "2023-05-02",
  "status": "Confirmed",
  "phone": "1234567890"
}
```

### Delete Booking
- DELETE /api/bookings/{id}
- Example: DELETE /api/bookings/B001

## Testing with Postman

Use Postman to test the endpoints as above.

## Troubleshooting

- Ensure Booking ID is provided and unique.
- Check application.properties for database config.