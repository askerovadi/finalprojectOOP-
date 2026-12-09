CREATE TABLE IF NOT EXISTS appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    client_name VARCHAR(255) NOT NULL,
    service_type VARCHAR(100) NOT NULL,
    appointment_date VARCHAR(20) NOT NULL,
    price DOUBLE NOT NULL CHECK (price >= 0),
    status VARCHAR(50) NOT NULL
);