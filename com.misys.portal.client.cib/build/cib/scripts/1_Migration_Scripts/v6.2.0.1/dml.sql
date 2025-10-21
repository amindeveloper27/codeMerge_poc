-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml
-- Ran at: 7/31/25, 4:04 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::1::admin
UPDATE GTP_PARAM_DATA SET DATA_3 = 'se_lncds_access' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 ='SE' AND KEY_4 ='LNCDS' AND DATA_1 = 'loan/model/SE/LNCDS/loanComplianceDocumentFormModel.json';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::2::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'tradeadmin_se_lncds_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'bank_se_lncds_enquiry', '01', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'bankgroup_se_lncds_enquiry', '02', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bank_se_lncds_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_se_lncds_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bank_se_lncds_enquiry'), 'Bank - Compliance Document Enquiry');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bankgroup_se_lncds_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_se_lncds_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bankgroup_se_lncds_enquiry'), 'Bank Group - Compliance Document Enquiry');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::3::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'tradeadmin_bk_blfp_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'bank_bk_blfp_enquiry', '01', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'bankgroup_bk_blfp_enquiry', '02', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bank_bk_blfp_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bk_blfp_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bank_bk_blfp_enquiry'), 'Bank - Loan Fee Payment Enquiry');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bankgroup_bk_blfp_enquiry'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bk_blfp_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bankgroup_bk_blfp_enquiry'), 'Bank Group - Loan Fee Payment Enquiry');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_view_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::4::admin
DELETE FROM GTP_ROLE_PERMISSION WHERE ROLE_ID IN (select role_id from gtp_role where ROLENAME in(
		        		'ln_rollover_initiate',
		        		'ln_rollover_approve',
		        		'ln_rollover_sender_only',
		        		'ln_rollover_verifier_only',
		        		'ln_rollover_view_user',
		        		'ln_rollover_maintain',
		        		'ln_rollover_maintain_entity',
		        		'ln_rollover_initiate_entity',
		        		'ln_rollover_approve_entity',
		        		'ln_rollover_verifier_entity_only',
		        		'ln_rollover_sender_entity_only',
		        		'ln_rollover_view_user_entity')) 
		        		 and permission_id = (select permission_id from gtp_permission where permission = 'bk_access');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::5::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P760', '*', '*', '01', 'LN', '*', '*', '*', '*', '01', '**', '1001000000000000000000', 'SUBMISSION_ALERT_SUBJECT', 'SUBMISSION_ALERT_LENDING_BODY_HTML', 'D://templates//images', 'Y', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P760', '*', '*', '01', 'BK', 'LNRPN', '*', '*', '*', '01', '**', '1001000000000000000000', 'SUBMISSION_ALERT_SUBJECT', 'SUBMISSION_ALERT_LENDING_BODY_HTML', 'D://templates//images', 'Y', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P760', '*', '*', '01', 'SE', 'LNCDS', '*', '*', '*', '01', '**', '1001000000000000000000', 'SUBMISSION_ALERT_SUBJECT', 'SUBMISSION_ALERT_LENDING_BODY_HTML', 'D://templates//images', 'Y', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P760', '*', '*', '01', 'BK', 'BLFP', '*', '*', '*', '01', '**', '1001000000000000000000', 'SUBMISSION_ALERT_SUBJECT', 'SUBMISSION_ALERT_LENDING_BODY_HTML', 'D://templates//images', 'Y', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::6::admin
UPDATE GTP_PARAM_DATA SET DATA_3 = 'se_lncds_access' WHERE PARM_ID = 'P707' AND KEY_2 = 'API-MAPPING' AND KEY_3 ='SE' AND KEY_4 ='LNCDS';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::7::admin
UPDATE GTP_PARAM_DATA SET DATA_3 = 'bk_lnrpn_access' WHERE PARM_ID = 'P707' AND KEY_2 = 'API-MAPPING' AND KEY_3 ='BK' AND KEY_4 ='LNRPN';

UPDATE GTP_PARAM_DATA SET DATA_3 = 'bk_lnrpn_access' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 ='BK' AND KEY_4 ='LNRPN';

UPDATE GTP_PARAM_DATA SET DATA_3 = 'bk_lnrpn_access' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 ='BK' AND KEY_4 ='LNRPN' AND WILD_CARD_IND = '**' AND DATA_1 = 'loan/model/BK/BKLNRPNFormModel.json';

UPDATE GTP_PARAM_DATA SET DATA_3 = 'bk_lnrpn_access' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 ='BK' AND KEY_4 ='LNRPN' AND KEY_8 = '*' AND WILD_CARD_IND = '111111100' AND DATA_1 = 'loan/model/BK/BKLNRPNFormModel.json';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::8a::generated
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'CIB', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P780', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'DDA', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::8c::admin
INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P780'), 'BOOK', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P780'), 'IMT', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P780'), 'FED', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P780'), 'NOSTR', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P780'), 'ACH', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P780'), 'CHIPS', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P780'), 'LBCK', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::9::admin
INSERT INTO GTP_USER_PROFILE (PSML_ID, COMPANY_NAME, COUNTRY, LANGUAGE, MEDIA_TYPE, PAGE, PROFILE, USER_NAME) VALUES (4, 'CIBBANK', NULL, 'us', NULL, 'MisysBank_us.psml', '<?xml version="1.0" encoding="iso-8859-1"?><portlets user="default"><controller name="com.misys.portal.core.portal.controllers.CardPortletController"><parameter name="parameter" value="pane"/></controller><portlets><controller name="com.misys.portal.core.portal.controllers.RowColumnPortletController"><parameter name="sizes" value="250,*"/><parameter name="mode" value="row"/></controller><layout position="0"/><metainfo><title>Home Page</title></metainfo><portlets><controller name="com.misys.portal.core.portal.controllers.RowColumnPortletController"/><layout position="1"/><entry type="ref" parent="WelcomeAdmin_en"><control name="com.misys.portal.core.portal.controls.BorderPortletControl"/><layout position="0"/><parameter name="menu" value="true"/></entry><entry type="ref" parent="TradeApplicationsAdminPortlet"><layout position="1"/><parameter name="menu" value="true"/></entry><entry parent="BookmarkPortlet" type="ref"><parameter name="menu" value="true" /><metainfo><title>My Favorites</title><description>My Favorites</description></metainfo><layout position="2" size="NORMAL" /></entry></portlets><portlets><controller name="com.misys.portal.core.portal.controllers.RowColumnPortletController"/><layout position="2"/><entry type="ref" parent="BankOngoingTasksList"><layout position="0"/></entry><entry type="ref" parent="TradeRecentApps"><parameter name="max_apps" value="10" type="int"/><layout position="1"/></entry><entry type="ref" parent="TradeRecentRequests"><parameter name="max_requests" value="10" type="int"/><layout position="2"/></entry><entry parent="PendingCounterpartiesActivationPortlet" type="ref"><parameter name="max_apps" value="10" /><layout position="3" size="NORMAL"/></entry></portlets></portlets></portlets>', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.0.1/dml.xml::1111::admin
COMMIT;

