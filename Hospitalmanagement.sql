CREATE DATABASE HospitalManagement;

USE HospitalManagement;

CREATE TABLE patient(
patient_id INT AUTO_INCREMENT PRIMARY KEY,
f_name VARCHAR(50) NOT NULL,
l_name VARCHAR(50) NOT NULL,
age INT,
gender VARCHAR(50),
phone_no LONG,
disease VARCHAR(50)
);

SELECT * FROM patient;

CREATE TABLE doctor(
doctor_id INT AUTO_INCREMENT PRIMARY KEY,
f_name VARCHAR(50) NOT NULL,
l_name VARCHAR(50) NOT NULL,
specialization VARCHAR(50),
phone_no LONG,
fees INT 
);

SELECT * FROM doctor;

CREATE TABLE appointment(
appointment_id INT AUTO_INCREMENT PRIMARY KEY,
patient_id INT,
FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
doctor_id INT,
FOREIGN KEY (doctor_id) REFERENCES doctor(doctor_id),
appointment_date DATE,
appointment_time TIME,
status VARCHAR(50) DEFAULT 'scheduled'
);






