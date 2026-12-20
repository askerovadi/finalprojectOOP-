# Appointment Booking System

Spring Boot web application for booking appointments at a beauty studio.

## Domain
- **Client** - a person who books appointments
- **Specialist** - a master who provides services
- **BeautyService** - a service (name, duration, price)
- **Appointment** - a booking of a service with a specialist at a given date and time
- Relations: Client 1:N Appointment, Specialist 1:N Appointment, BeautyService 1:N Appointment, Specialist N:M BeautyService

## Features
- Customer: browse services and specialists, book an appointment, view and cancel own appointments (by phone)
- Admin: manage appointments (complete, cancel, delete), CRUD for services and specialists
- Business rules: no booking in the past, working hours 09:00-18:00, no overlapping bookings for one specialist, specialist must provide the chosen service

## Tech stack
Java 21, Spring Boot, Spring JDBC (JdbcTemplate), H2 (in-memory), Thymeleaf, Maven

## Architecture
`controller` -> `service` -> `repository` -> database. Constructor injection everywhere; custom exceptions in the `exception` package.

## Build and run
```
mvn spring-boot:run
```
Open http://localhost:8081/ (H2 console: http://localhost:8081/h2-console, JDBC URL `jdbc:h2:mem:appointmentDB`, user `test`, empty password).

## Endpoints
### Customer
| Method | URL | Description |
|---|---|---|
| GET | / | Services and specialists |
| GET | /book | Booking form |
| POST | /book | Create appointment |
| GET | /my-appointments?phone= | Client's appointments |
| POST | /my-appointments/{id}/cancel | Cancel appointment |

### Admin
| Method | URL | Description |
|---|---|---|
| GET | /admin | All appointments |
| POST | /admin/appointments/{id}/complete | Mark completed |
| POST | /admin/appointments/{id}/cancel | Cancel |
| POST | /admin/appointments/{id}/delete | Delete |
| GET | /admin/services | List services |
| GET | /admin/services/new | New service form |
| GET | /admin/services/{id}/edit | Edit service form |
| POST | /admin/services/save | Create or update service |
| POST | /admin/services/{id}/delete | Delete service |
| GET | /admin/specialists | List specialists |
| GET | /admin/specialists/new | New specialist form |
| GET | /admin/specialists/{id}/edit | Edit specialist form |
| POST | /admin/specialists/save | Create or update specialist |
| POST | /admin/specialists/{id}/delete | Delete specialist |

## Author
Diana Askerova, COMCIF-25
