-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.2.2/ddl.xml
-- Ran at: 7/31/25, 4:06 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.2.2/ddl.xml::1::admin
ALTER TABLE GTP_ENTITY ADD PHONE NVARCHAR2(32);

COMMENT ON COLUMN GTP_ENTITY.PHONE IS 'Entity phone number.';

ALTER TABLE GTP_ENTITY_TNX ADD PHONE NVARCHAR2(32);

COMMENT ON COLUMN GTP_ENTITY_TNX.PHONE IS 'Entity phone number.';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.2.2/ddl.xml::1111::admin
COMMIT;

