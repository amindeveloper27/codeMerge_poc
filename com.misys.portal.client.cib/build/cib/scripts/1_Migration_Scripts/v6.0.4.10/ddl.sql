-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.10/ddl.xml
-- Ran at: 7/31/25, 4:00 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.10/ddl.xml::1::admin
CREATE INDEX GTP_ATTACHMENT_TNX_TNX_ID_REF_ID_INDEX ON GTP_ATTACHMENT_TNX(TNX_ID, REF_ID);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.10/ddl.xml::2::admin
ALTER TABLE GTP_TEMPLATE_BANK ADD TYPE NVARCHAR2(20);

COMMENT ON COLUMN GTP_TEMPLATE_BANK.TYPE IS 'Type.';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.10/ddl.xml::1111::admin
COMMIT;

