-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.13/ddl.xml
-- Ran at: 7/31/25, 4:05 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.13/ddl.xml::3::admin
ALTER TABLE GTP_TEMPLATE_BG DROP PRIMARY KEY DROP INDEX;

ALTER TABLE GTP_TEMPLATE_BG ADD CONSTRAINT SYS_C00229410 PRIMARY KEY (COMPANY_ID, TEMPLATE_ID, PRODUCT_CODE, SUB_PRODUCT_CODE);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.13/ddl.xml::1111::admin
COMMIT;

