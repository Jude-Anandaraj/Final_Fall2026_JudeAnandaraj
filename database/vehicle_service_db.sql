-- Vehicle Service Booking System - database setup

CREATE DATABASE IF NOT EXISTS vehicle_service_db;
USE vehicle_service_db;

CREATE TABLE IF NOT EXISTS service_booking (
    booking_id            INT           NOT NULL AUTO_INCREMENT,
    customer_id           VARCHAR(20)   NOT NULL,
    customer_name         VARCHAR(100)  NOT NULL,
    phone_number          VARCHAR(20)   NOT NULL,
    vehicle_registration  VARCHAR(20)   NOT NULL,
    vehicle_model         VARCHAR(100)  NOT NULL,
    service_type          VARCHAR(50)   NOT NULL,
    appointment_date      DATE          NOT NULL,
    appointment_time      VARCHAR(10)   NOT NULL,
    PRIMARY KEY (booking_id)
);

-- Optional fictional sample rows
INSERT INTO service_booking (customer_id, customer_name, phone_number, vehicle_registration,
    vehicle_model, service_type, appointment_date, appointment_time) VALUES
    ('C1001', 'Priya Sharma',   '416-555-0101', 'ABCD 123', 'Toyota Corolla 2019', 'Oil Change',       '2026-12-21', '09:00'),
    ('C1002', 'Daniel Wong',    '647-555-0102', 'BCDE 456', 'Honda Civic 2021',    'Brake Inspection', '2026-12-21', '10:00'),
    ('C1003', 'Sarah Thompson', '905-555-0103', 'CDEF 789', 'Ford F-150 2018',     'Tire Service',     '2026-12-22', '14:00');

-- Check the contents of the table
SELECT * FROM service_booking;
