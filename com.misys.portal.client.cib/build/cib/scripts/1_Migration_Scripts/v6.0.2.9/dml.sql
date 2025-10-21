-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.9/dml.xml
-- Ran at: 7/31/25, 4:00 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.9/dml.xml::1::admin
UPDATE GTP_MASTER_CURRENCY SET DECIMAL_NUMBER = 0 WHERE ISO_CODE = 'UGX';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.9/dml.xml::1111::admin
COMMIT;

