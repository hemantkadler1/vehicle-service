-- Drop old global unique indexes
ALTER TABLE vehicles DROP INDEX plate_number;
ALTER TABLE emergency_requests DROP INDEX emergency_code;

-- Add composite unique constraints per hospital
ALTER TABLE vehicles ADD CONSTRAINT uq_vehicles_plate_hospital UNIQUE (plate_number, hospital_code);
ALTER TABLE emergency_requests ADD CONSTRAINT uq_emergency_requests_code_hospital UNIQUE (emergency_code, hospital_code);
