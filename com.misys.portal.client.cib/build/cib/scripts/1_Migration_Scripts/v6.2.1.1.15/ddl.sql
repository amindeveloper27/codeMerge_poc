-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.15/ddl.xml
-- Ran at: 7/31/25, 4:05 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.15/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_LN_TNX ADD SCHEDULE_DATE TIMESTAMP;

COMMENT ON COLUMN GTP_PRODUCT_LN_TNX.SCHEDULE_DATE IS 'Selected schedule date for payment.';

ALTER TABLE GTP_PRODUCT_LN_TNX ADD SCHEDULE_TYPE NVARCHAR2(10);

COMMENT ON COLUMN GTP_PRODUCT_LN_TNX.SCHEDULE_TYPE IS 'Payment Schedule Type.';

ALTER TABLE GTP_PRODUCT_LN_TNX ADD SCHEDULE_PAYMENT NVARCHAR2(1);

COMMENT ON COLUMN GTP_PRODUCT_LN_TNX.SCHEDULE_PAYMENT IS 'Payment Schedule Type.';

ALTER TABLE GTP_PRODUCT_LN_TNX ADD ORG_PRIN_AMT NUMBER(18, 3);

COMMENT ON COLUMN GTP_PRODUCT_LN_TNX.ORG_PRIN_AMT IS 'Original Principal Amount of a schedule.';

ALTER TABLE GTP_PRODUCT_LN_TNX ADD ORG_INT_AMT NUMBER(18, 3);

COMMENT ON COLUMN GTP_PRODUCT_LN_TNX.ORG_INT_AMT IS 'Original Interest Amount of a schedule.';

ALTER TABLE GTP_PRODUCT_LN_TNX ADD PRINCIPAL_AMT NUMBER(18, 3);

COMMENT ON COLUMN GTP_PRODUCT_LN_TNX.PRINCIPAL_AMT IS 'Principal Amount paid for the transaction.';

ALTER TABLE GTP_PRODUCT_LN ADD SCHEDULE_TYPE NVARCHAR2(10);

COMMENT ON COLUMN GTP_PRODUCT_LN.SCHEDULE_TYPE IS 'Payment Schedule Type';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.15/ddl.xml::2::admin
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
ALTER TABLE GTP_PRODUCT_LN DROP COLUMN REM_INST_DESCRIPTION;

ALTER TABLE GTP_PRODUCT_LN DROP COLUMN REM_INST_LOCATION_CODE;

ALTER TABLE GTP_PRODUCT_LN DROP COLUMN REM_INST_SERVICING_GROUP_ALIAS;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.15/ddl.xml::1111::admin
COMMIT;

