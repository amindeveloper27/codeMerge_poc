-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml
-- Ran at: 7/31/25, 4:03 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::1::admin
UPDATE GTP_TEMPLATE_LC SET TEMPLATE_USAGE_COUNT = 0 WHERE TEMPLATE_USAGE_COUNT IS NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::2::admin
UPDATE GTP_TEMPLATE_EC SET TEMPLATE_USAGE_COUNT = 0 WHERE TEMPLATE_USAGE_COUNT IS NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::3::admin
UPDATE GTP_TEMPLATE_FT SET TEMPLATE_USAGE_COUNT = 0 WHERE TEMPLATE_USAGE_COUNT IS NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::4::admin
UPDATE GTP_TEMPLATE_BG SET TEMPLATE_USAGE_COUNT = 0 WHERE TEMPLATE_USAGE_COUNT IS NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::5::admin
UPDATE GTP_TEMPLATE_LC SET TEMPLATE_UPDATE_DATE = to_date('2023-06-01 00:00:00', 'YYYY-MM-DD HH24:MI:SS') WHERE TEMPLATE_UPDATE_DATE IS NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::6::admin
UPDATE GTP_TEMPLATE_EC SET TEMPLATE_UPDATE_DATE = to_date('2023-06-01 00:00:00', 'YYYY-MM-DD HH24:MI:SS') WHERE TEMPLATE_UPDATE_DATE IS NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::7::admin
UPDATE GTP_TEMPLATE_BG SET TEMPLATE_UPDATE_DATE = to_date('2023-06-01 00:00:00', 'YYYY-MM-DD HH24:MI:SS') WHERE TEMPLATE_UPDATE_DATE IS NULL;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::1.91::admin
-- WARNING - Execute the below scripts for TRADE RECENT BANK APPROVAL AND REJECTION .
-- WARNING - Start of new TRADE RECENT BANK APPROVAL AND REJECTION widget .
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
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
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
				   Update Gtp_Dashboard_Template 
				   Set Dashboard_Data = Data_Blob Where Dashboard_Name In('trade_standard','trade_gold','trade_premium','trade_platinum');
				   End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::1.12::admin
-- WARNING - Execute the below scripts for TRADE RECENT BANK APPROVAL AND REJECTION .
-- WARNING - Start of new TRADE RECENT BANK APPROVAL AND REJECTION widget .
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
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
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
				   Set Dashboard_Data = Data_Blob Where Dashboard_Name In('trade_standard','trade_gold','trade_premium','trade_platinum');
				End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::8::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='transactionNotification' AND LIST_NAME = '/core/listdef/customer/MC/openTransactionNotificationAllList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::9::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='transactionSearch' AND LIST_NAME = '/core/listdef/customer/MC/openTransactionSearchTodoList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::10::admin
UPDATE GTP_CODE_DATA SET LONG_DESC = 'Clean Response' WHERE CODE_ID = 'N042' AND CODE_VAL = '26' AND LANGUAGE = 'en' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Clean Response' WHERE CODE_ID = 'N042' AND CODE_VAL = '26' AND LANGUAGE = 'us' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Réponse propre' WHERE CODE_ID = 'N042' AND CODE_VAL = '26' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'استجابة نظيفة' WHERE CODE_ID = 'N042' AND CODE_VAL = '26' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::11::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P940', '*', 'LC', 'Customer_Instructions', '**', '**', '**', '**', '**', '**', '**', '**', '100', 'Customer_Instructions', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P940', '*', 'BG', 'Customer_Instructions', '**', '**', '**', '**', '**', '**', '**', '**', '100', 'Customer_Instructions', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::12::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BR'  AND LIST_NAME = '/trade/listdef/customer/UA/customerLiveUAList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::13::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BR'  AND LIST_NAME = '/trade/listdef/customer/UA/customerDraftUAList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::14::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BR'  AND LIST_NAME = '/trade/listdef/customer/UA/customerPendingActionUAList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::15::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BR'  AND LIST_NAME = '/trade/listdef/customer/UA/customerPendingBankUAList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::16::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BR'  AND LIST_NAME = '/trade/listdef/customer/UA/customerRejectedUAList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::17::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BR'  AND LIST_NAME = '/trade/listdef/customer/UA/customerOthersUAList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.7.5/dml.xml::1111::admin
COMMIT;

