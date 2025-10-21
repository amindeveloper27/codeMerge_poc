-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.9/ddl.xml
-- Ran at: 7/31/25, 4:00 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.9/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_BG DROP COLUMN PERIOD_PRESENTATION_DAYS;

ALTER TABLE GTP_PRODUCT_BG_TNX DROP COLUMN PERIOD_PRESENTATION_DAYS;

ALTER TABLE GTP_TEMPLATE_BG DROP COLUMN PERIOD_PRESENTATION_DAYS;

ALTER TABLE GTP_PRODUCT_BR DROP COLUMN PERIOD_PRESENTATION_DAYS;

ALTER TABLE GTP_PRODUCT_BR_TNX DROP COLUMN PERIOD_PRESENTATION_DAYS;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.9/ddl.xml::1111::admin
COMMIT;

