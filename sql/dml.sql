-- Populate Members
INSERT INTO members (first_name, last_name, email, enrollment_date, gender, phone_number) VALUES
('John', 'Doe', 'john.doe@example.com', '2023-09-01', 'Male', '111-123-1111'),
('Jane', 'Smith', 'jane.smith@example.com', '2023-09-01', 'Female', '111-123-1112'),
('Jim', 'Blank', 'jim.blank@example.com', '2023-09-02', 'Male', '111-123-1113');

-- Populate Trainers
INSERT INTO trainers (first_name, last_name, email, phone_number) VALUES
('Hope', 'Sgro', 'hope.sgro@example.com', '111-200-0001'),
('David', 'Laid', 'david.laid@example.com', '111-200-0002'),
('Charlie', 'Brown', 'charlie.brown@example.com', '111-200-0003');

-- Populate AdministrativeStaff
INSERT INTO administrative_staff (first_name, last_name, email, phone_number) VALUES
('Eve', 'Davis', 'eve.davis@example.com', '111-300-0001'),
('Frank', 'Miller', 'frank.miller@example.com', '111-300-0002'),
('Grace', 'Wilson', 'grace.wilson@example.com', '111-300-0003');

-- Populate Rooms
INSERT INTO rooms (admin_id, capacity, name) VALUES
(1, 20, 'Yoga Room'),
(2, 15, 'Spin Room'),
(3, 25, 'Main Gym');

-- Populate FitnessClasses
INSERT INTO fitness_classes (admin_id, trainer_id, room_id, capacity, start_time, end_time, name) VALUES
(1, 1, 1, 1, '2025-11-25 09:00:00', '2025-11-25 10:00:00', 'Morning Yoga'),
(2, 2, 2, 12, '2025-11-25 11:00:00', '2025-11-25 12:00:00', 'Spin Class'),
(3, 3, 3, 15, '2025-11-25 13:00:00', '2025-11-25 14:00:00', 'HIIT Training');

-- Populate FitnessGoals
INSERT INTO fitness_goals (member_id, goal_type, goal_target, creation_date, status) VALUES
(1, 'Weight', '150lb', '2025-11-01', 'Active'),
(2, 'Run Distance', '5km', '2025-11-02', 'Inactive'),
(3, 'Strength', 'Bench 250lb', '2025-11-03', 'Active');

-- Populate HealthMetrics
INSERT INTO health_metrics (member_id, height, weight, heart_rate, timestamp) VALUES
(1, 175, 250, 70, '2025-11-20 08:00:00'),
(2, 165, 120, 75, '2025-11-20 09:00:00'),
(3, 180, 150, 65, '2025-11-20 10:00:00');

-- Populate RegistersIn
INSERT INTO registers_in (member_id, class_id) VALUES
(1, 1),
(2, 2),
(3, 3),
(1, 3);

-- Populate TrainerAvailability
INSERT INTO trainer_availability (trainer_id, start_time, end_time) VALUES
(1, '2025-11-25 08:00:00', '2025-11-25 12:00:00'),
(2, '2025-11-25 10:00:00', '2025-11-25 14:00:00'),
(3, '2025-11-25 12:00:00', '2025-11-25 16:00:00');