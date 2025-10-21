-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml
-- Ran at: 7/31/25, 4:02 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

--Add by JN
SET DEFINE OFF;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::2::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Purged', 'en', '10', '*', '*', '*', '00001', 'Y', 'PURGED', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Purged', 'us', '10', '*', '*', '*', '00001', 'Y', 'PURGED', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'purgé', 'fr', '10', '*', '*', '*', '00001', 'Y', 'PURGED', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'تطهير', 'ar', '10', '*', '*', '*', '00001', 'Y', 'PURGED', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::3::admin
Insert Into GTP_PRODUCT_OBJECTDATA (REF_ID, NAME, DECIMAL_VALUE,SCOPE,STRING_VALUE, TEXT_VALUE, TIME_VALUE,TYPE)
					SELECT Li.REF_ID, 'bo_release_dttm', null, 'master', null,null,Li.BO_RELEASE_DTTM,'time' From GTP_PRODUCT_LI_TNX Li 
					WHERE (Li.REF_ID,Li.BO_RELEASE_DTTM) In (SELECT Li2.Ref_Id, MAX(Li2.BO_RELEASE_DTTM) From  GTP_PRODUCT_LI_TNX Li2 GROUP BY Li2.REF_ID)
					AND  Li.PROD_STAT_CODE = '10';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::4.1::admin
INSERT INTO GTP_LAYOUT (LAYOUT_ID, LAYOUT_NAME, COMPANY_ID, LAYOUT_CATEGORY, LAYOUT_JSON) VALUES (GTP_LAYOUT_SEQ.nextval, 'layout6', '2', 'global',
				utl_raw.cast_to_raw('{
	"layoutOfType": "layout6",
	"firstLayout": {
		"navigation": {
			"position": "top",
			"width": "12",
			"class": "sticky"
		},
		"width": "p-col-10 p-offset-1",
		"height": "",
		"division": "",
		"child": [
			{
				"width": "12",
				"height": "",
				"smallDevice": "12",
				"mediumDevice": "9",
				"largeDevice": "9",
				"xtraLargeDevice": "9",
				"division": "vertical",
				"child": []
			},
			{
				"width": "12",
				"height": "",
				"smallDevice": "12",
				"mediumDevice": "9",
				"largeDevice": "9",
				"xtraLargeDevice": "9",
				"division": "vertical",
				"child": []
			}
		]
	}
}'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::5.1::admin
INSERT INTO GTP_DASHBOARD_TEMPLATE ( DASHBOARD_TEMPLATE_ID,COMPANY_ID,
			DASHBOARD_TYPE, CREATED_USER_ID, DASHBOARD_NAME,LAYOUT_NAME ,LAYOUT_ID,
			DASHBOARD_CATEGORY ,DASHBOARD_DATA) values(GTP_DASHBOARD_TEMPLATE_SEQ.nextval,02, '',
			'1727' , 'account_summary_dashboard' , 'layout6' ,(select LAYOUT_ID from GTP_LAYOUT
			where LAYOUT_NAME = 'layout6') ,'accSummary' , utl_raw.cast_to_raw ('{
	"widgetDetailsList": [
		{
			"widgetId": 42,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_current_account_summary_access",
			"widgetName": "accountSummaryCurrent",
			"widgetConfig": "
		},
		{
			"widgetId": 43,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_current_account_summary_access",
			"widgetName": "accountSummarySaving",
			"widgetConfig": "
		},
		{
			"widgetId": 44,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_external_account_summary_access",
			"widgetName": "accountSummaryExternal",
			"widgetConfig": "
		},
		{
			"widgetId": 45,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_account_summary_access",
			"widgetName": "accountsummaryLoan",
			"widgetConfig": "
		}
	]
}
'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::6::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (42, 9, 9, 'listdefCommonComponent', 'accountSummaryCurrent', 'ab_current_account_summary_access', 'accSummary');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::6.2::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/genericCurrentAccountAccountsList",
		                "colFilterIconEnabled": "true",
		                "accountType": "01",
		                "downloadIconEnabled": "true",
		                "displayDashboard": "false",
		                "paginator": "true",
		                "showFilterSection": "false",
		                "passBackEnabled": "false",
		                "showWidgetOverlay": "false",
		                "checkBoxPermission": "false",
		                "widgetFilter": "false",
		                "isActionIconsRequired": "true",
		                "actionconfig": "true",
		                "loaderEnabled": "false",
		                "isViewMore": "false",
		                "skipRequest": "false",
		                "allowColumnCustomization": "true",
                    	"wildsearch": "true",
                    	"favouriteFilter": "true",
						"showCount": "true",
		                "viewAll": "/#/tabPanelListing?productCode=&widgetCode=ALL_ACCOUNTS"
		            }
		        }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'accountSummaryCurrent';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::7::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (43, 9, 9, 'listdefCommonComponent', 'accountSummarySaving', 'ab_current_account_summary_access', 'accSummary');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::7.2::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/genericSavingsAccountAccountsList",
		                "colFilterIconEnabled": "true",
		                "accountType": "03",
		                "downloadIconEnabled": "true",
		                "displayDashboard": "false",
		                "paginator": "true",
		                "showFilterSection": "false",
		                "passBackEnabled": "false",
		                "showWidgetOverlay": "false",
		                "checkBoxPermission": "false",
		                "widgetFilter": "false",
		                "isActionIconsRequired": "true",
		                "actionconfig": "true",
		                "loaderEnabled": "false",
		                "isViewMore": "false",
		                "skipRequest": "false",
		                "allowColumnCustomization": "true",
                    	"wildsearch": "true",
                    	"favouriteFilter": "true",
						"showCount": "true",
		                "viewAll": "/#/tabPanelListing?productCode=&widgetCode=ALL_ACCOUNTS"
		            }
		        }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'accountSummarySaving';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::8::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (44, 9, 9, 'listdefCommonComponent', 'accountSummaryExternal', 'ab_external_account_summary_access', 'accSummary');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::8.2::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/externalAllAccountsList",
		                "colFilterIconEnabled": "true",
		                "accountType": "01",
						"externalAccount" : "true",
		                "downloadIconEnabled": "true",
		                "displayDashboard": "false",
		                "paginator": "true",
		                "showFilterSection": "false",
		                "passBackEnabled": "false",
		                "showWidgetOverlay": "false",
		                "checkBoxPermission": "false",
		                "widgetFilter": "false",
		                "isActionIconsRequired": "true",
		                "actionconfig": "true",
		                "loaderEnabled": "false",
		                "isViewMore": "false",
		                "skipRequest": "false",
		                "allowColumnCustomization": "true",
                    	"wildsearch": "true",
                    	"favouriteFilter": "true",
						"showCount": "true",
		                "viewAll": "/#/tabPanelListing?productCode=&widgetCode=ALL_ACCOUNTS"
		            }
		        }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'accountSummaryExternal';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::9::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (45, 9, 9, 'listdefCommonComponent', 'accountsummaryLoan', 'ab_account_summary_access', 'accSummary');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::9.2::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/genericLoanAccountAccountsList",
		                "colFilterIconEnabled": "true",
		                "accountType": "04",
		                "downloadIconEnabled": "true",
		                "displayDashboard": "false",
		                "paginator": "true",
		                "showFilterSection": "false",
		                "passBackEnabled": "false",
		                "showWidgetOverlay": "false",
		                "checkBoxPermission": "false",
		                "widgetFilter": "false",
		                "isActionIconsRequired": "true",
		                "actionconfig": "true",
		                "loaderEnabled": "false",
		                "isViewMore": "false",
		                "skipRequest": "false",
		                "allowColumnCustomization": "true",
                    	"wildsearch": "true",
                    	"favouriteFilter": "true",
						"showCount": "true",
		                "viewAll": "/#/tabPanelListing?productCode=&widgetCode=ALL_ACCOUNTS"
		            }
		        }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'accountsummaryLoan';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::12.1::admin
INSERT INTO gtp_nudges(WIDGET_NAME, NUDGES_BLOB, PRODUCT_CODE) VALUES ('accountsummary',utl_raw.cast_to_raw('{
				 "nudgesList": {
					 "nudgesData": [
						{
						   "text": "Create Beneficiary",
						   "productProcessor": "FCC",
						   "urlKey": "beneficiaries_url_key",
						   "active": true
						},
						{
						   "text": "View Beneficiary List",
						   "productProcessor": "FCC",
						   "urlKey": "payments_url_key",
						   "active": true
						}
					 ]
				 }
			}'), 'accountsummary');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::13::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'NAVIGATION', 'accountsummary', '*', '*', '*', '*', '*', '*', '**', 'cash/model/accountsummarysearch.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::14::admin
INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'beneficiaries_url_key', 'Internal', '/#/productListing?option=BENEFICIARY_MASTER_MAINTENANCE_MC&category=FCM', 'SSO', 'GET', '$Language | $CorpID | $UserID', '$Language | $CorpID | $UserID', 'IFrame', 'no_permission', 'ANGULAR', 'SEC_TOKEN');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'payments_url_key', 'Internal', '/#/productListing?option=PAYMENTS&category=FCM', 'SSO', 'GET', '$Language | $CorpID | $UserID', '$Language | $CorpID | $UserID', 'IFrame', 'fcm_access_payments', 'ANGULAR', 'SEC_TOKEN');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::15::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (46, 9, 9, 'listdefCommonComponent', 'accountSummaryDeposit', 'ab_account_summary_access', 'accSummary');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::15.2::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/genericDepositAccountAccountsList",
		                "colFilterIconEnabled": "true",
		                "accountType": "05",
		                "downloadIconEnabled": "true",
		                "displayDashboard": "false",
		                "paginator": "true",
		                "showFilterSection": "false",
		                "passBackEnabled": "false",
		                "showWidgetOverlay": "false",
		                "checkBoxPermission": "false",
		                "widgetFilter": "false",
		                "isActionIconsRequired": "true",
		                "actionconfig": "true",
		                "loaderEnabled": "true",
		                "isViewMore": "false",
		                "skipRequest": "false",
		                "allowColumnCustomization": "true",
                    	"wildsearch": "true",
                    	"favouriteFilter": "true",
						"showCount": "true",
		                "viewAll": "/#/tabPanelListing?productCode=&widgetCode=ALL_ACCOUNTS"
		            }
		        }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'accountSummaryDeposit';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::20::admin
update GTP_DASHBOARD_TEMPLATE set DASHBOARD_DATA =
		        utl_raw.cast_to_raw('{
	"widgetDetailsList": [
		{
			"widgetId": 42,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_current_account_summary_access",
			"widgetName": "accountSummaryCurrent",
			"widgetConfig": ""
		},
		{
			"widgetId": 43,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_current_account_summary_access",
			"widgetName": "accountSummarySaving",
			"widgetConfig": ""
		},
		{
			"widgetId": 44,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_external_account_summary_access",
			"widgetName": "accountSummaryExternal",
			"widgetConfig": ""
		},
		{
			"widgetId": 45,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_account_summary_access",
			"widgetName": "accountsummaryLoan",
			"widgetConfig": ""
		},
		{
			"widgetId": 46,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_account_summary_access",
			"widgetName": "accountSummaryDeposit",
			"widgetConfig": ""
		}
	]
}
') where LAYOUT_NAME = 'layout6' and DASHBOARD_NAME = 'account_summary_dashboard' and DASHBOARD_CATEGORY = 'accSummary';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::21::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'API-MAPPING', 'accountDetails', '*', '*', '*', 'ACCOUNTS', '*', '*', '**', 'cash/model/AccountDetailsFormAPIMapping.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::22::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'accountDetails', '*', '*', '*', 'ACCOUNTS', '*', '*', '**', 'cash/model/AccountDetailsFormModel.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::23::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'API-MAPPING', 'accountStatement', '*', '*', '*', 'ACCOUNTS', '*', '*', '**', 'cash/model/AccountStatementFormAPIMapping.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::24::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'accountStatement', '*', '*', '*', 'ACCOUNTS', '*', '*', '**', 'cash/model/AccountStatementFormModel.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::25::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'LC', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'EC', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'LI', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'IR', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'SR', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'SI', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'SG', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'TF', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'BR', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'BG', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'IC', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'EL', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'FT', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P850', '*', 'CIB', 'FILENAME_CONFIG', 'ACCSUMMARY', '*', '*', '*', '*', '*', '*', '**', 'Test File', 'Y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::26::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P987', '*', '*', 'STATEMENT_LIMIT', '**', '**', '**', '**', '**', '**', '**', '**', '15', 'days', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::27::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ab_savings_account_statement_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ab_deposit_account_statement_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ab_loan_account_statement_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_savings_account_statement_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_deposit_account_statement_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_loan_account_statement_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_statement_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_savings_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_statement_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_statement_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_deposit_account_statement_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_deposit_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_deposit_account_statement_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_deposit_account_statement_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_statement_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_loan_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_statement_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_statement_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_statement_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_statement_user'), 'Cash - Savings Account Statement');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_deposit_account_statement_user'), 'Cash - Deposit Account Statement');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_statement_user'), 'Cash - Loan Account Statement');

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ab_savings_account_summary_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ab_loan_account_summary_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_savings_account_summary_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_loan_account_summary_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_summary_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_savings_account_summary_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_summary_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_summary_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_summary_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_summary_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_loan_account_summary_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_summary_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_summary_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_summary_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_summary_user'), 'Cash - Savings Account Summary');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_summary_user'), 'Cash - Loan Account Summary');

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_savings_account_statement_user_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_deposit_account_statement_user_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_loan_account_statement_user_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_statement_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_savings_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_statement_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_statement_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_deposit_account_statement_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_deposit_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_deposit_account_statement_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_deposit_account_statement_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_statement_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_loan_account_statement_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_statement_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_statement_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_statement_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_statement_user_entity'), 'Cash - Savings Account Statement Entity');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_deposit_account_statement_user_entity'), 'Cash - Deposit Account Statement Entity');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_statement_user_entity'), 'Cash - Loan Account Statement Entity');

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_savings_account_summary_user_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ab_loan_account_summary_user_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_summary_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_savings_account_summary_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_summary_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_summary_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_summary_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_summary_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_loan_account_summary_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_summary_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_summary_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ab_account_summary_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_savings_account_summary_user_entity'), 'Cash - Savings Account Summary Entity');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ab_loan_account_summary_user_entity'), 'Cash - Loan Account Summary Entity');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::28::admin
update GTP_DASHBOARD_TEMPLATE set DASHBOARD_DATA =
		        utl_raw.cast_to_raw('{
	"widgetDetailsList": [
		{
			"widgetId": 42,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_current_account_summary_access",
			"widgetName": "accountSummaryCurrent",
			"widgetConfig": ""
		},
		{
			"widgetId": 43,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_savings_account_summary_access",
			"widgetName": "accountSummarySaving",
			"widgetConfig": ""
		},
		{
			"widgetId": 44,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_external_account_summary_access",
			"widgetName": "accountSummaryExternal",
			"widgetConfig": ""
		},
		{
			"widgetId": 45,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_loan_account_summary_access",
			"widgetName": "accountsummaryLoan",
			"widgetConfig": ""
		},
		{
			"widgetId": 46,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "ab_fixed_deposits_summary_access",
			"widgetName": "accountSummaryDeposit",
			"widgetConfig": ""
		}
	]
}
') where LAYOUT_NAME = 'layout6' and DASHBOARD_NAME = 'account_summary_dashboard' and DASHBOARD_CATEGORY = 'accSummary';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::29::admin
UPDATE GTP_WIDGET_DETAILS SET PERMISSION_NAME = 'ab_savings_account_summary_access' WHERE WIDGET_NAME = 'accountSummarySaving';

UPDATE GTP_WIDGET_DETAILS SET PERMISSION_NAME = 'ab_loan_account_summary_access' WHERE WIDGET_NAME = 'accountsummaryLoan';

UPDATE GTP_WIDGET_DETAILS SET PERMISSION_NAME = 'ab_fixed_deposits_summary_access' WHERE WIDGET_NAME = 'accountSummaryDeposit';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::30::admin
-- This record is to mark the name of external input source for Audit as service.
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P767', '**', '**', 'Audit', '**', '**', '**', '**', '**', '**', '**', '**', 'auditService', 'Audit Service', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::31_1::admin
update GTP_PRODUCT_LC_TNX set ship_period='02'  where tnx_id not in (select n2.TNX_ID   
   			   FROM GTP_PRODUCT_NARRATIVE_TNX n2 where n2.TYPE_CODE='08' and (n2.ref_Id like 'LC%' or n2.ref_Id like 'SI%'))
   			   and SHIP_PERIOD is NULL  and LAST_SHIP_DATE is null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::32_1::admin
update GTP_PRODUCT_LC_TNX set SHIP_PERIOD='02' where SHIP_PERIOD is NULL and LAST_SHIP_DATE is not null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::33_1::admin
update GTP_PRODUCT_LC_TNX  set SHIP_PERIOD='01' where tnx_id in (select n.tnx_id from GTP_PRODUCT_NARRATIVE_TNX n where
				n.type_code='08' and n.ref_Id like 'LC%' or n.ref_Id like 'SI%')
				and SHIP_PERIOD is NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::34_1::admin
update GTP_PRODUCT_EL_TNX  set ship_period='02'  where tnx_id not in (select n2.TNX_ID   
   			  FROM GTP_PRODUCT_NARRATIVE_TNX n2 where n2.TYPE_CODE='08' and (n2.ref_Id like 'EL%' or n2.ref_Id like 'SR%'))
   			  and  SHIP_PERIOD is NULL  and LAST_SHIP_DATE is null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::35_1::admin
update GTP_PRODUCT_EL_TNX set SHIP_PERIOD='02' where SHIP_PERIOD is NULL and LAST_SHIP_DATE is not null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::36_1::admin
update GTP_PRODUCT_EL_TNX set SHIP_PERIOD='01' where tnx_id in (select n.tnx_id from GTP_PRODUCT_NARRATIVE_TNX n where
			   n.type_code='08' and n.ref_Id like 'EL%' or n.ref_Id like 'SR%')
			   and SHIP_PERIOD is NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::37_1::admin
update GTP_PRODUCT_BG_TNX set ship_period='02'  where tnx_id not in (select n2.TNX_ID   
   			  FROM GTP_PRODUCT_NARRATIVE_TNX n2 where n2.TYPE_CODE='08' and n2.ref_Id like 'BG%')
   			  and  SHIP_PERIOD is NULL  and LAST_SHIP_DATE is null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::38_1::admin
update GTP_PRODUCT_BG_TNX set SHIP_PERIOD='02' where SHIP_PERIOD is NULL and LAST_SHIP_DATE is not null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::39_1::admin
update GTP_PRODUCT_BG_TNX set SHIP_PERIOD='01' where tnx_id in (select n.tnx_id from GTP_PRODUCT_NARRATIVE_TNX n where
			   n.type_code='08' and n.ref_Id like 'BG%')
			   and SHIP_PERIOD is NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::40_1::admin
update GTP_PRODUCT_BR_TNX set ship_period='02'  where tnx_id not in (select n2.TNX_ID   
   			  FROM GTP_PRODUCT_NARRATIVE_TNX n2 where n2.TYPE_CODE='08' and n2.ref_Id like 'BR%' )
   			  and  SHIP_PERIOD is NULL  and LAST_SHIP_DATE is null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::41_1::admin
update GTP_PRODUCT_BR_TNX set SHIP_PERIOD='02' where SHIP_PERIOD is NULL and LAST_SHIP_DATE is not null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::42_1::admin
update GTP_PRODUCT_BR_TNX set SHIP_PERIOD='01' where tnx_id in (select n.tnx_id from GTP_PRODUCT_NARRATIVE_TNX n where
			   n.type_code='08' and  n.ref_Id like 'BR%')
			   and SHIP_PERIOD is NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::43_1::admin
update GTP_PRODUCT_LC set ship_period='02'  where REF_ID not in (select n2.REF_ID   
			  FROM GTP_PRODUCT_NARRATIVE n2 where n2.TYPE_CODE='08' and (n2.ref_Id like 'LC%' or n2.ref_Id like 'SI%') )
			  and  SHIP_PERIOD is NULL  and LAST_SHIP_DATE is null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::44_1::admin
update GTP_PRODUCT_LC set SHIP_PERIOD='02' where SHIP_PERIOD is NULL and LAST_SHIP_DATE is not null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::45_1::admin
update GTP_PRODUCT_LC set SHIP_PERIOD='01' where REF_ID in (select n.REF_ID from GTP_PRODUCT_NARRATIVE n where
			   n.type_code='08' and n.ref_Id like 'LC%' or n.ref_Id like 'SI%')
			   and SHIP_PERIOD is NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::46_1::admin
update GTP_PRODUCT_EL set ship_period='02'  where REF_ID not in (select n2.REF_ID   
   			  FROM GTP_PRODUCT_NARRATIVE n2 where n2.TYPE_CODE='08' and (ref_Id like 'EL%' or ref_Id like 'SR%') )
   			  and SHIP_PERIOD is NULL  and LAST_SHIP_DATE is null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::47_1::admin
update GTP_PRODUCT_EL set SHIP_PERIOD='02' where SHIP_PERIOD is NULL and LAST_SHIP_DATE is not null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::48_1::admin
update GTP_PRODUCT_EL set SHIP_PERIOD='01' where REF_ID in (select n.REF_ID from GTP_PRODUCT_NARRATIVE n where
			  n.type_code='08' and n.ref_Id like 'EL%' or n.ref_Id like 'SR%')
			  and SHIP_PERIOD is NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::49_1::admin
update GTP_PRODUCT_BG   set ship_period='02'  where REF_ID not in (select n2.REF_ID   
  			  FROM GTP_PRODUCT_NARRATIVE n2 where n2.TYPE_CODE='08' and (ref_Id like 'BG%') )
  			  and SHIP_PERIOD is NULL  and LAST_SHIP_DATE is null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::50_1::admin
update GTP_PRODUCT_BG set SHIP_PERIOD='02' where SHIP_PERIOD is NULL and LAST_SHIP_DATE is not null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::51_1::admin
update GTP_PRODUCT_BG set SHIP_PERIOD='01' where REF_ID in (select n.REF_ID from GTP_PRODUCT_NARRATIVE n where
			 n.type_code='08' and  n.ref_Id like 'BG%')
             and SHIP_PERIOD is NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::52_1::admin
update GTP_PRODUCT_BR set ship_period='02' where REF_ID not in (select n2.REF_ID   
   			  FROM GTP_PRODUCT_NARRATIVE n2 where n2.TYPE_CODE='08' and ref_Id like 'BR%') 
  			  and SHIP_PERIOD is NULL  and LAST_SHIP_DATE is null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::53_1::admin
update GTP_PRODUCT_BR set SHIP_PERIOD='02' where SHIP_PERIOD is NULL and LAST_SHIP_DATE is not null;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::54_1::admin
update GTP_PRODUCT_BR set SHIP_PERIOD='01' where REF_ID in (select n.REF_ID from GTP_PRODUCT_NARRATIVE n where
		     n.type_code='08' and n.ref_Id like 'BR%')
			 and SHIP_PERIOD is NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::55::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P940', '*', 'LC', 'periodOfPresentationText', '01', '**', '**', '**', '**', '**', '**', '**', '35', 'periodOfPresentationText', '1', '35', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P940', '*', 'LC', 'periodOfPresentationText', '**', '**', '**', '**', '**', '**', '**', '**', '35', 'periodOfPresentationText', '1', '35', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P940', '*', 'SI', 'periodOfPresentationText', '01', '**', '**', '**', '**', '**', '**', '**', '35', 'periodOfPresentationText', '1', '35', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P940', '*', 'SI', 'periodOfPresentationText', '**', '**', '**', '**', '**', '**', '**', '**', '35', 'periodOfPresentationText', '1', '35', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::56::admin
INSERT INTO GTP_SCHEDULED_JOB (JOB_ID, DAY_OF_MONTH, EMAIL, HOUR, MINUTE, PROPERTY, SECOND, TASK, WEEK_DAY, BANK_ABBV_NAME, TIME_ZONE) VALUES (GTP_SCHEDULED_JOB_SEQ.NEXTVAL, -1, NULL, -1, 5, NULL, 0, 'AsyncAccountStatementJobScheduler', -1, NULL, 'Europe/Paris');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::58::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12,DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) VALUES ('00001', 'P600', '2', (select JOB_ID from GTP_SCHEDULED_JOB where TASK = 'AsyncAccountStatementJobScheduler'), 'AsyncAccountStatementJobScheduler', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', ' 11111111111111','28/10/2022', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::59::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P851', '*', '*', 'accountStatement', '**', '**', '**', '**', '**', '**', '**', '**', 'CSV,Excel', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::60::admin
UPDATE GTP_PARAM_DATA SET DATA_1 = 'CSV,PDF,MT940' WHERE PARM_ID='P851';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::61.1::admin
-- WARNING - Execute the below scripts for new MY PENDING APPROVAL widget .
-- WARNING - Start of new MY PENDING APPROVAL widget .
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
        {"widgetId": 8,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "tabMenuComponent","permissionName": "transactions_in_progress_access","widgetName": "transactionInProgress","widgetConfig":""},
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalMCList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
		"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES&option=TODO","viewAllPermission": "todo_list_access"}},
        {"widgetId": 10,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "action_required_access","widgetName": "actionRequired","widgetConfig":""},
        {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},   
        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" }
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
				                          L_Warn );
				   Update Gtp_Dashboard_Template 
				   SET dashboard_data = data_blob where dashboard_name in('trade_standard','trade_gold','trade_premium','trade_platinum');
				   end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::62.1::admin
-- WARNING - Execute the below scripts for new MY PENDING APPROVAL widget .
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
-- WARNING - End of new MY PENDING APPROVAL widget .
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
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalMCList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
	"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT&option=TODO","viewAllPermission": "todo_list_access"}},
        {"widgetId": 10,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "action_required_access","widgetName": "actionRequired","widgetConfig":""},
        {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},   
        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" }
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
				                          L_Warn );
			Update Gtp_Dashboard_Details
				   SET dashboard_data = data_blob where dashboard_name in('trade_standard','trade_gold','trade_premium','trade_platinum');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::63::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P851', '*', '*', 'accountStatementPeriodAsync', '**', '**', '**', '**', '**', '**', '**', '**', 'LAST6MONTHS,LAST1YEAR,CURRENTFINANCIALYEAR,LASTFINANCIALYEAR,DATERANGE', '01,04', '31,03', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::64::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'accSummary', '*', '*', '*', '*', '*', '*', '**', 'cash/model/AccountSummaryButtons.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::66::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P988', '*', '*', 'isRepeatHeader', '**', '**', '**', '**', '**', '**', '**', '**', 'N', ' ', 'N', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::67::admin
UPDATE GTP_PARAM_DATA SET DATA_4 = '1000', DATA_5 = 'LAST6MONTHS' WHERE PARM_ID='P851' AND KEY_2='accountStatementPeriodAsync';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::68::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P851', '*', '*', 'accountStatementPeriodSync', '**', '**', '**', '**', '**', '**', '**', '**', 'CURRENTDAY,PREVIOUSDAY,LAST15DAYS,CURRENTMONTH,PREVIOUSMONTH,DATERANGE', '01,04', '31,03', '60', 'LAST15DAYS', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::69::admin
INSERT INTO GTP_SCHEDULED_JOB (JOB_ID, DAY_OF_MONTH, EMAIL, HOUR, MINUTE, PROPERTY, SECOND, TASK, WEEK_DAY, BANK_ABBV_NAME, TIME_ZONE) VALUES (GTP_SCHEDULED_JOB_SEQ.NEXTVAL, -1, NULL, 24, 0, NULL, 0, 'DeleteAccountStatementDataScheduler', -1, NULL, 'Europe/Paris');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::71::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12,DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) VALUES ('00001', 'P600', '2', (select JOB_ID from GTP_SCHEDULED_JOB where TASK = 'DeleteAccountStatementDataScheduler'), 'DeleteAccountStatementDataScheduler', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', ' 11111111111111','28/11/2022', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::72::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C103', 'DHL', 'en', 'DHL', '*', '*', '*', '00001', 'Y', 'DHL', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C103', 'FEDEX', 'en', 'FEDEX', '*', '*', '*', '00001', 'Y', 'FEDEX', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C103', 'UPS', 'en', 'UPS', '*', '*', '*', '00001', 'Y', 'UPS', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C103', 'DHL', 'fr', 'DHL', '*', '*', '*', '00001', 'Y', 'DHL', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C103', 'FEDEX', 'fr', 'FEDEX', '*', '*', '*', '00001', 'Y', 'FEDEX', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C103', 'UPS', 'fr', 'UPS', '*', '*', '*', '00001', 'Y', 'UPS', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C103', 'DHL', 'ar', 'DHL', '*', '*', '*', '00001', 'Y', 'DHL', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C103', 'FEDEX', 'ar', 'FEDEX', '*', '*', '*', '00001', 'Y', 'FEDEX', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C103', 'UPS', 'ar', 'UPS', '*', '*', '*', '00001', 'Y', 'UPS', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::76::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Mile', '*', '1A', '*', '*', '00001', '*', 'Y', 'Mile', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Bag', '*', 'BG', '*', '*', '00001', '*', 'Y', 'Bag', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Bale', '*', 'BL', '*', '*', '00001', '*', 'Y', 'Bale', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Barrel', '*', 'BLL', '*', '*', '00001', '*', 'Y', 'Barrel', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Bottle', '*', 'BO', '*', '*', '00001', '*', 'Y', 'Bottle', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Box', '*', 'BX', '*', '*', '00001', '*', 'Y', 'Box', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Centilitre', '*', 'CLT', '*', '*', '00001', '*', 'Y', 'Centilitre', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Container', '*', 'CH', '*', '*', '00001', '*', 'Y', 'Container', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Square Centimetre', '*', 'CMK', '*', '*', '00001', '*', 'Y', 'Square Centimetre', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Centimeter', '*', 'CMT', '*', '*', '00001', '*', 'Y', 'Centimetre', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Crate', '*', 'CR', '*', '*', '00001', '*', 'Y', 'Crate', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Carton', '*', 'CT', '*', '*', '00001', '*', 'Y', 'Carton', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Piece', '*', 'EA', '*', '*', '00001', '*', 'Y', 'Piece', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Foot', '*', 'FOT', '*', '*', '00001', '*', 'Y', 'Foot', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Square Foot', '*', 'FTK', '*', '*', '00001', '*', 'Y', 'Square Foot', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'GB Gallon', '*', 'GLT', '*', '*', '00001', '*', 'Y', 'GB Gallon', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'US Gallon', '*', 'GLL', '*', '*', '00001', '*', 'Y', 'US Gallon', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Gram', '*', 'GRM', '*', '*', '00001', '*', 'Y', 'Gram', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Inch', '*', 'INH', '*', '*', '00001', '*', 'Y', 'Inch', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Square Inch', '*', 'INK', '*', '*', '00001', '*', 'Y', 'Square Inch', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Cubic Inch', '*', 'INQ', '*', '*', '00001', '*', 'Y', 'Cubic Inch', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Kilogram', '*', 'KGM', '*', '*', '00001', '*', 'Y', 'Kilogram', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Square Kilometre', '*', 'KMK', '*', '*', '00001', '*', 'Y', 'Square Kilometre', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Kilometre', '*', 'KTM', '*', '*', '00001', '*', 'Y', 'Kilometre', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Pound', '*', 'LBR', '*', '*', '00001', '*', 'Y', 'Pound', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'GB Ton', '*', 'LTN', '*', '*', '00001', '*', 'Y', 'GB Ton', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Litre', '*', 'LTR', '*', '*', '00001', '*', 'Y', 'Litre', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Yard', '*', 'LY', '*', '*', '00001', '*', 'Y', 'Yard', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Square Mile', '*', 'MIK', '*', '*', '00001', '*', 'Y', 'Square Mile', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Square Millimetre', '*', 'MMK', '*', '*', '00001', '*', 'Y', 'Square Millimetre', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Cubic Millimetre', '*', 'MMQ', '*', '*', '00001', '*', 'Y', 'Cubic Millimetre', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Millimetre', '*', 'MMT', '*', '*', '00001', '*', 'Y', 'Millimetre', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Square Meter', '*', 'MTQ', '*', '*', '00001', '*', 'Y', 'Square Meter', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Metre', '*', 'MTR', '*', '*', '00001', '*', 'Y', 'Meter', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Ounce', '*', 'ONZ', '*', '*', '00001', '*', 'Y', 'Ounce', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Other Measure', '*', 'OTHR', '*', '*', '00001', '*', 'Y', 'Other Measure', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'US Fluid Ounce', '*', 'OZA', '*', '*', '00001', '*', 'Y', 'US Fluid Ounce', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'GB Fluid Ounce', '*', 'OZI', '*', '*', '00001', '*', 'Y', 'GB Fluid Ounce', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'US Pint', '*', 'PT', '*', '*', '00001', '*', 'Y', 'US Pint', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'GB Pint', '*', 'PTI', '*', '*', '00001', '*', 'Y', 'GB Pint', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'US Quar', '*', 'QT', '*', '*', '00001', '*', 'Y', 'US Quar', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'BG Quar', '*', 'QTI', '*', '*', '00001', '*', 'Y', 'BG Quar', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Us Ton', '*', 'STN', '*', '*', '00001', '*', 'Y', 'Us Ton', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Metric Ton', '*', 'TNE', '*', '*', '00001', '*', 'Y', 'Metric Ton', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N202', 'Squard Yard', '*', 'YDK', '*', '*', '00001', '*', 'Y', 'Squard Yard', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.0/dml.xml::1111::admin
COMMIT;

