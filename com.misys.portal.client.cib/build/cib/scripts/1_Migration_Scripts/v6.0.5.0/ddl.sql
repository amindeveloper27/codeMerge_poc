-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml
-- Ran at: 7/31/25, 4:01 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_CN_INV ADD CREDIT_NOTE_REFERENCE NVARCHAR2(20);

COMMENT ON COLUMN GTP_PRODUCT_CN_INV.CREDIT_NOTE_REFERENCE IS 'Credit Note Reference';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::2::admin
ALTER TABLE GTP_PRODUCT_CN_INV_TNX ADD CREDIT_NOTE_REFERENCE NVARCHAR2(20);

COMMENT ON COLUMN GTP_PRODUCT_CN_INV_TNX.CREDIT_NOTE_REFERENCE IS 'Credit Note Reference';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::3::admin
ALTER TABLE GTP_MATRIX ADD MIN_LMT_AMT NUMBER(18, 3) DEFAULT '0';

COMMENT ON COLUMN GTP_MATRIX.MIN_LMT_AMT IS 'Minimum Limit Amount';

ALTER TABLE GTP_MATRIX_TNX ADD MIN_LMT_AMT NUMBER(18, 3) DEFAULT '0';

COMMENT ON COLUMN GTP_MATRIX_TNX.MIN_LMT_AMT IS 'Minimum Limit Amount';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::4::admin
ALTER TABLE GTP_PARAM_DATA DROP PRIMARY KEY DROP INDEX;

ALTER TABLE GTP_PARAM_DATA ADD PRIMARY KEY (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_10, WILD_CARD_IND);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::5::admin
CREATE TABLE GTP_AUTOSAVE (USER_ID NUMBER(22, 0) NOT NULL, REFERENCE_ID NVARCHAR2(64), PRODUCT_CODE NVARCHAR2(5), SUB_PRODUCT_CODE NVARCHAR2(5), TNX_TYPE_CODE NVARCHAR2(2), OPTION_VALUE NVARCHAR2(64), VERSION_NO NVARCHAR2(5), FORM_DATA BLOB NOT NULL, LAST_UPDATED_DATE_TIME TIMESTAMP NOT NULL);

COMMENT ON TABLE GTP_AUTOSAVE IS 'This table holds the entries of auto saved transactions.';

COMMENT ON COLUMN GTP_AUTOSAVE.USER_ID IS 'User Id.';

COMMENT ON COLUMN GTP_AUTOSAVE.REFERENCE_ID IS 'Transaction Reference Id.';

COMMENT ON COLUMN GTP_AUTOSAVE.PRODUCT_CODE IS 'Product Code.';

COMMENT ON COLUMN GTP_AUTOSAVE.SUB_PRODUCT_CODE IS 'Sub Product Code.';

COMMENT ON COLUMN GTP_AUTOSAVE.TNX_TYPE_CODE IS 'Transaction Type Code.';

COMMENT ON COLUMN GTP_AUTOSAVE.OPTION_VALUE IS 'Option.';

COMMENT ON COLUMN GTP_AUTOSAVE.VERSION_NO IS 'Version.';

COMMENT ON COLUMN GTP_AUTOSAVE.FORM_DATA IS 'Form Data.';

COMMENT ON COLUMN GTP_AUTOSAVE.LAST_UPDATED_DATE_TIME IS 'Last Updated On.';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::6::admin
ALTER TABLE GTP_REPRICINGFREQUENCY ADD REPRICING_ID NUMBER(30, 0) DEFAULT '0';

COMMENT ON COLUMN GTP_REPRICINGFREQUENCY.REPRICING_ID IS 'Unique Id to which repricing frequency is associated';

CREATE SEQUENCE GTP_BORROWERLIMIT_SEQ START WITH 1 MINVALUE 1;

CREATE SEQUENCE GTP_REPRICINGFREQUENCY_SEQ START WITH 1 MINVALUE 1;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::7::admin
ALTER TABLE GTP_INTERFACE_MESSAGE_KEYS ADD KEY_7 NVARCHAR2(30);

COMMENT ON COLUMN GTP_INTERFACE_MESSAGE_KEYS.KEY_7 IS 'StaticDataFile product/file type';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::8::admin
ALTER TABLE GTP_NUDGES ADD PRODUCT_CODE NVARCHAR2(30) DEFAULT '';

ALTER TABLE GTP_NUDGES ADD SUB_PRODUCT_CODE NVARCHAR2(30) DEFAULT '';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::9::admin
ALTER TABLE GTP_ENTITY ADD STATUS NVARCHAR2(20) DEFAULT 'ACTIVE';

ALTER TABLE GTP_ENTITY ADD VERSION NUMBER(3, 0);

COMMENT ON COLUMN GTP_ENTITY.STATUS IS 'status of entity';

COMMENT ON COLUMN GTP_ENTITY.VERSION IS 'Number of times the entity got updated';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.0/ddl.xml::1111::admin
COMMIT;

