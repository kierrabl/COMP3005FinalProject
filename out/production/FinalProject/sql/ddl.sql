-- Create Members Table
CREATE TABLE members (
    member_id SERIAL PRIMARY KEY,
    gender VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    enrollment_date DATE DEFAULT CURRENT_DATE,
    phone_number VARCHAR(255) NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL
);

-- Create AdministrativeStaff Table
CREATE TABLE administrative_staff (
    admin_id SERIAL PRIMARY KEY,
    phone_number VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL
);

-- Create Trainers Table
CREATE TABLE trainers (
    trainer_id SERIAL PRIMARY KEY,
    phone_number VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL
);

-- Create Rooms Table
CREATE TABLE rooms (
    room_id SERIAL PRIMARY KEY,
    admin_id INTEGER REFERENCES administrative_staff(admin_id),
    capacity INTEGER DEFAULT 10,
    name VARCHAR(255) NOT NULL
);

-- Create FitnessClasses Table
CREATE TABLE fitness_classes (
    class_id SERIAL PRIMARY KEY,
    admin_id INTEGER REFERENCES administrative_staff(admin_id),
    trainer_id INTEGER REFERENCES trainers(trainer_id) ON DELETE CASCADE,
    room_id INTEGER REFERENCES rooms(room_id) ON DELETE CASCADE,
    capacity INTEGER DEFAULT 10,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    name VARCHAR(255) NOT NULL
);

-- Create FitnessGoals Table
CREATE TABLE fitness_goals (
    goal_id SERIAL PRIMARY KEY,
    member_id INTEGER REFERENCES members(member_id) ON DELETE CASCADE,
    goal_type VARCHAR(255) NOT NULL,
    goal_target VARCHAR(255) NOT NULL,
    creation_date DATE DEFAULT CURRENT_DATE,
    status VARCHAR(50) DEFAULT 'Active'
);

-- Create HealthMetrics Table
CREATE TABLE health_metrics (
    metric_id SERIAL PRIMARY KEY,
    member_id INTEGER REFERENCES members(member_id) ON DELETE CASCADE,
    height DOUBLE PRECISION,
    weight DOUBLE PRECISION,
    heart_rate INTEGER,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create RegistersIn Table
CREATE TABLE registers_in (
    member_id INTEGER REFERENCES members(member_id) ON DELETE CASCADE,
    class_id INTEGER REFERENCES fitness_classes(class_id) ON DELETE CASCADE,
    PRIMARY KEY (member_id, class_id)
);

-- Create TrainerAvailability Table
CREATE TABLE trainer_availability (
    availability_id SERIAL PRIMARY KEY,
    trainer_id INTEGER REFERENCES trainers(trainer_id) ON DELETE CASCADE,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL
);

-- Index for Case-Insensitive Member Name Search
CREATE INDEX index_members_name ON members(LOWER(first_name), LOWER(last_name));

-- View to Display Latest Health mMtric
CREATE OR REPLACE VIEW latest_health_metric AS
SELECT hm.member_id, m.first_name, m.last_name, hm.height, hm.weight, hm.heart_rate, hm.timestamp
FROM health_metrics hm
JOIN members m ON hm.member_id = m.member_id
WHERE hm.timestamp = (
    SELECT MAX(timestamp)
    FROM health_metrics
    WHERE member_id = hm.member_id
);

-- Trigger Function for TrainerAvailability
CREATE OR REPLACE FUNCTION check_availability_overlap() 
RETURNS TRIGGER
LANGUAGE plpgsql
AS
$$
DECLARE
    overlap INT;
BEGIN
    SELECT COUNT(*) INTO overlap
    FROM trainer_availability
    WHERE trainer_id = NEW.trainer_id
      AND NOT (NEW.end_time <= start_time OR NEW.start_time >= end_time);

    IF overlap > 0 THEN
        RAISE EXCEPTION 'Trainer Availability Failure: Availability overlaps with pre-existing time';
    END IF;

    RETURN NEW;
END;
$$;

-- Trigger for TrainerAvailability
CREATE TRIGGER trainer_availability_trigger
BEFORE INSERT OR UPDATE ON trainer_availability
FOR EACH ROW
EXECUTE FUNCTION check_availability_overlap();