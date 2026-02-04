-- Insert Drivers
INSERT INTO drivers (id, name, email, subscription, created_at) VALUES
(1, 'Juan Pérez', 'juan@example.com', 'BASIC', CURRENT_TIMESTAMP - INTERVAL '30' DAY),
(2, 'María García', 'maria@example.com', 'PREMIUM', CURRENT_TIMESTAMP - INTERVAL '60' DAY),
(3, 'Carlos López', 'carlos@example.com', 'BASIC', CURRENT_TIMESTAMP - INTERVAL '45' DAY);

-- Insert Trips for Driver 1 (Juan - BASIC, 4 trips this month, under limit of 5)
INSERT INTO trips (id, driver_id, pickup_location, delivery_location, rate, status, completed_at, created_at) VALUES
(1, 1, 'Downtown Plaza', 'Airport Terminal 1', 250.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '5' DAY, CURRENT_TIMESTAMP - INTERVAL '5' DAY),
(2, 1, 'Central Station', 'Business District', 180.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '4' DAY, CURRENT_TIMESTAMP - INTERVAL '4' DAY),
(3, 1, 'Shopping Mall', 'Residential Area North', 150.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '3' DAY, CURRENT_TIMESTAMP - INTERVAL '3' DAY),
(4, 1, 'Hotel Grand', 'Convention Center', 200.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '2' DAY, CURRENT_TIMESTAMP - INTERVAL '2' DAY);

-- Insert Trips for Driver 2 (María - PREMIUM, 15 trips this month)
INSERT INTO trips (id, driver_id, pickup_location, delivery_location, rate, status, completed_at, created_at) VALUES
(5, 2, 'Tech Park', 'Financial District', 300.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '14' DAY, CURRENT_TIMESTAMP - INTERVAL '14' DAY),
(6, 2, 'University Campus', 'Medical Center', 220.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '13' DAY, CURRENT_TIMESTAMP - INTERVAL '13' DAY),
(7, 2, 'Sports Arena', 'City Hall', 275.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '12' DAY, CURRENT_TIMESTAMP - INTERVAL '12' DAY),
(8, 2, 'Harbor Marina', 'Luxury Resort', 400.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '11' DAY, CURRENT_TIMESTAMP - INTERVAL '11' DAY),
(9, 2, 'Art Gallery', 'Theater District', 190.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '10' DAY, CURRENT_TIMESTAMP - INTERVAL '10' DAY),
(15, 2, 'Library Square', 'Museum Row', 165.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '9' DAY, CURRENT_TIMESTAMP - INTERVAL '9' DAY),
(16, 2, 'Garden Heights', 'Riverside Park', 210.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '8' DAY, CURRENT_TIMESTAMP - INTERVAL '8' DAY),
(17, 2, 'Old Town', 'New Development', 185.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '7' DAY, CURRENT_TIMESTAMP - INTERVAL '7' DAY),
(18, 2, 'Transit Hub', 'Industrial Zone', 240.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '6' DAY, CURRENT_TIMESTAMP - INTERVAL '6' DAY),
(19, 2, 'Beach Boulevard', 'Mountain View', 320.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '5' DAY, CURRENT_TIMESTAMP - INTERVAL '5' DAY),
(20, 2, 'City Center', 'Suburb East', 195.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '4' DAY, CURRENT_TIMESTAMP - INTERVAL '4' DAY),
(21, 2, 'Tech Campus', 'Shopping District', 225.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '3' DAY, CURRENT_TIMESTAMP - INTERVAL '3' DAY),
(22, 2, 'Historic Quarter', 'Modern Plaza', 260.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '2' DAY, CURRENT_TIMESTAMP - INTERVAL '2' DAY),
(23, 2, 'Lakefront', 'Hillside Village', 280.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '1' DAY, CURRENT_TIMESTAMP - INTERVAL '1' DAY),
(24, 2, 'Downtown Core', 'Airport Express', 350.00, 'COMPLETED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert Trips for Driver 3
INSERT INTO trips (id, driver_id, pickup_location, delivery_location, rate, status, completed_at, created_at) VALUES
(25, 3, 'Market Square', 'Warehouse District', 175.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '5' DAY, CURRENT_TIMESTAMP - INTERVAL '5' DAY),
(26, 3, 'Office Park', 'Data Center', 230.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '4' DAY, CURRENT_TIMESTAMP - INTERVAL '4' DAY),
(27, 3, 'Residential South', 'Commercial Zone', 160.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '3' DAY, CURRENT_TIMESTAMP - INTERVAL '3' DAY),
(28, 3, 'Food Court', 'Distribution Center', 195.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '2' DAY, CURRENT_TIMESTAMP - INTERVAL '2' DAY),
(29, 3, 'Pet Store', 'Veterinary Clinic', 140.00, 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '1' DAY, CURRENT_TIMESTAMP - INTERVAL '1' DAY);

-- Insert Available Trips (not assigned to any driver)
INSERT INTO trips (id, driver_id, pickup_location, delivery_location, rate, status, completed_at, created_at) VALUES
(10, NULL, 'Warehouse A', 'Retail Store 42', 500.00, 'AVAILABLE', NULL, CURRENT_TIMESTAMP),
(11, NULL, 'Factory North', 'Distribution Hub', 750.00, 'AVAILABLE', NULL, CURRENT_TIMESTAMP);
