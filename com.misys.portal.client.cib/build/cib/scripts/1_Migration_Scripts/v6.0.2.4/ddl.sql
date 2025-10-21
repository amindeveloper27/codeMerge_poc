-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.4/ddl.xml
-- Ran at: 7/31/25, 3:59 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.4/ddl.xml::1::admin
CREATE INDEX GTP_PRDT_FT_COMP_ISS_IDX ON GTP_PRODUCT_FT(COMPANY_ID, ISS_DATE, PRODUCT_CODE, SUB_PRODUCT_CODE);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.4/ddl.xml::2::admin
ALTER TABLE GTP_LARGE_PARAM_KEY_TNX DROP CONSTRAINT gtp_large_param_key_tnx_unique DROP INDEX;

ALTER TABLE GTP_LARGE_PARAM_KEY_TNX ADD CONSTRAINT gtp_large_param_key_tnx_unique UNIQUE (TNX_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.4/ddl.xml::1111::admin
COMMIT;

