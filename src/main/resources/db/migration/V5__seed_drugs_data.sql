-- Seed Common Ophthalmic Drugs
-- Category: ANTIBIOTIC (Eye Drops)
INSERT INTO drugs (drug_code, drug_name, generic_name, brand_name, manufacturer, category, drug_type, strength, unit, packaging, administration, common_dosages, common_frequencies, common_durations, default_instructions, requires_prescription, is_controlled, is_active, sort_order, price_per_unit) VALUES
('MED001', 'Moxifloxacin Eye Drops', 'Moxifloxacin', 'Vigamox', 'Alcon', 'ANTIBIOTIC', 'EYE_DROPS', '0.5', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop", "2 drops"]', '["QID", "TDS", "BD"]', '["7 days", "5 days", "3 days"]', 'Instill in affected eye(s)', true, false, true, 1, 245.00),
('MED002', 'Tobramycin Eye Drops', 'Tobramycin', 'Tobrex', 'Alcon', 'ANTIBIOTIC', 'EYE_DROPS', '0.3', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop", "2 drops"]', '["QID", "BD"]', '["7 days", "5 days"]', 'Instill in affected eye(s)', true, false, true, 2, 185.00),
('MED003', 'Ofloxacin Eye Drops', 'Ofloxacin', 'Floxip', 'Cipla', 'ANTIBIOTIC', 'EYE_DROPS', '0.3', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop", "2 drops"]', '["QID", "TDS"]', '["7 days", "5 days"]', 'Instill in affected eye(s)', true, false, true, 3, 85.00);

-- Category: ANTI_INFLAMMATORY (Eye Drops)
INSERT INTO drugs (drug_code, drug_name, generic_name, brand_name, manufacturer, category, drug_type, strength, unit, packaging, administration, common_dosages, common_frequencies, common_durations, default_instructions, requires_prescription, is_controlled, is_active, sort_order, price_per_unit) VALUES
('MED004', 'Prednisolone Acetate Eye Drops', 'Prednisolone Acetate', 'Pred Forte', 'Allergan', 'STEROID', 'EYE_DROPS', '1', '%', '10ml bottle', 'OPHTHALMIC', '["1 drop", "2 drops"]', '["QID", "TDS", "BD", "HS"]', '["7 days", "14 days", "21 days"]', 'Shake well before use. Instill in affected eye(s)', true, false, true, 4, 195.00),
('MED005', 'Dexamethasone Eye Drops', 'Dexamethasone', 'Maxidex', 'Alcon', 'STEROID', 'EYE_DROPS', '0.1', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["QID", "TDS"]', '["7 days", "14 days"]', 'Instill in affected eye(s)', true, false, true, 5, 165.00),
('MED006', 'Ketorolac Eye Drops', 'Ketorolac Tromethamine', 'Acular', 'Allergan', 'NSAID', 'EYE_DROPS', '0.5', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["QID", "TDS"]', '["7 days", "3 days"]', 'Instill in affected eye(s)', true, false, true, 6, 225.00);

-- Category: LUBRICANT (Eye Drops)
INSERT INTO drugs (drug_code, drug_name, generic_name, brand_name, manufacturer, category, drug_type, strength, unit, packaging, administration, common_dosages, common_frequencies, common_durations, default_instructions, requires_prescription, is_controlled, is_active, sort_order, price_per_unit) VALUES
('MED007', 'Carboxymethylcellulose Eye Drops', 'Carboxymethylcellulose', 'Refresh Tears', 'Allergan', 'LUBRICANT', 'EYE_DROPS', '0.5', '%', '10ml bottle', 'OPHTHALMIC', '["1 drop", "2 drops"]', '["PRN", "QID", "TDS"]', '["As needed", "1 month", "3 months"]', 'Use as needed for dry eyes', false, false, true, 7, 125.00),
('MED008', 'Sodium Hyaluronate Eye Drops', 'Sodium Hyaluronate', 'Hylo', 'Sun Pharma', 'LUBRICANT', 'EYE_DROPS', '0.1', '%', '10ml bottle', 'OPHTHALMIC', '["1 drop"]', '["PRN", "QID"]', '["As needed", "1 month"]', 'Use as needed for dry eyes', false, false, true, 8, 285.00);

-- Category: ANTIGLAUCOMA (Eye Drops)
INSERT INTO drugs (drug_code, drug_name, generic_name, brand_name, manufacturer, category, drug_type, strength, unit, packaging, administration, common_dosages, common_frequencies, common_durations, default_instructions, requires_prescription, is_controlled, is_active, sort_order, price_per_unit) VALUES
('MED009', 'Timolol Maleate Eye Drops', 'Timolol Maleate', 'Timoptic', 'Bausch & Lomb', 'ANTIGLAUCOMA', 'EYE_DROPS', '0.5', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["BD", "OD"]', '["Long term", "3 months"]', 'Instill in affected eye(s)', true, false, true, 9, 145.00),
('MED010', 'Latanoprost Eye Drops', 'Latanoprost', 'Xalatan', 'Pfizer', 'ANTIGLAUCOMA', 'EYE_DROPS', '0.005', '%', '2.5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["HS", "OD at night"]', '["Long term", "1 month"]', 'Use in evening. Refrigerate before opening', true, false, true, 10, 385.00),
('MED011', 'Brimonidine Eye Drops', 'Brimonidine Tartrate', 'Alphagan', 'Allergan', 'ANTIGLAUCOMA', 'EYE_DROPS', '0.2', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["TDS", "BD"]', '["Long term", "3 months"]', 'Instill in affected eye(s)', true, false, true, 11, 295.00);

-- Category: MYDRIATIC (Cycloplegic/Dilation Drops)
INSERT INTO drugs (drug_code, drug_name, generic_name, brand_name, manufacturer, category, drug_type, strength, unit, packaging, administration, common_dosages, common_frequencies, common_durations, default_instructions, requires_prescription, is_controlled, is_active, sort_order, price_per_unit) VALUES
('MED012', 'Tropicamide Eye Drops', 'Tropicamide', 'Mydriacyl', 'Alcon', 'MYDRIATIC', 'EYE_DROPS', '1', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop", "2 drops"]', '["Single dose", "Repeat after 5 min"]', '["Single use"]', 'For pupil dilation during examination', true, false, true, 12, 165.00),
('MED013', 'Phenylephrine Eye Drops', 'Phenylephrine HCl', 'Mydfrin', 'Alcon', 'MYDRIATIC', 'EYE_DROPS', '10', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["Single dose"]', '["Single use"]', 'For pupil dilation', true, false, true, 13, 185.00);

-- Category: OINTMENT
INSERT INTO drugs (drug_code, drug_name, generic_name, brand_name, manufacturer, category, drug_type, strength, unit, packaging, administration, common_dosages, common_frequencies, common_durations, default_instructions, requires_prescription, is_controlled, is_active, sort_order, price_per_unit) VALUES
('MED014', 'Chloramphenicol Eye Ointment', 'Chloramphenicol', 'Chloromycetin', 'Pfizer', 'ANTIBIOTIC', 'OINTMENT', '1', '%', '5g tube', 'OPHTHALMIC', '["Small amount"]', '["HS", "BD", "TDS"]', '["7 days", "5 days"]', 'Apply small amount to affected eye(s)', true, false, true, 14, 65.00),
('MED015', 'Erythromycin Eye Ointment', 'Erythromycin', 'Ilotycin', 'Pfizer', 'ANTIBIOTIC', 'OINTMENT', '0.5', '%', '3.5g tube', 'OPHTHALMIC', '["Small amount"]', '["HS", "BD"]', '["7 days"]', 'Apply small amount to lower lid', true, false, true, 15, 85.00);

-- Category: ORAL TABLETS
INSERT INTO drugs (drug_code, drug_name, generic_name, brand_name, manufacturer, category, drug_type, strength, unit, packaging, administration, common_dosages, common_frequencies, common_durations, default_instructions, requires_prescription, is_controlled, is_active, sort_order, price_per_unit) VALUES
('MED016', 'Acetazolamide Tablets', 'Acetazolamide', 'Diamox', 'Sun Pharma', 'ANTIGLAUCOMA', 'TABLET', '250', 'mg', '10 tablets strip', 'ORAL', '["1 tablet", "2 tablets"]', '["TDS", "BD", "QID"]', '["As advised", "1 week"]', 'Take with food', true, false, true, 16, 12.00),
('MED017', 'Doxycycline Tablets', 'Doxycycline', 'Doxy', 'Cipla', 'ANTIBIOTIC', 'TABLET', '100', 'mg', '10 tablets strip', 'ORAL', '["1 tablet"]', '["BD", "OD"]', '["7 days", "14 days"]', 'Take with plenty of water', true, false, true, 17, 8.50),
('MED018', 'Vitamin A Capsules', 'Vitamin A', 'Arovit', 'Abbott', 'VITAMIN', 'CAPSULE', '25000', 'IU', '10 capsules strip', 'ORAL', '["1 capsule"]', '["OD", "Weekly"]', '["1 month", "3 months"]', 'Take with food', false, false, true, 18, 6.00);

-- Category: COMBINATION (Multi-ingredient eye drops)
INSERT INTO drugs (drug_code, drug_name, generic_name, brand_name, manufacturer, category, drug_type, strength, unit, packaging, administration, common_dosages, common_frequencies, common_durations, default_instructions, requires_prescription, is_controlled, is_active, sort_order, price_per_unit) VALUES
('MED019', 'Tobramycin + Dexamethasone Eye Drops', 'Tobramycin + Dexamethasone', 'Tobradex', 'Alcon', 'COMBINATION', 'EYE_DROPS', '0.3% + 0.1%', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop", "2 drops"]', '["QID", "TDS"]', '["7 days", "5 days"]', 'Shake well. Instill in affected eye(s)', true, false, true, 19, 325.00),
('MED020', 'Moxifloxacin + Dexamethasone Eye Drops', 'Moxifloxacin + Dexamethasone', 'Moxifax-D', 'Sun Pharma', 'COMBINATION', 'EYE_DROPS', '0.5% + 0.1%', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["QID", "TDS"]', '["7 days"]', 'Shake well. Instill in affected eye(s)', true, false, true, 20, 285.00);

-- Add some more common drugs for comprehensive coverage
INSERT INTO drugs (drug_code, drug_name, generic_name, brand_name, manufacturer, category, drug_type, strength, unit, packaging, administration, common_dosages, common_frequencies, common_durations, default_instructions, requires_prescription, is_controlled, is_active, sort_order, price_per_unit) VALUES
('MED021', 'Atropine Eye Drops', 'Atropine Sulfate', 'Atropine', 'Alcon', 'MYDRIATIC', 'EYE_DROPS', '1', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["BD", "TDS"]', '["As advised"]', 'For cycloplegic refraction', true, false, true, 21, 125.00),
('MED022', 'Homatropine Eye Drops', 'Homatropine HBr', 'Homatropine', 'Sun Pharma', 'MYDRIATIC', 'EYE_DROPS', '2', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["BD"]', '["As advised"]', 'For cycloplegia', true, false, true, 22, 95.00),
('MED023', 'Ciprofloxacin Eye Drops', 'Ciprofloxacin HCl', 'Ciloxan', 'Alcon', 'ANTIBIOTIC', 'EYE_DROPS', '0.3', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop", "2 drops"]', '["QID", "BD"]', '["7 days"]', 'Instill in affected eye(s)', true, false, true, 23, 95.00),
('MED024', 'Nepafenac Eye Drops', 'Nepafenac', 'Nevanac', 'Alcon', 'NSAID', 'EYE_DROPS', '0.1', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["TDS", "BD"]', '["As advised"]', 'For post-operative inflammation', true, false, true, 24, 365.00),
('MED025', 'Dorzolamide Eye Drops', 'Dorzolamide HCl', 'Trusopt', 'Merck', 'ANTIGLAUCOMA', 'EYE_DROPS', '2', '%', '5ml bottle', 'OPHTHALMIC', '["1 drop"]', '["TDS", "BD"]', '["Long term"]', 'Instill in affected eye(s)', true, false, true, 25, 285.00);
