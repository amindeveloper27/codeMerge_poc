-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.3/ddl.xml
-- Ran at: 7/31/25, 3:59 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.3/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_BG MODIFY CLAIM_REFERENCE NVARCHAR2(35);

ALTER TABLE GTP_PRODUCT_BG_TNX MODIFY CLAIM_REFERENCE NVARCHAR2(35);

ALTER TABLE GTP_PRODUCT_LC MODIFY CLAIM_REFERENCE NVARCHAR2(35);

ALTER TABLE GTP_PRODUCT_LC_TNX MODIFY CLAIM_REFERENCE NVARCHAR2(35);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.3/ddl.xml::1111::admin
COMMIT;

