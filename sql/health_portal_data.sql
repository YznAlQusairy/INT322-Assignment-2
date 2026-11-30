USE health_portal_db;

-- Demo password for BOTH accounts: password
-- These are salted SHA-256 hashes. Replace the demo passwords before using real data.
INSERT INTO users (username, password_hash, full_name, role)
VALUES
('patient1', 'SHA-256$SU5UMzIyX0RFTU9fU0FMVF8yMDI2$c358421ffdd905b4b5c3e2be163b0bf3037f6a3382ff376cb8ffd90bdd3f6249', 'Demo Patient', 'PATIENT'),
('staff1',   'SHA-256$SU5UMzIyX0RFTU9fU0FMVF8yMDI2$c358421ffdd905b4b5c3e2be163b0bf3037f6a3382ff376cb8ffd90bdd3f6249', 'Demo Medical Staff', 'STAFF')
ON DUPLICATE KEY UPDATE
    password_hash = VALUES(password_hash),
    full_name = VALUES(full_name),
    role = VALUES(role);

INSERT INTO appointments (patient_username, department, appointment_date, symptoms, status)
SELECT 'patient1', 'General Medicine', CURDATE() + INTERVAL 2 DAY,
       'Recurring headache and mild fever.', 'PENDING'
WHERE NOT EXISTS (
    SELECT 1 FROM appointments
    WHERE patient_username = 'patient1' AND symptoms = 'Recurring headache and mild fever.'
);

INSERT INTO appointments (patient_username, department, appointment_date, symptoms, status)
SELECT 'patient1', 'Dentistry', CURDATE() - INTERVAL 10 DAY,
       'Routine dental check-up.', 'COMPLETED'
WHERE NOT EXISTS (
    SELECT 1 FROM appointments
    WHERE patient_username = 'patient1' AND symptoms = 'Routine dental check-up.'
);
