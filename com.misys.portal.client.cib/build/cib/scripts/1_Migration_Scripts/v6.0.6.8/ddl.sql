-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.8/ddl.xml
-- Ran at: 7/31/25, 4:02 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.8/ddl.xml::1::admin
ALTER TABLE GTP_ACCOUNT_STATEMENT_LINE MODIFY TNX_TYPE NVARCHAR2(4);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.8/ddl.xml::1111::admin
COMMIT;

