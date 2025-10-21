-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.2/ddl.xml
-- Ran at: 7/31/25, 3:59 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.2/ddl.xml::2::admin
ALTER TABLE GTP_TEMPLATE_EC ADD TEMPLATE_UPDATE_DATE TIMESTAMP;

COMMENT ON COLUMN GTP_TEMPLATE_EC.TEMPLATE_UPDATE_DATE IS 'Template Update Date';

ALTER TABLE GTP_TEMPLATE_EC ADD LAST_USAGE_DATE TIMESTAMP;

COMMENT ON COLUMN GTP_TEMPLATE_EC.LAST_USAGE_DATE IS 'Last Usage Date';

ALTER TABLE GTP_TEMPLATE_EC ADD TEMPLATE_USAGE_COUNT NUMBER(3, 0) DEFAULT '0';

COMMENT ON COLUMN GTP_TEMPLATE_EC.TEMPLATE_USAGE_COUNT IS 'Template Usage Count';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.2/ddl.xml::1111::admin
COMMIT;

