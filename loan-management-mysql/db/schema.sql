-- Loan Management System: schema (MySQL / XAMPP)
CREATE DATABASE IF NOT EXISTS loan_management;
CREATE DATABASE IF NOT EXISTS loan_management_test;

USE loan_management;

CREATE TABLE IF NOT EXISTS clients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS loans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    client_id BIGINT NOT NULL,
    amount DECIMAL(15,2) NOT NULL CHECK (amount > 0),
    interest_rate DECIMAL(5,2) NOT NULL,
    duration_months INT NOT NULL,
    status VARCHAR(30) NOT NULL,
    CONSTRAINT loans_client_id_fkey FOREIGN KEY (client_id) REFERENCES clients(id)
);

CREATE TABLE IF NOT EXISTS payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    loan_id BIGINT NOT NULL,
    amount DECIMAL(15,2) NOT NULL CHECK (amount > 0),
    payment_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    CONSTRAINT payments_loan_id_fkey FOREIGN KEY (loan_id) REFERENCES loans(id)
);
