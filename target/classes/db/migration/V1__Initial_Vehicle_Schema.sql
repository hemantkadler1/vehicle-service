CREATE TABLE IF NOT EXISTS vehicles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    plate_number VARCHAR(50) NOT NULL UNIQUE,
    type VARCHAR(30) NOT NULL,
    model VARCHAR(100) NOT NULL,
    driver_name VARCHAR(100) NOT NULL DEFAULT 'Unassigned',
    status VARCHAR(30) NOT NULL DEFAULT 'Available',
    insurance_expiry VARCHAR(30) NOT NULL,
    puc_expiry VARCHAR(30) NOT NULL,
    hospital_code VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS drivers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    license_number VARCHAR(50) NOT NULL UNIQUE,
    license_validity VARCHAR(30) NOT NULL,
    shift VARCHAR(30) NOT NULL,
    contact VARCHAR(30) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'On Duty',
    hospital_code VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS emergency_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    emergency_code VARCHAR(50) NOT NULL UNIQUE,
    timestamp VARCHAR(30) NOT NULL,
    location VARCHAR(200) NOT NULL,
    patient_name VARCHAR(100) NOT NULL,
    condition_desc VARCHAR(200) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'Pending',
    assigned_vehicle_id VARCHAR(50),
    assigned_driver VARCHAR(100),
    hospital_code VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS trip_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    trip_date VARCHAR(30) NOT NULL,
    vehicle_plate VARCHAR(50) NOT NULL,
    driver_name VARCHAR(100) NOT NULL,
    origin VARCHAR(150) NOT NULL,
    destination VARCHAR(150) NOT NULL,
    purpose VARCHAR(200) NOT NULL,
    distance_km DOUBLE NOT NULL,
    fuel_used_l DOUBLE NOT NULL,
    hospital_code VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS maintenance_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    vehicle_plate VARCHAR(50) NOT NULL,
    service_date VARCHAR(30) NOT NULL,
    type VARCHAR(100) NOT NULL,
    cost DOUBLE NOT NULL,
    notes TEXT,
    hospital_code VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Seed Initial Vehicles
INSERT INTO vehicles (plate_number, type, model, driver_name, status, insurance_expiry, puc_expiry, hospital_code)
VALUES
('MH-12-PQ-9081', 'Ambulance', 'Force Traveller (Advanced Life Support)', 'Ramesh Kumar', 'Available', '2027-01-15', '2026-06-25', 'HSP202601'),
('MH-12-AS-4521', 'Ambulance', 'Tata Winger (Basic Life Support)', 'Sunil Shinde', 'Available', '2026-05-10', '2026-09-30', 'HSP202601'),
('MH-12-DF-7612', 'Staff Bus', 'Eicher Skyline Pro (32 Seater)', 'Devendra Patil', 'In Service', '2026-12-10', '2026-07-02', 'HSP202601'),
('MH-12-GH-3398', 'Equipment Van', 'Mahindra Bolero Pickup', 'Vikas Gade', 'Maintenance', '2026-11-20', '2026-05-30', 'HSP202601');

-- Seed Drivers
INSERT INTO drivers (name, license_number, license_validity, shift, contact, status, hospital_code)
VALUES
('Ramesh Kumar', 'DL-1420180092', '2031-04-12', 'Morning', '+91 98765 43210', 'On Duty', 'HSP202601'),
('Sunil Shinde', 'DL-1520194412', '2026-06-20', 'Night', '+91 98220 11334', 'On Duty', 'HSP202601'),
('Devendra Patil', 'DL-1220109923', '2029-11-05', 'Morning', '+91 94223 88122', 'On Duty', 'HSP202601'),
('Vikas Gade', 'DL-1620210087', '2034-08-25', 'Evening', '+91 88884 99001', 'On Duty', 'HSP202601'),
('Amit Yadav', 'DL-1920240998', '2035-02-14', 'Evening', '+91 77760 55112', 'Off Duty', 'HSP202601');

-- Seed Emergencies
INSERT INTO emergency_requests (emergency_code, timestamp, location, patient_name, condition_desc, status, assigned_vehicle_id, assigned_driver, hospital_code)
VALUES
('e-1', '17:45:10', 'Sector 4, Green View Apartments', 'Aarav Mehta', 'Cardiac Arrest Symptoms', 'Pending', NULL, NULL, 'HSP202601'),
('e-2', '17:50:30', 'National Highway 48, Mile 24', 'Unknown (Traffic Incident)', 'Multiple Trauma Injuries', 'Pending', NULL, NULL, 'HSP202601'),
('e-3', '16:20:00', 'Lake Circle Road, Block B', 'Mrs. Sen', 'Severe Asthma Attack', 'Resolved', 'MH-12-PQ-9081', 'Ramesh Kumar', 'HSP202601');

-- Seed Trip Logs
INSERT INTO trip_records (trip_date, vehicle_plate, driver_name, origin, destination, purpose, distance_km, fuel_used_l, hospital_code)
VALUES
('2026-06-17', 'MH-12-PQ-9081', 'Ramesh Kumar', 'Hospital HQ', 'Lake Circle Road, Block B', 'Emergency Dispatch', 12.4, 1.8, 'HSP202601'),
('2026-06-16', 'MH-12-DF-7612', 'Devendra Patil', 'Hospital HQ', 'City Nursing College', 'Staff Drop-off', 22.0, 4.5, 'HSP202601');

-- Seed Maintenance Logs
INSERT INTO maintenance_logs (vehicle_plate, service_date, type, cost, notes, hospital_code)
VALUES
('MH-12-GH-3398', '2026-06-15', 'Engine Overhaul', 14500, 'Piston ring replacement & radiator flush.', 'HSP202601'),
('MH-12-AS-4521', '2026-05-20', 'Tire Rotation', 2400, 'Replaced front left tire, balance verified.', 'HSP202601');
