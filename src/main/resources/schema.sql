-- Sequence for business case ref
CREATE SEQUENCE IF NOT EXISTS business_case_ref_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE business_case
    ALTER COLUMN ref SET DEFAULT nextval('business_case_ref_seq');

-- Sequence for reply analysis ref
CREATE SEQUENCE IF NOT EXISTS reply_analysis_ref_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE  reply_analysis
    ALTER COLUMN ref SET DEFAULT nextval('reply_analysis_ref_seq');