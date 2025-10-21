-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/ddl.xml
-- Ran at: 7/31/25, 4:02 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/ddl.xml::1::admin
ALTER TABLE GTP_HELP_SECTION MODIFY ACCESS_KEY NVARCHAR2(30);

ALTER TABLE GTP_HELP_ITEM MODIFY ACCESS_KEY NVARCHAR2(30);

ALTER TABLE GTP_HELP_TOPIC MODIFY ACCESS_KEY NVARCHAR2(30);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/ddl.xml::2::admin
ALTER TABLE GTP_TEMPLATE_EC ADD FEE_ACT_NO NVARCHAR2(34);

COMMENT ON COLUMN GTP_TEMPLATE_EC.FEE_ACT_NO IS 'Fee Account Number';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/ddl.xml::1111::admin
COMMIT;

