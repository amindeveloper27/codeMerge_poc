-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml
-- Ran at: 7/31/25, 4:04 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::1::admin
-- WARNING - PLEASE EXECUTE THE BELOW SCRIPT IN CASE THE BANK WANT TO ENABLE THE COMMERCIAL USER AND FINANCIAL USER SETUP
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'lc_commercial_controller' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'lc_financial_controller' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ec_commercial_controller' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ec_financial_controller' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'si_commercial_controller' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'si_financial_controller' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'bg_commercial_controller' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'bg_financial_controller' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_lc_commercial_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_lc_financial_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_ec_commercial_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_ec_financial_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_si_commercial_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_si_financial_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_bg_commercial_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_bg_financial_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_lc_commercial_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'lc_commercial_controller'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_lc_commercial_user'), 'Trade - Import Letter of Credit - Commercial User');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_lc_financial_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'lc_financial_controller'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_lc_financial_user'), 'Trade - Import Letter of Credit - Financial User');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_commercial_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ec_commercial_controller'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_commercial_user'), 'Trade - Export Collection - Commercial User');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_financial_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ec_financial_controller'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_financial_user'), 'Trade - Export Collection - Financial User');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_si_commercial_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'si_commercial_controller'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_si_commercial_user'), 'Trade - Issued Standby LC - Commercial User');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_si_financial_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'si_financial_controller'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_si_financial_user'), 'Trade - Issued Standby LC - Financial User');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_bg_commercial_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bg_commercial_controller'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_bg_commercial_user'), 'Trade - Undertaking Issued - Commercial User');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_bg_financial_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bg_financial_controller'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_bg_financial_user'), 'Trade - Undertaking Issued - Financial User');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::2::admin
-- WARNING - PLEASE EXECUTE THE BELOW SCRIPT IN CASE THE BANK HAS ENABLED THE COMMERCIAL USER AND FINANCIAL USER SETUP
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N015', 'Business Returned', 'en', '26', '*', '*', '*', '00001', 'Y', 'Business Returned', '1000', 3);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N015', 'Financial Returned', 'en', '27', '*', '*', '*', '00001', 'Y', 'Financial Returned', '1000', 4);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N015', 'Affaires retournées', 'fr', '26', '*', '*', '*', '00001', 'Y', 'Affaires retournées', '1000', 3);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N015', 'Retour financier', 'fr', '27', '*', '*', '*', '00001', 'Y', 'Retour financier', '1000', 4);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N015', 'عادت الأعمال', 'ar', '26', '*', '*', '*', '00001', 'Y', 'عادت الأعمال', '1000', 3);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N015', 'عائد مالي', 'ar', '27', '*', '*', '*', '00001', 'Y', 'عائد مالي', '1000', 4);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N015', 'Business Returned', 'us', '26', '*', '*', '*', '00001', 'Y', 'Business Returned', '1000', 3);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N015', 'Financial Returned', 'us', '27', '*', '*', '*', '00001', 'Y', 'Financial Returned', '1000', 4);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::3::admin
UPDATE GTP_PRODUCT_BG SET adv_send_mode = '99',adv_send_mode_text ='Telex' where adv_send_mode = '02';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::4::admin
UPDATE GTP_PRODUCT_BG_TNX SET adv_send_mode = '99',adv_send_mode_text ='Telex' where adv_send_mode = '02';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::5::admin
UPDATE GTP_PRODUCT_LC SET adv_send_mode = '99',adv_send_mode_text ='Telex' where adv_send_mode = '02';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::6::admin
UPDATE GTP_PRODUCT_LC_TNX SET adv_send_mode = '99',adv_send_mode_text ='Telex' where adv_send_mode = '02';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::7::admin
UPDATE GTP_PRODUCT_EL SET adv_send_mode = '99',adv_send_mode_text ='Telex' where adv_send_mode = '02';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::8::admin
UPDATE GTP_PRODUCT_EL_TNX SET adv_send_mode = '99',adv_send_mode_text ='Telex' where adv_send_mode = '02';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::9::admin
UPDATE GTP_PRODUCT_EC SET paymt_adv_send_mode = '99' where paymt_adv_send_mode = '02';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::10::admin
UPDATE GTP_PRODUCT_EC_TNX SET paymt_adv_send_mode = '99' where paymt_adv_send_mode = '02';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::11::admin
COMMENT ON COLUMN GTP_PRODUCT_LC.ntrf_flag IS 'Non-Transferable ability flag, N- transferable, Y - non-transferable';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::12::admin
COMMENT ON COLUMN GTP_PRODUCT_LC_TNX.ntrf_flag IS 'Non-Transferable ability flag, N- transferable,Y - non-transferable';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::13::admin
COMMENT ON COLUMN GTP_PRODUCT_EL.ntrf_flag IS 'Non-Transferable ability flag, N- transferable, Y - non-transferable';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::14::admin
COMMENT ON COLUMN GTP_PRODUCT_EL_TNX.ntrf_flag IS 'Non-Transferable ability flag, N- transferable, Y - non-transferablet';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::15::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P99B', '*', '*', '**', '**', '**', '**', '**', '**', '**', '**', '1001000000000000000000', 'N', 'N', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::16::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'SEEML', '13', '*', '*', '*', '*', '11110', 'commonservices/model/SE/secureEmail/SESEEMLMessageToBankModel.json', 'se_seeml_save', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '**' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'SE' 
	        AND KEY_4 = 'SEEML' AND WILD_CARD_IND = '111111110' AND KEY_5 = '*' AND KEY_8 = '*';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::17::admin
UPDATE GTP_PARAM_DATA SET KEY_9 = 'view' WHERE PARM_ID = 'P707' AND KEY_3 = 'SE' AND KEY_4 = 'SEEML' and key_9 = 'VIEW';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::18::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'ADVNO', '01', '*', '*', '*', '*', '11110', 'commonservices/model/SE/adviceAndNotifications/SEAdviceNotificationsFormModel.json', 'se_advno_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'API-MAPPING', 'SE', 'ADVNO', '*', '*', '*', '*', '*', '**', 'commonservices/model/SE/adviceAndNotifications/SEAdviceNotificationsApiModel.json', 'se_advno_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'ADVNO', '*', '*', '*', 'PREVIEW', 'view', '11110', 'commonservices/model/SE/adviceAndNotifications/SEAdviceNotificationsFormModel.json', 'se_advno_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'ENQUIRY', 'SE', 'ADVNO', '*', '*', '*', '*', '*', '**', 'commonservices/model/SE/adviceAndNotifications/SEAdviceNotificationsEnquiryModel.json', 'se_advno_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'ADVNO', '*', '*', '*', '*', '*', '**', 'commonservices/model/SE/adviceAndNotifications/SEAdviceNotificationsFormModel.json', 'se_advno_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'ADVNO', '13', '*', '*', '*', 'view', '111111110', 'commonservices/model/SE/adviceAndNotifications/SEAdviceNotificationsFormModel.json', 'se_advno_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'ADVNO', '01', '*', '*', '*', 'view', '111111110', 'commonservices/model/SE/adviceAndNotifications/SEAdviceNotificationsFormModel.json', 'se_advno_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::19::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'High', 'en', '1', 'SE', '*', '*', '00001', 'Y', 'high', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'Medium', 'en', '2', 'SE', '*', '*', '00001', 'Y', 'medium', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'Low', 'en', '3', 'SE', '*', '*', '00001', 'Y', 'low', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::24::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P323', 'Trade Services', 'en', '09', 'SE', '*', '*', '00001', 'Y', 'trade_services', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P323', 'Remittance', 'en', '10', 'SE', '*', '*', '00001', 'Y', 'remittance', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::20::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_advno_save' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_advno_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_advno_verify' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_advno_send' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_maker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_maker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_maker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_maker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_advno_send'));

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'ADVNO', '01', '*', '*', 'approve', 'view', '11110', 'commonservices/model/SE/adviceAndNotifications/SEAdviceNotificationsFormModel.json', 'se_advno_approve', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'ADVNO', '01', '*', '*', 'return', 'view', '11110', 'commonservices/model/SE/adviceAndNotifications/SEAdviceNotificationsFormModel.json', 'se_advno_approve', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'ADVNO', '13', '*', '*', '*', '*', '11110', 'commonservices/model/SE/adviceAndNotifications/SEADVNOMessageToBankModel.json', 'se_advno_save', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::21::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'OTHER', '01', '*', '*', '*', '*', '11110', 'commonservices/model/SE/other/SEOtherFormModel.json', 'se_other_save', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'API-MAPPING', 'SE', 'OTHER', '*', '*', '*', '*', '*', '**', 'commonservices/model/SE/other/SEOtherApiModel.json', 'se_other_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'OTHER', '*', '*', '*', 'PREVIEW', 'view', '11110', 'commonservices/model/SE/other/SEOtherFormModel.json', 'se_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'ENQUIRY', 'SE', 'OTHER', '*', '*', '*', '*', '*', '**', 'commonservices/model/SE/other/SEOtherEnquiryModel.json', 'se_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'OTHER', '*', '*', '*', '*', '*', '**', 'commonservices/model/SE/other/SEOtherFormModel.json', 'se_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'OTHER', '13', '*', '*', '*', 'view', '111111110', 'commonservices/model/SE/other/SEOtherFormModel.json', 'se_other_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'OTHER', '01', '*', '*', '*', 'view', '111111110', 'commonservices/model/SE/other/SEOtherFormModel.json', 'se_other_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'OTHER', '01', '*', '*', 'approve', 'view', '11110', 'commonservices/model/SE/other/SEOtherFormModel.json', 'se_other_approve', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'OTHER', '01', '*', '*', 'return', 'view', '11110', 'commonservices/model/SE/other/SEOtherFormModel.json', 'se_other_approve', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::22::admin
INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P312' AND KEY_1 = 'CA' AND KEY_4 = 'SGD'), 'OTHER', 'Y', 'Y', 'SE');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P312' AND KEY_1 = 'CA' AND KEY_4 = 'USD'), 'OTHER', 'Y', 'Y', 'SE');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P312' AND KEY_1 = 'CA' AND KEY_4 = 'GBP'), 'OTHER', 'Y', 'Y', 'SE');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P312' AND KEY_1 = 'EA' AND KEY_4 = 'USD'), 'OTHER', 'Y', 'Y', 'SE');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P312' AND KEY_1 = 'EA' AND KEY_4 = 'GBP'), 'OTHER', 'Y', 'Y', 'SE');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P312' AND KEY_1 = 'EA' AND KEY_4 = 'SGD'), 'OTHER', 'Y', 'Y', 'SE');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::23::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P322', '*', '1', 'CIB', '**', '**', '**', '**', '**', '**', '**', '**', 'GTS.SUPPORT@cibeg.com', 'High', 'en', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P322', '*', '2', 'CIB', '**', '**', '**', '**', '**', '**', '**', '**', 'GTS.SUPPORT@cibeg.com', 'Medium', 'en', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P322', '*', '3', 'CIB', '**', '**', '**', '**', '**', '**', '**', '**', 'GTS.SUPPORT@cibeg.com', 'Low', 'en', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P323', '*', '09', 'CIB', '**', '**', '**', '**', '**', '**', '**', '**', 'GTS.SUPPORT@cibeg.com', 'Trade Services', 'en', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P323', '*', '10', 'CIB', '**', '**', '**', '**', '**', '**', '**', '**', 'GTS.SUPPORT@cibeg.com', 'Remittance', 'en', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::25::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_other_save' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_other_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_other_verify' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_other_send' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_other_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_maker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_maker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_maker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_maker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_checker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_seeml_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_other_access'));

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'SE', 'OTHER', '13', '*', '*', '*', '*', '11110', 'commonservices/model/SE/other/SEOTHERMessageToBankModel.json', 'se_other_save', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::26::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'High', 'us', '1', 'SE', '*', '*', '00001', 'Y', 'high', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'Medium', 'us', '2', 'SE', '*', '*', '00001', 'Y', 'medium', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'Low', 'us', '3', 'SE', '*', '*', '00001', 'Y', 'low', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'عالي', 'ar', '1', 'SE', '*', '*', '00001', 'Y', 'high', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'واسطة', 'ar', '2', 'SE', '*', '*', '00001', 'Y', 'medium', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'قليل', 'ar', '3', 'SE', '*', '*', '00001', 'Y', 'low', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'Haut', 'fr', '1', 'SE', '*', '*', '00001', 'Y', 'high', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'Moyen', 'fr', '2', 'SE', '*', '*', '00001', 'Y', 'medium', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P322', 'Faible', 'fr', '3', 'SE', '*', '*', '00001', 'Y', 'low', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P323', 'Trade Services', 'us', '09', 'SE', '*', '*', '00001', 'Y', 'trade_services', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P323', 'Remittance', 'us', '10', 'SE', '*', '*', '00001', 'Y', 'remittance', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P323', 'خدمات التجارة', 'ar', '09', 'SE', '*', '*', '00001', 'Y', 'trade_services', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P323', 'التحويلات', 'ar', '10', 'SE', '*', '*', '00001', 'Y', 'remittance', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P323', 'Services commerciaux', 'fr', '09', 'SE', '*', '*', '00001', 'Y', 'trade_services', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('P323', 'Remise', 'fr', '10', 'SE', '*', '*', '00001', 'Y', 'remittance', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::27::admin
INSERT INTO GTP_PERMISSION (PERMISSION_ID, PERMISSION) (SELECT MAX(PERMISSION_ID)+1, 'dashboard_reports_access' FROM GTP_PERMISSION);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) (SELECT A.ROLE_ID, B.PERMISSION_ID FROM GTP_ROLE A, GTP_PERMISSION B WHERE A.ROLENAME = 'report_user' AND B.PERMISSION = 'dashboard_reports_access');

INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES 
(((select COALESCE(MAX(WIDGET_ID), 0) from gtp_widget_details)+1), 3, 6, 'reportDetailComponent', 'preferredReports', 'dashboard_reports_access', 'trade');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::28::admin
INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_li_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'li_submit'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::29::admin
INSERT INTO GTP_PERMISSION (PERMISSION_ID, PERMISSION) (SELECT MAX(PERMISSION_ID)+1, 'limit_access' FROM GTP_PERMISSION);

INSERT INTO GTP_ROLE (role_id, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)  (SELECT MAX(ROLE_ID)+1, 'limits_access', '03', '01', 2 from GTP_ROLE);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) (SELECT A.ROLE_ID, B.PERMISSION_ID FROM GTP_ROLE A, GTP_PERMISSION B WHERE A.ROLENAME =  'limits_access' AND B.PERMISSION = 'limit_access');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) (SELECT 2, ROLE_ID, 'Limits -  Enquiry' FROM GTP_ROLE WHERE ROLENAME = 'limits_access');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::31.1::admin
declare
   data_blob      blob;

data_clob        clob := rpad('{"widgetDetailsList": [{"widgetId": 20,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "dailyAuthLimitComponent","permissionName": "daily_auth_limit_access","widgetName": "dailyAuthLimit","widgetConfig":""},
        {"widgetId": 21,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "miniStatementComponent","permissionName": "dashboard_mini_statement_access","widgetName": "miniStatement","widgetConfig":""},
        {"widgetId": 1,"widgetColumn": 3,"widgetRow": 3,"widgetSelector": "accountBalanceComponent","permissionName": "account_balance_access","widgetName": "accountBalance","widgetConfig":""},
        {"widgetId": 2,"widgetColumn": 3,"widgetRow": 3,"widgetSelector": "individualAccountBalanceComponent","permissionName": "currency_account_balance_access","widgetName": "individualAccountBalance","widgetConfig":""},
        {"widgetId": 4,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "calendarEventsComponent","permissionName": "event_access","widgetName": "calendarEvents","widgetConfig":""},
        {"widgetId": 5,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "currencyConverterComponent","permissionName": "currency_calculator_access","widgetName": "currencyConverter","widgetConfig":""},
        {"widgetId": 6,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "exchangeRateComponent","permissionName": "xch_rate_portlet","widgetName": "exchangeRate","widgetConfig":""},
        {"widgetId": 7,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "awbTrackingComponent","permissionName": "sy_awb_tracking","widgetName": "awbTracking","widgetConfig":""},
        {"widgetId": 8,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "tabMenuComponent","permissionName": "transactions_in_progress_access","widgetName": "transactionInProgress","widgetConfig":""},
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":""},
        {"widgetId": 10,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "action_required_access","widgetName": "actionRequired","widgetConfig":""},
        {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},
        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
        {"widgetId": 29, "widgetColumn": 3,"widgetRow": 6,"widgetSelector": "taskWidgetComponent","permissionName": "collaboration_ongoing_tasks_list","widgetName": "taskWidget","widgetConfig":"" }
        ]}',6000);

l_amt integer := dbms_lob.lobmaxsize;

l_dest_offset integer := 1;

l_src_offset  integer := 1;

l_csid integer := dbms_lob.default_csid;

l_ctx integer := dbms_lob.default_lang_ctx;

l_warn integer;

begin
  dbms_lob.createTemporary( data_blob, false );

dbms_lob.convertToBlob( data_blob,
                          data_clob,
                          l_amt,
                          l_dest_offset,
                          l_src_offset,
                          l_csid,
                          l_ctx,
                          l_warn );

UPDATE GTP_DASHBOARD_TEMPLATE
   SET dashboard_data = data_blob where dashboard_category = 'trade';

end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::32.4::admin
-- WARNING - Execute the below scripts for MY PENDING APPROVAL WIDGET FOR TRADE DASHBOARD
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY.
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList": [{"widgetId": 20,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "dailyAuthLimitComponent","permissionName": "daily_auth_limit_access","widgetName": "dailyAuthLimit","widgetConfig":""},
        {"widgetId": 21,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "miniStatementComponent","permissionName": "dashboard_mini_statement_access","widgetName": "miniStatement","widgetConfig":""},
        {"widgetId": 1,"widgetColumn": 3,"widgetRow": 3,"widgetSelector": "accountBalanceComponent","permissionName": "account_balance_access","widgetName": "accountBalance","widgetConfig":""},
        {"widgetId": 2,"widgetColumn": 3,"widgetRow": 3,"widgetSelector": "individualAccountBalanceComponent","permissionName": "currency_account_balance_access","widgetName": "individualAccountBalance","widgetConfig":""},
        {"widgetId": 4,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "calendarEventsComponent","permissionName": "event_access","widgetName": "calendarEvents","widgetConfig":""},
        {"widgetId": 5,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "currencyConverterComponent","permissionName": "currency_calculator_access","widgetName": "currencyConverter","widgetConfig":""},
        {"widgetId": 6,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "exchangeRateComponent","permissionName": "xch_rate_portlet","widgetName": "exchangeRate","widgetConfig":""},
        {"widgetId": 7,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "awbTrackingComponent","permissionName": "sy_awb_tracking","widgetName": "awbTracking","widgetConfig":""},
        {"widgetId": 8,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "transactions_in_progress_access","widgetName": "transactionInProgress","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openTransactionInProgressMCList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
		"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"}},
        {
  "widgetId": 9,
  "widgetColumn": 9,
  "widgetRow": 9,
  "widgetSelector": "listdefChartCommonWidgetComponent",
  "permissionName": "pending_approval_access",
  "widgetName": "pendingApproval",
  "widgetConfig": {
    "tableConfig": {
      "listdefName": "core/listdef/customer/MC/openPendingApprovalTradeList",
      "colFilterIconEnabled": "false",
      "downloadIconEnabled": "false",
      "paginator": "false",
      "showFilterSection": "false",
      "passBackEnabled": "true",
	  "checkBoxPermission":"true",
 	"commentsRequired": "true",
	"buttonList": [
		{
			"name": "return",
			"type": "submit",
			"styleClass": "secondaryButton rejectButton",
			"localizationKey": "return"
		},
		{
			"name": "approve",
			"type": "submit",
			"styleClass": "primaryButton approveButton",
			"localizationKey": "approve"
		}
	]
    },
    "viewAllTnxUrl": "MessageCenterScreen?operation=LIST_FEATURES",
    "viewAllPermission": "todo_list_access"
  }
},
        {"widgetId": 10,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "action_required_access",
        "widgetName": "actionRequired","widgetConfig":{"tableConfig":
        {"listdefName":"core/listdef/customer/MC/openActionRequiredMCList","colFilterIconEnabled":"false",
        "downloadIconEnabled":"false",
		"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT","viewAllPermission": "todo_list_access"}},
    {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},   
        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
        {
			"widgetId": 22,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "recentTradeTransactionsByBankComponent",
			"permissionName": "bank_approved_transactions_access",
			"widgetName": "approvedTransactionsByBank",
			"widgetConfig": {
				"tableConfig": {
					"listdefName": "core/listdef/customer/MC/recentTradeTransactionsMCByBank",
					"colFilterIconEnabled": "false",
					"downloadIconEnabled": "false",
					"paginator": "false",
					"showFilterSection": "false",
					"passBackEnabled": "true"
				},
				"viewAllTnxUrl": "MessageCenterScreen?operation=LIST_SUBMIT",
				"viewAllPermission": "todo_list_access"
			}
		},
		{
			"widgetId": 23,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "recentTradeTransactionsByBankComponent",
			"permissionName": "bank_rejected_transactions_access",
			"widgetName": "rejectedTransactions",
			"widgetConfig": {
				"tableConfig": {
					"listdefName": "core/listdef/customer/MC/recentTradeTransactionsMCByBank",
					"colFilterIconEnabled": "false",
					"downloadIconEnabled": "false",
					"paginator": "false",
					"showFilterSection": "false",
					"passBackEnabled": "true"
				},
				"viewAllTnxUrl": "MessageCenterScreen?operation=LIST_SUBMIT",
				"viewAllPermission": "todo_list_access"
			}
		},
		{"widgetId": 48, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "payment_access","widgetName": "tradePaymentWidget","widgetConfig":{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/openPendingPaymentMCList",
				"colFilterIconEnabled":"false",
				"downloadIconEnabled":"false",
				"paginator":"false",
				"showFilterSection":"false",
				"passBackEnabled":"true"
			    },"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"}
		        }
        ]}',7000);
				  l_amt integer := dbms_lob.lobmaxsize;  l_dest_offset integer := 1;  l_src_offset  integer := 1;  l_csid integer := dbms_lob.default_csid;l_ctx integer := dbms_lob.default_lang_ctx;l_warn integer;
				begin 
				  dbms_lob.createTemporary( data_blob, false );
				  dbms_lob.convertToBlob( data_blob,
				                          data_clob,
				                          l_amt,
				                          l_dest_offset,
				                          l_src_offset,
				                          l_csid,
				                          l_ctx,
				                          L_Warn );
			Update Gtp_Dashboard_Details
				   Set Dashboard_Data = Data_Blob Where Dashboard_Name In('trade_standard','trade_gold','trade_premium');
				End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::33.3::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{"widgetName": "accountBalanceSummaryCategories", "widgetRow": 7, "widgetId": 34, "widgetSelector": "accountBalanceSummaryComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "ab_access" },
				  {"widgetName": "calendarEvents", "widgetRow": 7, "widgetId": 4, "widgetSelector": "calendarEventsComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "event_access" },
					{ "widgetName": "dailyAuthLimit", "widgetRow": 7, "widgetId": 20, "widgetSelector": "dailyAuthLimitComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "daily_auth_limit_access" },
					{ "widgetName": "accountBalance", "widgetRow": 3, "widgetId": 1, "widgetSelector": "accountBalanceComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "account_balance_access" },
					{ "widgetName": "loansOutstanding", "widgetRow": 3, "widgetId": 13, "widgetSelector": "loansOutstandingComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "loan_outstanding_access" },
					{ "widgetName": "miniStatement", "widgetRow": 3, "widgetId": 21, "widgetSelector": "miniStatementComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "dashboard_mini_statement_access" },
					{ "widgetName": "mostActiveAccountsList", "widgetRow": 7, "widgetId": 35, "widgetSelector": "listdefCommonComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "most_active_accounts_access" }]}',6000);
				  l_amt integer := dbms_lob.lobmaxsize;  l_dest_offset integer := 1;  l_src_offset  integer := 1;  l_csid integer := dbms_lob.default_csid;l_ctx integer := dbms_lob.default_lang_ctx;l_warn integer;
				begin
				  dbms_lob.createTemporary( data_blob, false );
				  dbms_lob.convertToBlob( data_blob,
				                          data_clob,
				                          l_amt,
				                          l_dest_offset,
				                          l_src_offset,
				                          l_csid,
				                          l_ctx,
				                          l_warn );
				   UPDATE GTP_DASHBOARD_TEMPLATE
				   SET dashboard_data = data_blob where dashboard_name in('trade_platinum');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::34::admin
UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '1111111111100000000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'API-MAPPING' AND KEY_3 = 'SE' 
	        AND KEY_4 = 'COCQS';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::34.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{"tableConfig": {"listdefName": "core/listdef/customer/MC/mostActiveAccountsList","colFilterIconEnabled": "false","downloadIconEnabled": "true","paginator": "false","showFilterSection": "false","passBackEnabled": "true","checkBoxPermission": "false","displayDashboard": "true","widgetFilter":"true","accountType": ["03","01"],"periodConfig": "2D","viewAll": "/#/dashboard/accSummary?option=ACCOUNTS"}}') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'mostActiveAccountsList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::35::admin
UPDATE GTP_WIDGET_DETAILS SET DASHBOARD_CATEGORY = 'cash' WHERE WIDGET_NAME = 'beneficiaryApproval' AND WIDGET_SELECTOR = 'listdefCommonComponent';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::36::admin
UPDATE GTP_WIDGET_DETAILS SET DASHBOARD_CATEGORY = 'cash' WHERE WIDGET_NAME = 'widget-Top5Payments' AND WIDGET_SELECTOR = 'scriptWidgetComponent';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::37::admin
UPDATE GTP_WIDGET_DETAILS SET DASHBOARD_CATEGORY = 'cash' WHERE WIDGET_NAME = 'widget-BTRAccountType' AND WIDGET_SELECTOR = 'scriptWidgetComponent';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::38::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P960', '*', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::39::admin
UPDATE GTP_LARGE_PARAM_DATA SET DATA_10 = 'DOJO', DATA_3 = '/screen/CustomerSystemFeaturesScreen?option=BENEFICIARY_MASTER_MAINTENANCE_MC' WHERE PARAM_ID IN (select PARAM_ID from GTP_LARGE_PARAM_KEY where parm_id='P710') AND DATA_1='beneficiaries_url_key';

UPDATE GTP_LARGE_PARAM_DATA SET DATA_3 = '/#/productListing?productCode=FT&category=CASH&option=GENERAL' WHERE PARAM_ID IN (select PARAM_ID from GTP_LARGE_PARAM_KEY where parm_id='P710') AND DATA_1='payments_url_key';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.0/dml.xml::1111::admin
COMMIT;

