-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.1/dml.xml
-- Ran at: 7/31/25, 4:01 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.1/dml.xml::1::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N414', 'Fixed Deposit', 'en', 'FIXED_DEPOSIT', 'TD', '*', '*', '00001', 'Y', '', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N414', 'الودائع الثابتة', 'ar', 'FIXED_DEPOSIT', 'TD', '*', '*', '00001', 'Y', '', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N414', 'Dépôt fixe', 'fr', 'FIXED_DEPOSIT', 'TD', '*', '*', '00001', 'Y', '', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N414', 'Fixed Deposit', 'us', 'FIXED_DEPOSIT', 'TD', '*', '*', '00001', 'Y', '', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.1/dml.xml::2::admin
UPDATE GTP_PARAM_DATA SET KEY_10 = 'FCM' WHERE DATA_1 = 'cash/model/FCMPaymentBatchAPIModel.json';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.1/dml.xml::3::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P660', '**', 'CIB', 'YEARLY', '**', '**', '**', '**', '**', '**', '**', '11115', 'N', 'N', '5', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.1/dml.xml::1111::admin
COMMIT;

