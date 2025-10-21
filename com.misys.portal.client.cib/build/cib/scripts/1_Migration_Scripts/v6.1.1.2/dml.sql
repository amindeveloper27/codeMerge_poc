-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml
-- Ran at: 7/31/25, 4:03 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::1::admin
ALTER TABLE GTP_WIDGET_DETAILS MODIFY WIDGET_SELECTOR NVARCHAR2(50);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::2::admin
-- WARNING - Start of new WIDGET DETAILS FOR BANK REJECTIONS widget config.
-- WARNING - End of new WIDGET DETAILS FOR BANK REJECTIONS widget config .
-- WARNING - Start of new WIDGET DETAILS FOR BANK APPROVALS widget config.
-- WARNING - End of new WIDGET DETAILS FOR BANK APPROVALS widget config .
-- WARNING - Start of new WIDGET DETAILS FOR TRANSACTION IN PROGRESS widget config.
-- WARNING - End of new WIDGET DETAILS FOR TRANSACTION IN PROGRESS widget config .
-- WARNING - Start of new WIDGET DETAILS FOR PENDING TRANSATIONS widget config.
-- WARNING - End of new WIDGET DETAILS FOR PENDING TRANSATIONS widget config .
-- WARNING - Start of new WIDGET DETAILS FOR ACTION REQUIRED widget config.
-- WARNING - End of new WIDGET DETAILS FOR ACTION REQUIRED widget config .
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES 
(((select COALESCE(MAX(WIDGET_ID), 0) from gtp_widget_details)+1), 9, 9, 'recentTradeTransactionsByBankComponent', 'rejectedTransactions', 'bank_rejected_transactions_access', 'trade');

update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{"tableConfig": {"listdefName": "core/listdef/customer/MC/recentTradeTransactionsMCByBank","colFilterIconEnabled": "false","downloadIconEnabled": "false","paginator": "false","showFilterSection": "false","passBackEnabled": "true"},"viewAllTnxUrl": "MessageCenterScreen?operation=LIST_SUBMIT","viewAllPermission": "todo_list_access"}') 
		        where WIDGET_SELECTOR= 'recentTradeTransactionsByBankComponent' and WIDGET_NAME = 'rejectedTransactions' AND DASHBOARD_CATEGORY = 'trade';

INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES 
(((select COALESCE(MAX(WIDGET_ID), 0) from gtp_widget_details)+1), 9, 9, 'recentTradeTransactionsByBankComponent', 'approvedTransactionsByBank', 'bank_approved_transactions_access', 'trade');

update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{"tableConfig": {"listdefName": "core/listdef/customer/MC/recentTradeTransactionsMCByBank","colFilterIconEnabled": "false","downloadIconEnabled": "false","paginator": "false","showFilterSection": "false","passBackEnabled": "true"},"viewAllTnxUrl": "MessageCenterScreen?operation=LIST_SUBMIT","viewAllPermission": "todo_list_access"}') 
            where WIDGET_SELECTOR= 'recentTradeTransactionsByBankComponent' and WIDGET_NAME = 'approvedTransactionsByBank' AND DASHBOARD_CATEGORY = 'trade';

INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES 
(((select COALESCE(MAX(WIDGET_ID), 0) from gtp_widget_details)+1), 9, 9, 'listdefChartCommonWidgetComponent', 'transactionInProgress', 'transactions_in_progress_access', 
'trade');

update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{"tableConfig":{"listdefName":"core/listdef/customer/MC/openTransactionInProgressMCList","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"}') 
            where WIDGET_SELECTOR= 'listdefChartCommonWidgetComponent' and WIDGET_NAME = 'transactionInProgress'AND DASHBOARD_CATEGORY = 'trade';

INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES 
(((select COALESCE(MAX(WIDGET_ID), 0) from gtp_widget_details)+1), 9, 9, 'listdefChartCommonWidgetComponent', 'pendingApproval', 'pending_approval_access', 
'trade');

update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{"tableConfig": {"listdefName": "core/listdef/customer/MC/openPendingApprovalTradeList","colFilterIconEnabled": "false","downloadIconEnabled": "false","paginator": "false","showFilterSection": "false","passBackEnabled": "true"},"viewAllTnxUrl": "MessageCenterScreen?operation=LIST_SUBMIT","viewAllPermission": "todo_list_access"}') 
            where WIDGET_SELECTOR= 'listdefChartCommonWidgetComponent' and WIDGET_NAME = 'pendingApproval' AND DASHBOARD_CATEGORY = 'trade';

update GTP_WIDGET_DETAILS set WIDGET_SELECTOR = 'listdefChartCommonWidgetComponent' where
 WIDGET_NAME = 'actionRequired' AND DASHBOARD_CATEGORY = 'trade';

update GTP_WIDGET_DETAILS set WIDGET_CONFIG = utl_raw.cast_to_raw('{"tableConfig": {"listdefName":"core/listdef/customer/MC/openActionRequiredMCList","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT","viewAllPermission": "todo_list_access"}') 
            where WIDGET_NAME = 'actionRequired' AND DASHBOARD_CATEGORY = 'trade';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::3::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'LC', '*', '01', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P306', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5, DATA_4, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) VALUES (GTP_PARAM_SEQ.CURRVAL, '*', 'Y', '*', '*', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::4::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Bill of exchange', 'us', '01', 'EC', '*', '*', '00001', 'Y', 'BOE', '1000', 1);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Commercial invoice', 'us', '02', 'EC', '*', '*', '00001', 'Y', 'COI', '1000', 2);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Insurance certificate/policy', 'us', '03', 'EC', '*', '*', '00001', 'Y', 'INS', '1000', 3);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Packing list', 'us', '04', 'EC', '*', '*', '00001', 'Y', 'PKL', '1000', 4);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Certificate of origin', 'us', '05', 'EC', '*', '*', '00001', 'Y', 'COO', '1000', 5);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Inspection certificate', 'us', '06', 'EC', '*', '*', '00001', 'Y', 'INC', '1000', 6);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Bill of Lading', 'us', '07', 'EC', '*', '*', '00001', 'Y', 'BOL', '1000', 7);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Non-negotiable bill of lading', 'us', '08', 'EC', '*', '*', '00001', 'Y', 'NBL', '1000', 8);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Air waybill', 'us', '09', 'EC', '*', '*', '00001', 'Y', 'AWB', '1000', 9);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Customs invoice', 'us', '10', 'EC', '*', '*', '00001', 'Y', 'CUI', '1000', 10);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Consular invoice', 'us', '11', 'EC', '*', '*', '00001', 'Y', 'CSI', '1000', 11);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Parcel post receipts', 'us', '12', 'EC', '*', '*', '00001', 'Y', 'PPR', '1000', 12);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Rail bill of lading', 'us', '13', 'EC', '*', '*', '00001', 'Y', 'RBL', '1000', 13);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Combined transport document', 'us', '14', 'EC', '*', '*', '00001', 'Y', 'CTD', '1000', 14);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'General document', 'us', '15', 'EC', '*', '*', '00001', 'Y', 'GEN', '1000', 15);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Other', 'us', '99', 'EC', '*', '*', '00001', 'Y', 'OTH', '1000', 16);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::5::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Advised', 'en', 'C1', '*', '*', '*', '00001', 'Y', 'Advised', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Conseillé', 'fr', 'C1', '*', '*', '*', '00001', 'Y', 'Conseillé', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Advised', 'us', 'C1', '*', '*', '*', '00001', 'Y', 'Advised', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'نصح', 'ar', 'C1', '*', '*', '*', '00001', 'Y', 'نصح', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::6.8::admin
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
        {"widgetId": 8,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "transactions_in_progress_access",
        "widgetName": "transactionInProgress","widgetConfig":{"tableConfig":
        {"listdefName":"core/listdef/customer/MC/openTransactionInProgressMCList","colFilterIconEnabled":"false",
        "downloadIconEnabled":"false",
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
				   Update Gtp_Dashboard_Template 
				   Set Dashboard_Data = Data_Blob Where Dashboard_Name In('trade_standard','trade_gold','trade_premium','trade_platinum');
				   End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::6.9::admin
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
				   Set Dashboard_Data = Data_Blob Where Dashboard_Name In('trade_standard','trade_gold','trade_premium','trade_platinum');
				End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::7::admin
-- Execute the below scripts for MY PENDING APPROVAL WIDGET FOR TRADE DASHBOARD
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY.
-- WARNING - End of new WIDGET DETAILS FOR PENDING TRANSATIONS widget config .
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{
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
  "viewAllTnxUrl": "MessageCenterScreen?operation=LIST_SUBMIT",
  "viewAllPermission": "todo_list_access"
}') 
            where WIDGET_SELECTOR= 'listdefChartCommonWidgetComponent' and WIDGET_NAME = 'pendingApproval' AND DASHBOARD_CATEGORY = 'trade';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::8::admin
-- Execute the below scripts for MY PENDING APPROVAL WIDGET FOR GLOBAL DASHBOARD
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY.
-- WARNING - End of new WIDGET DETAILS FOR PENDING TRANSATIONS widget config .
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{
  "tableConfig": {
    "listdefName": "core/listdef/customer/MC/openPendingApprovalMCList",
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
  "viewAllTnxUrl": "MessageCenterScreen?operation=LIST_SUBMIT&option=TODO",
  "viewAllPermission": "todo_list_access"
}') 
            where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'pendingApproval' AND DASHBOARD_CATEGORY = 'all';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::9::admin
UPDATE GTP_CODE_DATA SET LONG_DESC = 'Clean Response' WHERE CODE_ID='N042' AND CODE_VAL='26' AND LANGUAGE='en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Clean Response' WHERE CODE_ID='N042' AND CODE_VAL='26' AND LANGUAGE='us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Réponse propre' WHERE CODE_ID='N042' AND CODE_VAL='26' AND LANGUAGE='fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'استجابة نظيٝة' WHERE CODE_ID='N042' AND CODE_VAL='26' AND LANGUAGE='ar';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::10::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', '*', 'standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', '*', 'trade_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', '*', 'cash_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', '*', 'loan_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Premium', '*', 'premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Premium', '*', 'trade_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Premium', '*', 'cash_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Premium', '*', 'loan_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Gold', '*', 'gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Gold', '*', 'trade_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Gold', '*', 'cash_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Gold', '*', 'loan_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platinum', '*', 'platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platinum', '*', 'trade_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platinum', '*', 'cash_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platinum', '*', 'loan_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::11::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C048', 'Instructions', 'en', '15', 'LC', '*', '*', '00001', 'Y', 'Instructions', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C048', 'Instructions', 'en', '15', 'SI', '*', '*', '00001', 'Y', 'Instructions', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C048', 'تعليمات', 'ar', '15', 'LC', '*', '*', '00001', 'Y', 'تعليمات', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C048', 'تعليمات', 'ar', '15', 'SI', '*', '*', '00001', 'Y', 'تعليمات', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::12::admin
UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='standard' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='trade_standard' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='cash_standard' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='loan_standard' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='premium' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='trade_premium' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='cash_premium' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='loan_premium' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='gold' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='trade_gold' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='cash_gold' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='loan_gold' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='platinum' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='trade_platinum' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='cash_platinum' AND LANGUAGE='*';

UPDATE GTP_CODE_DATA SET LANGUAGE = 'en' WHERE CODE_ID='C070' AND CODE_VAL='loan_platinum' AND LANGUAGE='*';

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', 'us', 'standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', 'us', 'trade_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', 'us', 'cash_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', 'us', 'loan_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'معيار', 'ar', 'standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'معيار', 'ar', 'trade_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'معيار', 'ar', 'cash_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'معيار', 'ar', 'loan_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', 'fr', 'standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', 'fr', 'trade_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', 'fr', 'cash_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Standard', 'fr', 'loan_standard', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Premium', 'us', 'premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Premium', 'us', 'trade_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Premium', 'us', 'cash_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Premium', 'us', 'loan_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'غالي', 'ar', 'premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'غالي', 'ar', 'trade_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'غالي', 'ar', 'cash_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'غالي', 'ar', 'loan_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Prime', 'fr', 'premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Prime', 'fr', 'trade_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Prime', 'fr', 'cash_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Prime', 'fr', 'loan_premium', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Gold', 'us', 'gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Gold', 'us', 'trade_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Gold', 'us', 'cash_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Gold', 'us', 'loan_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'ذهب', 'ar', 'gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'ذهب', 'ar', 'trade_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'ذهب', 'ar', 'cash_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'ذهب', 'ar', 'loan_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Or', 'fr', 'gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Or', 'fr', 'trade_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Or', 'fr', 'cash_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Or', 'fr', 'loan_gold', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platinum', 'us', 'platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platinum', 'us', 'trade_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platinum', 'us', 'cash_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platinum', 'us', 'loan_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'البلاتين', 'ar', 'platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'البلاتين', 'ar', 'trade_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'البلاتين', 'ar', 'cash_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'البلاتين', 'ar', 'loan_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platine', 'fr', 'platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platine', 'fr', 'trade_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platine', 'fr', 'cash_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C070', 'Platine', 'fr', 'loan_platinum', '*', '*', '*', '00001', 'Y', NULL, '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.2/dml.xml::1111::admin
COMMIT;

