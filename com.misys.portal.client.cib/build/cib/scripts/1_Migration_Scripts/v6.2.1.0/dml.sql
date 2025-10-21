-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml
-- Ran at: 7/31/25, 4:04 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::2::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P814', '**', 'CIB', '*', '*', '*', '*', '*', '*', '*', '*', '*', 'n', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::3::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P815', '*', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'n', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::4::admin
UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '1001000000000000000001' WHERE PARM_ID = 'P760' AND KEY_3 = 'SE' AND KEY_4 = 'LNCDS';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '1001000000000000000001' WHERE PARM_ID = 'P760' AND KEY_3 = 'BK' AND KEY_4 = 'LNRPN';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '1001000000000000000001' WHERE PARM_ID = 'P760' AND KEY_3 = 'LN' AND KEY_4 = '*';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '1001000000000000000001' WHERE PARM_ID = 'P760' AND KEY_3 = 'BK' AND KEY_4 = 'BLFP';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::5::admin
UPDATE GTP_WIDGET_DETAILS SET DASHBOARD_CATEGORY = 'cash' WHERE WIDGET_SELECTOR = 'loansOutstandingComponent' AND WIDGET_NAME = 'loansOutstanding';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::6::admin
UPDATE GTP_PARAM_DATA SET KEY_10 = '*', WILD_CARD_IND = '100111000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'API-MAPPING' AND KEY_3 = 'BK' 
				AND KEY_4 = 'LNRPN';

UPDATE GTP_PARAM_DATA SET KEY_10 = '*', WILD_CARD_IND = '100111000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'API-MAPPING' AND KEY_3 = 'BK' 
				AND KEY_4 = 'BLFP';

UPDATE GTP_PARAM_DATA SET KEY_10 = '*', WILD_CARD_IND = '100100001000' WHERE PARM_ID = 'P707' AND KEY_2 = 'API-MAPPING' AND KEY_10 = '**' 
				AND KEY_7 = 'BENEFICIARY_MASTER_MAINTENANCE_MC';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100100001001' WHERE PARM_ID = 'P707' AND KEY_2 = 'API-MAPPING' AND KEY_3 = '*' AND KEY_10 = 'FCM' 
				AND KEY_7 = 'BENEFICIARY_MASTER_MAINTENANCE_MC';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100110000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'BK' 
				AND KEY_4 = 'LNRPN';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100110001001' WHERE PARM_ID = 'P707' AND KEY_2 = 'API-MAPPING' AND KEY_3 = 'BB' AND KEY_10 = 'FCM' 
				AND KEY_7 = 'BENEFICIARY_MASTER_MAINTENANCE_MC';

UPDATE GTP_PARAM_DATA SET KEY_10 = '*', WILD_CARD_IND = '100111000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'BK' 
				AND KEY_4 = 'BLFP';

UPDATE GTP_PARAM_DATA SET KEY_10 = '*', WILD_CARD_IND = '100111000110' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'BK' 
				AND KEY_4 = 'LNRPN' AND KEY_8 = 'approve';

UPDATE GTP_PARAM_DATA SET KEY_10 = '*', WILD_CARD_IND = '100111000110' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'BK' 
				AND KEY_4 = 'LNRPN' AND KEY_8 = 'return';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100110100001' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'BK' 
				AND KEY_4 = '*' AND KEY_5 = '01';

UPDATE GTP_PARAM_DATA SET KEY_10 = '*' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_7 = 'BENEFICIARY_MASTER_MAINTENANCE_MC' 
				AND KEY_10 = '**';

UPDATE GTP_PARAM_DATA SET KEY_10 = '*', WILD_CARD_IND = '100111100010' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'FT' 
				AND KEY_4 = 'NA' AND KEY_5 = '01';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100110100010' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'FT' 
				AND KEY_4 = '*' AND KEY_5 = '01';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100110000110' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'FT' 
				AND KEY_4 = '*' AND KEY_5 = '*' AND KEY_8 = 'approve' AND KEY_9 = 'view';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100110000110' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'FT' 
				AND KEY_4 = '*' AND KEY_5 = '*' AND KEY_8 = 'return' AND KEY_9 = 'view';

UPDATE GTP_PARAM_DATA SET KEY_10 = '*', WILD_CARD_IND = '100100000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'SUBMIT' AND KEY_3 = '*' 
				AND KEY_10 = '**';

UPDATE GTP_PARAM_DATA SET KEY_10 = '*' WHERE PARM_ID = 'P707' AND KEY_2 = 'EVENT-DETAILS' AND KEY_3 = '*';

UPDATE GTP_PARAM_DATA SET KEY_10 = 'COMMON', KEY_3 = '*', WILD_CARD_IND = '100100000001' WHERE PARM_ID = 'P707' AND KEY_2 = 'SUBMIT' AND KEY_3 = 'COMMON' 
				AND KEY_10 = '**';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100100000001' WHERE PARM_ID = 'P707' AND KEY_2 = 'SUBMIT' AND KEY_3 = '*' 
				AND KEY_10 = 'FCM';

DELETE FROM GTP_PARAM_DATA WHERE PARM_ID = 'P707' AND KEY_2 = 'SUBMIT' AND KEY_3 = 'CASH' 
				AND KEY_10 = 'CASH';

UPDATE GTP_PARAM_DATA SET KEY_10 = 'CASH', KEY_3 = '*', WILD_CARD_IND = '100100000001' WHERE PARM_ID = 'P707' AND KEY_2 = 'SUBMIT' AND KEY_3 = 'CASH' 
				AND KEY_10 = '**';

UPDATE GTP_PARAM_DATA SET KEY_10 = 'CASH', KEY_3 = '*' WHERE PARM_ID = 'P707' AND KEY_2 = 'EVENT-DETAILS' AND KEY_3 = 'CASH' 
				AND KEY_10 = '**';

UPDATE GTP_PARAM_DATA SET KEY_10 = 'COMMON', KEY_3 = '*' WHERE PARM_ID = 'P707' AND KEY_2 = 'EVENT-DETAILS' AND KEY_3 = 'COMMON' 
				AND KEY_10 = '**';

UPDATE GTP_PARAM_DATA SET KEY_10 = 'LOAN', KEY_3 = '*', WILD_CARD_IND = '100101000001' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'LOAN' 
				AND KEY_4 = 'LNCDS' AND KEY_10 = '**';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::7::admin
UPDATE GTP_USER_PROFILE SET profile = '<?xml version="1.0"?>
<portlets user="default">
	<controller name="com.misys.portal.core.portal.controllers.CardPortletController">
		<parameter name="parameter" value="pane"/>
	</controller>
	<portlets user="default">
		<controller name="com.misys.portal.core.portal.controllers.RowColumnPortletController">
			<parameter name="sizes" value="250,*"/>
			<parameter name="mode" value="row"/>
		</controller>
		<layout position="0" size="NORMAL"/>
		<metainfo>
			<title>Home Page</title>
		</metainfo>
		<portlets user="default">
			<controller name="com.misys.portal.core.portal.controllers.RowColumnPortletController"/>
			<layout position="1" size="NORMAL"/>
			<entry parent="WelcomeAdmin_en" type="ref">
				<control name="com.misys.portal.core.portal.controls.BorderPortletControl"/>
				<parameter name="menu" value="true"/>
				<layout position="0" size="NORMAL"/>
			</entry>
			<entry parent="TradeApplicationsAdminPortlet" type="ref">
				<parameter name="menu" value="true"/>
				<layout position="1" size="NORMAL"/>
			</entry>
			<entry parent="BookmarkPortlet" type="ref">
				<parameter name="menu" value="true"/>
				<metainfo>
					<title>My Favorites</title>
					<description>My Favorites</description>
				</metainfo>
				<layout position="2" size="NORMAL"/>
			</entry>
		</portlets>
		<portlets user="default">
			<controller name="com.misys.portal.core.portal.controllers.RowColumnPortletController"/>
			<layout position="2" size="NORMAL"/>
			<entry parent="BankOngoingTasksList" type="ref">
				<layout position="0" size="NORMAL"/>
			</entry>
			<entry parent="TradeRecentApps" type="ref">
				<parameter name="max_apps" value="10"/>
				<layout position="1" size="NORMAL"/>
			</entry>
			<entry parent="TradeRecentRequests" type="ref">
				<parameter name="max_requests" value="10"/>
				<layout position="2" size="NORMAL"/>
			</entry>
			<entry parent="PendingCounterpartiesActivationPortlet" type="ref">
				<parameter name="max_apps" value="10"/>
				<layout position="3" size="NORMAL"/>
			</entry>
			<entry parent="BankDefaultContent" type="ref">
				<layout position="4" size="NORMAL"/>
			</entry>
			<entry parent="BankInternalNewsPortlet" type="ref">
				<layout position="5" size="NORMAL"/>
			</entry>
			<entry parent="PendingApprovalRequestsPortlet" type="ref">
				<parameter name="max_apps" value="10"/>
				<layout position="6" size="NORMAL"/>
			</entry>
		</portlets>
	</portlets>
</portlets>' WHERE company_name IN ('CIB','CIBBANK');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::8::admin
UPDATE gtp_user_tnx SET TNX_STAT_CODE = '03' WHERE SELF_ADMIN_USER_PROF = 'Y' AND SELF_ADMIN_USER_STAT IS NULL AND TNX_STAT_CODE = '02';

UPDATE gtp_user_tnx SET TNX_STAT_CODE = '06' WHERE SELF_ADMIN_USER_PROF = 'Y' AND SELF_ADMIN_USER_STAT IS NOT NULL  AND TNX_STAT_CODE = '02';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::9::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Active', 'en', '90', '*', '*', '*', '00001', 'Y', 'Active', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Actif', 'fr', '90', '*', '*', '*', '00001', 'Y', 'Actif', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Active', 'us', '90', '*', '*', '*', '00001', 'Y', 'Active', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'نشيط', 'ar', '90', '*', '*', '*', '00001', 'Y', 'نشيط', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::10::admin
UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100110000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'SE' 
				AND KEY_4 = '*';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100111000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'SE' 
				AND KEY_4 = 'OTHER';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100111000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'SE' 
				AND KEY_4 = 'SEEML';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100111000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'SE' 
				AND KEY_4 = 'ULOAD';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100111000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'SE' 
				AND KEY_4 = 'CTCHP';

UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100111000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY' AND KEY_3 = 'SE' 
				AND KEY_4 = 'ADVNO';

UPDATE GTP_PARAM_DATA SET KEY_3 = 'SE', WILD_CARD_IND = '100111000001' WHERE PARM_ID = 'P707' AND KEY_2 = 'ENQUIRY'
				AND KEY_4 = 'LNCDS' AND KEY_10 = 'LOAN';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.0/dml.xml::1111::admin
COMMIT;

