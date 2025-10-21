-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.5/ddl.xml
-- Ran at: 7/31/25, 4:04 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.5/ddl.xml::1::admin
ALTER TABLE GTP_ENTITY_TNX ADD STATUS NVARCHAR2(20) DEFAULT 'ACTIVE';

COMMENT ON COLUMN GTP_ENTITY_TNX.STATUS IS 'status of entity';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.5/ddl.xml::1111::admin
COMMIT;

