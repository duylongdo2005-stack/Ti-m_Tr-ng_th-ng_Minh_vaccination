CREATE DATABASE vaccination_db;
GO

USE vaccination_db;
GO

-- PERSON
CREATE TABLE person (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    full_name NVARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender NVARCHAR(10),
    cccd NVARCHAR(20) UNIQUE,
    bhyt NVARCHAR(20),
    phone NVARCHAR(15),
    address NVARCHAR(255),
    created_at DATETIME DEFAULT GETDATE()
);
GO

-- VACCINE
CREATE TABLE vaccine (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(100) NOT NULL,
    manufacturer NVARCHAR(100),
    total_doses INT NOT NULL,
    description NVARCHAR(MAX),
    created_at DATETIME DEFAULT GETDATE()
);
GO

-- VACCINATION_RECORD
CREATE TABLE vaccination_record (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    person_id BIGINT NOT NULL,
    vaccine_id BIGINT NOT NULL,
    dose_number INT NOT NULL,
    injection_date DATE NOT NULL,
    lot_number NVARCHAR(50),
    reaction_note NVARCHAR(MAX),
    created_at DATETIME DEFAULT GETDATE(),

    CONSTRAINT fk_person
        FOREIGN KEY (person_id) REFERENCES person(id),

    CONSTRAINT fk_vaccine
        FOREIGN KEY (vaccine_id) REFERENCES vaccine(id),

    CONSTRAINT unique_dose
        UNIQUE (person_id, vaccine_id, dose_number)
);
GO