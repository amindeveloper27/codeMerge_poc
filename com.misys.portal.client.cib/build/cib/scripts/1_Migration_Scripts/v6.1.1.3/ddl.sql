-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/ddl.xml
-- Ran at: 7/31/25, 4:04 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_BG MODIFY DELIVERY_TO_OTHER NVARCHAR2(1024);

ALTER TABLE GTP_PRODUCT_BG_TNX MODIFY DELIVERY_TO_OTHER NVARCHAR2(1024);

ALTER TABLE GTP_TEMPLATE_BG MODIFY DELIVERY_TO_OTHER NVARCHAR2(1024);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/ddl.xml::1111::admin
COMMIT;

