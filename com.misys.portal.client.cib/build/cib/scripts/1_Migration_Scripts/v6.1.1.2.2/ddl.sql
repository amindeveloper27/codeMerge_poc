-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.2/ddl.xml
-- Ran at: 7/31/25, 4:03 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.2/ddl.xml::1::admin
ALTER TABLE GTP_MASTER_BENEFICIARY ADD ADHOC_BENEFICIARY NVARCHAR2(1);

COMMENT ON COLUMN GTP_MASTER_BENEFICIARY.ADHOC_BENEFICIARY IS 'If adhoc beneficiary = Y , else = N or null';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.2/ddl.xml::2::admin
CREATE SEQUENCE GTP_ADHOC_BENE_ID_SEQ START WITH 1 MINVALUE 1;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2.2/ddl.xml::1111::admin
COMMIT;

