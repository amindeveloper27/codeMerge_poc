-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.4/ddl.xml
-- Ran at: 7/31/25, 4:02 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.4/ddl.xml::1::admin
ALTER TABLE GTP_ATTACHMENT_TNX ADD FILE_SIZE NUMBER(22, 0);

COMMENT ON COLUMN GTP_ATTACHMENT_TNX.FILE_SIZE IS 'Size of the file uploaded.';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.4/ddl.xml::1111::admin
COMMIT;

