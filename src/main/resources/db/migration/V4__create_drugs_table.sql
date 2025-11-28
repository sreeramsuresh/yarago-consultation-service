-- Drugs/Medications Master Data Table
CREATE TABLE drugs (
    id BIGSERIAL PRIMARY KEY,
    drug_code VARCHAR(50) UNIQUE NOT NULL,
    drug_name VARCHAR(200) NOT NULL,
    generic_name VARCHAR(200) NOT NULL,
    brand_name VARCHAR(200),
    manufacturer VARCHAR(200),

    -- Classification
    category VARCHAR(50) NOT NULL, -- ANTIBIOTIC, ANTI_INFLAMMATORY, LUBRICANT, ANTIGLAUCOMA, etc.
    drug_type VARCHAR(50) NOT NULL, -- EYE_DROPS, TABLET, CAPSULE, OINTMENT, INJECTION

    -- Dosage Information
    strength VARCHAR(100) NOT NULL, -- e.g., "5mg", "0.5%", "500mg"
    unit VARCHAR(20) NOT NULL, -- mg, ml, %, IU
    packaging VARCHAR(200), -- e.g., "5ml bottle", "10 tablets strip"
    administration VARCHAR(50), -- ORAL, TOPICAL, OPHTHALMIC, INTRAVENOUS, INTRAMUSCULAR

    -- Common Usage Templates (stored as JSON arrays)
    common_dosages TEXT, -- JSON array: ["1 drop", "2 drops", "1 tablet"]
    common_frequencies TEXT, -- JSON array: ["TDS", "BD", "QID", "OD"]
    common_durations TEXT, -- JSON array: ["7 days", "14 days", "1 month"]
    default_instructions TEXT,

    -- Clinical Information (stored as JSON arrays)
    precautions TEXT, -- JSON array of precautions
    side_effects TEXT, -- JSON array of side effects
    contraindications TEXT, -- JSON array of contraindications

    -- Pricing and Inventory
    price_per_unit DECIMAL(10, 2),

    -- Regulatory
    requires_prescription BOOLEAN NOT NULL DEFAULT true,
    is_controlled BOOLEAN NOT NULL DEFAULT false, -- For controlled substances

    -- Status
    is_active BOOLEAN NOT NULL DEFAULT true,
    sort_order INTEGER NOT NULL DEFAULT 0,

    -- Audit
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for efficient querying
CREATE INDEX idx_drug_code ON drugs(drug_code);
CREATE INDEX idx_drug_name ON drugs(drug_name);
CREATE INDEX idx_generic_name ON drugs(generic_name);
CREATE INDEX idx_brand_name ON drugs(brand_name);
CREATE INDEX idx_category ON drugs(category);
CREATE INDEX idx_drug_type ON drugs(drug_type);
CREATE INDEX idx_is_active ON drugs(is_active);
CREATE INDEX idx_drug_name_search ON drugs(LOWER(drug_name));
CREATE INDEX idx_generic_name_search ON drugs(LOWER(generic_name));

-- Full-text search index for drug search
CREATE INDEX idx_drug_search ON drugs USING gin(to_tsvector('english', drug_name || ' ' || generic_name || ' ' || COALESCE(brand_name, '')));

-- Comments for documentation
COMMENT ON TABLE drugs IS 'Master data table for drugs/medications used in ophthalmology';
COMMENT ON COLUMN drugs.drug_code IS 'Unique code for the drug';
COMMENT ON COLUMN drugs.category IS 'Drug category: ANTIBIOTIC, ANTI_INFLAMMATORY, LUBRICANT, ANTIGLAUCOMA, STEROID, NSAID, etc.';
COMMENT ON COLUMN drugs.drug_type IS 'Form: EYE_DROPS, TABLET, CAPSULE, OINTMENT, INJECTION, SYRUP';
COMMENT ON COLUMN drugs.is_controlled IS 'True if this is a controlled substance requiring special tracking';
