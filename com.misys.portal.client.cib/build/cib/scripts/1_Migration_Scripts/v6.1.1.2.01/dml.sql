-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.01/dml.xml
-- Ran at: 7/31/25, 4:03 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.01/dml.xml::1::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C048', '*', 'ar', '99', '*', '*', '*', '00001', 'Y', '*', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.01/dml.xml::1111::admin
COMMIT;

