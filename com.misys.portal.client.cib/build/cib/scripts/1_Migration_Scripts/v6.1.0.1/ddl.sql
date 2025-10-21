-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.1/ddl.xml
-- Ran at: 7/31/25, 4:03 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.1/ddl.xml::1::admin
ALTER TABLE GTP_COMPANY ADD SGI NVARCHAR2(35);

COMMENT ON COLUMN GTP_COMPANY.SGI IS 'SGI.';

ALTER TABLE GTP_COMPANY ADD BBAN NVARCHAR2(35);

COMMENT ON COLUMN GTP_COMPANY.BBAN IS 'BBAN.';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.1/ddl.xml::2::admin
ALTER TABLE GTP_COMPANY_TNX ADD SGI NVARCHAR2(35);

COMMENT ON COLUMN GTP_COMPANY_TNX.SGI IS 'SGI.';

ALTER TABLE GTP_COMPANY_TNX ADD BBAN NVARCHAR2(35);

COMMENT ON COLUMN GTP_COMPANY_TNX.BBAN IS 'BBAN.';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.1/ddl.xml::1111::admin
COMMIT;

