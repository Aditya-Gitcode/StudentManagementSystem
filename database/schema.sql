-- Run this file in MySQL (Workbench or command line) before starting the app
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS users (
    user_id  INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    email    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL        -- stored as SHA-256 hash, not plain text
);

CREATE TABLE IF NOT EXISTS students (
    student_id      INT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(100) NOT NULL,
    email           VARCHAR(100) NOT NULL,
    course          VARCHAR(100) NOT NULL,
    phone           VARCHAR(15)  NOT NULL,
    enrollment_date DATE         NOT NULL
);
