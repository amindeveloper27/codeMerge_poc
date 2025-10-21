-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/ddl.xml
-- Ran at: 7/31/25, 4:04 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_LN_TNX ADD REM_IMT_MESSAGES NVARCHAR2(500);

COMMENT ON COLUMN GTP_PRODUCT_LN_TNX.REM_IMT_MESSAGES IS 'Remittance IMT messages.';

ALTER TABLE GTP_PRODUCT_LN_TNX ADD REM_PAYMENT_METHOD NVARCHAR2(35);

COMMENT ON COLUMN GTP_PRODUCT_LN_TNX.REM_PAYMENT_METHOD IS 'Remittance Payment Method.';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/ddl.xml::1111::admin
COMMIT;

