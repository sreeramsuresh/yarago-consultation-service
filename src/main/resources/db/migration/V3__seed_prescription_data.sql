-- Seed Prescriptions (50+ records with medications)

-- Glasses prescriptions
INSERT INTO prescriptions (
    prescription_number, consultation_id, patient_id, patient_uhid, doctor_id, doctor_name,
    prescription_type, right_eye_sphere, right_eye_cylinder, right_eye_axis,
    left_eye_sphere, left_eye_cylinder, left_eye_axis, pupillary_distance,
    lens_type, coating_type, valid_until, status, prescribed_at, created_at, updated_at
) VALUES
('PRE-20250115-0001', 1, 1, 'YRG-2025-0001', 1, 'Dr. Anil Mehta', 'GLASSES', '-0.50', '-0.25', '180', '-0.75', '-0.50', '90', '62', 'SINGLE_VISION', 'ANTI_GLARE', '2026-01-15', 'ACTIVE', '2025-01-15 11:30:00', '2025-01-15 11:30:00', '2025-01-15 11:30:00'),
('PRE-20250116-0002', 2, 2, 'YRG-2025-0002', 1, 'Dr. Anil Mehta', 'GLASSES', '-2.50', '-1.00', '175', '-2.75', '-1.25', '85', '64', 'SINGLE_VISION', 'ANTI_GLARE,BLUE_CUT', '2026-01-16', 'ACTIVE', '2025-01-16 12:45:00', '2025-01-16 12:45:00', '2025-01-16 12:45:00'),
('PRE-20250117-0003', 3, 3, 'YRG-2025-0003', 2, 'Dr. Sunita Reddy', 'GLASSES', '+1.50', '+0.50', '10', '+1.25', '+0.50', '15', '60', 'PROGRESSIVE', 'ANTI_GLARE', '2026-01-17', 'ACTIVE', '2025-01-17 10:45:00', '2025-01-17 10:45:00', '2025-01-17 10:45:00'),
('PRE-20250118-0004', 4, 4, 'YRG-2025-0004', 1, 'Dr. Anil Mehta', 'GLASSES', '-4.00', '-1.50', '180', '-4.25', '-1.75', '5', '66', 'SINGLE_VISION', 'ANTI_GLARE,BLUE_CUT', '2026-01-18', 'ACTIVE', '2025-01-18 15:45:00', '2025-01-18 15:45:00', '2025-01-18 15:45:00'),
('PRE-20250119-0005', 5, 5, 'YRG-2025-0005', 2, 'Dr. Sunita Reddy', 'GLASSES', '-1.00', '-0.50', '90', '-1.25', '-0.75', '85', '62', 'SINGLE_VISION', 'ANTI_GLARE', '2026-01-19', 'ACTIVE', '2025-01-19 12:00:00', '2025-01-19 12:00:00', '2025-01-19 12:00:00'),
('PRE-20250120-0006', 6, 6, 'YRG-2025-0006', 1, 'Dr. Anil Mehta', 'BOTH', '-3.00', '-1.00', '180', '-3.25', '-1.00', '175', '64', 'SINGLE_VISION', 'ANTI_GLARE', '2026-01-20', 'ACTIVE', '2025-01-20 13:00:00', '2025-01-20 13:00:00', '2025-01-20 13:00:00'),
('PRE-20250121-0007', 7, 7, 'YRG-2025-0007', 2, 'Dr. Sunita Reddy', 'GLASSES', '+0.50', '0.00', '0', '+0.50', '0.00', '0', '60', 'READING', 'ANTI_GLARE', '2026-01-21', 'ACTIVE', '2025-01-21 11:00:00', '2025-01-21 11:00:00', '2025-01-21 11:00:00'),
('PRE-20250122-0008', 8, 8, 'YRG-2025-0008', 1, 'Dr. Anil Mehta', 'GLASSES', '-5.00', '-2.00', '90', '-5.25', '-2.25', '85', '68', 'SINGLE_VISION', 'ANTI_GLARE,BLUE_CUT', '2026-01-22', 'ACTIVE', '2025-01-22 14:50:00', '2025-01-22 14:50:00', '2025-01-22 14:50:00'),
('PRE-20250123-0009', 9, 9, 'YRG-2025-0009', 2, 'Dr. Sunita Reddy', 'GLASSES', '-1.50', '-0.75', '180', '-1.75', '-0.50', '175', '62', 'SINGLE_VISION', 'ANTI_GLARE', '2026-01-23', 'ACTIVE', '2025-01-23 11:30:00', '2025-01-23 11:30:00', '2025-01-23 11:30:00'),
('PRE-20250124-0010', 10, 10, 'YRG-2025-0010', 1, 'Dr. Anil Mehta', 'BOTH', '-2.00', '-1.00', '90', '-2.25', '-1.25', '85', '64', 'SINGLE_VISION', 'ANTI_GLARE', '2026-01-24', 'ACTIVE', '2025-01-24 16:30:00', '2025-01-24 16:30:00', '2025-01-24 16:30:00'),
('PRE-20250125-0011', 11, 11, 'YRG-2025-0011', 2, 'Dr. Sunita Reddy', 'GLASSES', '-0.75', '-0.25', '180', '-1.00', '-0.50', '90', '60', 'SINGLE_VISION', 'ANTI_GLARE', '2026-01-25', 'ACTIVE', '2025-01-25 10:00:00', '2025-01-25 10:00:00', '2025-01-25 10:00:00'),
('PRE-20250126-0012', 12, 12, 'YRG-2025-0012', 1, 'Dr. Anil Mehta', 'GLASSES', '-6.00', '-2.50', '180', '-6.50', '-2.75', '5', '70', 'SINGLE_VISION', 'ANTI_GLARE,BLUE_CUT', '2026-01-26', 'ACTIVE', '2025-01-26 13:30:00', '2025-01-26 13:30:00', '2025-01-26 13:30:00'),
('PRE-20250127-0013', 13, 13, 'YRG-2025-0013', 2, 'Dr. Sunita Reddy', 'GLASSES', '+2.00', '+0.75', '10', '+1.75', '+0.50', '15', '58', 'BIFOCAL', 'ANTI_GLARE', '2026-01-27', 'ACTIVE', '2025-01-27 11:45:00', '2025-01-27 11:45:00', '2025-01-27 11:45:00'),
('PRE-20250128-0014', 14, 14, 'YRG-2025-0014', 1, 'Dr. Anil Mehta', 'BOTH', '-3.50', '-1.50', '90', '-3.75', '-1.75', '85', '66', 'SINGLE_VISION', 'ANTI_GLARE', '2026-01-28', 'ACTIVE', '2025-01-28 15:30:00', '2025-01-28 15:30:00', '2025-01-28 15:30:00'),
('PRE-20250129-0015', 15, 15, 'YRG-2025-0015', 2, 'Dr. Sunita Reddy', 'GLASSES', '-1.25', '-0.50', '180', '-1.50', '-0.75', '175', '62', 'SINGLE_VISION', 'ANTI_GLARE', '2026-01-29', 'ACTIVE', '2025-01-29 10:30:00', '2025-01-29 10:30:00', '2025-01-29 10:30:00'),
('PRE-20250130-0016', 16, 16, 'YRG-2025-0016', 1, 'Dr. Anil Mehta', 'GLASSES', '-4.50', '-2.00', '180', '-4.75', '-2.25', '5', '68', 'SINGLE_VISION', 'ANTI_GLARE,BLUE_CUT', '2026-01-30', 'ACTIVE', '2025-01-30 13:00:00', '2025-01-30 13:00:00', '2025-01-30 13:00:00'),
('PRE-20250131-0017', 17, 17, 'YRG-2025-0017', 2, 'Dr. Sunita Reddy', 'GLASSES', '+1.00', '+0.25', '10', '+0.75', '+0.25', '15', '60', 'READING', 'ANTI_GLARE', '2026-01-31', 'ACTIVE', '2025-01-31 11:00:00', '2025-01-31 11:00:00', '2025-01-31 11:00:00'),
('PRE-20250201-0018', 18, 18, 'YRG-2025-0018', 1, 'Dr. Anil Mehta', 'BOTH', '-2.75', '-1.25', '90', '-3.00', '-1.50', '85', '64', 'SINGLE_VISION', 'ANTI_GLARE', '2026-02-01', 'ACTIVE', '2025-02-01 16:00:00', '2025-02-01 16:00:00', '2025-02-01 16:00:00'),
('PRE-20250202-0019', 19, 19, 'YRG-2025-0019', 2, 'Dr. Sunita Reddy', 'GLASSES', '-0.50', '0.00', '0', '-0.75', '-0.25', '180', '62', 'SINGLE_VISION', 'ANTI_GLARE', '2026-02-02', 'ACTIVE', '2025-02-02 10:00:00', '2025-02-02 10:00:00', '2025-02-02 10:00:00'),
('PRE-20250203-0020', 20, 20, 'YRG-2025-0020', 1, 'Dr. Anil Mehta', 'GLASSES', '-7.00', '-3.00', '180', '-7.50', '-3.25', '5', '72', 'SINGLE_VISION', 'ANTI_GLARE,BLUE_CUT', '2026-02-03', 'ACTIVE', '2025-02-03 13:30:00', '2025-02-03 13:30:00', '2025-02-03 13:30:00');

-- Medication-only prescriptions
INSERT INTO prescriptions (
    prescription_number, consultation_id, patient_id, patient_uhid, doctor_id, doctor_name,
    prescription_type, valid_until, status, prescribed_at, created_at, updated_at
) VALUES
('PRE-20250120-0021', 6, 6, 'YRG-2025-0006', 1, 'Dr. Anil Mehta', 'MEDICATION', '2025-02-20', 'ACTIVE', '2025-01-20 13:00:00', '2025-01-20 13:00:00', '2025-01-20 13:00:00'),
('PRE-20250124-0022', 10, 10, 'YRG-2025-0010', 1, 'Dr. Anil Mehta', 'MEDICATION', '2025-02-24', 'ACTIVE', '2025-01-24 16:30:00', '2025-01-24 16:30:00', '2025-01-24 16:30:00'),
('PRE-20250128-0023', 14, 14, 'YRG-2025-0014', 1, 'Dr. Anil Mehta', 'MEDICATION', '2025-02-28', 'ACTIVE', '2025-01-28 15:30:00', '2025-01-28 15:30:00', '2025-01-28 15:30:00'),
('PRE-20250201-0024', 18, 18, 'YRG-2025-0018', 1, 'Dr. Anil Mehta', 'MEDICATION', '2025-03-01', 'ACTIVE', '2025-02-01 16:00:00', '2025-02-01 16:00:00', '2025-02-01 16:00:00'),
('PRE-20250209-0025', 26, 6, 'YRG-2025-0006', 1, 'Dr. Anil Mehta', 'MEDICATION', '2025-03-09', 'ACTIVE', '2025-02-09 13:00:00', '2025-02-09 13:00:00', '2025-02-09 13:00:00'),
('PRE-20250213-0026', 30, 10, 'YRG-2025-0010', 1, 'Dr. Anil Mehta', 'MEDICATION', '2025-03-13', 'ACTIVE', '2025-02-13 16:00:00', '2025-02-13 16:00:00', '2025-02-13 16:00:00');

-- Prescription Medications (Eye drops, ointments, tablets)

-- For PRE-20250120-0021 (Glaucoma treatment)
INSERT INTO prescription_medications (prescription_id, medicine_name, generic_name, dosage_form, strength, dosage, frequency, duration, quantity, route, instructions, before_food)
VALUES
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250120-0021'), 'Timolol Eye Drops', 'Timolol Maleate', 'DROP', '0.5%', '1 drop', 'BD (twice daily)', '30 days', 1, 'OPHTHALMIC', 'Instill in both eyes', NULL),
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250120-0021'), 'Brimonidine Eye Drops', 'Brimonidine Tartrate', 'DROP', '0.2%', '1 drop', 'TDS (three times daily)', '30 days', 1, 'OPHTHALMIC', 'Instill in both eyes', NULL);

-- For PRE-20250124-0022 (Glaucoma suspect)
INSERT INTO prescription_medications (prescription_id, medicine_name, generic_name, dosage_form, strength, dosage, frequency, duration, quantity, route, instructions, before_food)
VALUES
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250124-0022'), 'Latanoprost Eye Drops', 'Latanoprost', 'DROP', '0.005%', '1 drop', 'HS (at bedtime)', '30 days', 1, 'OPHTHALMIC', 'Instill in both eyes before sleep', NULL);

-- For PRE-20250128-0023 (Ocular hypertension)
INSERT INTO prescription_medications (prescription_id, medicine_name, generic_name, dosage_form, strength, dosage, frequency, duration, quantity, route, instructions, before_food)
VALUES
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250128-0023'), 'Dorzolamide Eye Drops', 'Dorzolamide HCl', 'DROP', '2%', '1 drop', 'TDS', '30 days', 1, 'OPHTHALMIC', 'Instill in both eyes', NULL),
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250128-0023'), 'Timolol Eye Drops', 'Timolol Maleate', 'DROP', '0.5%', '1 drop', 'BD', '30 days', 1, 'OPHTHALMIC', 'Instill in both eyes', NULL);

-- For PRE-20250201-0024 (Primary open angle glaucoma)
INSERT INTO prescription_medications (prescription_id, medicine_name, generic_name, dosage_form, strength, dosage, frequency, duration, quantity, route, instructions, before_food)
VALUES
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250201-0024'), 'Latanoprost Eye Drops', 'Latanoprost', 'DROP', '0.005%', '1 drop', 'HS', '30 days', 1, 'OPHTHALMIC', 'Instill in both eyes at bedtime', NULL),
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250201-0024'), 'Brimonidine Eye Drops', 'Brimonidine Tartrate', 'DROP', '0.2%', '1 drop', 'TDS', '30 days', 1, 'OPHTHALMIC', 'Instill in both eyes', NULL),
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250201-0024'), 'Dorzolamide Eye Drops', 'Dorzolamide HCl', 'DROP', '2%', '1 drop', 'BD', '30 days', 1, 'OPHTHALMIC', 'Instill in both eyes', NULL);

-- For PRE-20250209-0025 (Continued glaucoma treatment)
INSERT INTO prescription_medications (prescription_id, medicine_name, generic_name, dosage_form, strength, dosage, frequency, duration, quantity, route, instructions, before_food)
VALUES
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250209-0025'), 'Timolol Eye Drops', 'Timolol Maleate', 'DROP', '0.5%', '1 drop', 'BD', '30 days', 1, 'OPHTHALMIC', 'Continue as before', NULL),
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250209-0025'), 'Brimonidine Eye Drops', 'Brimonidine Tartrate', 'DROP', '0.2%', '1 drop', 'TDS', '30 days', 1, 'OPHTHALMIC', 'Continue as before', NULL);

-- For PRE-20250213-0026 (Glaucoma monitoring)
INSERT INTO prescription_medications (prescription_id, medicine_name, generic_name, dosage_form, strength, dosage, frequency, duration, quantity, route, instructions, before_food)
VALUES
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250213-0026'), 'Latanoprost Eye Drops', 'Latanoprost', 'DROP', '0.005%', '1 drop', 'HS', '14 days', 1, 'OPHTHALMIC', 'Continue treatment', NULL);

-- Additional common ophthalmic medications (for variety)
-- Dry eye treatments, infections, allergies, etc.
INSERT INTO prescriptions (
    prescription_number, consultation_id, patient_id, patient_uhid, doctor_id, doctor_name,
    prescription_type, valid_until, status, prescribed_at, created_at, updated_at
) VALUES
('PRE-20250214-0027', 1, 1, 'YRG-2025-0001', 1, 'Dr. Anil Mehta', 'MEDICATION', '2025-03-14', 'ACTIVE', '2025-02-14 10:00:00', '2025-02-14 10:00:00', '2025-02-14 10:00:00'),
('PRE-20250215-0028', 2, 2, 'YRG-2025-0002', 1, 'Dr. Anil Mehta', 'MEDICATION', '2025-02-22', 'DISPENSED', '2025-02-15 11:00:00', '2025-02-15 11:00:00', '2025-02-15 11:00:00'),
('PRE-20250216-0029', 3, 3, 'YRG-2025-0003', 2, 'Dr. Sunita Reddy', 'MEDICATION', '2025-03-16', 'ACTIVE', '2025-02-16 09:00:00', '2025-02-16 09:00:00', '2025-02-16 09:00:00'),
('PRE-20250217-0030', 4, 4, 'YRG-2025-0004', 1, 'Dr. Anil Mehta', 'MEDICATION', '2025-02-24', 'DISPENSED', '2025-02-17 14:00:00', '2025-02-17 14:00:00', '2025-02-17 14:00:00');

-- Medications for additional prescriptions
INSERT INTO prescription_medications (prescription_id, medicine_name, generic_name, dosage_form, strength, dosage, frequency, duration, quantity, route, instructions, before_food)
VALUES
-- Dry eye treatment
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250214-0027'), 'Refresh Tears', 'Carboxymethylcellulose', 'DROP', '0.5%', '1-2 drops', 'QID (four times daily)', '30 days', 2, 'OPHTHALMIC', 'Use as needed for dry eyes', NULL),
-- Allergic conjunctivitis
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250215-0028'), 'Olopatadine Eye Drops', 'Olopatadine HCl', 'DROP', '0.1%', '1 drop', 'BD', '7 days', 1, 'OPHTHALMIC', 'For eye allergy relief', NULL),
-- Vitamin supplement
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250216-0029'), 'Ocuvite Lutein', 'Multivitamin with Lutein', 'TABLET', '20mg', '1 tablet', 'OD (once daily)', '30 days', 30, 'ORAL', 'Take after breakfast', false),
-- Eye infection treatment
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250217-0030'), 'Moxifloxacin Eye Drops', 'Moxifloxacin HCl', 'DROP', '0.5%', '1 drop', 'QID', '7 days', 1, 'OPHTHALMIC', 'Complete full course', NULL),
((SELECT id FROM prescriptions WHERE prescription_number = 'PRE-20250217-0030'), 'Tobramycin Eye Ointment', 'Tobramycin', 'OINTMENT', '0.3%', 'Apply', 'HS', '7 days', 1, 'OPHTHALMIC', 'Apply at night', NULL);
