DROP TABLE IF EXISTS appointments;
DROP TABLE IF EXISTS specialist_services;
DROP TABLE IF EXISTS services;
DROP TABLE IF EXISTS specialists;
DROP TABLE IF EXISTS clients;

CREATE TABLE clients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    phone VARCHAR(30) NOT NULL
);

CREATE TABLE specialists (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    specialization VARCHAR(100) NOT NULL
);

CREATE TABLE services (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    duration_minutes INT NOT NULL CHECK (duration_minutes > 0),
    price DOUBLE NOT NULL CHECK (price >= 0)
);

CREATE TABLE specialist_services (
    specialist_id INT NOT NULL,
    service_id INT NOT NULL,
    PRIMARY KEY (specialist_id, service_id),
    FOREIGN KEY (specialist_id) REFERENCES specialists(id) ON DELETE CASCADE,
    FOREIGN KEY (service_id) REFERENCES services(id) ON DELETE CASCADE
);

CREATE TABLE appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    client_id INT NOT NULL,
    specialist_id INT NOT NULL,
    service_id INT NOT NULL,
    appointment_date DATE NOT NULL,
    start_time TIME NOT NULL,
    status VARCHAR(20) NOT NULL,
    FOREIGN KEY (client_id) REFERENCES clients(id),
    FOREIGN KEY (specialist_id) REFERENCES specialists(id),
    FOREIGN KEY (service_id) REFERENCES services(id),
    UNIQUE (specialist_id, appointment_date, start_time)
);