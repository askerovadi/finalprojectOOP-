INSERT INTO clients (full_name, phone) VALUES ('Aida', '+996700111111');
INSERT INTO clients (full_name, phone) VALUES ('Dana', '+996700222222');

INSERT INTO specialists (full_name, specialization) VALUES ('Aliya', 'Nails');
INSERT INTO specialists (full_name, specialization) VALUES ('Madina', 'Hair');

INSERT INTO services (name, duration_minutes, price) VALUES ('Manicure', 60, 1500);
INSERT INTO services (name, duration_minutes, price) VALUES ('Pedicure', 90, 1800);
INSERT INTO services (name, duration_minutes, price) VALUES ('Haircut', 45, 2000);

INSERT INTO specialist_services VALUES (1, 1);
INSERT INTO specialist_services VALUES (1, 2);
INSERT INTO specialist_services VALUES (2, 3);

INSERT INTO appointments (client_id, specialist_id, service_id, appointment_date, start_time, status)
VALUES (1, 1, 1, '2026-12-25', '10:00', 'BOOKED');