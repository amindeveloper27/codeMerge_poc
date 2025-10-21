-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/ddl.xml
-- Ran at: 7/31/25, 4:01 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/ddl.xml::1::admin
CREATE UNIQUE INDEX GTP_NUDGES_UK_NAME ON GTP_NUDGES(WIDGET_NAME);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/ddl.xml::2::admin
ALTER TABLE GTP_USER_FEEDBACK ADD USER_ID NUMBER(22, 0);

COMMENT ON COLUMN GTP_USER_FEEDBACK.USER_ID IS 'User Id.';

ALTER TABLE GTP_USER_FEEDBACK ADD PRODUCT_CODE NVARCHAR2(5) DEFAULT '**';

COMMENT ON COLUMN GTP_USER_FEEDBACK.PRODUCT_CODE IS 'Product Code.';

ALTER TABLE GTP_USER_FEEDBACK ADD SUB_PRODUCT_CODE NVARCHAR2(5) DEFAULT '**';

COMMENT ON COLUMN GTP_USER_FEEDBACK.SUB_PRODUCT_CODE IS 'Sub Product Code.';

ALTER TABLE GTP_USER_FEEDBACK ADD TNX_TYPE_CODE NVARCHAR2(2) DEFAULT '**';

COMMENT ON COLUMN GTP_USER_FEEDBACK.TNX_TYPE_CODE IS 'Transaction Type Code.';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/ddl.xml::1111::admin
COMMIT;

