-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.18/ddl.xml
-- Ran at: 7/31/25, 4:05 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.18/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_TF ADD LC_REF_ID NVARCHAR2(255);

COMMENT ON COLUMN GTP_PRODUCT_TF.LC_REF_ID IS 'lc master reference for tf';

ALTER TABLE GTP_PRODUCT_TF_TNX ADD LC_REF_ID NVARCHAR2(255);

COMMENT ON COLUMN GTP_PRODUCT_TF_TNX.LC_REF_ID IS 'lc master reference for tf product';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.18/ddl.xml::1111::admin
COMMIT;

