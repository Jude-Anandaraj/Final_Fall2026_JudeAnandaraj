# Final_Fall2026_JudeAnandaraj

Final Practical Exam – Fall 2026, Section C: Vehicle Service Booking System

A JavaFX application for a vehicle service centre. The service advisor enters the customer and vehicle details, books a service appointment, and views the saved bookings. Bookings are saved in MySQL using JDBC.

## Software versions

| Software | Version |
|---|---|
| JDK | 25 |
| JavaFX SDK | 25.0.5 |
| MySQL Connector/J | 9.7.0 |
| IDE | Eclipse (no Maven, no Gradle) |

## Database setup

1. In MySQL Workbench, run `database/vehicle_service_db.sql` once.
   It creates the `vehicle_service_db` database, the `service_booking` table and three sample bookings.
2. In `src/vehicleservice/database/DatabaseConnection.java`, replace `YOUR_PASSWORD` with your MySQL password.
   Connection: `jdbc:mysql://localhost:3306/vehicle_service_db`, user `root`.
   The repository only has `YOUR_PASSWORD`, so do not commit your real password.


## Project structure

```
src/
└── vehicleservice/
    ├── application/   Main (BorderPane screen, GridPane form, button handlers, validation)
    ├── model/         ServiceBooking (one row of the service_booking table)
    ├── dao/           ServiceBookingDAO (INSERT and SELECT with PreparedStatement)
    ├── database/      DatabaseConnection (JDBC connection details)
    └── thread/        SaveBookingTask, LoadBookingsTask (Runnable classes for the background threads)
database/              vehicle_service_db.sql
```

## Testing checklist

| Test | Expected result |
|---|---|
| Book Service with empty fields | "Please complete all fields." |
| Phone number `416-555-12` | "Enter a valid phone number (10 digits, e.g. 416-555-1234)." |
| Registration `AB@123` | "Enter a valid vehicle registration (2 to 8 letters or numbers, e.g. ABCD 123)." |
| Date before today | "Appointment date cannot be in the past." |
| Today's date with a time that has passed | "This appointment time has already passed today." |
| Valid booking | "Booking saved for ..." and the new row is in MySQL |
| View Bookings | All bookings are shown in the table |
| MySQL stopped or wrong password, then Book Service or View Bookings | "Database error: ..." and the program keeps running |

Check the saved rows in MySQL Workbench with:

```sql
SELECT * FROM vehicle_service_db.service_booking;
```
