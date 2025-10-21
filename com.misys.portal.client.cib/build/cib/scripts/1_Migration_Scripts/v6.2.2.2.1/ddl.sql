-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.2.1/ddl.xml
-- Ran at: 7/31/25, 4:06 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.2.1/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_LT_TNX MODIFY DESCRIPTION NVARCHAR2(2000);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.2.1/ddl.xml::1111::admin
COMMIT;

