-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.12/ddl.xml
-- Ran at: 7/31/25, 4:03 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.12/ddl.xml::1::admin
ALTER TABLE GTP_AUDIT MODIFY IP_ADDR NVARCHAR2(60);

ALTER TABLE GTP_AUDIT_ITEM MODIFY IP_ADDR NVARCHAR2(60);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.12/ddl.xml::1111::admin
COMMIT;

