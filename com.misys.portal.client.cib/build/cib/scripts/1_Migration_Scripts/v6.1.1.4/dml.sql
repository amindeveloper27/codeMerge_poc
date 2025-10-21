-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.4/dml.xml
-- Ran at: 7/31/25, 4:04 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.4/dml.xml::1.8::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.4/dml.xml::1.9::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.4/dml.xml::2::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.4/dml.xml::3::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.4/dml.xml::1111::admin
COMMIT;

