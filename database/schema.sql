CREATE DATABASE IF NOT EXISTS scholartrack_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE scholartrack_db;

CREATE TABLE IF NOT EXISTS users (
    user_id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(120) NOT NULL,
    email VARCHAR(254) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    PRIMARY KEY (user_id),
    UNIQUE KEY uq_users_email (email),
    CONSTRAINT chk_users_role CHECK (role IN ('STUDENT', 'ADMIN'))
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS student_profiles (
    user_id INT NOT NULL,
    citizenship VARCHAR(100) NOT NULL,
    residence VARCHAR(150) NOT NULL,
    degree_level VARCHAR(100) NOT NULL,
    field_of_study VARCHAR(150) NOT NULL,
    gpa DECIMAL(4,2) NOT NULL,
    graduation_year SMALLINT NOT NULL,
    PRIMARY KEY (user_id),
    CONSTRAINT fk_student_profiles_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE,
    CONSTRAINT chk_student_profiles_gpa CHECK (gpa >= 0 AND gpa <= 4.00)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS scholarships (
    scholarship_id INT NOT NULL AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    provider VARCHAR(200) NOT NULL,
    description TEXT,
    amount DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    degree_level VARCHAR(100) NOT NULL,
    field_of_study VARCHAR(150) NOT NULL,
    min_gpa DECIMAL(4,2) NOT NULL DEFAULT 0.00,
    eligibility_category VARCHAR(100) NOT NULL,
    deadline DATE NULL,
    source_url VARCHAR(2048),
    last_verified DATE NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    PRIMARY KEY (scholarship_id),
    KEY idx_scholarships_status_deadline (status, deadline),
    KEY idx_scholarships_title (title),
    CONSTRAINT chk_scholarships_min_gpa CHECK (min_gpa >= 0 AND min_gpa <= 4.00)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS applications (
    application_id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    scholarship_id INT NOT NULL,
    application_status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    notes TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (application_id),
    UNIQUE KEY uq_applications_user_scholarship (user_id, scholarship_id),
    KEY idx_applications_scholarship (scholarship_id),
    KEY idx_applications_created_at (created_at),
    CONSTRAINT fk_applications_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE,
    CONSTRAINT fk_applications_scholarship
        FOREIGN KEY (scholarship_id) REFERENCES scholarships (scholarship_id)
        ON DELETE CASCADE
) ENGINE=InnoDB;
