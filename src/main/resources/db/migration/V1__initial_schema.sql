
-- Base table for all entities
CREATE TABLE base_model (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL
);

-- booking_review table (Parent of passenger_review)
CREATE TABLE booking_review (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    content VARCHAR(255) NOT NULL,
    rating DOUBLE,
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL
);

-- passenger_review table (Child of booking_review)
CREATE TABLE passenger_review (
    id BIGINT PRIMARY KEY,
    passenger_review_content VARCHAR(255) NOT NULL,
    passenger_rating VARCHAR(255) NOT NULL,
    CONSTRAINT fk_passenger_review_id FOREIGN KEY (id) REFERENCES booking_review(id)
);

-- driver table
CREATE TABLE driver (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    license_number VARCHAR(255) NOT NULL UNIQUE,
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL
);

-- passenger table
CREATE TABLE passenger (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL
);

-- booking table
CREATE TABLE booking (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    review_id BIGINT,
    booking_status ENUM('SCHEDULED',
	'CANCELLED',
	'CAB_ARRIVED',
	'ASSIGNING_DRIVER',
	'IN_RIDE',
	'COMPLETED') NOT NULL,
    start_time DATETIME,
    end_time DATETIME,
    total_distance BIGINT,
    driver_id BIGINT,
    passenger_id BIGINT,
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    CONSTRAINT fk_booking_review FOREIGN KEY (review_id) REFERENCES booking_review(id),
    CONSTRAINT fk_booking_driver FOREIGN KEY (driver_id) REFERENCES driver(id),
    CONSTRAINT fk_booking_passenger FOREIGN KEY (passenger_id) REFERENCES passenger(id)
);
