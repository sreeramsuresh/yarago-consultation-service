-- Optometry Examinations Table
CREATE TABLE optometry_examinations (
    id BIGSERIAL PRIMARY KEY,
    examination_number VARCHAR(50) UNIQUE NOT NULL,
    appointment_id BIGINT NOT NULL,
    patient_id BIGINT NOT NULL,
    patient_uhid VARCHAR(50) NOT NULL,
    optometrist_id BIGINT NOT NULL,
    optometrist_name VARCHAR(100) NOT NULL,

    -- Vision Tests (Encrypted)
    right_eye_distance_vision TEXT,
    left_eye_distance_vision TEXT,
    right_eye_near_vision TEXT,
    left_eye_near_vision TEXT,
    right_eye_with_glasses TEXT,
    left_eye_with_glasses TEXT,

    -- Refraction Data (Encrypted)
    right_eye_sphere TEXT,
    right_eye_cylinder TEXT,
    right_eye_axis TEXT,
    left_eye_sphere TEXT,
    left_eye_cylinder TEXT,
    left_eye_axis TEXT,
    right_eye_add TEXT,
    left_eye_add TEXT,
    pupillary_distance TEXT,

    -- Intraocular Pressure (Encrypted)
    right_eye_iop TEXT,
    left_eye_iop TEXT,
    iop_method VARCHAR(50),

    -- Dilation Information
    dilation_required BOOLEAN,
    dilation_done_at TIMESTAMP,
    dilation_drop_used VARCHAR(100),

    -- Device Readings (JSON)
    auto_refractometer_readings TEXT,
    keratometry_readings TEXT,

    -- Notes (Encrypted)
    notes TEXT,

    status VARCHAR(30) NOT NULL DEFAULT 'IN_PROGRESS',
    examined_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Doctor Consultations Table
CREATE TABLE doctor_consultations (
    id BIGSERIAL PRIMARY KEY,
    consultation_number VARCHAR(50) UNIQUE NOT NULL,
    appointment_id BIGINT NOT NULL,
    patient_id BIGINT NOT NULL,
    patient_uhid VARCHAR(50) NOT NULL,
    doctor_id BIGINT NOT NULL,
    doctor_name VARCHAR(100) NOT NULL,
    optometry_examination_id BIGINT,

    -- Chief Complaints and History (All Encrypted)
    chief_complaint TEXT,
    history_of_present_illness TEXT,
    past_ocular_history TEXT,
    medical_history TEXT,
    family_history TEXT,
    allergies TEXT,

    -- Examination Findings (All Encrypted)
    right_eye_anterior_segment TEXT,
    left_eye_anterior_segment TEXT,
    right_eye_posterior_segment TEXT,
    left_eye_posterior_segment TEXT,
    right_eye_fundus TEXT,
    left_eye_fundus TEXT,
    additional_findings TEXT,

    -- Diagnosis (Encrypted)
    diagnosis TEXT,
    differential_diagnosis TEXT,

    -- Treatment Plan (Encrypted)
    treatment_plan TEXT,
    follow_up_advice TEXT,
    follow_up_date DATE,
    investigations_advised TEXT,

    -- Referral Information
    referred_to VARCHAR(100),
    referral_reason TEXT,

    status VARCHAR(30) NOT NULL DEFAULT 'IN_PROGRESS',
    consulted_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Prescriptions Table
CREATE TABLE prescriptions (
    id BIGSERIAL PRIMARY KEY,
    prescription_number VARCHAR(50) UNIQUE NOT NULL,
    consultation_id BIGINT NOT NULL,
    patient_id BIGINT NOT NULL,
    patient_uhid VARCHAR(50) NOT NULL,
    doctor_id BIGINT NOT NULL,
    doctor_name VARCHAR(100) NOT NULL,
    prescription_type VARCHAR(30) NOT NULL,

    -- Glasses Prescription (All Encrypted)
    right_eye_sphere TEXT,
    right_eye_cylinder TEXT,
    right_eye_axis TEXT,
    right_eye_add TEXT,
    left_eye_sphere TEXT,
    left_eye_cylinder TEXT,
    left_eye_axis TEXT,
    left_eye_add TEXT,
    pupillary_distance TEXT,
    lens_type VARCHAR(100),
    coating_type VARCHAR(200),
    frame_advice TEXT,

    -- Validity
    valid_until DATE,
    notes TEXT,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    prescribed_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Prescription Medications Table
CREATE TABLE prescription_medications (
    id BIGSERIAL PRIMARY KEY,
    prescription_id BIGINT NOT NULL REFERENCES prescriptions(id) ON DELETE CASCADE,
    medicine_name VARCHAR(200) NOT NULL,
    generic_name VARCHAR(200),
    dosage_form VARCHAR(30) NOT NULL,
    strength VARCHAR(100),
    dosage TEXT,
    frequency TEXT,
    duration VARCHAR(50),
    quantity INTEGER,
    route VARCHAR(30),
    instructions TEXT,
    before_food BOOLEAN,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for Optometry Examinations
CREATE INDEX idx_examination_number ON optometry_examinations(examination_number);
CREATE INDEX idx_appointment_id ON optometry_examinations(appointment_id);
CREATE INDEX idx_patient_uhid ON optometry_examinations(patient_uhid);
CREATE INDEX idx_optometrist_id ON optometry_examinations(optometrist_id);
CREATE INDEX idx_status ON optometry_examinations(status);
CREATE INDEX idx_examined_at ON optometry_examinations(examined_at);

-- Indexes for Doctor Consultations
CREATE INDEX idx_consultation_number ON doctor_consultations(consultation_number);
CREATE INDEX idx_consultation_appointment ON doctor_consultations(appointment_id);
CREATE INDEX idx_consultation_patient ON doctor_consultations(patient_uhid);
CREATE INDEX idx_doctor_id ON doctor_consultations(doctor_id);
CREATE INDEX idx_consultation_status ON doctor_consultations(status);
CREATE INDEX idx_consulted_at ON doctor_consultations(consulted_at);

-- Indexes for Prescriptions
CREATE INDEX idx_prescription_number ON prescriptions(prescription_number);
CREATE INDEX idx_prescription_consultation ON prescriptions(consultation_id);
CREATE INDEX idx_prescription_patient ON prescriptions(patient_uhid);
CREATE INDEX idx_prescription_doctor ON prescriptions(doctor_id);
CREATE INDEX idx_prescription_status ON prescriptions(status);
CREATE INDEX idx_valid_until ON prescriptions(valid_until);

-- Indexes for Prescription Medications
CREATE INDEX idx_medication_prescription ON prescription_medications(prescription_id);
CREATE INDEX idx_medicine_name ON prescription_medications(medicine_name);

-- Comments for documentation
COMMENT ON TABLE optometry_examinations IS 'Stores optometry examination data with encrypted clinical information';
COMMENT ON TABLE doctor_consultations IS 'Stores doctor consultation data with encrypted clinical findings';
COMMENT ON TABLE prescriptions IS 'Stores prescription data (glasses and medications) with encryption';
COMMENT ON TABLE prescription_medications IS 'Stores individual medications in prescriptions';
