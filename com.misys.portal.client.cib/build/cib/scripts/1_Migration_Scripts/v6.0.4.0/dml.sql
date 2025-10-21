-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml
-- Ran at: 7/31/25, 4:00 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::1::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'COCQS', '*', '*', '*', '*', '*', '*', 'cash/model/stopChequeFormModel.json', NULL, 'se_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', 'SE', 'COCQS', '*', '*', '*', '*', '*', '**', 'cash/model/stopChequeAPIModelMapping.json', NULL, 'se_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::2::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'Single', 'en', '01', 'SE', 'COCQS', '*', '00001', 'Y', 'SINGLE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'Multiple', 'en', '02', 'SE', 'COCQS', '*', '00001', 'Y', 'MULTIPLE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'Range', 'en', '03', 'SE', 'COCQS', '*', '00001', 'Y', 'RANGE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'Single', 'us', '01', 'SE', 'COCQS', '*', '00001', 'Y', 'SINGLE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'Multiple', 'us', '02', 'SE', 'COCQS', '*', '00001', 'Y', 'MULTIPLE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'Range', 'us', '03', 'SE', 'COCQS', '*', '00001', 'Y', 'RANGE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'Seule', 'fr', '01', 'SE', 'COCQS', '*', '00001', 'Y', 'SINGLE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'Plusieurs', 'fr', '02', 'SE', 'COCQS', '*', '00001', 'Y', 'MULTIPLE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'Varier', 'fr', '03', 'SE', 'COCQS', '*', '00001', 'Y', 'RANGE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'غير مرتبطة', 'ar', '01', 'SE', 'COCQS', '*', '00001', 'Y', 'SINGLE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'عديد', 'ar', '02', 'SE', 'COCQS', '*', '00001', 'Y', 'MULTIPLE', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C100', 'نطاق', 'ar', '03', 'SE', 'COCQS', '*', '00001', 'Y', 'RANGE', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::3::admin
-- NOTE - BELOW SCRIPT IS A SAMPLE SCRIPT FOR P700 PARAMETER
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'SE', 'COCQS', 'en', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P700', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'Incorrect information on a check', '*', '*', '*');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::4::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '*', '*', '*', '*', '*', '*', 'cash/model/TD/TDFormModel.json', NULL, 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '01', '*', '*', '*', 'view', '111111110', 'cash/model/TD/TDFormModel.json', 'td_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', 'TD', 'CSTD', '*', '*', '*', '*', '*', '**', 'cash/model/TD/TDAPIModelMapping.json', 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '03', '*', '*', '*', '*', '**', 'cash/model/TD/TDUpdateFormModel.json', 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '03', '*', '*', '*', 'view', '111111110', 'cash/model/TD/TDUpdateFormModel.json', 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::11::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C101', '/content/html/term_deposit_interest_link_en.html', 'en', '*', 'TD', 'CSTD', '*', '00001', 'Y', 'TD LINK', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C101', '/content/html/term_deposit_interest_link_us.html', 'us', '*', 'TD', 'CSTD', '*', '00001', 'Y', 'TD LINK', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C101', '/content/html/term_deposit_interest_link_ar.html', 'ar', '*', 'TD', 'CSTD', '*', '00001', 'Y', 'TD LINK', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C101', '/content/html/term_deposit_interest_link_fr.html', 'fr', '*', 'TD', 'CSTD', '*', '00001', 'Y', 'TD LINK', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::7::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'sy_cms_confidential_user' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'sy_cms_template_only_user' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'sy_cms_super_user' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_management_confidential'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'sy_cms_confidential_user'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_management_template_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'sy_cms_template_only_user'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_management_super_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'sy_cms_super_user'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::8::admin
UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management - Confidential' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_management_confidential');

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management - Template only' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_management_template_only');

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management - Super User' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_management_super_user');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::5::admin
DELETE FROM GTP_ROLE_PERMISSION WHERE role_id in (select role_id from gtp_role where ROLENAME in ('lending_ln_user','lending_ln_send','lending_ln_verify','lending_ln_send_entity','lending_ln_verify_entity','lending_ln_user_entity','lending_ln_swingline_send','lending_ln_swingline_send_entity','lending_ln_swingline_verify','lending_ln_swingline_verify_entity','lending_swingline_user','lending_swingline_user_entity','trade_ln_payment_user','trade_ln_payment_user_entity'));

DELETE FROM GTP_USER_GROUP_ROLE WHERE role_id in (select role_id from gtp_role where ROLENAME in ('lending_ln_user','lending_ln_send','lending_ln_verify','lending_ln_send_entity','lending_ln_verify_entity','lending_ln_user_entity','lending_ln_swingline_send','lending_ln_swingline_send_entity','lending_ln_swingline_verify','lending_ln_swingline_verify_entity','lending_swingline_user','lending_swingline_user_entity','trade_ln_payment_user','trade_ln_payment_user_entity'));

DELETE FROM GTP_COMPANY_ROLE WHERE role_id in (select role_id from gtp_role where ROLENAME in ('lending_ln_user','lending_ln_send','lending_ln_verify','lending_ln_send_entity','lending_ln_verify_entity','lending_ln_user_entity','lending_ln_swingline_send','lending_ln_swingline_send_entity','lending_ln_swingline_verify','lending_ln_swingline_verify_entity','lending_swingline_user','lending_swingline_user_entity','trade_ln_payment_user','trade_ln_payment_user_entity'));

DELETE FROM GTP_ROLE WHERE ROLENAME IN ('lending_ln_user','lending_ln_send','lending_ln_verify','lending_ln_send_entity','lending_ln_verify_entity','lending_ln_user_entity','lending_ln_swingline_send','lending_ln_swingline_send_entity','lending_ln_swingline_verify','lending_ln_swingline_verify_entity','lending_swingline_user','lending_swingline_user_entity','trade_ln_payment_user','trade_ln_payment_user_entity');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::9::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', '*', '*', '*', '*', 'BENEFICIARY_MASTER_MAINTENANCE_MC', '*', '*', '*', 'trade/model/LC/BeneficiaryFormModel.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', '*', '*', '*', '*', 'BENEFICIARY_MASTER_MAINTENANCE_MC', '*', '*', '**', 'trade/model/LC/BeneficiaryFormAPIMapping.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::12::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P705', '**', '*', 'td.placementaccount.enabled', '*', '*', '*', '*', '*', '*', '*', '*', 'Y', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::10::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'FT', 'N117', 'en', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P706', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'MT103', 'MT 103 Telegraphic Transfer', 'ft_mt103_access', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'INT', 'internal', 'ft_int_access', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'TPT', 'thirdParty', 'ft_tpt_access', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::11.1::admin
INSERT INTO GTP_LAYOUT (LAYOUT_ID, LAYOUT_NAME, COMPANY_ID, LAYOUT_CATEGORY, LAYOUT_JSON) VALUES (GTP_LAYOUT_SEQ.nextval, 'layout5', '2', 'global',
				utl_raw.cast_to_raw('{"layoutOfType":"layout5","firstLayout":{"width":"p-col-10 p-offset-1","height":"","division":"","child":[{"width":"12","height":"","smallDevice":"12",
                "mediumDevice":"9","largeDevice":"9","xtraLargeDevice":"9","division":"vertical","child":[]},{"width":"12","height":"","smallDevice":"12","mediumDevice":"9","largeDevice":"9",
                "xtraLargeDevice":"9","division":"vertical","child":[]}]}}'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::12.1::admin
INSERT INTO GTP_DASHBOARD_TEMPLATE ( DASHBOARD_TEMPLATE_ID,COMPANY_ID,
			DASHBOARD_TYPE, CREATED_USER_ID, DASHBOARD_NAME,LAYOUT_NAME ,LAYOUT_ID,
			DASHBOARD_CATEGORY ,DASHBOARD_DATA) values(GTP_DASHBOARD_TEMPLATE_SEQ.nextval,02, '',
			'1727' , 'loan_deal_dashboard' , 'layout5' ,(select LAYOUT_ID from GTP_LAYOUT
			where LAYOUT_NAME = 'layout5') ,'loanDeals' , utl_raw.cast_to_raw ('{
				"widgetDetailsList": [
					{
						"widgetId": 36,
						"widgetColumn": 3,
						"widgetRow": 3,
						"widgetSelector": "loanDealSummaryComponent",
						"permissionName": "ln_deal_summary_access",
						"widgetName": "loanDealSummary",
						"widgetConfig": ""
					},{
					    "widgetName": "dealOverview",
					    "widgetRow": 9,
					    "widgetId": 38,
					    "widgetSelector": "dealOverviewComponent",
					    "widgetColumn": 9,
					    "widgetConfig": "",
					    "permissionName": "ln_deal_summary_access"
					},
					{
			            "widgetName": "FACILITIES",
			            "widgetRow": 9,
			            "widgetId": 37,
			            "widgetSelector": "listdefCommonComponent",
			            "widgetColumn": 9,
			            "widgetConfig": "",
			            "permissionName": "ln_deal_summary_access"
			        }
				]
			}'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::13.4::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{
				"widgetDetailsList": [
					{
						"widgetId": 36,
						"widgetColumn": 3,
						"widgetRow": 3,
						"widgetSelector": "loanDealSummaryComponent",
						"permissionName": "ln_deal_summary_access",
						"widgetName": "loanDealSummary",
						"widgetConfig": ""
					},{
					    "widgetName": "dealOverview",
					    "widgetRow": 9,
					    "widgetId": 38,
					    "widgetSelector": "dealOverviewComponent",
					    "widgetColumn": 9,
					    "widgetConfig": "",
					    "permissionName": "ln_deal_summary_access"
					},
					{
			            "widgetName": "FACILITIES",
			            "widgetRow": 9,
			            "widgetId": 37,
			            "widgetSelector": "listdefCommonComponent",
			            "widgetColumn": 9,
			            "widgetConfig": "",
			            "permissionName": "ln_deal_summary_access"
			        }
				]
			}',6000);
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
				   SET dashboard_data = data_blob where dashboard_name in('loan_deal_dashboard') and dashboard_category = 'loanDeals';
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::14::admin
-- WARNING - THIS INSERT BLOCK NEEDS TO BE EXECUTED ONLY IF THE DATA IS NOT ALREADY PRESENT IN DB.
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (26, 9, 9, 'loanDealSummaryComponent', 'loanDealSummary', 'ln_deal_summary_access', 'loanDeals');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::15.1::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'td_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'td_cstd_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'td_cstd_save' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_td_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_td_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_td_send_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_td_send_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_td_verify_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_td_verify_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_td_cstd_approve', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_td_cstd_approve_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_amend_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_withdrawal_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate'), 'Cash - Term Deposit - Initiate');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_amend_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_withdrawal_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_initiate_entity'), 'Cash - Term Deposit - Initiate (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'td_postdated_cancel'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'td_postdated_cancel'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'td_postdated_cancel_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'td_postdated_cancel_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_reference_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_reference_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_reference_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_reference_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_only'), 'Cash - Term Deposit - Sender Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_send_entity_only'), 'Cash - Term Deposit - Sender Only (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_only'), 'Cash - Term Deposit - Verifier Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_verify_entity_only'), 'Cash - Term Deposit - Verifier Only (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve'), 'Cash - Term Deposit - Approval');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'td_cstd_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_td_cstd_approve_entity'), 'Cash - Term Deposit - Approval (Entity)');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::15.2::admin
INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) (SELECT DISTINCT(role_id), (SELECT permission_id FROM gtp_permission WHERE permission='td_cstd_approve') FROM gtp_role_permission WHERE permission_id=(SELECT permission_id FROM gtp_permission WHERE permission='td_save') AND ROLE_ID not in (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME like 'td_%_initiate' OR ROLENAME like 'td_%_initiate_entity' AND ROLEDEST in ('03','04')));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::16.1::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_cqbkr_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_chequeservices_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_cqs_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_cqs_save' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_cqs_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_cqi_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_cqs_send' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_cqs_verify' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_unsigned_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_cqbkr_unsigned_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_cqs_unsigned_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_book_request_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_stop_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_inquiry_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_cqbkr_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_cqbkr_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cqs_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cqs_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cqbkr_approve', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cqs_approve', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_book_request_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_stop_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_inquiry_user_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_cqbkr_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_cqbkr_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cqs_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cqs_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cqbkr_approve_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cqs_approve_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_book_request_maintenance_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_stop_maintenance_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_book_request_maintenance', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_cheque_stop_maintenance', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_save'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate'), 'Cash - Cheque Services - Cheque Book Request - Initiate');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_save'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate'), 'Cash - Cheque Services - Cheque Stop Request - Initiate');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqi_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user'), 'Cash - Cheque Services - Cheque Status Inquiry');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_only'), 'Cash - Cheque Services - Cheque Book Request - Sender Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_only'), 'Cash - Cheque Services - Stop Cheque Request - Sender Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_only'), 'Cash - Cheque Services - Cheque Book Request - Verifier Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_only'), 'Cash - Cheque Services - Stop Cheque Request - Verifier Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve'), 'Cash - Cheque Services - Cheque Book Request - Approval');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve'), 'Cash - Cheque Services - Cheque Stop Request - Approval');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_save'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_initiate_entity'), 'Cash - Cheque Services - Cheque Book Request  - Initiate (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_save'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_initiate_entity'), 'Cash - Cheque Services - Cheque Stop Request - Initiate (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqi_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_inquiry_user_entity'), 'Cash - Cheque Services - Cheque Status Inquiry(Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_sender_entity_only'), 'Cash - Cheque Services - Cheque Book Request - Sender Only (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_entity_only'), 'Cash - Cheque Services - Stop Cheque Request - Sender Only (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_cqbkr_verifier_entity_only'), 'Cash - Cheque Services - Cheque Book Request - Verifier Only (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_verifier_entity_only'), 'Cash - Cheque Services - Stop Cheque Request  - Verifier Only (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqbkr_approve_entity'), 'Cash - Cheque Services - Cheque Book Request - Approval (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_chequeservices_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_approve_entity'), 'Cash - Cheque Services - Cheque Stop Request - Approval (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_maintenance'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_maintenance'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_unsigned_maintain'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_maintenance'), 'Cash - Cheque Services - Cheque Book Request - Maintenance');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_maintenance_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_maintenance_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqbkr_unsigned_maintain'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_book_request_maintenance_entity'), 'Cash - Cheque Services - Cheque Book Request - Maintenance (Entity)');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_maintenance'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_maintenance'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_unsigned_maintain'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_maintenance'), 'Cash - Cheque Services - Cheque Stop Request - Maintenance');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_maintenance_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_maintenance_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cqs_unsigned_maintain'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cheque_stop_maintenance_entity'), 'Cash - Cheque Services - Cheque Stop Request - Maintenance (Entity)');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::16.2::admin
INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) (SELECT DISTINCT(role_id), (SELECT permission_id FROM gtp_permission WHERE permission='se_cqbkr_approve') FROM gtp_role_permission WHERE permission_id=(SELECT permission_id FROM gtp_permission WHERE permission='se_cqbkr_save') AND ROLE_ID not in (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME like 'se_%_initiate' OR ROLENAME like 'se_%_initiate_entity' AND ROLEDEST in ('03','04')));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) (SELECT DISTINCT(role_id), (SELECT permission_id FROM gtp_permission WHERE permission='se_cqs_approve') FROM gtp_role_permission WHERE permission_id=(SELECT permission_id FROM gtp_permission WHERE permission='se_cocqs_save') AND ROLE_ID not in (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME like 'se_%_initiate' OR ROLENAME like 'se_%_initiate_entity' AND ROLEDEST in ('03','04')));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::17::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'All', 'en', '*', 'TD', '*', '*', '00001', 'Y', '*', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Days', 'en', '7', 'TD', '*', '*', '00001', 'Y', 'D', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Month', 'en', '1', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'en', '3', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'en', '6', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'en', '9', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Year', 'en', '1', 'TD', '*', '*', '00001', 'Y', 'Y', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'All', 'us', '*', 'TD', '*', '*', '00001', 'Y', '*', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Days', 'us', '7', 'TD', '*', '*', '00001', 'Y', 'D', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Month', 'us', '1', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'us', '3', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'us', '6', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'us', '9', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Year', 'us', '1', 'TD', '*', '*', '00001', 'Y', 'Y', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'الكل', 'ar', '*', 'TD', '*', '*', '00001', 'Y', '*', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'أيام', 'ar', '7', 'TD', '*', '*', '00001', 'Y', 'D', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'شهر', 'ar', '1', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'الشهور', 'ar', '3', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'الشهور', 'ar', '6', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'الشهور', 'ar', '9', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'عام', 'ar', '1', 'TD', '*', '*', '00001', 'Y', 'Y', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Toute', 'fr', '*', 'TD', '*', '*', '00001', 'Y', '*', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Journées', 'fr', '7', 'TD', '*', '*', '00001', 'Y', 'D', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Mois', 'fr', '1', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Mois', 'fr', '3', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Mois', 'fr', '6', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Mois', 'fr', '9', 'TD', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'An', 'fr', '1', 'TD', '*', '*', '00001', 'Y', 'Y', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::18::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P708', '**', '*', 'CUSTOM_TENOR_TD_APPLICABLE', '*', '*', '*', '*', '*', '*', '*', '*', 'Y', '30', '365', '7', '2556', '7', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::19::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (37, 9, 9, 'listdefCommonComponent', 'FACILITIES', 'ln_deal_summary_access', 'loanDeals');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::19.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{
		            "tableConfig": {
		                "listdefName": "loan/listdef/customer/LN/dealsDashboardFacilityListing",
		                "colFilterIconEnabled": "false",
		                "downloadIconEnabled": "true",
		                "displayDashboard": "false",
		                "paginator": "false",
		                "showFilterSection": "false",
		                "passBackEnabled": "true",
		                "showWidgetOverlay": "false",
		                "checkBoxPermission": "false",
		                "widgetFilter": "true",
		                "isActionIconsRequired": "true",
		                "loaderEnabled": "true",
		                "isViewMore": "false",
		                "skipRequest": "true",
		                "viewAll": "/#/productListing?productCode=LN&option=FACILITYLIST"
		            }
		        }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'FACILITIES';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::20::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '13', '*', '*', '*', '*', '**', 'cash/model/TD/TDUpdateFormModel.json', 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'ENQUIRY', 'TD', 'CSTD', '*', '*', '*', '*', '*', '**', 'cash/model/TD/TDEnquiryModel.json', 'no_permission', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::21::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (38, 9, 9, 'dealOverviewComponent', 'dealOverview', 'ln_deal_summary_access', 'loanDeals');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::22::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'SUBMIT', 'CASH', '*', '*', '*', '*', '*', '*', '**', 'cash/model/common/SubmitModel.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::23::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'CQBKR', '01', '*', '*', '*', '*', '*', 'cash/model/chequeReqFormModel.json', NULL, 'se_cqbkr_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', 'SE', 'CQBKR', '*', '*', '*', '*', '*', '**', 'cash/model/chequeReqAPIModelMapping.json', NULL, 'se_cqbkr_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::24::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'EVENT-DETAILS', 'CASH', '*', '*', '*', '*', '*', '*', '1110000000', 'cash/model/common/EventDetailsModel.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::25::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', '**', '**', 'en', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P702', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'MILLION', 'Million', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'BILLION', 'Billion', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'TRILLION', 'Trillion', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::26::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'ENQUIRY', 'SE', '*', '*', '*', '*', '*', '*', '**', 'cash/model/ChequeBookRequestEnquiryModel.json', 'se_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'CQBKR', '01', '*', '*', '*', 'view', '111111110', 'cash/model/chequeReqFormModel.json', 'se_cqbkr_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'COCQS', '01', '*', '*', '*', 'view', '111111110', 'cash/model/stopChequeFormModel.json', 'se_cqs_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::27::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P709', '*', '*', '*', 'CASH', '*', '*', '*', '*', '*', '*', '**', NULL, '5', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::29::admin
DELETE FROM GTP_ROLE_PERMISSION WHERE role_id in (select role_id from gtp_role where ROLENAME = 'trade_td_initiate') and permission_id in (select permission_id from gtp_permission where PERMISSION = 'td_cstd_approve');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::30::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'All', 'en', '*', 'SE', '*', '*', '00001', 'Y', '*', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Days', 'en', '7', 'SE', '*', '*', '00001', 'Y', 'D', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Month', 'en', '1', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'en', '3', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'en', '6', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'en', '9', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Year', 'en', '1', 'SE', '*', '*', '00001', 'Y', 'Y', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'All', 'us', '*', 'SE', '*', '*', '00001', 'Y', '*', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Days', 'us', '7', 'SE', '*', '*', '00001', 'Y', 'D', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Month', 'us', '1', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'us', '3', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'us', '6', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Months', 'us', '9', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Year', 'us', '1', 'SE', '*', '*', '00001', 'Y', 'Y', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'الكل', 'ar', '*', 'SE', '*', '*', '00001', 'Y', '*', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'أيام', 'ar', '7', 'SE', '*', '*', '00001', 'Y', 'D', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'شهر', 'ar', '1', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'الشهور', 'ar', '3', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'الشهور', 'ar', '6', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'الشهور', 'ar', '9', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'عام', 'ar', '1', 'SE', '*', '*', '00001', 'Y', 'Y', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Toute', 'fr', '*', 'SE', '*', '*', '00001', 'Y', '*', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Journées', 'fr', '7', 'SE', '*', '*', '00001', 'Y', 'D', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Mois', 'fr', '1', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Mois', 'fr', '3', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Mois', 'fr', '6', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'Mois', 'fr', '9', 'SE', '*', '*', '00001', 'Y', 'M', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C092', 'An', 'fr', '1', 'SE', '*', '*', '00001', 'Y', 'Y', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::31::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'FCC', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P710', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9) VALUES (GTP_PARAM_SEQ.CURRVAL, 'url key 1', 'Internal', 'www.host.com/xyz/abc', 'SSO', 'GET', '$Language | $CorpID | $UserID', '$Language | $CorpID | $UserID', 'IFrame', 'abc_access');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::32::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'CQBKR', '*', '*', '*', '*', '*', '*', 'cash/model/chequeReqFormModel.json', 'se_cqbkr_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::33.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
			utl_raw.cast_to_raw('{
			"layoutConfig": {
			"notApplicableLayout": [
			"rightBottom"
			]
			}
			}') where WIDGET_SELECTOR= 'loanDealSummaryComponent' and WIDGET_NAME =
			'loanDealSummary' and DASHBOARD_CATEGORY = 'loanDeals';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::34::admin
DELETE FROM GTP_ROLE_PERMISSION WHERE role_id in (select role_id from gtp_role where ROLENAME = 'trade_td_initiate_entity') and permission_id in (select permission_id from gtp_permission where PERMISSION = 'td_cstd_approve');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::35::admin
DELETE FROM GTP_ROLE_PERMISSION WHERE role_id in (select role_id from gtp_role where ROLENAME = 'treasury_td_trtd_user') and permission_id in (select permission_id from gtp_permission where PERMISSION = 'td_cstd_approve');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::36::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_lnfp_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_lnfp_save' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_lnfp_upload' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_lnfp_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_lnfp_send' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_lnfp_verify' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'loan_ft_unsigned_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'loan_ft_entity_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'loan_ft_purged_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'loan_ft_rejected_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_approve', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_view_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_maintain', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_approve_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_view_user_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ft_lnfp_maintain_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'bk_blfp_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'bk_blfp_save' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'bk_blfp_upload' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'bk_blfp_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'bk_blfp_send' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'bk_blfp_verify' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_ft_purged_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_ft_rejected_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_ft_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_ft_entity_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_purged_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_rejected_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_entity_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_view_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_view_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_blfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_lnfp_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_ft_purged_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_ft_rejected_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_ft_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_ft_entity_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_purged_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_rejected_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_entity_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate'), 'Fee Payments - Initiate');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_only'), 'Fee Payments - Verifier - Only');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve'), 'Fee Payments - Approve');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_only'), 'Fee Payments - Sender');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_view_user'), 'Fee Payments - View User');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain'), 'Fee Payments - Maintain');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_initiate_entity'), 'Fee Payments - Initiate (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_verifier_entity_only'), 'Fee Payments - Verifier - Only (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_approve_entity'), 'Fee Payments - Approve (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_sender_entity_only'), 'Fee Payments - Sender (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_view_user_entity'), 'Fee Payments - View User (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ft_lnfp_maintain_entity'), 'Fee Payments - Maintain (Entity)');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::37::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'SE', 'LNCDS', '*', '*', '*', '*', '*', '*', 'loan/model/SE/LNCDS/loanComplianceDocumentFormModel.json', NULL, 'se_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', 'SE', 'LNCDS', '*', '*', '*', '*', '*', '**', 'loan/model/SE/LNCDS/loanComplianceDocumentAPIModelMapping.json', NULL, 'se_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'ENQUIRY', 'SE', 'LNCDS', '*', '*', '*', '*', '*', '**', 'loan/model/SE/LNCDS/loanComplianceDocumentEnquiryModel.json', NULL, 'se_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::38::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_lncds_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_lncds_save' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_lncds_upload' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_lncds_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_lncds_send' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'se_lncds_verify' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'loan_se_lncds_unsigned_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'loan_se_lncds_entity_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'loan_se_lncds_purged_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'loan_se_lncds_rejected_maintain' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'beneficiary_approval_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_approve', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_view_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_maintain', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_approve_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_view_user_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'se_lncds_maintain_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'beneficiary_approval_widget', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'beneficiary_approval_widget'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'beneficiary_approval_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'beneficiary_approval_widget'), 'Widget - Beneficiary Approval');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_se_lncds_purged_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_se_lncds_rejected_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_se_lncds_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_se_lncds_entity_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_view_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_lncds_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_se_lncds_purged_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_se_lncds_rejected_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_se_lncds_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'loan_se_lncds_entity_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate'), 'Compliance Document - Initiate');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_only'), 'Compliance Document - Verifier - Only');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_approve'), 'Compliance Document - Approve');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_only'), 'Compliance Document - Sender');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_view_user'), 'Compliance Document - View User');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain'), 'Compliance Document - Maintain');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_initiate_entity'), 'Compliance Document - Initiate (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_verifier_entity_only'), 'Compliance Document - Verifier - Only (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_approve_entity'), 'Compliance Document - Approve (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_sender_entity_only'), 'Compliance Document - Sender (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_view_user_entity'), 'Compliance Document - View User (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_lncds_maintain_entity'), 'Compliance Document - Maintain (Entity)');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::39::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (39, 9, 9, 'listdefCommonComponent', 'beneficiaryApproval', 'beneficiary_approval_access', 'all');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::39.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
	        utl_raw.cast_to_raw('{
	            "tableConfig": {
	                "listdefName": "beneficiary/listdef/beneficiaryApprovedListWidget",
					"colFilterIconEnabled": "false",
					"downloadIconEnabled": "true",
					"paginator": "false",
					"displayDashboard": "true",
					"showFilterSection": "false",
					"passBackEnabled": "true",
					"checkBoxPermission": "false",
					"widgetFilter": "false",
					"columnSort": "false",
					"isViewMore": "true",
					"viewAll": "#/productListing?option=BENEFICIARY_MASTER_MAINTENANCE_MC"
	            }
	        }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'beneficiaryApproval';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::40::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{"widgetName": "accountBalanceSummaryCategories", "widgetRow": 7, "widgetId": 34, "widgetSelector": "accountBalanceSummaryComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "ab_access" },
				  {"widgetName": "calendarEvents", "widgetRow": 7, "widgetId": 4, "widgetSelector": "calendarEventsComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "event_access" },
					{ "widgetName": "dailyAuthLimit", "widgetRow": 7, "widgetId": 20, "widgetSelector": "dailyAuthLimitComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "daily_auth_limit_access" },
					{ "widgetName": "accountBalance", "widgetRow": 3, "widgetId": 1, "widgetSelector": "accountBalanceComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "account_balance_access" },
					{ "widgetName": "loansOutstanding", "widgetRow": 3, "widgetId": 13, "widgetSelector": "loansOutstandingComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "loan_outstanding_access" },
					{ "widgetName": "miniStatement", "widgetRow": 3, "widgetId": 21, "widgetSelector": "miniStatementComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "dashboard_mini_statement_access" },
					{ "widgetName": "beneficiaryApproval", "widgetRow": 7, "widgetId": 39, "widgetSelector": "listdefCommonComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "beneficiary_approval_access" },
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
				   SET dashboard_data = data_blob where dashboard_name in('platinum');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::42::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P711', '*', '*', 'DEFAULT_ENTITY_MANDATORY', '*', '*', '*', '*', '*', '*', '*', '*', 'N', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::43::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'BK', 'BLFP', '*', '*', '*', '*', '*', '**', 'loan/model/BK/BLFP/BLFPFormModel.json', NULL, 'bk_blfp_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'BK', 'BLFP', '01', '*', '*', '*', '*', '11110', 'loan/model/BK/BLFP/BLFPFormModel.json', NULL, 'bk_blfp_save', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'BK', 'BLFP', '*', '*', '*', 'approve', 'view', '111111100', 'loan/model/BK/BLFP/BLFPFormModel.json', NULL, 'bk_blfp_approve', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'BK', 'BLFP', '*', '*', '*', 'return', 'view', '111111100', 'loan/model/BK/BLFP/BLFPFormModel.json', NULL, 'bk_blfp_approve', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', 'BK', 'BLFP', '*', '*', '*', '*', '*', '**', 'loan/model/BK/BLFP/BLFPAPIModel.json', NULL, 'bk_blfp_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'ENQUIRY', 'BK', 'BLFP', '*', '*', '*', '*', '*', '**', 'loan/model/BK/BLFP/BLFPEnquiryModel.json', NULL, 'bk_blfp_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::44::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_10, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'Term', '**', '**', '**', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P712', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'LIBOR', 'LOANS', '1M', 'Real Estate Loan');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'LIBOR', 'LOANS', '1M', 'Equipment Loan');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::44.1::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_10, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'Revolver', '**', '**', '**', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P712', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'EURIBOR', 'Prime', '7D', 'Working- Capital Loan');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, 'EURIBOR', 'SWNG', '7D', 'Short-Term Loan');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::45::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'FT', 'NA', '*', '*', '*', '*', '*', '1110000000', 'cash/model/FT/FTCashFormModel.json', NULL, 'ft_int_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'FT', 'NA', '01', '*', '*', '*', 'view', '111111110', 'cash/model/FT/FTCashFormModel.json', 'ft_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', 'FT', 'NA', '*', '*', '*', '*', '*', '1110000000', 'cash/model/FT/FTCashAPIModelMapping.json', 'ft_int_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::47::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '01', '*', '*', 'approve', 'view', '111111100', 'cash/model/TD/TDFormModel.json', NULL, 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '01', '*', '*', 'return', 'view', '111111100', 'cash/model/TD/TDFormModel.json', NULL, 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '03', '*', '*', 'approve', 'view', '111111100', 'cash/model/TD/TDUpdateFormModel.json', NULL, 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '03', '*', '*', 'return', 'view', '111111100', 'cash/model/TD/TDUpdateFormModel.json', NULL, 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '13', '*', '*', 'approve', 'view', '111111100', 'cash/model/TD/TDUpdateFormModel.json', NULL, 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'TD', 'CSTD', '13', '*', '*', 'return', 'view', '111111100', 'cash/model/TD/TDUpdateFormModel.json', NULL, 'td_cstd_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::48::admin
DELETE FROM GTP_ROLE_PERMISSION WHERE role_id in (select role_id from gtp_role where ROLENAME in ('se_loan_document_tracking_sender','se_loan_document_tracking_user','se_loan_document_tracking_verifier', 'se_loan_document_tracking_sender_entity', 'se_loan_document_tracking_user_entity','se_loan_document_tracking_verifier_entity'));

DELETE FROM GTP_USER_GROUP_ROLE WHERE role_id in (select role_id from gtp_role where ROLENAME in ('se_loan_document_tracking_sender','se_loan_document_tracking_user','se_loan_document_tracking_verifier', 'se_loan_document_tracking_sender_entity', 'se_loan_document_tracking_user_entity','se_loan_document_tracking_verifier_entity'));

DELETE FROM GTP_COMPANY_ROLE WHERE role_id in (select role_id from gtp_role where ROLENAME in ('se_loan_document_tracking_sender','se_loan_document_tracking_user','se_loan_document_tracking_verifier', 'se_loan_document_tracking_sender_entity', 'se_loan_document_tracking_user_entity','se_loan_document_tracking_verifier_entity'));

DELETE FROM GTP_ROLE WHERE ROLENAME in ('se_loan_document_tracking_sender','se_loan_document_tracking_user','se_loan_document_tracking_verifier', 'se_loan_document_tracking_sender_entity', 'se_loan_document_tracking_user_entity','se_loan_document_tracking_verifier_entity');

DELETE FROM GTP_PERMISSION WHERE PERMISSION in ('se_dt_access','se_dt_save','se_dt_send','se_dt_verify');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::49::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P120', '*', 'SE', 'LNCDS', '**', '**', '**', '**', '**', '**', '**', '**', 'se_lncds_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::50::admin
INSERT INTO GTP_MENU_NAVIGATION (MENU_ID, MENU_KEY, MENU_TYPE) VALUES ('1', 'main', 'customer');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::51::admin
INSERT INTO GTP_MENU_NAVIGATION (MENU_ID, MENU_KEY, MENU_TYPE) VALUES ('2', 'fcm-main', 'customer');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::52::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_CASH_MANAGEMENT","menuPermission":null,"subMenus":[{"subMenuLabel":"MENU_CASH_MANAGEMENT1","subMenuPermission":"ktp_cash_accounts_access","subMenuUrl":"/screen/CashInquiryScreen?option=ACCOUNT_BALANCES_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_CASH_MANAGEMENT1","subMenuPermission":"ktp_cash_menu_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_KTP_REPORT_4","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_4","subMenuPermission":null},{"subMenuLabel":"MENU_KTP_REPORT_2","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_2","subMenuPermission":null},{"subMenuLabel":"MENU_KTP_REPORT_1","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_1","subMenuPermission":null}]},{"subMenuLabel":"MENU_CASH_MANAGEMENT2","subMenuPermission":"ktp_cash_menu_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_OUTSTANDING_LOAN","subMenuUrl":"/screen/CashInquiryScreen?operation=K11","subMenuPermission":null},{"subMenuLabel":"MENU_INTEREST_SCALE","subMenuUrl":"/screen/CashInquiryScreen?operation=K12","subMenuPermission":null},{"subMenuLabel":"MENU_AGIOS_TICKETS","subMenuUrl":"/screen/CashInquiryScreen?operation=K13","subMenuPermission":null}]},{"subMenuLabel":"MENU_CASH_MANAGEMENT3","subMenuPermission":"ktp_cash_menu_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_KTP_REPORT_3","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_3","subMenuPermission":null},{"subMenuLabel":"MENU_STRUCTURES_CAT","subMenuUrl":"/screen/CashInquiryScreen?option=LIQUIDITY_MC","subMenuPermission":null},{"subMenuLabel":"MENU_LAL_CONVENTION","subMenuUrl":"/screen/CashInquiryScreen?operation=LAL_CONVENTION","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_CASH_MANAGEMENT2","subMenuPermission":"ktp_cash_loans_access","subMenuUrl":"/screen/CashInquiryScreen?option=LOANS_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_CASH_MANAGEMENT1","subMenuPermission":"ktp_cash_menu_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_KTP_REPORT_4","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_4","subMenuPermission":null},{"subMenuLabel":"MENU_KTP_REPORT_2","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_2","subMenuPermission":null},{"subMenuLabel":"MENU_KTP_REPORT_1","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_1","subMenuPermission":null}]},{"subMenuLabel":"MENU_CASH_MANAGEMENT2","subMenuPermission":"ktp_cash_menu_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_OUTSTANDING_LOAN","subMenuUrl":"/screen/CashInquiryScreen?operation=K11","subMenuPermission":null},{"subMenuLabel":"MENU_INTEREST_SCALE","subMenuUrl":"/screen/CashInquiryScreen?operation=K12","subMenuPermission":null},{"subMenuLabel":"MENU_AGIOS_TICKETS","subMenuUrl":"/screen/CashInquiryScreen?operation=K13","subMenuPermission":null}]},{"subMenuLabel":"MENU_CASH_MANAGEMENT3","subMenuPermission":"ktp_cash_menu_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_KTP_REPORT_3","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_3","subMenuPermission":null},{"subMenuLabel":"MENU_STRUCTURES_CAT","subMenuUrl":"/screen/CashInquiryScreen?option=LIQUIDITY_MC","subMenuPermission":null},{"subMenuLabel":"MENU_LAL_CONVENTION","subMenuUrl":"/screen/CashInquiryScreen?operation=LAL_CONVENTION","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_CASH_MANAGEMENT3","subMenuPermission":"ktp_cash_conventions_access","subMenuUrl":"/screen/CashInquiryScreen?option=STRUCTURE_CENTRALIZATION_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_CASH_MANAGEMENT1","subMenuPermission":"ktp_cash_menu_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_KTP_REPORT_4","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_4","subMenuPermission":null},{"subMenuLabel":"MENU_KTP_REPORT_2","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_2","subMenuPermission":null},{"subMenuLabel":"MENU_KTP_REPORT_1","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_1","subMenuPermission":null}]},{"subMenuLabel":"MENU_CASH_MANAGEMENT2","subMenuPermission":"ktp_cash_menu_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_OUTSTANDING_LOAN","subMenuUrl":"/screen/CashInquiryScreen?operation=K11","subMenuPermission":null},{"subMenuLabel":"MENU_INTEREST_SCALE","subMenuUrl":"/screen/CashInquiryScreen?operation=K12","subMenuPermission":null},{"subMenuLabel":"MENU_AGIOS_TICKETS","subMenuUrl":"/screen/CashInquiryScreen?operation=K13","subMenuPermission":null}]},{"subMenuLabel":"MENU_CASH_MANAGEMENT3","subMenuPermission":"ktp_cash_menu_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_KTP_REPORT_3","subMenuUrl":"/screen/CashInquiryScreen?operation=KTP_REPORT_3","subMenuPermission":null},{"subMenuLabel":"MENU_STRUCTURES_CAT","subMenuUrl":"/screen/CashInquiryScreen?option=LIQUIDITY_MC","subMenuPermission":null},{"subMenuLabel":"MENU_LAL_CONVENTION","subMenuUrl":"/screen/CashInquiryScreen?operation=LAL_CONVENTION","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (21, 1, 'MODULE_CASH_MANAGEMENT', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::53::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MENU_DM_INQUIRY","menuPermission":null,"subMenus":[{"subMenuLabel":"MODULE_BALANCES_TRANSACTIONS","subMenuPermission":"sy_account_service_maintain_access","subMenuUrl":"/screen/MessageCenterScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_SECURE_EMAIL_GENERIC_FILE_UPLOAD","subMenuPermission":"se_uload_access","subMenuUrl":"/screen/SecureEmailScreen?option=FILE_UPLOAD_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_SE_FILE_UPLOAD","subMenuPermission":"se_uload_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FILE_UPLOAD","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&option=SE_FILE_UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_SECURE_EMAIL","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&operation=SECURE_EMAIL","subMenuPermission":null},{"subMenuLabel":"MENU_FILE_UPLOAD_RETRIEVE_DRAFT","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&mode=DRAFT&option=SE_GENERIC_FILE_UPLOAD_RETRIEVE","subMenuPermission":null},{"subMenuLabel":"MENU_FILE_UPLOAD_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_FILE_UPLOAD_ENQUIRY","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FILE_UPLOAD_PENDING","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&option=PENDING_LIST","subMenuPermission":null}]},{"subMenuLabel":"MENU_SE_CONTACT_HELPDESK","subMenuPermission":"se_ctchp_access","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&operation=HELP_DESK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_INQUIRY","subMenuPermission":"se_access","subMenuUrl":"/screen/SecureEmailScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TO_FROM_EXISTING_SE","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&option=SE_EXISTING","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_MY_PENDING_LIST","subMenuPermission":"todo_list_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_SUBMIT&option=TODO","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_TRANSACTION_NOTIFICATIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORT","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_PENDING_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_TRANSACTION_SEARCH","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_PENDING_ACK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',30000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (22, 1, 'MENU_DM_INQUIRY', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::54::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_LOAN_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"N001_LN","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"LN","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOAN_FACILITY","subMenuPermission":"ln_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOAN_DEALS","subMenuPermission":"ln_deal_summary_access","subMenuUrl":"#/dashboard/loanDeals","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_BL","subMenuPermission":"ln_bill_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOAN_INITIATE_DROWDOWN","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=initiateDrowdown&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_PENDING_APPROVAL","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=uiPendingApproval&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_PENDING_BANK_APPROVAL","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=uiPendingBankApproval&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_LIVE","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=live&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_REJECTED","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?operation=rejected&productCode=LN&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_OTHERS","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=other&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FACILITIES_ACTIVE","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=active&option=FACILITYLIST","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FACILITIES_EXPIRED","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&option=FACILITYLIST&operation=expired","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FACILITIES_MATURED","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=matured&option=FACILITYLIST","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (23, 1, 'MODULE_LOAN_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::55::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_ACCOUNT_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"MODULE_BALANCES_TRANSACTIONS","subMenuPermission":"sy_account_service_maintain_access","subMenuUrl":"/screen/MessageCenterScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"ALL_ACCOUNTS","subMenuPermission":"ab_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"tabPanelListing","productCode":"","subProductCode":null,"option":null,"widgetCode":"ALL_ACCOUNTS","navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"DEPOSITACCOUNTS","subMenuPermission":"deposit_accounts_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"tabPanelListing","productCode":"","subProductCode":null,"option":null,"widgetCode":"DEPOSITACCOUNTS","navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_STATEMENTS","subMenuPermission":"ab_account_statement_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_STATEMENTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_ACCOUNT_SUMMARY","subMenuPermission":"ab_account_summary_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_BALANCES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_STATEMENT","subMenuPermission":"ab_account_statement_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_STATEMENTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_DETAILS","subMenuPermission":"ab_account_details_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_FEATURES&option=ENTITY_ACCOUNTS_LIST","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_PROJECTED_BALANCE","subMenuPermission":"fx_projected_balance_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_PROJECTED_BALANCES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REGIONAL_ACCOUNT_VIEW","subMenuPermission":"regional_acct_view","subMenuUrl":"/screen/AccountBalanceScreen?operation=OPERATION_REGIONALACCTVIEW","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FEES_AND_BILLING","subMenuPermission":"fb_access","subMenuUrl":"/screen/BillEnquiryScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_FEE_ENQUIRY","subMenuPermission":"fb_fee_access","subMenuUrl":"/screen/BillEnquiryScreen?operation=FEE_ENQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BANK_INVOICE","subMenuPermission":"fb_invb_access","subMenuUrl":"/screen/BillEnquiryScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INVOICE_PAYMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PAY_INVOICE_FEE","subMenuUrl":"/screen/BillEnquiryScreen?mode=DRAFT&operation=LIST_INQUIRY","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/BillEnquiryScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/BillEnquiryScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_CASH_MANAGEMENT","subMenuPermission":"cmeq_access","subMenuUrl":"/screen/CashManagementScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_CMEQ_ACTIVITY","subMenuPermission":"cmeq_access","subMenuUrl":"/screen/CashManagementScreen?option=ACTIVITY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CMEQ_FX_DEALS","subMenuPermission":"cmeq_access","subMenuUrl":"/screen/CashManagementScreen?operation=LIST_FX_DEALS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_REGIONAL_ACCOUNT_VIEW","subMenuPermission":"regional_acct_view","subMenuUrl":"/screen/AccountBalanceScreen?operation=OPERATION_REGIONALACCTVIEW","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_ACCOUNT_SUMMARY","subMenuPermission":"ab_account_summary_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_BALANCES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_STATEMENT","subMenuPermission":"ab_account_statement_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_STATEMENTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_DETAILS","subMenuPermission":"ab_account_details_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_FEATURES&option=ENTITY_ACCOUNTS_LIST","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_PROJECTED_BALANCE","subMenuPermission":"fx_projected_balance_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_PROJECTED_BALANCES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REGIONAL_ACCOUNT_VIEW","subMenuPermission":"regional_acct_view","subMenuUrl":"/screen/AccountBalanceScreen?operation=OPERATION_REGIONALACCTVIEW","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (24, 1, 'MODULE_ACCOUNT_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::56::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_FSCM_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"N001_PO","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_PO","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PO_FROM_SCRATCH","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_PO_FROM_TEMPLATE","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_PO_FROM_PO","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_UPLOAD","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PO_FOLDER_FOR_LC","subMenuPermission":"lc_from_po","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=PO_FOLDER_LC","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_PO_TRANSACTIONS","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PO_INQUIRY","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PO_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/PurchaseOrderScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_PO_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_NOT_REGISTERED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?option=NOT_REGISTERED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_PO_PURGED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_REGISTERED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?option=REGISTERED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_PO_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PO_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/PurchaseOrderScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_PO","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SO","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_NOTIFICATION_PO","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SO_FROM_NOTIFICATION","subMenuUrl":"/screen/SellOrderScreen?option=EXISTING&tnxtype=21","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/SellOrderScreen?mode=DRAFT&tnxtype=21","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SellOrderScreen?mode=UNSIGNED&tnxtype=21","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SO_FROM_EXISTING_SO","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_SO_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/SellOrderScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_SO_TRANSACTIONS","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SO_INQUIRY","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SO_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/SellOrderScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/SellOrderScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_SO_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/SellOrderScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_SO_PURGED_MAINTENANCE","subMenuUrl":"/screen/SellOrderScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FINSHARE","subMenuPermission":"finshare_access","subMenuUrl":"/screen/FinshareScreen?option=FINSHARE_CUST_PROGRAM","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"module_BSFSupplyChain","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FINSHARE","subMenuUrl":"/screen/FinshareScreen?option=FINSHARE_PROGRAM","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_INVOICE","subMenuPermission":"in_access","subMenuUrl":"/screen/InvoiceScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_IN","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IN_FROM_SCRATCH","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=SCRATCH_ISO","subMenuPermission":null},{"subMenuLabel":"MENU_IN_FROM_SCRATCH_SIMPLE","subMenuUrl":"/screen/InvoiceScreen?option=SCRATCH_SMP&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IN_FROM_IN","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_IN_FROM_SO","subMenuUrl":"/screen/InvoiceScreen?option=IN_FROM_PO&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IN_UPLOAD","subMenuUrl":"/screen/InvoiceScreen?option=UPLOAD&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IN_UPLOAD_SIMPLE","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=UPLOAD_SIMPLE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_MESSAGES","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IN_FINANCE_REQUEST","subMenuUrl":"/screen/InvoiceScreen?option=IN_FINANCE_REQUEST&tnxtype=63&productcode=IN","subMenuPermission":null},{"subMenuLabel":"MENU_IN_REPAYMENT_FINANCE","subMenuUrl":"/screen/InvoiceScreen?tnxtype=13&option=IN_FINANCE_REPAYMENT_REQUEST","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoiceScreen?tnxtype=13&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoiceScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_BULK_FINANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BULK_FINANCE_REQUEST","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&mode=BULK&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=BULK&mode=DRAFT&productcode=BK","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=BULK&productcode=BK&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_INVOICE_ENQUIRY","subMenuUrl":"/screen/InvoiceScreen?operation=LIST_INQUIRY&option=BULK","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_INVOICE_MAINTENANCE","subMenuUrl":"/screen/InvoiceScreen?operation=TRANSACTION_MAINTENANCE&option=BULK&productcode=BK","subMenuPermission":null}]},{"subMenuLabel":"MENU_IN_BULK_REPAYMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IN_BULK_REPAYMENT_REQUEST","subMenuUrl":"/screen/InvoiceScreen?mode=BULK_REPAY&tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=BULK_REPAY&mode=DRAFT&productcode=BK","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=BULK_REPAY&productcode=BK&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_REPAYMENT_INVOICE_ENQUIRY","subMenuUrl":"/screen/InvoiceScreen?option=BULK_REPAY&operation=LIST_INQUIRY","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_IN_TRANSACTIONS","subMenuPermission":"in_access","subMenuUrl":"/screen/InvoiceScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_IN_BULK_TRANSACTIONS","subMenuPermission":"bk_inbf_access","subMenuUrl":"/screen/InvoiceScreen?operation=LIST_PENDING&option=BULK&productcode=BK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_IN_BULK_REPAYMENT_TRANSACTIONS","subMenuPermission":"bk_ipbr_save","subMenuUrl":"/screen/InvoiceScreen?option=BULK_REPAY&operation=LIST_PENDING&productcode=BK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_IN_INQUIRY","subMenuPermission":"in_access","subMenuUrl":"/screen/InvoiceScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_IN_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/InvoiceScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/InvoiceScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_IN_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/InvoiceScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_IN_PURGED_MAINTENANCE","subMenuUrl":"/screen/InvoiceScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null}]},{"subMenuLabel":"MENU_IN_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IN_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/InvoiceScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_IN","subMenuPermission":null},{"subMenuLabel":"MENU_IN_MAINTAIN_UPLOAD_PARAMETERS_SIMPLE_IN","subMenuUrl":"/screen/InvoiceScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_SIMPLIFIED_IN","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_INVOICE_PAYABLE","subMenuPermission":"ip_access","subMenuUrl":"/screen/InvoicePayableScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_IP","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IP_FROM_SCRATCH","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&subproductcode=ISO&option=SCRATCH_ISO","subMenuPermission":null},{"subMenuLabel":"MENU_IP_FROM_SCRATCH_SIMPLE","subMenuUrl":"/screen/InvoicePayableScreen?option=SCRATCH_SMP&tnxtype=01&subproductcode=SMP","subMenuPermission":null},{"subMenuLabel":"MENU_IP_FROM_IP","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_IP_FROM_PO","subMenuUrl":"/screen/InvoicePayableScreen?option=IP_FROM_PO&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IP_UPLOAD","subMenuUrl":"/screen/InvoicePayableScreen?option=UPLOAD&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IP_UPLOAD_SIMPLE","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=UPLOAD_SIMPLE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_MESSAGES","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IP_FROM_PRESENTATION_IP","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=13&mode=ACCEPT&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_IP_COLLECTIONS","subMenuUrl":"/screen/InvoicePayableScreen?option=IP_COLLECTIONS&tnxtype=85&productcode=IP","subMenuPermission":null},{"subMenuLabel":"MENU_IP_FINANCE_REQUEST","subMenuUrl":"/screen/InvoicePayableScreen?option=IP_FINANCE_REQUEST&tnxtype=63&productcode=IP","subMenuPermission":null},{"subMenuLabel":"MENU_IP_REPAYMENT_FINANCE","subMenuUrl":"/screen/InvoicePayableScreen?option=IP_FINANCE_REPAYMENT_REQUEST&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=13&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_BULK_FINANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BULK_FINANCE_REQUEST","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&mode=BULK&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=BULK&mode=DRAFT&productcode=BK","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=BULK&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_INVOICE_PAYABLE_ENQUIRY","subMenuUrl":"/screen/InvoicePayableScreen?operation=LIST_INQUIRY&option=BULK","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_INVOICE_PAYABLE_MAINTENANCE","subMenuUrl":"/screen/InvoicePayableScreen?operation=TRANSACTION_MAINTENANCE&option=BULK&productcode=BK","subMenuPermission":null}]},{"subMenuLabel":"MENU_BULK_REPAYMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IP_BULK_REPAYMENT","subMenuUrl":"/screen/InvoicePayableScreen?mode=BULK_REPAY&tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=BULK_REPAY&mode=DRAFT&productcode=BK","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=BULK_REPAY&productcode=BK&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_REPAYMENT_INVOICE_PAYABLE_ENQUIRY","subMenuUrl":"/screen/InvoicePayableScreen?option=BULK_REPAY&operation=LIST_INQUIRY","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_IP_TRANSACTIONS","subMenuPermission":"ip_save","subMenuUrl":"/screen/InvoicePayableScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_IP_BULK_TRANSACTIONS","subMenuPermission":"bk_ipbf_save","subMenuUrl":"/screen/InvoicePayableScreen?operation=LIST_PENDING&option=BULK&productcode=BK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_IP_BULK_REPAYMENT_TRANSACTIONS","subMenuPermission":"bk_ipbr_save","subMenuUrl":"/screen/InvoicePayableScreen?option=BULK_REPAY&operation=LIST_PENDING&productcode=BK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_IP_INQUIRY","subMenuPermission":"ip_access","subMenuUrl":"/screen/InvoicePayableScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_IP_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/InvoicePayableScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/InvoicePayableScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_IP_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/InvoicePayableScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_IP_PURGED_MAINTENANCE","subMenuUrl":"/screen/InvoicePayableScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null}]},{"subMenuLabel":"MENU_IP_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IP_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/InvoicePayableScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_IP","subMenuPermission":null},{"subMenuLabel":"MENU_IP_MAINTAIN_UPLOAD_PARAMETERS_SIMPLE","subMenuUrl":"/screen/InvoicePayableScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_SIMPLIFIED_IP","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_CREDIT_NOTE","subMenuPermission":"cn_access","subMenuUrl":"/screen/CreditNoteScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_CN","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CN_FROM_SCRATCH","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_CN_FROM_TEMPLATE","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_CN_COPY_FROM","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_CN_UPLOAD","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&option=UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CN_CREATE_MESSAGES","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_ACCEPT_CN_TRANSACTIONS","subMenuUrl":"/screen/CreditNoteScreen?option=ACCEPT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=05&option=ACCEPT&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_CN_TRANSACTIONS","subMenuPermission":"cn_save","subMenuUrl":"/screen/CreditNoteScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CN_INQUIRY","subMenuPermission":"cn_access","subMenuUrl":"/screen/CreditNoteScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CN_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CN_REJECTED_MAINTENANCE","subMenuUrl":"/screen/CreditNoteScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_CN_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CN_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/CreditNoteScreen?featureid=%25&operation=UPLOAD_TEMPLATE_MAINTAIN_CN","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_CREDIT_NOTE_CR","subMenuPermission":"cr_access","subMenuUrl":"/screen/CreditNoteCRScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_CR","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CR_FROM_SCRATCH","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_CR_FROM_TEMPLATE","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_CR_COPY_FROM","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_CR_UPLOAD","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&option=UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_CR_TRANSACTIONS","subMenuPermission":"cr_save","subMenuUrl":"/screen/CreditNoteCRScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REJECTED_CR_TRANSACTIONS","subMenuPermission":"cr_access","subMenuUrl":"/screen/CreditNoteCRScreen?option=REJECTED","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CR_INQUIRY","subMenuPermission":"cr_access","subMenuUrl":"/screen/CreditNoteCRScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CR_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CR_REJECTED_MAINTENANCE","subMenuUrl":"/screen/CreditNoteCRScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_CR_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CR_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/CreditNoteCRScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_CR&featureid=%25","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (25, 1, 'MODULE_FSCM_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::57::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_TRADE_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"N001_LC","subMenuPermission":"lc_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"LC","subProductCode":"LCSTD","option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_EL","subMenuPermission":"el_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"EL","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_IC","subMenuPermission":"ic_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"IC","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_EC","subMenuPermission":"ec_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"EC","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_BG","subMenuPermission":"bg_access","subMenuUrl":"/screen/BankerGuaranteeScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_BG","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BG_FROM_SCRATCH","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_BANK_TEMPLATE","subMenuUrl":"/screen/BankerGuaranteeScreen?option=SELECT","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_TEMPLATE","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_BG","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_BG_AMENDMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BG_FROM_EXISTING_BG_AMEND","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=03&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_EXISTING_BG_RELEASE","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=03&option=EXISTING&subtnxtype=05","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=03&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=03&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BG_FROM_EXISTING_BG","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_CLAIMS_BG","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=13&option=EXISTING&operation=CLAIM","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/BankerGuaranteeScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_BG_TRANSACTIONS","subMenuPermission":"bg_access","subMenuUrl":"/screen/BankerGuaranteeScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BG_INQUIRY","subMenuPermission":"bg_access","subMenuUrl":"/screen/BankerGuaranteeScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BG_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/BankerGuaranteeScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/BankerGuaranteeScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_BG_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/BankerGuaranteeScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_BG_PURGED_MAINTENANCE","subMenuUrl":"/screen/BankerGuaranteeScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BG_REJECTED_MAINTENANCE","subMenuUrl":"/screen/BankerGuaranteeScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_BR","subMenuPermission":"br_access","subMenuUrl":"/screen/GuaranteeReceivedScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BR_FROM_EXISTING_BR","subMenuUrl":"/screen/GuaranteeReceivedScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BR_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/GuaranteeReceivedScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/GuaranteeReceivedScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/GuaranteeReceivedScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_BR_TRANSACTIONS","subMenuPermission":"br_access","subMenuUrl":"/screen/GuaranteeReceivedScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BR_INQUIRY","subMenuPermission":"br_access","subMenuUrl":"/screen/GuaranteeReceivedScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BR_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/GuaranteeReceivedScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/GuaranteeReceivedScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_BR_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/GuaranteeReceivedScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_BR_PURGED_MAINTENANCE","subMenuUrl":"/screen/GuaranteeReceivedScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BR_REJECTED_MAINTENANCE","subMenuUrl":"/screen/GuaranteeReceivedScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_TF","subMenuPermission":"tf_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"TF","subProductCode":"OTHER","option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SG","subMenuPermission":"sg_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"SG","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_PO","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_PO","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PO_FROM_SCRATCH","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_PO_FROM_TEMPLATE","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_PO_FROM_PO","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_UPLOAD","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PO_FOLDER_FOR_LC","subMenuPermission":"lc_from_po","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=PO_FOLDER_LC","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_PO_TRANSACTIONS","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PO_INQUIRY","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PO_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/PurchaseOrderScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_PO_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_NOT_REGISTERED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?option=NOT_REGISTERED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_PO_PURGED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_REGISTERED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?option=REGISTERED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_PO_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PO_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/PurchaseOrderScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_PO","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SI","subMenuPermission":"si_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"SI","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SR","subMenuPermission":"sr_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"SR","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_IR","subMenuPermission":"ir_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"IR","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SO","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_NOTIFICATION_PO","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SO_FROM_NOTIFICATION","subMenuUrl":"/screen/SellOrderScreen?option=EXISTING&tnxtype=21","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/SellOrderScreen?mode=DRAFT&tnxtype=21","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SellOrderScreen?mode=UNSIGNED&tnxtype=21","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SO_FROM_EXISTING_SO","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_SO_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/SellOrderScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_SO_TRANSACTIONS","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SO_INQUIRY","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SO_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/SellOrderScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/SellOrderScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_SO_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/SellOrderScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_SO_PURGED_MAINTENANCE","subMenuUrl":"/screen/SellOrderScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_TRADE_TRANSFER","subMenuPermission":"trade_ft_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"FT","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LETTER_OF_INDEMNITY","subMenuPermission":"li_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"LI","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_LS","subMenuPermission":"ls_access","subMenuUrl":"/screen/LicenseScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_LS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_LS_FROM_SCRATCH","subMenuUrl":"/screen/LicenseScreen?option=SELECT","subMenuPermission":null},{"subMenuLabel":"MENU_LS_FROM_TEMPLATE","subMenuUrl":"/screen/LicenseScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_LS_FROM_LS","subMenuUrl":"/screen/LicenseScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/LicenseScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/LicenseScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_LS_AMENDMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_LS_FROM_EXISTING_LS","subMenuUrl":"/screen/LicenseScreen?tnxtype=03&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/LicenseScreen?tnxtype=03&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/LicenseScreen?tnxtype=03&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_LS_FROM_EXISTING_LS","subMenuUrl":"/screen/LicenseScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_LS_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/LicenseScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/LicenseScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/LicenseScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_LS_TRANSACTIONS","subMenuPermission":"ls_access","subMenuUrl":"/screen/LicenseScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_LS_INQUIRY","subMenuPermission":"ls_access","subMenuUrl":"/screen/LicenseScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_LS_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/LicenseScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/LicenseScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_LS_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/LicenseScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_LS_PURGED_MAINTENANCE","subMenuUrl":"/screen/LicenseScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_LS_REJECTED_MAINTENANCE","subMenuUrl":"/screen/LicenseScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (26, 1, 'MODULE_TRADE_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::58::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_ADMINISTRATION_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"MENU_CHANGE_ENTITIES","subMenuPermission":"access_customer_entity_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=CUSTOMER_ENTITY_MAINTENANCE_MC","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_CHANGE_ENTITIES","subMenuPermission":"access_customer_entity_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=CUSTOMER_ENTITY_MAINTENANCE_MC","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_MAINTAIN_JURISDICTION","subMenuPermission":"access_customer_authorisation_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=JURISDICTION_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_JURISDICTION","subMenuPermission":"access_customer_authorisation_mc","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CHANGE_ROLE","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=ROLE_MAINTENANCE_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_AUTHORISATION_MC","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUTHORISATION_MAINTENANCE_MC","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_MAINTAIN_USER","subMenuPermission":"access_customer_user_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=USER_MAINTENANCE_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_USER","subMenuPermission":"access_customer_user_mc","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CHANGE_YOUR_ACCOUNT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=USER_ACCOUNT_MAINTENANCE_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_CUSTOMER_USER_ACCOUNTS_MC","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=USER_ACCOUNTS_ASSIGNMENT_MC","subMenuPermission":null},{"subMenuLabel":"MENU_USER_AUTHENTICATION_MAINTENANCE_MC","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=USER_AUTHENTICATION_MAINTENANCE_MC","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_MAINTAIN_DATA","subMenuPermission":"sy_data_access","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=DATA_MAINTENANCE_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_DATA","subMenuPermission":"sy_data_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_MIGRATION_ENTITY_DATA","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=LIST_ENTITY_MIGRATION","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_BENEFICIARIES","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BENEFICIARIES_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_COUNTERPARTIES_FILE_UPLOAD","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=COUNTERPARTY_FILE_UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_BANKS","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BANKS_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_ACCOUNTS","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=ACCOUNTS_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_PHRASES","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=PHRASES_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_BENEFICIARY_MASTER","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BENEFICIARY_MASTER_MAINTENANCE_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_BENEFICIARY_FILE_UPLOAD","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BENEFICIARY_FILE_UPLOAD_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_CUSTOMER_ACCOUNTS_NICKNAME","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=LIST_FEATURES&option=ENTITY_ACCOUNTS_NICKNAME_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_EXTERNAL_ACCOUNT_MC","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?company=%25&option=ENTITY_EXT_ACCOUNT_MAINTENANCE_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_EXTERNAL_ACCOUNT_UPLOAD","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=MT940_FILE_UPLOAD_MC","subMenuPermission":null},{"subMenuLabel":"MENU_FACILITY_MAINTENANCE","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=FACILITY_MAINTENANCE&entity=%25&operation=DISPLAY_FEATURES","subMenuPermission":null},{"subMenuLabel":"MENU_FSCM_PROG_COUNTERPARTY","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=DISPLAY_FSCMPROG_LIST","subMenuPermission":null},{"subMenuLabel":"MENU_FSCM_PROG_COUNTERPARTYLIST","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=FSCM_PROGRAM_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_PAYEE_REGISTRATION","subMenuPermission":"access_customer_billp_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=PAYEE_MAINTENANCE_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_PAYEE_REGISTRATION","subMenuPermission":"access_customer_billp_mc","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_PAYEE_REGISTRATION_BILLP","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BILLP","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_MAINTAIN_ALERT","subMenuPermission":"sy_alert_access","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=ALERT_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_ALERT","subMenuPermission":"sy_alert_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_SUBMISSION_ALERT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=MODIFY_FEATURES&option=ALERT_SUBMISSION_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_MAINTAIN_CALENDAR_ALERT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=MODIFY_FEATURES&option=ALERT_CALENDAR_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_REPORT_DESIGNER","subMenuPermission":"sy_report_parameter_maintain","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=REPORT_DESIGNER_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_REPORT_DESIGNER","subMenuPermission":"sy_report_parameter_maintain","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CREATE_REPORT_FROM_SCRATCH","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=REPORT_DESIGN_NEW&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_CREATE_REPORT_FROM_EXISTING","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=REPORT_DESIGN_NEW&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_REPORT_FROM_TEMPLATECSF","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=TEMPLATE&operation=REPORT_DESIGN_NEW","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_REPORT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=REPORT_DESIGN_UPDATE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PARAMETER_REPORT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_SCHEDULE_REPORT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=REPORT_DESIGN_SCHEDULE&option=EXISTING","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_AUDIT_ACTION","subMenuPermission":"audit_access","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_AUDIT_ACTION","subMenuPermission":"audit_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_AUDIT_LOGIN","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_ACTION&operation=LIST_LOGIN","subMenuPermission":null},{"subMenuLabel":"MENU_AUDIT_PRODUCT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_ACTION&operation=LIST_PRODUCT","subMenuPermission":null},{"subMenuLabel":"MENU_AUDIT_SYSTEM_FEATURES","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_ACTION&operation=LIST_SYSTEM_FEATURES","subMenuPermission":null},{"subMenuLabel":"MENU_AUDIT_OTHER","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_ACTION&operation=LIST_OTHER","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (27, 1, 'MODULE_ADMINISTRATION_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::59::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
                 data_blob  blob; string_result blob; data_blob1  blob;
                 data_clob       clob := rpad('{"menus":[{"menuLabel":"MODULE_CASH_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"MODULE_TRANSFER","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_FT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_INTERNAL_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_INT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_THIRDPARTY_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_TPT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVPS_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_HVPS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVXB_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=SCRATCH_HVXB&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_SINGAPORE_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MEPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HK_RTGS_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_RTGS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_DOMESTIC_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_DOM","subMenuPermission":null},{"subMenuLabel":"MENU_FT_INDIA_DOMESTIC_TRANSFER_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MUPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_FT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COPY_FROM&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_FT_TRANSACTIONS","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_INQUIRY","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_REJECTED","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_REJECTED","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_PURGED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_REJECTED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE","subMenuPermission":"ft_remittance_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FROM_MT101","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT101","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT103","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_CORP","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE_FI","subMenuPermission":"ft_remittance_fi_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FI_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?option=FI103&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FI_FROM_MT202","subMenuUrl":"/screen/FundTransferScreen?option=FI202&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=TEMPLATE&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=EXISTING&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=REMITTANCE_FI","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_BP","subMenuPermission":"ft_bill_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BP_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&operation=LIST","subMenuPermission":null},{"subMenuLabel":"MENU_SERVICE_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?operation=LIST&option=BILLS","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_PI","subMenuPermission":"ft_paperinstrument_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PI_CO","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PICO","subMenuPermission":null},{"subMenuLabel":"MENU_PI_DD","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PIDD","subMenuPermission":null},{"subMenuLabel":"MENU_PI_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_PI_COPY_FROM","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=PI","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CHEQUE_SERVICES","subMenuPermission":"se_chequeservices_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CO_CQ_INQUIRY","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQI","subMenuPermission":null},{"subMenuLabel":"MENU_CO_CQ_STOP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQS","subMenuPermission":null},{"subMenuLabel":"MENU_CQBK_REQUEST","subMenuUrl":"/screen/FundTransferScreen?option=CQBKR&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=CS","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=CS","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RP","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TERMINATE_RP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&mode=DRAFT&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=CANCEL","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_REMITTANCE","subMenuPermission":"ft_remittance_access","subMenuUrl":"/screen/FundTransferScreen?option=REMITTANCE","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_FT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_INTERNAL_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_INT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_THIRDPARTY_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_TPT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVPS_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_HVPS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVXB_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=SCRATCH_HVXB&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_SINGAPORE_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MEPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HK_RTGS_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_RTGS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_DOMESTIC_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_DOM","subMenuPermission":null},{"subMenuLabel":"MENU_FT_INDIA_DOMESTIC_TRANSFER_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MUPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_FT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COPY_FROM&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_FT_TRANSACTIONS","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_INQUIRY","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_REJECTED","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_REJECTED","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_PURGED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_REJECTED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE","subMenuPermission":"ft_remittance_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FROM_MT101","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT101","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT103","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_CORP","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE_FI","subMenuPermission":"ft_remittance_fi_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FI_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?option=FI103&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FI_FROM_MT202","subMenuUrl":"/screen/FundTransferScreen?option=FI202&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=TEMPLATE&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=EXISTING&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=REMITTANCE_FI","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_BP","subMenuPermission":"ft_bill_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BP_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&operation=LIST","subMenuPermission":null},{"subMenuLabel":"MENU_SERVICE_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?operation=LIST&option=BILLS","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_PI","subMenuPermission":"ft_paperinstrument_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PI_CO","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PICO","subMenuPermission":null},{"subMenuLabel":"MENU_PI_DD","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PIDD","subMenuPermission":null},{"subMenuLabel":"MENU_PI_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_PI_COPY_FROM","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=PI","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CHEQUE_SERVICES","subMenuPermission":"se_chequeservices_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CO_CQ_INQUIRY","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQI","subMenuPermission":null},{"subMenuLabel":"MENU_CO_CQ_STOP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQS","subMenuPermission":null},{"subMenuLabel":"MENU_CQBK_REQUEST","subMenuUrl":"/screen/FundTransferScreen?option=CQBKR&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=CS","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=CS","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RP","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TERMINATE_RP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&mode=DRAFT&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=CANCEL","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_BILL_PAYMENT","subMenuPermission":"ft_bill_access","subMenuUrl":"/screen/FundTransferScreen?option=BILL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_FT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_INTERNAL_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_INT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_THIRDPARTY_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_TPT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVPS_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_HVPS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVXB_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=SCRATCH_HVXB&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_SINGAPORE_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MEPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HK_RTGS_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_RTGS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_DOMESTIC_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_DOM","subMenuPermission":null},{"subMenuLabel":"MENU_FT_INDIA_DOMESTIC_TRANSFER_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MUPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_FT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COPY_FROM&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_FT_TRANSACTIONS","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_INQUIRY","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_REJECTED","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_REJECTED","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_PURGED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_REJECTED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE","subMenuPermission":"ft_remittance_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FROM_MT101","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT101","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT103","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_CORP","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE_FI","subMenuPermission":"ft_remittance_fi_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FI_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?option=FI103&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FI_FROM_MT202","subMenuUrl":"/screen/FundTransferScreen?option=FI202&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=TEMPLATE&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=EXISTING&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=REMITTANCE_FI","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_BP","subMenuPermission":"ft_bill_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BP_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&operation=LIST","subMenuPermission":null},{"subMenuLabel":"MENU_SERVICE_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?operation=LIST&option=BILLS","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_PI","subMenuPermission":"ft_paperinstrument_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PI_CO","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PICO","subMenuPermission":null},{"subMenuLabel":"MENU_PI_DD","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PIDD","subMenuPermission":null},{"subMenuLabel":"MENU_PI_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_PI_COPY_FROM","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=PI","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CHEQUE_SERVICES","subMenuPermission":"se_chequeservices_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CO_CQ_INQUIRY","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQI","subMenuPermission":null},{"subMenuLabel":"MENU_CO_CQ_STOP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQS","subMenuPermission":null},{"subMenuLabel":"MENU_CQBK_REQUEST","subMenuUrl":"/screen/FundTransferScreen?option=CQBKR&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=CS","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=CS","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RP","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TERMINATE_RP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&mode=DRAFT&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE&mode=UNSIGNED","subMenuPermission":null}]}
                 ',32000);
                 l_amt integer := dbms_lob.lobmaxsize;  l_dest_offset integer := 1;  l_src_offset  integer := 1;  l_csid integer := dbms_lob.default_csid;l_ctx integer := dbms_lob.default_lang_ctx;l_warn integer;
                 data_clob1        clob := rpad(',{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=CANCEL","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_PAPER_INSTRUMENTS","subMenuPermission":"ft_paperinstrument_access","subMenuUrl":"/screen/FundTransferScreen?option=PI","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_FT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_INTERNAL_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_INT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_THIRDPARTY_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_TPT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVPS_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_HVPS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVXB_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=SCRATCH_HVXB&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_SINGAPORE_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MEPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HK_RTGS_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_RTGS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_DOMESTIC_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_DOM","subMenuPermission":null},{"subMenuLabel":"MENU_FT_INDIA_DOMESTIC_TRANSFER_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MUPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_FT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COPY_FROM&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_FT_TRANSACTIONS","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_INQUIRY","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_REJECTED","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_REJECTED","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_PURGED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_REJECTED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE","subMenuPermission":"ft_remittance_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FROM_MT101","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT101","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT103","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_CORP","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE_FI","subMenuPermission":"ft_remittance_fi_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FI_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?option=FI103&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FI_FROM_MT202","subMenuUrl":"/screen/FundTransferScreen?option=FI202&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=TEMPLATE&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=EXISTING&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=REMITTANCE_FI","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_BP","subMenuPermission":"ft_bill_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BP_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&operation=LIST","subMenuPermission":null},{"subMenuLabel":"MENU_SERVICE_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?operation=LIST&option=BILLS","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_PI","subMenuPermission":"ft_paperinstrument_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PI_CO","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PICO","subMenuPermission":null},{"subMenuLabel":"MENU_PI_DD","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PIDD","subMenuPermission":null},{"subMenuLabel":"MENU_PI_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_PI_COPY_FROM","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=PI","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CHEQUE_SERVICES","subMenuPermission":"se_chequeservices_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CO_CQ_INQUIRY","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQI","subMenuPermission":null},{"subMenuLabel":"MENU_CO_CQ_STOP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQS","subMenuPermission":null},{"subMenuLabel":"MENU_CQBK_REQUEST","subMenuUrl":"/screen/FundTransferScreen?option=CQBKR&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=CS","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=CS","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RP","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TERMINATE_RP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&mode=DRAFT&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=CANCEL","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_CASHIER_ORDER","subMenuPermission":"se_chequeservices_access","subMenuUrl":"/screen/FundTransferScreen?option=CQS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_FT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_INTERNAL_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_INT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_THIRDPARTY_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_TPT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVPS_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_HVPS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HVXB_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=SCRATCH_HVXB&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_SINGAPORE_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MEPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_HK_RTGS_PAYMENT_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_RTGS","subMenuPermission":null},{"subMenuLabel":"MENU_FT_DOMESTIC_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_DOM","subMenuPermission":null},{"subMenuLabel":"MENU_FT_INDIA_DOMESTIC_TRANSFER_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=SCRATCH_MUPS&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_FT_FROM_FT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COPY_FROM&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_FT_TRANSACTIONS","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_INQUIRY","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_REJECTED","subMenuPermission":"cash_ft_access","subMenuUrl":"/screen/FundTransferScreen?operation=LIST_REJECTED","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_PURGED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_REJECTED_MAINTENANCE","subMenuUrl":"/screen/FundTransferScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE","subMenuPermission":"ft_remittance_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FROM_MT101","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT101","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&operation=SCRATCH&option=MT103","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_CORP","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=REMITTANCE_CORP&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RE_FI","subMenuPermission":"ft_remittance_fi_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_RE_FI_FROM_MT103","subMenuUrl":"/screen/FundTransferScreen?option=FI103&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FI_FROM_MT202","subMenuUrl":"/screen/FundTransferScreen?option=FI202&tnxtype=01&mode=DRAFT&operation=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=TEMPLATE&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RE_FROM_RE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=EXISTING&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=REMITTANCE_FI","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=REMITTANCE_FI","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_BP","subMenuPermission":"ft_bill_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BP_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&operation=LIST","subMenuPermission":null},{"subMenuLabel":"MENU_SERVICE_FROM_SCRATCH","subMenuUrl":"/screen/FundTransferScreen?operation=LIST&option=BILLS","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?option=BILLP&tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_PI","subMenuPermission":"ft_paperinstrument_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PI_CO","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PICO","subMenuPermission":null},{"subMenuLabel":"MENU_PI_DD","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PIDD","subMenuPermission":null},{"subMenuLabel":"MENU_PI_FROM_TEMPLATE","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_PI_COPY_FROM","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=PI","subMenuPermission":null},{"subMenuLabel":"MENU_PI_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=PI&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CHEQUE_SERVICES","subMenuPermission":"se_chequeservices_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CO_CQ_INQUIRY","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQI","subMenuPermission":null},{"subMenuLabel":"MENU_CO_CQ_STOP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&option=COCQS","subMenuPermission":null},{"subMenuLabel":"MENU_CQBK_REQUEST","subMenuUrl":"/screen/FundTransferScreen?option=CQBKR&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=DRAFT&option=CS","subMenuPermission":null},{"subMenuLabel":"MENU_CS_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=01&mode=UNSIGNED&option=CS","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_RP","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TERMINATE_RP","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&mode=DRAFT&option=TERMINATE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=TERMINATE&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CANCEL_POST_DATED","subMenuUrl":"/screen/FundTransferScreen?tnxtype=14&option=CANCEL","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MOUDLE_CHEQUE_SERVICES","subMenuPermission":"se_chequeservices_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"tabPanelListing","productCode":"SE","subProductCode":null,"option":null,"widgetCode":"CHEQUE_SERVICES","navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_BULK_SERVICES","subMenuPermission":"bk_access","subMenuUrl":"/screen/BulkScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_BK","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BK_FROM_SCRATCH","subMenuUrl":"/screen/BulkScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_BK_FROM_TEMPLATE","subMenuUrl":"/screen/BulkScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_BK_FROM_BK","subMenuUrl":"/screen/BulkScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BK_UPLOAD","subMenuUrl":"/screen/BulkScreen?tnxtype=01&option=UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/BulkScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/BulkScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_BK_UPLOAD_RESULTS","subMenuUrl":"/screen/BulkScreen?tnxtype=01&option=UPLOAD&operation=LIST","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_BK_TRANSACTIONS","subMenuPermission":"bk_access","subMenuUrl":"/screen/BulkScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BK_INQUIRY","subMenuPermission":"bk_access","subMenuUrl":"/screen/BulkScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BK_REJECTED","subMenuPermission":"bk_access","subMenuUrl":"/screen/BulkScreen?operation=LIST_REJECTED","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BK_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BK_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/BulkScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_BK_PURGED_MAINTENANCE","subMenuUrl":"/screen/BulkScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BK_REJECTED_MAINTENANCE","subMenuUrl":"/screen/BulkScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_BK_UPLOAD_MAINTENANCE","subMenuPermission":"bk_file_maintenance","subMenuUrl":"/screen/BulkScreen?tnxtype=01&operation=LIST&option=FILE_UPLOAD_MAINTAIN","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BK_CANCEL_POST_DATED","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BK_CANCEL_POST_DATED","subMenuUrl":"/screen/BulkScreen?tnxtype=14&option=CANCEL","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LIQUIDITY_SERVICES","subMenuPermission":"liquidity_access","subMenuUrl":"/screen/LiquidityScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_SWEEPING_MANAGE_AGREEMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SWEEP_INQUIRE_AGREEMENT_DETAILS","subMenuUrl":"/screen/LiquidityScreen?option=AGR_DETAILS","subMenuPermission":null}]},{"subMenuLabel":"MENU_SWEEPING_MANAGE_AGREEMENT_ACTIONS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SWEEP_SIMULATE","subMenuUrl":"/screen/LiquidityScreen?option=AGR_SIMULATION","subMenuPermission":null},{"subMenuLabel":"MENU_SWEEP_TRANSFER","subMenuUrl":"/screen/LiquidityScreen?option=LIST_TRANSFER","subMenuPermission":null}]},{"subMenuLabel":"MENU_SWEEPING_MANAGE_AGREEMENT_INQUIRIES","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SWEEP_INSTRUCTION_INQUIRY","subMenuUrl":"/screen/LiquidityScreen?option=AGR_INSTRUCTIONS","subMenuPermission":null},{"subMenuLabel":"MENU_SWEEP_SCHEDULE_INQUIRY","subMenuUrl":"/screen/LiquidityScreen?option=AGR_SCHEDULES","subMenuPermission":null},{"subMenuLabel":"MENU_SWEEP_EXECUTION_INQUIRY","subMenuUrl":"/screen/LiquidityScreen?option=AGR_EXECUTION","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_TIME_DEPOSIT","subMenuPermission":"td_cstd_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"TD","subProductCode":"CSTD","option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
                 ',32000);
                 l_amt1 integer := dbms_lob.lobmaxsize;  l_dest_offset1 integer := 1;  l_src_offset1  integer := 1;  l_csid1 integer := dbms_lob.default_csid;l_ctx1 integer := dbms_lob.default_lang_ctx;l_warn1 integer;
                 begin
                

                 dbms_lob.createTemporary( data_blob, false );
                 dbms_lob.createTemporary( data_blob1, false );
                 dbms_lob.createTemporary( string_result, false );
                 dbms_lob.convertToBlob( data_blob,
                 data_clob,
                 l_amt,
                 l_dest_offset,
                 l_src_offset,
                 l_csid,
                 l_ctx,
                 l_warn );
                 DBMS_LOB.APPEND(string_result, data_blob);
                        
                 dbms_lob.convertToBlob( data_blob1,
                 data_clob1,
                 l_amt1,
                 l_dest_offset1,
                 l_src_offset1,
                 l_csid1,
                 l_ctx1,
                 l_warn1 );                        
                                                                                    
                 DBMS_LOB.APPEND(string_result, data_blob1);
                                                                                    
                                                                              
                 INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
                 VALUES (28, 1, 'MODULE_CASH_SERVICES', string_result , 1, 'global');
                  end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::60::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_FX_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"TOPMENU_FX_TREASURY_DEALS","subMenuPermission":"fx_access","subMenuUrl":"/screen/ForeignExchangeScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_FX","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FX_SCRATCH_SPOT","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=01&option=SPOT","subMenuPermission":null},{"subMenuLabel":"MENU_FX_SCRATCH_FORWARD","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=01&option=FWD","subMenuPermission":null},{"subMenuLabel":"MENU_FX_SCRATCH_WINDOW_FORWARD","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=01&option=WFWD","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FX_SI_FROM_EXISTING_FX","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=13&option=STANDING_INSTRUCTIONS","subMenuPermission":null},{"subMenuLabel":"MENU_FX_FROM_EXISTING_FX","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FX_SI_RETRIVE_DRAFT","subMenuUrl":"/screen/ForeignExchangeScreen?mode=DRAFT&tnxtype=13&option=STANDING_INSTRUCTIONS","subMenuPermission":null},{"subMenuLabel":"MENU_FX_SI_RETRIVE_UNSIGNED","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=13&option=STANDING_INSTRUCTIONS&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_FX_TRANSACTIONS","subMenuPermission":"fx_pending_access","subMenuUrl":"/screen/ForeignExchangeScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FX_INQUIRY","subMenuPermission":"fx_access","subMenuUrl":"/screen/ForeignExchangeScreen?operation=LIST_INQUIRY&option=ALL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FX_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/ForeignExchangeScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/ForeignExchangeScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_FX_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/ForeignExchangeScreen?option=MAINTAIN_FX_UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_FX_PURGED_MAINTENANCE","subMenuUrl":"/screen/ForeignExchangeScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FX_REJECTED_MAINTENANCE","subMenuUrl":"/screen/ForeignExchangeScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"TOPMENU_FT_TREASURY_TRANSFERS","subMenuPermission":"treasury_ft_access","subMenuUrl":"/screen/TreasuryFundTransferScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_FT_TREASURY","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_TREASURY_OUTGOING_FROM_SCRATCH","subMenuUrl":"/screen/TreasuryFundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_TRTPT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_TREASURY_INTERNAL_FROM_SCRATCH","subMenuUrl":"/screen/TreasuryFundTransferScreen?option=SCRATCH_TRINT&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/TreasuryFundTransferScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/TreasuryFundTransferScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_FT_TREASURY_TRANSACTIONS","subMenuPermission":"treasury_ft_access","subMenuUrl":"/screen/TreasuryFundTransferScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_TREASURY_INQUIRY","subMenuPermission":"treasury_ft_access","subMenuUrl":"/screen/TreasuryFundTransferScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_TREASURY_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/TreasuryFundTransferScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/TreasuryFundTransferScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_FT_TREASURY_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/TreasuryFundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_TREASURY_PURGED_MAINTENANCE","subMenuUrl":"/screen/TreasuryFundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_TREASURY_REJECTED_MAINTENANCE","subMenuUrl":"/screen/TreasuryFundTransferScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"TOPMENU_TRTD_TREASURY_DEPOSITS","subMenuPermission":"treasury_td_access","subMenuUrl":"/screen/TreasuryTermDepositScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_TD","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TD_SCRATCH","subMenuUrl":"/screen/TreasuryTermDepositScreen?tnxtype=01&option=SCRATCH_TRTD","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TD_SI_FROM_EXISTING_TD","subMenuUrl":"/screen/TreasuryTermDepositScreen?tnxtype=13&option=STANDING_INSTRUCTIONS","subMenuPermission":null},{"subMenuLabel":"MENU_TD_FROM_EXISTING_TD","subMenuUrl":"/screen/TreasuryTermDepositScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_TD_SI_RETRIVE_DRAFT","subMenuUrl":"/screen/TreasuryTermDepositScreen?mode=DRAFT&tnxtype=13&option=STANDING_INSTRUCTIONS","subMenuPermission":null},{"subMenuLabel":"MENU_TD_SI_RETRIVE_UNSIGNED","subMenuUrl":"/screen/TreasuryTermDepositScreen?tnxtype=13&option=STANDING_INSTRUCTIONS&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_TD_TRANSACTIONS","subMenuPermission":"td_trtd_access","subMenuUrl":"/screen/TreasuryTermDepositScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_TD_INQUIRY","subMenuPermission":"td_trtd_access","subMenuUrl":"/screen/TreasuryTermDepositScreen?operation=LIST_INQUIRY&option=ALL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_TD_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/TreasuryTermDepositScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/TreasuryTermDepositScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_TREASURY_TD_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/TreasuryTermDepositScreen?option=MAINTAIN_TD_UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_TREASURY_TD_PURGED_MAINTENANCE","subMenuUrl":"/screen/TreasuryTermDepositScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_TREASURY_TD_REJECTED_MAINTENANCE","subMenuUrl":"/screen/TreasuryTermDepositScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (29, 1, 'MODULE_FX_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::61::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MENU_DM_INQUIRY","menuPermission":null,"subMenus":[{"subMenuLabel":"MODULE_BALANCES_TRANSACTIONS","subMenuPermission":"sy_account_service_maintain_access","subMenuUrl":"/screen/MessageCenterScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_SECURE_EMAIL_GENERIC_FILE_UPLOAD","subMenuPermission":"se_uload_access","subMenuUrl":"/screen/SecureEmailScreen?option=FILE_UPLOAD_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_SE_FILE_UPLOAD","subMenuPermission":"se_uload_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FILE_UPLOAD","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&option=SE_FILE_UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_SECURE_EMAIL","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&operation=SECURE_EMAIL","subMenuPermission":null},{"subMenuLabel":"MENU_FILE_UPLOAD_RETRIEVE_DRAFT","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&mode=DRAFT&option=SE_GENERIC_FILE_UPLOAD_RETRIEVE","subMenuPermission":null},{"subMenuLabel":"MENU_FILE_UPLOAD_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_FILE_UPLOAD_ENQUIRY","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FILE_UPLOAD_PENDING","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&option=PENDING_LIST","subMenuPermission":null}]},{"subMenuLabel":"MENU_SE_CONTACT_HELPDESK","subMenuPermission":"se_ctchp_access","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&operation=HELP_DESK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_INQUIRY","subMenuPermission":"se_access","subMenuUrl":"/screen/SecureEmailScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TO_FROM_EXISTING_SE","subMenuUrl":"/screen/SecureEmailScreen?tnxtype=01&option=SE_EXISTING","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_MY_PENDING_LIST","subMenuPermission":"todo_list_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_SUBMIT&option=TODO","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_TRANSACTION_NOTIFICATIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORT","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_PENDING_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_TRANSACTION_SEARCH","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_PENDING_ACK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (30, 2, 'MENU_DM_INQUIRY', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::62::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_LOAN_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"N001_LN","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"LN","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOAN_FACILITY","subMenuPermission":"ln_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOAN_DEALS","subMenuPermission":"ln_deal_summary_access","subMenuUrl":"#/dashboard/loanDeals","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_BL","subMenuPermission":"ln_bill_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOAN_INITIATE_DROWDOWN","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=initiateDrowdown&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_PENDING_APPROVAL","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=uiPendingApproval&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_PENDING_BANK_APPROVAL","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=uiPendingBankApproval&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_LIVE","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=live&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_REJECTED","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?operation=rejected&productCode=LN&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LOANS_OTHERS","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=other&option=GENERAL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FACILITIES_ACTIVE","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=active&option=FACILITYLIST","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FACILITIES_EXPIRED","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&option=FACILITYLIST&operation=expired","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FACILITIES_MATURED","subMenuPermission":"ln_access","subMenuUrl":"#/productListing?productCode=LN&operation=matured&option=FACILITYLIST","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":"false","securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (31, 2, 'MODULE_LOAN_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::63::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_ACCOUNT_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"MODULE_BALANCES_TRANSACTIONS","subMenuPermission":"sy_account_service_maintain_access","subMenuUrl":"/screen/MessageCenterScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_BATCH_INITIATION_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_INITIATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BATCH_MC_TRANSACTIONS","subMenuPermission":"batch_operation","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_BATCH_OPERATION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INQUIRY_MC_TRANSACTIONS","subMenuPermission":"mc_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SE_ADVICES_AND_NOTIFICATION","subMenuPermission":"se_advno_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_ADVICES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_COLLABORATION_TASKS_MONITORING","subMenuPermission":"collaboration_access","subMenuUrl":"/screen/MessageCenterScreen?operation=TASKS_MONITORING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_DOWNLOAD_REPORT","subMenuPermission":"se_dload_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_REPORTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REVIEW_ALERTS","subMenuPermission":"ab_access","subMenuUrl":"/screen/MessageCenterScreen?operation=LIST_FEATURES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REPORT_EXECUTION","subMenuPermission":"sy_cust_report_execute","subMenuUrl":"/screen/MessageCenterScreen?operation=REPORT_EXECUTE&option=EXISTING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"ALL_ACCOUNTS","subMenuPermission":"ab_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"tabPanelListing","productCode":"","subProductCode":null,"option":null,"widgetCode":"ALL_ACCOUNTS","navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"DEPOSITACCOUNTS","subMenuPermission":"deposit_accounts_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"tabPanelListing","productCode":"","subProductCode":null,"option":null,"widgetCode":"DEPOSITACCOUNTS","navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_STATEMENTS","subMenuPermission":"ab_account_statement_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_STATEMENTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_ACCOUNT_SUMMARY","subMenuPermission":"ab_account_summary_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_BALANCES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_STATEMENT","subMenuPermission":"ab_account_statement_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_STATEMENTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_DETAILS","subMenuPermission":"ab_account_details_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_FEATURES&option=ENTITY_ACCOUNTS_LIST","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_PROJECTED_BALANCE","subMenuPermission":"fx_projected_balance_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_PROJECTED_BALANCES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REGIONAL_ACCOUNT_VIEW","subMenuPermission":"regional_acct_view","subMenuUrl":"/screen/AccountBalanceScreen?operation=OPERATION_REGIONALACCTVIEW","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FEES_AND_BILLING","subMenuPermission":"fb_access","subMenuUrl":"/screen/BillEnquiryScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_FEE_ENQUIRY","subMenuPermission":"fb_fee_access","subMenuUrl":"/screen/BillEnquiryScreen?operation=FEE_ENQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BANK_INVOICE","subMenuPermission":"fb_invb_access","subMenuUrl":"/screen/BillEnquiryScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_INVOICE_PAYMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PAY_INVOICE_FEE","subMenuUrl":"/screen/BillEnquiryScreen?mode=DRAFT&operation=LIST_INQUIRY","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/BillEnquiryScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/BillEnquiryScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_CASH_MANAGEMENT","subMenuPermission":"cmeq_access","subMenuUrl":"/screen/CashManagementScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_CMEQ_ACTIVITY","subMenuPermission":"cmeq_access","subMenuUrl":"/screen/CashManagementScreen?option=ACTIVITY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CMEQ_FX_DEALS","subMenuPermission":"cmeq_access","subMenuUrl":"/screen/CashManagementScreen?operation=LIST_FX_DEALS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_REGIONAL_ACCOUNT_VIEW","subMenuPermission":"regional_acct_view","subMenuUrl":"/screen/AccountBalanceScreen?operation=OPERATION_REGIONALACCTVIEW","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_ACCOUNT_SUMMARY","subMenuPermission":"ab_account_summary_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_BALANCES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_STATEMENT","subMenuPermission":"ab_account_statement_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_STATEMENTS","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_DETAILS","subMenuPermission":"ab_account_details_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_FEATURES&option=ENTITY_ACCOUNTS_LIST","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_ACCOUNT_PROJECTED_BALANCE","subMenuPermission":"fx_projected_balance_access","subMenuUrl":"/screen/AccountBalanceScreen?operation=LIST_PROJECTED_BALANCES","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REGIONAL_ACCOUNT_VIEW","subMenuPermission":"regional_acct_view","subMenuUrl":"/screen/AccountBalanceScreen?operation=OPERATION_REGIONALACCTVIEW","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (32, 2, 'MODULE_ACCOUNT_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::64::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_CASH_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"MODULE_FCM","subMenuPermission":"fcm_access","subMenuUrl":"/screen/FcmScreen?option=FCM_CUST_PROGRAM&window=parent","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_FCM","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FCM","subMenuUrl":"/screen/FcmScreen?option=FCM_CUST_PROGRAM","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (33, 2, 'MODULE_CASH_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::65::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_FSCM_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"N001_PO","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_PO","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PO_FROM_SCRATCH","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_PO_FROM_TEMPLATE","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_PO_FROM_PO","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_UPLOAD","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PO_FOLDER_FOR_LC","subMenuPermission":"lc_from_po","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=PO_FOLDER_LC","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_PO_TRANSACTIONS","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PO_INQUIRY","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PO_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/PurchaseOrderScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_PO_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_NOT_REGISTERED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?option=NOT_REGISTERED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_PO_PURGED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_REGISTERED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?option=REGISTERED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_PO_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PO_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/PurchaseOrderScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_PO","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SO","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_NOTIFICATION_PO","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SO_FROM_NOTIFICATION","subMenuUrl":"/screen/SellOrderScreen?option=EXISTING&tnxtype=21","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/SellOrderScreen?mode=DRAFT&tnxtype=21","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SellOrderScreen?mode=UNSIGNED&tnxtype=21","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SO_FROM_EXISTING_SO","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_SO_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/SellOrderScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_SO_TRANSACTIONS","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SO_INQUIRY","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SO_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/SellOrderScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/SellOrderScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_SO_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/SellOrderScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_SO_PURGED_MAINTENANCE","subMenuUrl":"/screen/SellOrderScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_FINSHARE","subMenuPermission":"finshare_access","subMenuUrl":"/screen/FinshareScreen?option=FINSHARE_CUST_PROGRAM","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"module_BSFSupplyChain","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FINSHARE","subMenuUrl":"/screen/FinshareScreen?option=FINSHARE_PROGRAM","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_INVOICE","subMenuPermission":"in_access","subMenuUrl":"/screen/InvoiceScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_IN","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IN_FROM_SCRATCH","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=SCRATCH_ISO","subMenuPermission":null},{"subMenuLabel":"MENU_IN_FROM_SCRATCH_SIMPLE","subMenuUrl":"/screen/InvoiceScreen?option=SCRATCH_SMP&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IN_FROM_IN","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_IN_FROM_SO","subMenuUrl":"/screen/InvoiceScreen?option=IN_FROM_PO&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IN_UPLOAD","subMenuUrl":"/screen/InvoiceScreen?option=UPLOAD&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IN_UPLOAD_SIMPLE","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=UPLOAD_SIMPLE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_MESSAGES","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IN_FINANCE_REQUEST","subMenuUrl":"/screen/InvoiceScreen?option=IN_FINANCE_REQUEST&tnxtype=63&productcode=IN","subMenuPermission":null},{"subMenuLabel":"MENU_IN_REPAYMENT_FINANCE","subMenuUrl":"/screen/InvoiceScreen?tnxtype=13&option=IN_FINANCE_REPAYMENT_REQUEST","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoiceScreen?tnxtype=13&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoiceScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_BULK_FINANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BULK_FINANCE_REQUEST","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&mode=BULK&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=BULK&mode=DRAFT&productcode=BK","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=BULK&productcode=BK&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_INVOICE_ENQUIRY","subMenuUrl":"/screen/InvoiceScreen?operation=LIST_INQUIRY&option=BULK","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_INVOICE_MAINTENANCE","subMenuUrl":"/screen/InvoiceScreen?operation=TRANSACTION_MAINTENANCE&option=BULK&productcode=BK","subMenuPermission":null}]},{"subMenuLabel":"MENU_IN_BULK_REPAYMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IN_BULK_REPAYMENT_REQUEST","subMenuUrl":"/screen/InvoiceScreen?mode=BULK_REPAY&tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=BULK_REPAY&mode=DRAFT&productcode=BK","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoiceScreen?tnxtype=01&option=BULK_REPAY&productcode=BK&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_REPAYMENT_INVOICE_ENQUIRY","subMenuUrl":"/screen/InvoiceScreen?option=BULK_REPAY&operation=LIST_INQUIRY","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_IN_TRANSACTIONS","subMenuPermission":"in_access","subMenuUrl":"/screen/InvoiceScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_IN_BULK_TRANSACTIONS","subMenuPermission":"bk_inbf_access","subMenuUrl":"/screen/InvoiceScreen?operation=LIST_PENDING&option=BULK&productcode=BK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_IN_BULK_REPAYMENT_TRANSACTIONS","subMenuPermission":"bk_ipbr_save","subMenuUrl":"/screen/InvoiceScreen?option=BULK_REPAY&operation=LIST_PENDING&productcode=BK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_IN_INQUIRY","subMenuPermission":"in_access","subMenuUrl":"/screen/InvoiceScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_IN_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/InvoiceScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/InvoiceScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_IN_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/InvoiceScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_IN_PURGED_MAINTENANCE","subMenuUrl":"/screen/InvoiceScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null}]},{"subMenuLabel":"MENU_IN_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IN_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/InvoiceScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_IN","subMenuPermission":null},{"subMenuLabel":"MENU_IN_MAINTAIN_UPLOAD_PARAMETERS_SIMPLE_IN","subMenuUrl":"/screen/InvoiceScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_SIMPLIFIED_IN","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_INVOICE_PAYABLE","subMenuPermission":"ip_access","subMenuUrl":"/screen/InvoicePayableScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_IP","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IP_FROM_SCRATCH","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&subproductcode=ISO&option=SCRATCH_ISO","subMenuPermission":null},{"subMenuLabel":"MENU_IP_FROM_SCRATCH_SIMPLE","subMenuUrl":"/screen/InvoicePayableScreen?option=SCRATCH_SMP&tnxtype=01&subproductcode=SMP","subMenuPermission":null},{"subMenuLabel":"MENU_IP_FROM_IP","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_IP_FROM_PO","subMenuUrl":"/screen/InvoicePayableScreen?option=IP_FROM_PO&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IP_UPLOAD","subMenuUrl":"/screen/InvoicePayableScreen?option=UPLOAD&tnxtype=01","subMenuPermission":null},{"subMenuLabel":"MENU_IP_UPLOAD_SIMPLE","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=UPLOAD_SIMPLE","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_MESSAGES","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IP_FROM_PRESENTATION_IP","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=13&mode=ACCEPT&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_IP_COLLECTIONS","subMenuUrl":"/screen/InvoicePayableScreen?option=IP_COLLECTIONS&tnxtype=85&productcode=IP","subMenuPermission":null},{"subMenuLabel":"MENU_IP_FINANCE_REQUEST","subMenuUrl":"/screen/InvoicePayableScreen?option=IP_FINANCE_REQUEST&tnxtype=63&productcode=IP","subMenuPermission":null},{"subMenuLabel":"MENU_IP_REPAYMENT_FINANCE","subMenuUrl":"/screen/InvoicePayableScreen?option=IP_FINANCE_REPAYMENT_REQUEST&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=13&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_BULK_FINANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BULK_FINANCE_REQUEST","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&mode=BULK&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=BULK&mode=DRAFT&productcode=BK","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=BULK&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_INVOICE_PAYABLE_ENQUIRY","subMenuUrl":"/screen/InvoicePayableScreen?operation=LIST_INQUIRY&option=BULK","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_INVOICE_PAYABLE_MAINTENANCE","subMenuUrl":"/screen/InvoicePayableScreen?operation=TRANSACTION_MAINTENANCE&option=BULK&productcode=BK","subMenuPermission":null}]},{"subMenuLabel":"MENU_BULK_REPAYMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IP_BULK_REPAYMENT","subMenuUrl":"/screen/InvoicePayableScreen?mode=BULK_REPAY&tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=BULK_REPAY&mode=DRAFT&productcode=BK","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/InvoicePayableScreen?tnxtype=01&option=BULK_REPAY&productcode=BK&mode=UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_BULK_REPAYMENT_INVOICE_PAYABLE_ENQUIRY","subMenuUrl":"/screen/InvoicePayableScreen?option=BULK_REPAY&operation=LIST_INQUIRY","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_IP_TRANSACTIONS","subMenuPermission":"ip_save","subMenuUrl":"/screen/InvoicePayableScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_IP_BULK_TRANSACTIONS","subMenuPermission":"bk_ipbf_save","subMenuUrl":"/screen/InvoicePayableScreen?operation=LIST_PENDING&option=BULK&productcode=BK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_IP_BULK_REPAYMENT_TRANSACTIONS","subMenuPermission":"bk_ipbr_save","subMenuUrl":"/screen/InvoicePayableScreen?option=BULK_REPAY&operation=LIST_PENDING&productcode=BK","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_IP_INQUIRY","subMenuPermission":"ip_access","subMenuUrl":"/screen/InvoicePayableScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_IP_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/InvoicePayableScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/InvoicePayableScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_IP_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/InvoicePayableScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_IP_PURGED_MAINTENANCE","subMenuUrl":"/screen/InvoicePayableScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null}]},{"subMenuLabel":"MENU_IP_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_IP_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/InvoicePayableScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_IP","subMenuPermission":null},{"subMenuLabel":"MENU_IP_MAINTAIN_UPLOAD_PARAMETERS_SIMPLE","subMenuUrl":"/screen/InvoicePayableScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_SIMPLIFIED_IP","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_CREDIT_NOTE","subMenuPermission":"cn_access","subMenuUrl":"/screen/CreditNoteScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_CN","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CN_FROM_SCRATCH","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_CN_FROM_TEMPLATE","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_CN_COPY_FROM","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_CN_UPLOAD","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&option=UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CN_CREATE_MESSAGES","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_ACCEPT_CN_TRANSACTIONS","subMenuUrl":"/screen/CreditNoteScreen?option=ACCEPT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/CreditNoteScreen?tnxtype=05&option=ACCEPT&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_CN_TRANSACTIONS","subMenuPermission":"cn_save","subMenuUrl":"/screen/CreditNoteScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CN_INQUIRY","subMenuPermission":"cn_access","subMenuUrl":"/screen/CreditNoteScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CN_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CN_REJECTED_MAINTENANCE","subMenuUrl":"/screen/CreditNoteScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_CN_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CN_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/CreditNoteScreen?featureid=%25&operation=UPLOAD_TEMPLATE_MAINTAIN_CN","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_CREDIT_NOTE_CR","subMenuPermission":"cr_access","subMenuUrl":"/screen/CreditNoteCRScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_CR","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CR_FROM_SCRATCH","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_CR_FROM_TEMPLATE","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_CR_COPY_FROM","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_CR_UPLOAD","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&option=UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/CreditNoteCRScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_CR_TRANSACTIONS","subMenuPermission":"cr_save","subMenuUrl":"/screen/CreditNoteCRScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_REJECTED_CR_TRANSACTIONS","subMenuPermission":"cr_access","subMenuUrl":"/screen/CreditNoteCRScreen?option=REJECTED","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CR_INQUIRY","subMenuPermission":"cr_access","subMenuUrl":"/screen/CreditNoteCRScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_CR_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CR_REJECTED_MAINTENANCE","subMenuUrl":"/screen/CreditNoteCRScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_CR_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CR_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/CreditNoteCRScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_CR&featureid=%25","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (34, 2, 'MODULE_FSCM_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::66::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_TRADE_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"N001_LC","subMenuPermission":"lc_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"LC","subProductCode":"LCSTD","option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_EL","subMenuPermission":"el_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"EL","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_IC","subMenuPermission":"ic_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"IC","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_EC","subMenuPermission":"ec_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"EC","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_BG","subMenuPermission":"bg_access","subMenuUrl":"/screen/BankerGuaranteeScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_BG","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BG_FROM_SCRATCH","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_BANK_TEMPLATE","subMenuUrl":"/screen/BankerGuaranteeScreen?option=SELECT","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_TEMPLATE","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_BG","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_BG_AMENDMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BG_FROM_EXISTING_BG_AMEND","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=03&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_EXISTING_BG_RELEASE","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=03&option=EXISTING&subtnxtype=05","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=03&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=03&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BG_FROM_EXISTING_BG","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_CLAIMS_BG","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=13&option=EXISTING&operation=CLAIM","subMenuPermission":null},{"subMenuLabel":"MENU_BG_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/BankerGuaranteeScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/BankerGuaranteeScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_BG_TRANSACTIONS","subMenuPermission":"bg_access","subMenuUrl":"/screen/BankerGuaranteeScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BG_INQUIRY","subMenuPermission":"bg_access","subMenuUrl":"/screen/BankerGuaranteeScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BG_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/BankerGuaranteeScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/BankerGuaranteeScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_BG_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/BankerGuaranteeScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_BG_PURGED_MAINTENANCE","subMenuUrl":"/screen/BankerGuaranteeScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BG_REJECTED_MAINTENANCE","subMenuUrl":"/screen/BankerGuaranteeScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_BR","subMenuPermission":"br_access","subMenuUrl":"/screen/GuaranteeReceivedScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_BR_FROM_EXISTING_BR","subMenuUrl":"/screen/GuaranteeReceivedScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BR_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/GuaranteeReceivedScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/GuaranteeReceivedScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/GuaranteeReceivedScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_BR_TRANSACTIONS","subMenuPermission":"br_access","subMenuUrl":"/screen/GuaranteeReceivedScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BR_INQUIRY","subMenuPermission":"br_access","subMenuUrl":"/screen/GuaranteeReceivedScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_BR_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/GuaranteeReceivedScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/GuaranteeReceivedScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_BR_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/GuaranteeReceivedScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_BR_PURGED_MAINTENANCE","subMenuUrl":"/screen/GuaranteeReceivedScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_BR_REJECTED_MAINTENANCE","subMenuUrl":"/screen/GuaranteeReceivedScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_TF","subMenuPermission":"tf_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"TF","subProductCode":"OTHER","option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SG","subMenuPermission":"sg_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"SG","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_PO","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_PO","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PO_FROM_SCRATCH","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_PO_FROM_TEMPLATE","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_PO_FROM_PO","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_UPLOAD","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PO_FOLDER_FOR_LC","subMenuPermission":"lc_from_po","subMenuUrl":"/screen/PurchaseOrderScreen?tnxtype=01&option=PO_FOLDER_LC","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PENDING_PO_TRANSACTIONS","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PO_INQUIRY","subMenuPermission":"po_access","subMenuUrl":"/screen/PurchaseOrderScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_PO_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/PurchaseOrderScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_PO_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_NOT_REGISTERED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?option=NOT_REGISTERED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_PO_PURGED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PO_REGISTERED_MAINTENANCE","subMenuUrl":"/screen/PurchaseOrderScreen?option=REGISTERED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]},{"subMenuLabel":"MENU_PO_MAINTAIN_PARAMETERS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_PO_MAINTAIN_UPLOAD_PARAMETERS","subMenuUrl":"/screen/PurchaseOrderScreen?operation=UPLOAD_TEMPLATE_MAINTAIN_PO","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SI","subMenuPermission":"si_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"SI","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SR","subMenuPermission":"sr_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"SR","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_IR","subMenuPermission":"ir_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"IR","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_SO","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_NOTIFICATION_PO","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SO_FROM_NOTIFICATION","subMenuUrl":"/screen/SellOrderScreen?option=EXISTING&tnxtype=21","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/SellOrderScreen?mode=DRAFT&tnxtype=21","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SellOrderScreen?mode=UNSIGNED&tnxtype=21","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_SO_FROM_EXISTING_SO","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_SO_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/SellOrderScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/SellOrderScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_SO_TRANSACTIONS","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SO_INQUIRY","subMenuPermission":"so_access","subMenuUrl":"/screen/SellOrderScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_SO_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/SellOrderScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/SellOrderScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_SO_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/SellOrderScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_SO_PURGED_MAINTENANCE","subMenuUrl":"/screen/SellOrderScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_TRADE_TRANSFER","subMenuPermission":"trade_ft_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"FT","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MODULE_LETTER_OF_INDEMNITY","subMenuPermission":"li_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[],"routerLink":"productListing","productCode":"LI","subProductCode":null,"option":"GENERAL","widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"N001_LS","subMenuPermission":"ls_access","subMenuUrl":"/screen/LicenseScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_LS","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_LS_FROM_SCRATCH","subMenuUrl":"/screen/LicenseScreen?option=SELECT","subMenuPermission":null},{"subMenuLabel":"MENU_LS_FROM_TEMPLATE","subMenuUrl":"/screen/LicenseScreen?tnxtype=01&option=TEMPLATE","subMenuPermission":null},{"subMenuLabel":"MENU_LS_FROM_LS","subMenuUrl":"/screen/LicenseScreen?tnxtype=01&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/LicenseScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/LicenseScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_INITIATE_LS_AMENDMENT","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_LS_FROM_EXISTING_LS","subMenuUrl":"/screen/LicenseScreen?tnxtype=03&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/LicenseScreen?tnxtype=03&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/LicenseScreen?tnxtype=03&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_LS_FROM_EXISTING_LS","subMenuUrl":"/screen/LicenseScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_LS_FROM_ACTION_REQUIRED","subMenuUrl":"/screen/LicenseScreen?tnxtype=13&operation=EXISTING&option=ACTION_REQUIRED","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/LicenseScreen?mode=DRAFT&tnxtype=13","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/LicenseScreen?tnxtype=13&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_LS_TRANSACTIONS","subMenuPermission":"ls_access","subMenuUrl":"/screen/LicenseScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_LS_INQUIRY","subMenuPermission":"ls_access","subMenuUrl":"/screen/LicenseScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_LS_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/LicenseScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/LicenseScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_LS_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/LicenseScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_LS_PURGED_MAINTENANCE","subMenuUrl":"/screen/LicenseScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_LS_REJECTED_MAINTENANCE","subMenuUrl":"/screen/LicenseScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (35, 2, 'MODULE_TRADE_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::67::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_ADMINISTRATION_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"MENU_CHANGE_ENTITIES","subMenuPermission":"access_customer_entity_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=CUSTOMER_ENTITY_MAINTENANCE_MC","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_CHANGE_ENTITIES","subMenuPermission":"access_customer_entity_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=CUSTOMER_ENTITY_MAINTENANCE_MC","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_MAINTAIN_JURISDICTION","subMenuPermission":"access_customer_authorisation_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=JURISDICTION_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_JURISDICTION","subMenuPermission":"access_customer_authorisation_mc","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CHANGE_ROLE","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=ROLE_MAINTENANCE_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_AUTHORISATION_MC","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUTHORISATION_MAINTENANCE_MC","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_MAINTAIN_USER","subMenuPermission":"access_customer_user_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=USER_MAINTENANCE_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_USER","subMenuPermission":"access_customer_user_mc","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CHANGE_YOUR_ACCOUNT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=USER_ACCOUNT_MAINTENANCE_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_CUSTOMER_USER_ACCOUNTS_MC","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=USER_ACCOUNTS_ASSIGNMENT_MC","subMenuPermission":null},{"subMenuLabel":"MENU_USER_AUTHENTICATION_MAINTENANCE_MC","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=USER_AUTHENTICATION_MAINTENANCE_MC","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_MAINTAIN_DATA","subMenuPermission":"sy_data_access","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=DATA_MAINTENANCE_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_DATA","subMenuPermission":"sy_data_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_MIGRATION_ENTITY_DATA","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=LIST_ENTITY_MIGRATION","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_BENEFICIARIES","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BENEFICIARIES_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_COUNTERPARTIES_FILE_UPLOAD","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=COUNTERPARTY_FILE_UPLOAD","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_BANKS","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BANKS_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_ACCOUNTS","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=ACCOUNTS_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_PHRASES","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=PHRASES_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_BENEFICIARY_MASTER","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BENEFICIARY_MASTER_MAINTENANCE_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_BENEFICIARY_FILE_UPLOAD","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BENEFICIARY_FILE_UPLOAD_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_CUSTOMER_ACCOUNTS_NICKNAME","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=LIST_FEATURES&option=ENTITY_ACCOUNTS_NICKNAME_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_EXTERNAL_ACCOUNT_MC","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?company=%25&option=ENTITY_EXT_ACCOUNT_MAINTENANCE_MC","subMenuPermission":null},{"subMenuLabel":"MENU_CHANGE_EXTERNAL_ACCOUNT_UPLOAD","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=MT940_FILE_UPLOAD_MC","subMenuPermission":null},{"subMenuLabel":"MENU_FACILITY_MAINTENANCE","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=FACILITY_MAINTENANCE&entity=%25&operation=DISPLAY_FEATURES","subMenuPermission":null},{"subMenuLabel":"MENU_FSCM_PROG_COUNTERPARTY","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=DISPLAY_FSCMPROG_LIST","subMenuPermission":null},{"subMenuLabel":"MENU_FSCM_PROG_COUNTERPARTYLIST","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=FSCM_PROGRAM_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_PAYEE_REGISTRATION","subMenuPermission":"access_customer_billp_mc","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=PAYEE_MAINTENANCE_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_PAYEE_REGISTRATION","subMenuPermission":"access_customer_billp_mc","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_PAYEE_REGISTRATION_BILLP","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=BILLP","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_MAINTAIN_ALERT","subMenuPermission":"sy_alert_access","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=ALERT_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_ALERT","subMenuPermission":"sy_alert_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_MAINTAIN_SUBMISSION_ALERT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=MODIFY_FEATURES&option=ALERT_SUBMISSION_MAINTENANCE","subMenuPermission":null},{"subMenuLabel":"MENU_MAINTAIN_CALENDAR_ALERT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=MODIFY_FEATURES&option=ALERT_CALENDAR_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_REPORT_DESIGNER","subMenuPermission":"sy_report_parameter_maintain","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=REPORT_DESIGNER_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_REPORT_DESIGNER","subMenuPermission":"sy_report_parameter_maintain","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_CREATE_REPORT_FROM_SCRATCH","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=REPORT_DESIGN_NEW&option=SCRATCH","subMenuPermission":null},{"subMenuLabel":"MENU_CREATE_REPORT_FROM_EXISTING","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=REPORT_DESIGN_NEW&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_REPORT_FROM_TEMPLATECSF","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=TEMPLATE&operation=REPORT_DESIGN_NEW","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_REPORT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=REPORT_DESIGN_UPDATE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_PARAMETER_REPORT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_SCHEDULE_REPORT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?operation=REPORT_DESIGN_SCHEDULE&option=EXISTING","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"MENU_AUDIT_ACTION","subMenuPermission":"audit_access","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_HOME_ACTION","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_AUDIT_ACTION","subMenuPermission":"audit_access","subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_AUDIT_LOGIN","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_ACTION&operation=LIST_LOGIN","subMenuPermission":null},{"subMenuLabel":"MENU_AUDIT_PRODUCT","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_ACTION&operation=LIST_PRODUCT","subMenuPermission":null},{"subMenuLabel":"MENU_AUDIT_SYSTEM_FEATURES","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_ACTION&operation=LIST_SYSTEM_FEATURES","subMenuPermission":null},{"subMenuLabel":"MENU_AUDIT_OTHER","subMenuUrl":"/screen/CustomerSystemFeaturesScreen?option=AUDIT_ACTION&operation=LIST_OTHER","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (36, 2, 'MODULE_ADMINISTRATION_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::68::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"menus":[{"menuLabel":"MODULE_FX_SERVICES","menuPermission":null,"subMenus":[{"subMenuLabel":"TOPMENU_FX_TREASURY_DEALS","subMenuPermission":"fx_access","subMenuUrl":"/screen/ForeignExchangeScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_FX","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FX_SCRATCH_SPOT","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=01&option=SPOT","subMenuPermission":null},{"subMenuLabel":"MENU_FX_SCRATCH_FORWARD","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=01&option=FWD","subMenuPermission":null},{"subMenuLabel":"MENU_FX_SCRATCH_WINDOW_FORWARD","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=01&option=WFWD","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FX_SI_FROM_EXISTING_FX","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=13&option=STANDING_INSTRUCTIONS","subMenuPermission":null},{"subMenuLabel":"MENU_FX_FROM_EXISTING_FX","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FX_SI_RETRIVE_DRAFT","subMenuUrl":"/screen/ForeignExchangeScreen?mode=DRAFT&tnxtype=13&option=STANDING_INSTRUCTIONS","subMenuPermission":null},{"subMenuLabel":"MENU_FX_SI_RETRIVE_UNSIGNED","subMenuUrl":"/screen/ForeignExchangeScreen?tnxtype=13&option=STANDING_INSTRUCTIONS&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_FX_TRANSACTIONS","subMenuPermission":"fx_pending_access","subMenuUrl":"/screen/ForeignExchangeScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FX_INQUIRY","subMenuPermission":"fx_access","subMenuUrl":"/screen/ForeignExchangeScreen?operation=LIST_INQUIRY&option=ALL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FX_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/ForeignExchangeScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/ForeignExchangeScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_FX_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/ForeignExchangeScreen?option=MAINTAIN_FX_UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_FX_PURGED_MAINTENANCE","subMenuUrl":"/screen/ForeignExchangeScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FX_REJECTED_MAINTENANCE","subMenuUrl":"/screen/ForeignExchangeScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"TOPMENU_FT_TREASURY_TRANSFERS","subMenuPermission":"treasury_ft_access","subMenuUrl":"/screen/TreasuryFundTransferScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_FT_TREASURY","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_FT_TREASURY_OUTGOING_FROM_SCRATCH","subMenuUrl":"/screen/TreasuryFundTransferScreen?tnxtype=01&mode=DRAFT&option=SCRATCH_TRTPT","subMenuPermission":null},{"subMenuLabel":"MENU_FT_TREASURY_INTERNAL_FROM_SCRATCH","subMenuUrl":"/screen/TreasuryFundTransferScreen?option=SCRATCH_TRINT&tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_DRAFT","subMenuUrl":"/screen/TreasuryFundTransferScreen?tnxtype=01&mode=DRAFT","subMenuPermission":null},{"subMenuLabel":"MENU_RETRIEVE_UNSIGNED","subMenuUrl":"/screen/TreasuryFundTransferScreen?tnxtype=01&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_FT_TREASURY_TRANSACTIONS","subMenuPermission":"treasury_ft_access","subMenuUrl":"/screen/TreasuryFundTransferScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_TREASURY_INQUIRY","subMenuPermission":"treasury_ft_access","subMenuUrl":"/screen/TreasuryFundTransferScreen?operation=LIST_INQUIRY","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_FT_TREASURY_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/TreasuryFundTransferScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/TreasuryFundTransferScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_FT_TREASURY_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/TreasuryFundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=PENDING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_TREASURY_PURGED_MAINTENANCE","subMenuUrl":"/screen/TreasuryFundTransferScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_FT_TREASURY_REJECTED_MAINTENANCE","subMenuUrl":"/screen/TreasuryFundTransferScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null},{"subMenuLabel":"TOPMENU_TRTD_TREASURY_DEPOSITS","subMenuPermission":"treasury_td_access","subMenuUrl":"/screen/TreasuryTermDepositScreen","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"subMenus":[{"subMenuLabel":"MENU_INITIATE_TD","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TD_SCRATCH","subMenuUrl":"/screen/TreasuryTermDepositScreen?tnxtype=01&option=SCRATCH_TRTD","subMenuPermission":null}]},{"subMenuLabel":"MENU_CREATE_FREEFORMAT_TRANSACTION","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_TD_SI_FROM_EXISTING_TD","subMenuUrl":"/screen/TreasuryTermDepositScreen?tnxtype=13&option=STANDING_INSTRUCTIONS","subMenuPermission":null},{"subMenuLabel":"MENU_TD_FROM_EXISTING_TD","subMenuUrl":"/screen/TreasuryTermDepositScreen?tnxtype=13&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_TD_SI_RETRIVE_DRAFT","subMenuUrl":"/screen/TreasuryTermDepositScreen?mode=DRAFT&tnxtype=13&option=STANDING_INSTRUCTIONS","subMenuPermission":null},{"subMenuLabel":"MENU_TD_SI_RETRIVE_UNSIGNED","subMenuUrl":"/screen/TreasuryTermDepositScreen?tnxtype=13&option=STANDING_INSTRUCTIONS&mode=UNSIGNED","subMenuPermission":null}]},{"subMenuLabel":"MENU_PENDING_TD_TRANSACTIONS","subMenuPermission":"td_trtd_access","subMenuUrl":"/screen/TreasuryTermDepositScreen?operation=LIST_PENDING","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_TD_INQUIRY","subMenuPermission":"td_trtd_access","subMenuUrl":"/screen/TreasuryTermDepositScreen?operation=LIST_INQUIRY&option=ALL","deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[]},{"subMenuLabel":"MENU_TD_TRANSACTION_MAINTENANCE","subMenuPermission":null,"subMenuUrl":null,"deepLinking":false,"deepLinkingUrlKey":null,"deepLinkingProductProcessor":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null,"subMenus":[{"subMenuLabel":"MENU_UPDATE_ENTITY","subMenuUrl":"/screen/TreasuryTermDepositScreen?option=UPDATE_ENTITY","subMenuPermission":null},{"subMenuLabel":"MENU_UPDATE_CUSTOMER_REF","subMenuUrl":"/screen/TreasuryTermDepositScreen?option=UPDATE_CUSTOMER_REF","subMenuPermission":null},{"subMenuLabel":"MENU_TREASURY_TD_UNSIGNED_MAINTENANCE","subMenuUrl":"/screen/TreasuryTermDepositScreen?option=MAINTAIN_TD_UNSIGNED","subMenuPermission":null},{"subMenuLabel":"MENU_TREASURY_TD_PURGED_MAINTENANCE","subMenuUrl":"/screen/TreasuryTermDepositScreen?operation=TRANSACTION_MAINTENANCE&option=EXISTING","subMenuPermission":null},{"subMenuLabel":"MENU_TREASURY_TD_REJECTED_MAINTENANCE","subMenuUrl":"/screen/TreasuryTermDepositScreen?option=REJECTED&operation=TRANSACTION_MAINTENANCE","subMenuPermission":null}]}],"routerLink":null,"productCode":null,"subProductCode":null,"option":null,"widgetCode":null,"navMenu":null,"securityType":null,"target":null,"httpMethod":null,"ssoToken":null}]}]}
				  ',32000);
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
				   INSERT INTO GTP_MENU_NAVIGATION_DETAILS (ID, MENU_ID, MENU_MODULE_NAME, MENU_NAVIGATION_DATA, MENU_ORDER, DASHBOARD_TYPE)
				   VALUES (37, 2, 'MODULE_FX_SERVICES', data_blob , 1, 'global');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::69::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P120', '*', 'BK', 'BLFP', '**', '**', '**', '**', '**', '**', '**', '**', 'bk_blfp_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::69.1::admin
INSERT INTO GTP_DASHBOARD_TEMPLATE ( DASHBOARD_TEMPLATE_ID,COMPANY_ID,
			DASHBOARD_TYPE, CREATED_USER_ID, DASHBOARD_NAME,LAYOUT_NAME ,LAYOUT_ID,
			DASHBOARD_CATEGORY ,DASHBOARD_DATA) values(GTP_DASHBOARD_TEMPLATE_SEQ.nextval,02, '',
			'1727' , 'cash_standard' , 'layout1' ,(select LAYOUT_ID from GTP_LAYOUT
			where LAYOUT_NAME = 'layout1') ,'cash' , utl_raw.cast_to_raw ('{
			"widgetDetailsList": [
			{
			"widgetId": 4,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "calendarEventsComponent",
			"permissionName": "event_access",
			"widgetName": "calendarEvents",
			"widgetConfig": ""
			},
			{
			"widgetId": 20,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "dailyAuthLimitComponent",
			"permissionName": "daily_auth_limit_access",
			"widgetName": "dailyAuthLimit",
			"widgetConfig": ""
			},
			{
			"widgetId": 1,
			"widgetColumn": 3,
			"widgetRow": 3,
			"widgetSelector": "accountBalanceComponent",
			"permissionName": "account_balance_access",
			"widgetName": "accountBalance",
			"widgetConfig": ""
			},
			{
			"widgetId": 8,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "tabMenuComponent",
			"permissionName": "transactions_in_progress_access",
			"widgetName": "transactionInProgress",
			"widgetConfig": ""
			},
			{
			"widgetId": 9,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "pending_approval_access",
			"widgetName": "pendingApproval",
			"widgetConfig": ""
			},
			{
			"widgetId": 22,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "approvedTransactionsByBankComponent",
			"permissionName": "bank_approved_transactions_access",
			"widgetName": "approvedTransactionsByBank",
			"widgetConfig": ""
			},
			{
			"widgetId": 23,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "rejectedTransactionsByBankComponent",
			"permissionName": "bank_rejected_transactions_access",
			"widgetName": "rejectedTransactions",
			"widgetConfig": ""
			},
			{
			"widgetId": 21,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "miniStatementComponent",
			"permissionName": "dashboard_mini_statement_access",
			"widgetName": "miniStatement",
			"widgetConfig": ""
			}
			]
        	}'));

INSERT INTO GTP_DASHBOARD_TEMPLATE ( DASHBOARD_TEMPLATE_ID,COMPANY_ID,
			DASHBOARD_TYPE, CREATED_USER_ID, DASHBOARD_NAME,LAYOUT_NAME ,LAYOUT_ID,
			DASHBOARD_CATEGORY ,DASHBOARD_DATA) values(GTP_DASHBOARD_TEMPLATE_SEQ.nextval,02, '',
			'1727' , 'cash_premium' , 'layout2' ,(select LAYOUT_ID from GTP_LAYOUT
			where LAYOUT_NAME = 'layout2') ,'cash' , utl_raw.cast_to_raw ('{
			"widgetDetailsList": [
			{
			"widgetId": 20,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "dailyAuthLimitComponent",
			"permissionName": "daily_auth_limit_access",
			"widgetName": "dailyAuthLimit",
			"widgetConfig": ""
		},
		{
			"widgetId": 21,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "miniStatementComponent",
			"permissionName": "dashboard_mini_statement_access",
			"widgetName": "miniStatement",
			"widgetConfig": ""
		},
		{
			"widgetId": 1,
			"widgetColumn": 3,
			"widgetRow": 3,
			"widgetSelector": "accountBalanceComponent",
			"permissionName": "account_balance_access",
			"widgetName": "accountBalance",
			"widgetConfig": ""
		},
		{
			"widgetId": 4,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "calendarEventsComponent",
			"permissionName": "event_access",
			"widgetName": "calendarEvents",
			"widgetConfig": ""
		},
		{
			"widgetId": 8,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "tabMenuComponent",
			"permissionName": "transactions_in_progress_access",
			"widgetName": "transactionInProgress",
			"widgetConfig": ""
		},
		{
			"widgetId": 9,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "pending_approval_access",
			"widgetName": "pendingApproval",
			"widgetConfig": ""
		},
		{
			"widgetId": 22,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "approvedTransactionsByBankComponent",
			"permissionName": "bank_approved_transactions_access",
			"widgetName": "approvedTransactionsByBank",
			"widgetConfig": ""
		},
		{
			"widgetId": 23,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "rejectedTransactionsByBankComponent",
			"permissionName": "bank_rejected_transactions_access",
			"widgetName": "rejectedTransactions",
			"widgetConfig": ""
		}
			]
        	}'));

INSERT INTO GTP_DASHBOARD_TEMPLATE ( DASHBOARD_TEMPLATE_ID,COMPANY_ID,
			DASHBOARD_TYPE, CREATED_USER_ID, DASHBOARD_NAME,LAYOUT_NAME ,LAYOUT_ID,
			DASHBOARD_CATEGORY ,DASHBOARD_DATA) values(GTP_DASHBOARD_TEMPLATE_SEQ.nextval,02, '',
			'1727' , 'cash_gold' , 'layout3' ,(select LAYOUT_ID from GTP_LAYOUT
			where LAYOUT_NAME = 'layout3') ,'cash' , utl_raw.cast_to_raw ('{
			"widgetDetailsList": [
			{
			"widgetId": 20,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "dailyAuthLimitComponent",
			"permissionName": "daily_auth_limit_access",
			"widgetName": "dailyAuthLimit",
			"widgetConfig": ""
		},
		{
			"widgetId": 21,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "miniStatementComponent",
			"permissionName": "dashboard_mini_statement_access",
			"widgetName": "miniStatement",
			"widgetConfig": ""
		},
		{
			"widgetId": 1,
			"widgetColumn": 3,
			"widgetRow": 3,
			"widgetSelector": "accountBalanceComponent",
			"permissionName": "account_balance_access",
			"widgetName": "accountBalance",
			"widgetConfig": ""
		},
		{
			"widgetId": 4,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "calendarEventsComponent",
			"permissionName": "event_access",
			"widgetName": "calendarEvents",
			"widgetConfig": ""
		},
		{
			"widgetId": 8,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "tabMenuComponent",
			"permissionName": "transactions_in_progress_access",
			"widgetName": "transactionInProgress",
			"widgetConfig": ""
		},
		{
			"widgetId": 9,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "pending_approval_access",
			"widgetName": "pendingApproval",
			"widgetConfig": ""
		},
		{
			"widgetId": 22,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "approvedTransactionsByBankComponent",
			"permissionName": "bank_approved_transactions_access",
			"widgetName": "approvedTransactionsByBank",
			"widgetConfig": ""
		},
		{
			"widgetId": 23,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "rejectedTransactionsByBankComponent",
			"permissionName": "bank_rejected_transactions_access",
			"widgetName": "rejectedTransactions",
			"widgetConfig": ""
		}
			]
        	}'));

INSERT INTO GTP_DASHBOARD_TEMPLATE ( DASHBOARD_TEMPLATE_ID,COMPANY_ID,
			DASHBOARD_TYPE, CREATED_USER_ID, DASHBOARD_NAME,LAYOUT_NAME ,LAYOUT_ID,
			DASHBOARD_CATEGORY ,DASHBOARD_DATA) values(GTP_DASHBOARD_TEMPLATE_SEQ.nextval,02, '',
			'1727' , 'cash_platinum' , 'layout4' ,(select LAYOUT_ID from GTP_LAYOUT
			where LAYOUT_NAME = 'layout4') ,'cash' , utl_raw.cast_to_raw ('{
			"widgetDetailsList": [
			{
			"widgetName": "accountBalanceSummaryCategories",
			"widgetRow": 7,
			"widgetId": 34,
			"widgetSelector": "accountBalanceSummaryComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "ab_access"
		},
			{
			"widgetName": "calendarEvents",
			"widgetRow": 7,
			"widgetId": 4,
			"widgetSelector": "calendarEventsComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "event_access"
			},
			{
			"widgetName": "dailyAuthLimit",
			"widgetRow": 7,
			"widgetId": 20,
			"widgetSelector": "dailyAuthLimitComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "daily_auth_limit_access"
			},
			{
			"widgetName": "accountBalance",
			"widgetRow": 3,
			"widgetId": 1,
			"widgetSelector": "accountBalanceComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "account_balance_access"
			},
			{
			"widgetName": "miniStatement",
			"widgetRow": 3,
			"widgetId": 21,
			"widgetSelector": "miniStatementComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "dashboard_mini_statement_access"
			},
			{
			"widgetName": "mostActiveAccountsList",
			"widgetRow": 7,
			"widgetId": 35,
			"widgetSelector": "listdefCommonComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "most_active_accounts_access"
			}
			]
        	}'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::69.5::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{
			"widgetId": 4,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "calendarEventsComponent",
			"permissionName": "event_access",
			"widgetName": "calendarEvents",
			"widgetConfig": ""
			},
			{
			"widgetId": 20,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "dailyAuthLimitComponent",
			"permissionName": "daily_auth_limit_access",
			"widgetName": "dailyAuthLimit",
			"widgetConfig": ""
			},
			{
			"widgetId": 1,
			"widgetColumn": 3,
			"widgetRow": 3,
			"widgetSelector": "accountBalanceComponent",
			"permissionName": "account_balance_access",
			"widgetName": "accountBalance",
			"widgetConfig": ""
			},
			{
			"widgetId": 8,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "tabMenuComponent",
			"permissionName": "transactions_in_progress_access",
			"widgetName": "transactionInProgress",
			"widgetConfig": ""
			},
			{
			"widgetId": 9,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "pending_approval_access",
			"widgetName": "pendingApproval",
			"widgetConfig": ""
			},
			{
			"widgetId": 22,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "approvedTransactionsByBankComponent",
			"permissionName": "bank_approved_transactions_access",
			"widgetName": "approvedTransactionsByBank",
			"widgetConfig": ""
			},
			{
			"widgetId": 23,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "rejectedTransactionsByBankComponent",
			"permissionName": "bank_rejected_transactions_access",
			"widgetName": "rejectedTransactions",
			"widgetConfig": ""
			},
			{
			"widgetId": 39,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "beneficiary_approval_access",
			"widgetName": "beneficiaryApproval",
			"widgetConfig": ""
			},
			{
			"widgetId": 21,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "miniStatementComponent",
			"permissionName": "dashboard_mini_statement_access",
			"widgetName": "miniStatement",
			"widgetConfig": ""
			}]}',6000);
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
				   SET dashboard_data = data_blob where dashboard_name in('cash_standard');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::69.6::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{
			"widgetId": 20,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "dailyAuthLimitComponent",
			"permissionName": "daily_auth_limit_access",
			"widgetName": "dailyAuthLimit",
			"widgetConfig": ""
		},
		{
			"widgetId": 21,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "miniStatementComponent",
			"permissionName": "dashboard_mini_statement_access",
			"widgetName": "miniStatement",
			"widgetConfig": ""
		},
		{
			"widgetId": 1,
			"widgetColumn": 3,
			"widgetRow": 3,
			"widgetSelector": "accountBalanceComponent",
			"permissionName": "account_balance_access",
			"widgetName": "accountBalance",
			"widgetConfig": ""
		},
		{
			"widgetId": 4,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "calendarEventsComponent",
			"permissionName": "event_access",
			"widgetName": "calendarEvents",
			"widgetConfig": ""
		},
		{
			"widgetId": 8,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "tabMenuComponent",
			"permissionName": "transactions_in_progress_access",
			"widgetName": "transactionInProgress",
			"widgetConfig": ""
		},
		{
			"widgetId": 9,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "pending_approval_access",
			"widgetName": "pendingApproval",
			"widgetConfig": ""
		},
		{
			"widgetId": 22,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "approvedTransactionsByBankComponent",
			"permissionName": "bank_approved_transactions_access",
			"widgetName": "approvedTransactionsByBank",
			"widgetConfig": ""
		},
		{
			"widgetId": 23,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "rejectedTransactionsByBankComponent",
			"permissionName": "bank_rejected_transactions_access",
			"widgetName": "rejectedTransactions",
			"widgetConfig": ""
		},
		{
			"widgetId": 39,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "beneficiary_approval_access",
			"widgetName": "beneficiaryApproval",
			"widgetConfig": ""
			}]}',6000);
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
				   SET dashboard_data = data_blob where dashboard_name in('cash_premium');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::69.7::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{
			"widgetId": 20,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "dailyAuthLimitComponent",
			"permissionName": "daily_auth_limit_access",
			"widgetName": "dailyAuthLimit",
			"widgetConfig": ""
		},
		{
			"widgetId": 21,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "miniStatementComponent",
			"permissionName": "dashboard_mini_statement_access",
			"widgetName": "miniStatement",
			"widgetConfig": ""
		},
		{
			"widgetId": 1,
			"widgetColumn": 3,
			"widgetRow": 3,
			"widgetSelector": "accountBalanceComponent",
			"permissionName": "account_balance_access",
			"widgetName": "accountBalance",
			"widgetConfig": ""
		},
		{
			"widgetId": 4,
			"widgetColumn": 3,
			"widgetRow": 6,
			"widgetSelector": "calendarEventsComponent",
			"permissionName": "event_access",
			"widgetName": "calendarEvents",
			"widgetConfig": ""
		},
		{
			"widgetId": 8,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "tabMenuComponent",
			"permissionName": "transactions_in_progress_access",
			"widgetName": "transactionInProgress",
			"widgetConfig": ""
		},
		{
			"widgetId": 9,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "pending_approval_access",
			"widgetName": "pendingApproval",
			"widgetConfig": ""
		},
		{
			"widgetId": 22,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "approvedTransactionsByBankComponent",
			"permissionName": "bank_approved_transactions_access",
			"widgetName": "approvedTransactionsByBank",
			"widgetConfig": ""
		},
		{
			"widgetId": 23,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "rejectedTransactionsByBankComponent",
			"permissionName": "bank_rejected_transactions_access",
			"widgetName": "rejectedTransactions",
			"widgetConfig": ""
		},
		{
			"widgetId": 39,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "beneficiary_approval_access",
			"widgetName": "beneficiaryApproval",
			"widgetConfig": ""
			}]}',6000);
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
				   SET dashboard_data = data_blob where dashboard_name in('cash_gold');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::69.8::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{
			"widgetName": "accountBalanceSummaryCategories",
			"widgetRow": 7,
			"widgetId": 34,
			"widgetSelector": "accountBalanceSummaryComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "ab_access"
		},
			{
			"widgetName": "calendarEvents",
			"widgetRow": 7,
			"widgetId": 4,
			"widgetSelector": "calendarEventsComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "event_access"
			},
			{
			"widgetName": "dailyAuthLimit",
			"widgetRow": 7,
			"widgetId": 20,
			"widgetSelector": "dailyAuthLimitComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "daily_auth_limit_access"
			},
			{
			"widgetName": "accountBalance",
			"widgetRow": 3,
			"widgetId": 1,
			"widgetSelector": "accountBalanceComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "account_balance_access"
			},
			{
			"widgetName": "miniStatement",
			"widgetRow": 3,
			"widgetId": 21,
			"widgetSelector": "miniStatementComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "dashboard_mini_statement_access"
			},
			{
			"widgetName": "mostActiveAccountsList",
			"widgetRow": 7,
			"widgetId": 35,
			"widgetSelector": "listdefCommonComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "most_active_accounts_access"
			},
			{
			"widgetId": 39,
			"widgetColumn": 7,
			"widgetRow": 7,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "beneficiary_approval_access",
			"widgetName": "beneficiaryApproval",
			"widgetConfig": ""
			}]}',6000);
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
				   SET dashboard_data = data_blob where dashboard_name in('cash_platinum');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::70::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P340', '*', 'CIB', 'M', 'BKFP', '**', 'LNFP', '**', '**', '**', '**', '**', 'BLFP', 'Bulk Fee Payment', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::71::admin
UPDATE GTP_PARAM_DATA SET KEY_4 = 'LNRPN' WHERE PARM_ID = 'P707' AND KEY_2 = 'API-MAPPING' AND KEY_3 = 'BK' AND DATA_1 = 'loan/model/BK/BKLNRPNAPIModel.json';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::72::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'EL', '*', '01', '*', '*', '*', '*', '11110', 'trade/model/EL/ELMT700FormModel.json', NULL, 'el_save', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::73::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P713', '*', '*', 'MENU_NAVIGATION', '*', '*', '*', '*', '*', '*', '*', '*', 'N', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::74::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C066', 'Yes', 'en', 'Y', '*', '*', '*', '00001', 'Y', 'YES', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C066', 'No', 'en', 'N', '*', '*', '*', '00001', 'Y', 'NO', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C066', 'Yes', 'us', 'Y', '*', '*', '*', '00001', 'Y', 'YES', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C066', 'No', 'us', 'N', '*', '*', '*', '00001', 'Y', 'NO', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C066', 'Oui', 'fr', 'Y', '*', '*', '*', '00001', 'Y', 'Oui', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C066', 'Non', 'fr', 'N', '*', '*', '*', '00001', 'Y', 'Non ', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C066', 'نعم', 'ar', 'Y', '*', '*', '*', '00001', 'Y', 'نعم', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C066', 'نعم', 'ar', 'N', '*', '*', '*', '00001', 'Y', 'نعم ', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::75::admin
INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_el_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'el_swift_upload'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::76::admin
UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management Services' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_fcm_user');

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Cash Management Services' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_fcm_user');

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management Services - Entity' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_fcm_entity_user');

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Cash Management Services - Entity' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_fcm_entity_user');

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Cash Management Services - Entity' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_fcm_entity_user');

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Cash Management Services - Entity' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_fcm_entity_user');

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management Services - Confidential' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_management_confidential');

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management Services - Template only' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_management_template_only');

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management Services - Super User' WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_management_super_user');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::77::admin
UPDATE GTP_PARAM_DATA SET KEY_4 = 'LNRPN' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'BK' AND DATA_1 = 'loan/model/BK/BKLNRPNEnquiryModel.json';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::78.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG = utl_raw.cast_to_raw('{"tableConfig":{"listdefName":
				"loan/listdef/customer/LN/csPendingApprovalLNList","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT&option=TODO","columngrouping":{"drawdown":[{"field":"entity","width":"20%","header":"entity"},
				{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{"field":"refId","width":"50%","header":"refId"},{"field":"curCode","width":"20%","header":"curCode"},
				{"field":"tnxAmt","width":"30%","header":"tnxAmt"}],"rollover":[{"field":"entity","width":"20%","header":"entity"},{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{
				"field":"refId","width":"50%","header":"refId"},{"field":"curCode","width":"20%","header":"curCode"},{"field":"tnxAmt","width":"30%","header":"tnxAmt"}],
				"increase":[{"field":"entity","width":"20%","header":"entity"},{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{"field":"refId","width":"50%","header":"refId"},
				{"field":"curCode","width":"20%","header":"curCode"},{"field":"tnxAmt","width":"30%","header":"tnxAmt"}],"repayment":[{"field":"entity","width":"20%","header":"entity"},
				{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{"field":"refId","width":"50%","header":"refId"},{"field":"curCode","width":"20%","header":"curCode"},
				{"field":"tnxAmt","width":"30%","header":"tnxAmt"}],"feepayment":[{"field":"entity","width":"20%","header":"entity"},
				{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{"field":"refId","width":"50%","header":"refId"},{"field":"curCode","width":"20%","header":"curCode"},
				{"field":"tnxAmt","width":"30%","header":"tnxAmt"}]},"chartname":"polarArea","defalugroup":"drawdown","viewAllPermission": "todo_list_access"}') 
	   		where WIDGET_SELECTOR= 'listdefChartCommonWidgetComponent' and permission_name = 'pending_approval_loan_access';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::79.4::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{"widgetId":4,"widgetName":"calendarEvents","widgetColumn":3,"widgetRow":6,"widgetSelector":"calendarEventsComponent","permissionName":"event_access"},
											{"widgetId":6,"widgetName":"exchangeRate","widgetColumn":3,"widgetRow":6,"widgetSelector":"exchangeRateComponent","permissionName":"xch_rate_portlet"},{"widgetId":20,"widgetColumn":3,"widgetRow":6,"widgetSelector":"dailyAuthLimitComponent","permissionName":"daily_auth_limit_access","widgetName":"awbTracking","widgetConfig":""},{"widgetId":26,"widgetColumn":9,"widgetRow":9,"widgetSelector":"loanDealSummaryComponent","permissionName":"ln_deal_summary_access","widgetName":"loanDealSummary","widgetConfig":""},{"widgetId":27,"widgetColumn":9,"widgetRow":9,"widgetSelector":"listdefChartCommonWidgetComponent","permissionName":"pending_approval_loan_access","widgetName":"pendingApproval","widgetConfig":{"tableConfig":{"listdefName":
											"loan/listdef/customer/LN/csPendingApprovalLNList","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT&option=TODO","columngrouping":{"drawdown":[{"field":"entity","width":"20%","header":"entity"},
											{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{"field":"refId","width":"50%","header":"refId"},{"field":"curCode","width":"20%","header":"curCode"},
											{"field":"tnxAmt","width":"30%","header":"tnxAmt"}],"rollover":[{"field":"entity","width":"20%","header":"entity"},{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{
											"field":"refId","width":"50%","header":"refId"},{"field":"curCode","width":"20%","header":"curCode"},{"field":"tnxAmt","width":"30%","header":"tnxAmt"}],
											"increase":[{"field":"entity","width":"20%","header":"entity"},{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{"field":"refId","width":"50%","header":"refId"},
											{"field":"curCode","width":"20%","header":"curCode"},{"field":"tnxAmt","width":"30%","header":"tnxAmt"}],"repayment":[{"field":"entity","width":"20%","header":"entity"},
											{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{"field":"refId","width":"50%","header":"refId"},{"field":"curCode","width":"20%","header":"curCode"},
											{"field":"tnxAmt","width":"30%","header":"tnxAmt"}],"feepayment":[{"field":"entity","width":"20%","header":"entity"},
											{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{"field":"refId","width":"50%","header":"refId"},{"field":"curCode","width":"20%","header":"curCode"},
											{"field":"tnxAmt","width":"30%","header":"tnxAmt"}]},"chartname":"polarArea","defalugroup":"drawdown","viewAllPermission":"todo_list_access"}},{"widgetId":28,"widgetColumn":9,"widgetRow":9,"widgetSelector":"listdefChartCommonWidgetComponent","permissionName":"upcoming_events_loan_access","widgetName":"upcomingEventsLoan","widgetConfig":
											{"tableConfig":{"listdefName":"loan/listdef/customer/LN/upcomingEventsLNMaturity,loan/listdef/customer/LN/upcomingEventsLNRepricing","colFilterIconEnabled":"false",
											"downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"FullEventsScreen?operation=LIST_FEATURES&date=",
											"columngrouping":{"maturityloans":[{"field":"lnMaturityDate","width":"50%","header":"lnMaturityDate"},{"field":"boFacilityName","width":"30%","header":"boFacilityName"},
											{"field":"boRefId","width":"50%","header":"boRefId"},{"field":"refId","width":"60%","header":"refId"},{"field":"curCode","width":"30%","header":"curCode"},
											{"field":"liabAmt","width":"50%","header":"tnxAmt"}],"rollover":[{"field":"repricingDate","width":"50%","header":"repricingDate"},
											{"field":"boFacilityName","width":"30%","header":"boFacilityName"},{"field":"boRefId","width":"50%","header":"boRefId"},
											{"field":"refId","width":"60%","header":"refId"},{"field":"curCode","width":"30%","header":"curCode"},{"field":"liabAmt","width":"50%","header":"tnxAmt"}]},
											"chartname":"polarArea","defalugroup":"maturityloans","daterange":"15"}},											
											{"widgetSelector":"approvedTransactionsByBankComponent","widgetName":"approvedTransactionsByBank","widgetRow":9,"widgetColumn":9,
											"widgetId":22,"permissionName":"bank_approved_transactions_access"},{"widgetSelector":"rejectedTransactionsByBankComponent","widgetName":"rejectedTransactions","widgetRow":9,"widgetColumn":9,"widgetId":23,"permissionName":"bank_rejected_transactions_access"}
											]}',6000);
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
				   SET dashboard_data = data_blob where dashboard_name in('loan_standard','loan_gold','loan_premium');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::80.1::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N002', 'In Bulk', 'en', '54', '*', '*', '*', '00001', 'Y', 'In Bulk', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N002', 'بكميات كبيرة', 'ar', '54', '*', '*', '*', '00001', 'Y', 'In Bulk', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N002', 'In Bulk', 'us', '54', '*', '*', '*', '00001', 'Y', 'In Bulk', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N002', 'En masse', 'fr', '54', '*', '*', '*', '00001', 'Y', 'In Bulk', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::80.2::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N002', 'Financing Request', 'en', '63', '*', '*', '*', '00001', 'Y', 'Financing Request', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N002', 'Financing Request', 'us', '63', '*', '*', '*', '00001', 'Y', 'Financing Request', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N002', 'طلب تمويل', 'ar', '63', '*', '*', '*', '00001', 'Y', 'Financing Request', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N002', 'Demande de financement', 'fr', '63', '*', '*', '*', '00001', 'Y', 'Financing Request', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::80.3::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Own Account', 'en', 'TINT', '*', '*', '*', '00001', 'Y', 'TINT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Internal Transfer', 'en', 'INT', '*', '*', '*', '00001', 'Y', 'INT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Propre compte', 'fr', 'TINT', '*', '*', '*', '00001', 'Y', 'TINT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Transfert interne', 'fr', 'INT', '*', '*', '*', '00001', 'Y', 'INT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'حسابي', 'ar', 'TINT', '*', '*', '*', '00001', 'Y', 'TINT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'التحويل الداخلي', 'ar', 'INT', '*', '*', '*', '00001', 'Y', 'INT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Own Account', 'us', 'TINT', '*', '*', '*', '00001', 'Y', 'TINT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Internal Transfer', 'us', 'INT', '*', '*', '*', '00001', 'Y', 'INT', '1000', NULL);

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Remittance' WHERE CODE_ID = 'N117' and PRODUCT_CODE = '*' and SUB_PRODUCT_CODE = '*' and LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Remise' WHERE CODE_ID = 'N117' and PRODUCT_CODE = '*' and SUB_PRODUCT_CODE = '*' and LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'الحوالات المالية' WHERE CODE_ID = 'N117' and PRODUCT_CODE = '*' and SUB_PRODUCT_CODE = '*' and LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Remittance' WHERE CODE_ID = 'N117' and PRODUCT_CODE = '*' and SUB_PRODUCT_CODE = '*' and LANGUAGE = 'us';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::80.4::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N003', 'Finance Repayment Request', 'en', 'A4', '*', '*', '*', '00001', 'Y', 'Finance Repayment Request', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N003', 'Finance Repayment Request', 'us', 'A4', '*', '*', '*', '00001', 'Y', 'Finance Repayment Request', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N003', 'طلب سداد تمويل', 'ar', 'A4', '*', '*', '*', '00001', 'Y', 'Finance Repayment Request', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N003', 'Demande de remboursement de financement', 'fr', 'A4', '*', '*', '*', '00001', 'Y', 'Finance Repayment Request', '1000', NULL);

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Finance Request' WHERE CODE_ID = 'N002' and PRODUCT_CODE = '*' and SUB_PRODUCT_CODE = '*' and LANGUAGE = 'en' and CODE_VAL = '63';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Finance Request' WHERE CODE_ID = 'N002' and PRODUCT_CODE = '*' and SUB_PRODUCT_CODE = '*' and LANGUAGE = 'us' and CODE_VAL = '63';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'طلب تمويل' WHERE CODE_ID = 'N002' and PRODUCT_CODE = '*' and SUB_PRODUCT_CODE = '*' and LANGUAGE = 'ar' and CODE_VAL = '63';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Demande de financement' WHERE CODE_ID = 'N002' and PRODUCT_CODE = '*' and SUB_PRODUCT_CODE = '*' and LANGUAGE = 'fr' and CODE_VAL = '63';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.0/dml.xml::1111::admin
COMMIT;

