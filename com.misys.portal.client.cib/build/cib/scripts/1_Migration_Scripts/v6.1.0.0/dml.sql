-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml
-- Ran at: 7/31/25, 4:03 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::1::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'FT', 'TPT', '*', '*', '*', '*', '*', '111111110', 'cash/model/FTTPTFormModel.json', NULL, 'ft_tpt_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', 'FT', 'TPT', '*', '*', '*', '*', '*', '111111110', 'cash/model/FTTPTAPIModelMapping.json', NULL, 'ft_tpt_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'FT', 'TPT', '01', '*', '*', '*', 'view', '111111111', 'cash/model/FTTPTFormModel.json', NULL, 'ft_tpt_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'ENQUIRY', 'FT', 'TPT', '*', '*', '*', '*', '*', '111111101', 'cash/model/FTTPTEnquiryModel.json', NULL, 'ft_tpt_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::2::admin
-- WARNING - Start of new TRADE PAYMENT widget config.
-- WARNING - End of new TRADE PAYMENT widget config .
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES 
(48, 9, 9, 'listdefChartCommonWidgetComponent', 'tradePaymentWidget', 'payment_access', 'trade');

update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
		        utl_raw.cast_to_raw('{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/openPendingPaymentMCList",
				"colFilterIconEnabled":"false",
				"downloadIconEnabled":"false",
				"paginator":"false",
				"showFilterSection":"false",
				"passBackEnabled":"true"
		            },"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT&option=TODO",
				"viewAllPermission": "todo_list_access"
		        }') where WIDGET_SELECTOR= 'listdefChartCommonWidgetComponent' and WIDGET_NAME = 'tradePaymentWidget';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::3.1::admin
-- WARNING - Execute the below scripts for PAYMENT widget in Trade dashboard .
-- WARNING - Start of new TRADE PAYMENT widget .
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
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalTradeList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
		"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"}},
        {"widgetId": 10,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "action_required_access","widgetName": "actionRequired","widgetConfig":""},
        {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},   
        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
	{"widgetId": 48, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "payment_access","widgetName": "tradePaymentWidget","widgetConfig":{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/openPendingPaymentMCList",
				"colFilterIconEnabled":"false",
				"downloadIconEnabled":"false",
				"paginator":"false",
				"showFilterSection":"false",
				"passBackEnabled":"true"
			    },"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"
		            }
		        }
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
				   End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::3.2::admin
-- WARNING - Execute the below scripts for PAYMENT widget in Trade dashboard .
-- WARNING - Start of new TRADE PAYMENT widget .
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY.
-- WARNING - End of new TRADE PAYMENT widget .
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
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalTradeList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
	"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT","viewAllPermission": "todo_list_access"}},
        {"widgetId": 10,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "action_required_access","widgetName": "actionRequired","widgetConfig":""},
        {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},   
        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
        {"widgetId": 48, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "payment_access","widgetName": "tradePaymentWidget","widgetConfig":{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/openPendingPaymentMCList",
				"colFilterIconEnabled":"false",
				"downloadIconEnabled":"false",
				"paginator":"false",
				"showFilterSection":"false",
				"passBackEnabled":"true"
			    },"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"
		            }
		        }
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
				   Set Dashboard_Data = Data_Blob Where Dashboard_Name In('trade_standard','trade_gold','trade_premium','trade_platinum');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::4::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_int_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'cash_ft_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_int_user_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_int_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_int_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_int_approver', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_int_user_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_int_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_int_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_int_approver_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate'), 'Cash - Internal Transfer - Initiator');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_only'), 'Cash - Internal Transfer - Sender Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_only'), 'Cash - Internal Transfer - Verifier Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver'), 'Cash - Internal Transfer - Approver');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_user_initiate_entity'), 'Cash - Internal Transfer - Initiator - Entity');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_sender_entity_only'), 'Cash - Internal Transfer - Sender - Entity Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_verifier_entity_only'), 'Cash - Internal Transfer - Verifier - Entity Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_int_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_int_approver_entity'), 'Cash - Internal Transfer - Approver - Entity');

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_tpt_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_tpt_user_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_tpt_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_tpt_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_tpt_approver', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_tpt_user_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_tpt_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_tpt_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_tpt_approver_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate'), 'Cash - Third Party Transfer - Initiator');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_only'), 'Cash - Third Party Transfer - Sender Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_only'), 'Cash - Third Party Transfer - Verifier Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver'), 'Cash - Third Party Transfer - Approver');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_user_initiate_entity'), 'Cash - Third Party Transfer - Initiator - Entity');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_sender_entity_only'), 'Cash - Third Party Transfer - Sender - Entity Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_verifier_entity_only'), 'Cash - Third Party Transfer - Verifier - Entity Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_tpt_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_tpt_approver_entity'), 'Cash - Third Party Transfer - Approver - Entity');

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_dom_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_dom_user_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_dom_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_dom_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_dom_approver', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_dom_user_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_dom_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_dom_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_dom_approver_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate'), 'Cash - Domestic Transfer - Initiator');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_only'), 'Cash - Domestic Transfer - Sender Only ');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_only'), 'Cash - Domestic Transfer - Verifier Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver'), 'Cash - Domestic Transfer - Approver');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_user_initiate_entity'), 'Cash - Domestic Transfer - Initiator - Entity');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_sender_entity_only'), 'Cash - Domestic Transfer - Sender - Entity Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_verifier_entity_only'), 'Cash - Domestic Transfer - Verifier - Entity Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_dom_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_dom_approver_entity'), 'Cash - Domestic Transfer - Approver - Entity');

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_mups_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_mups_user_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_mups_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_mups_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_mups_approver', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_mups_user_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_mups_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_mups_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_mups_approver_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate'), 'Cash - India Domestic Transfer - Initiator');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_only'), 'Cash - India Domestic Transfer - Sender Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_only'), 'Cash - India Domestic Transfer - Verifier Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver'), 'Cash - India Domestic Transfer - Approver');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_user_initiate_entity'), 'Cash - India Domestic Transfer - Initiator - Entity');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_sender_entity_only'), 'Cash - India Domestic Transfer - Sender - Entity Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_verifier_entity_only'), 'Cash - India Domestic Transfer - Verifier - Entity Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_mups_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_mups_approver_entity'), 'Cash - India Domestic Transfer - Approver - Entity');

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ft_meps_approve' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_meps_user_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_meps_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_meps_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_meps_approver', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_meps_user_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_meps_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_meps_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'cash_ft_meps_approver_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate'), 'Cash - Singapore Domestic Transfer - Initiator ');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_only'), 'Cash - Singapore Domestic Transfer - Sender Only ');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_only'), 'Cash - Singapore Domestic Transfer - Verifier Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver'), 'Cash - Singapore Domestic Transfer - Approver');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_user_initiate_entity'), 'Cash - Singapore Domestic Transfer - Initiator - Entity');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_sender_entity_only'), 'Cash - Singapore Domestic Transfer - Sender - Entity Only ');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_verifier_entity_only'), 'Cash - Singapore Domestic Transfer - Verifier - Entity Only');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_meps_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cash_ft_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'cash_ft_meps_approver_entity'), 'Cash - Singapore Domestic Transfer - Approver - Entity');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::5::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Internal Transfer', 'en', 'INT', 'FT', '*', '00001', '*', 'Y', 'INT', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Third Party Transfer', 'en', 'TPT', 'FT', '*', '00001', '*', 'Y', 'TPT', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Domestic Transfer', 'en', 'DOM', 'FT', '*', '00001', '*', 'Y', 'DOM', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'India Domestic Transfer', 'en', 'MUPS', 'FT', '*', '00001', '*', 'Y', 'MUPS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Hong Kong Domestic Payment', 'en', 'RTGS', 'FT', '*', '00001', '*', 'Y', 'RTGS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'CNAPS Domestic Transfer', 'en', 'HVPS', 'FT', '*', '00001', '*', 'Y', 'HVPS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'CNAPS Cross Border Transfer', 'en', 'HVXB', 'FT', '*', '00001', '*', 'Y', 'HVXB', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Transfert interne', 'fr', 'INT', 'FT', '*', '00001', '*', 'Y', 'INT', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Transfert à un tiers', 'fr', 'TPT', 'FT', '*', '00001', '*', 'Y', 'TPT', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Transfert domestique', 'fr', 'DOM', 'FT', '*', '00001', '*', 'Y', 'DOM', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Transfert domestique en Inde', 'fr', 'MUPS', 'FT', '*', '00001', '*', 'Y', 'MUPS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Paiement domestique à Hong Kong', 'fr', 'RTGS', 'FT', '*', '00001', '*', 'Y', 'RTGS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Virement domestique CNAPS', 'fr', 'HVPS', 'FT', '*', '00001', '*', 'Y', 'HVPS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Transfert transfrontalier CNAPS', 'fr', 'HVXB', 'FT', '*', '00001', '*', 'Y', 'HVXB', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'التحويل الداخلي', 'ar', 'INT', 'FT', '*', '00001', '*', 'Y', 'INT', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'تحويل طرٝ ثالث', 'ar', 'TPT', 'FT', '*', '00001', '*', 'Y', 'TPT', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'النقل المحلي', 'ar', 'DOM', 'FT', '*', '00001', '*', 'Y', 'DOM', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'التحويل المحلي ٝي الهند', 'ar', 'MUPS', 'FT', '*', '00001', '*', 'Y', 'MUPS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'نقل هونغ كونغ المحلي', 'ar', 'RTGS', 'FT', '*', '00001', '*', 'Y', 'RTGS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'التحويل المحلي CNAPS', 'ar', 'HVPS', 'FT', '*', '00001', '*', 'Y', 'HVPS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'CNAPS النقل عبر الحدود', 'ar', 'HVXB', 'FT', '*', '00001', '*', 'Y', 'HVXB', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Internal Transfer', 'us', 'INT', 'FT', '*', '00001', '*', 'Y', 'INT', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Third Party Transfer', 'us', 'TPT', 'FT', '*', '00001', '*', 'Y', 'TPT', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Domestic Transfer', 'us', 'DOM', 'FT', '*', '00001', '*', 'Y', 'DOM', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'India Domestic Transfer', 'us', 'MUPS', 'FT', '*', '00001', '*', 'Y', 'MUPS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'Hong Kong Domestic Payment', 'us', 'RTGS', 'FT', '*', '00001', '*', 'Y', 'RTGS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'CNAPS Domestic Transfer', 'us', 'HVPS', 'FT', '*', '00001', '*', 'Y', 'HVPS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, BRCH_CODE, COMPANY_ID, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C096', 'CNAPS Cross Border Transfer', 'us', 'HVXB', 'FT', '*', '00001', '*', 'Y', 'HVXB', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::6::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P811', '**', 'AUTOBANK', 'FT', 'TPT', '*', '*', '*', '*', '*', '*', '1011100000000000000000', '180', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P811', '**', '*', 'FT', 'TPT', '*', '*', '*', '*', '*', '*', '1001100000000000000000', '180', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::7::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C818', 'Recurring', 'en', 'Y', 'FT', '*', '*', '00001', 'Y', 'Recurring', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C818', 'Standard', 'en', 'N', '*', '*', '*', '00001', 'Y', 'Standard', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C818', 'Recurring', 'us', 'Y', 'FT', '*', '*', '00001', 'Y', 'Recurring', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C818', 'Standard', 'us', 'N', '*', '*', '*', '00001', 'Y', 'Standard', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C818', 'Récurrente', 'fr', 'Y', 'FT', '*', '*', '00001', 'Y', 'Récurrente', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C818', 'Standard', 'fr', 'N', '*', '*', '*', '00001', 'Y', 'Standard', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C818', 'يتكرر', 'ar', 'Y', 'FT', '*', '*', '00001', 'Y', 'يتكرر', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C818', 'معيار', 'ar', 'N', '*', '*', '*', '00001', 'Y', 'معيار', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::8::admin
DELETE FROM GTP_CODE_DATA WHERE CODE_ID='N015'and CODE_VAL='88';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::9::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C819', 'New', 'en', '03', 'FT', '*', '*', '00001', 'Y', 'New', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C819', 'Recurring Transfer', 'en', '35', '*', '*', '*', '00001', 'Y', 'Recurring Transfer', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C819', 'Nouveau', 'fr', '03', 'FT', '*', '*', '00001', 'Y', 'Nouveau', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C819', 'Transfert récurrent', 'fr', '35', '*', '*', '*', '00001', 'Y', 'Transfert récurrent', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C819', 'جديد', 'ar', '03', 'FT', '*', '*', '00001', 'Y', 'جديد', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C819', 'نقل متكرر', 'ar', '35', '*', '*', '*', '00001', 'Y', 'نقل متكرر', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::10.1::admin
-- WARNING - Execute the below scripts for Transaction In Progress widget in Trade dashboard .
-- WARNING - Start of new TRADE Transaction In Progress widget .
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
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalTradeList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
		"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"}},
        {"widgetId": 10,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "action_required_access","widgetName": "actionRequired","widgetConfig":""},
        {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},   
        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
	{"widgetId": 48, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "payment_access","widgetName": "tradePaymentWidget","widgetConfig":{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/openPendingPaymentMCList",
				"colFilterIconEnabled":"false",
				"downloadIconEnabled":"false",
				"paginator":"false",
				"showFilterSection":"false",
				"passBackEnabled":"true"
			    },"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"
		            }
		        }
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
				   End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::10.2::admin
-- WARNING - Execute the below scripts for Transaction In Progress widget in Trade dashboard .
-- WARNING - Start of new Transaction In Progress widget .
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
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalTradeList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
	"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT","viewAllPermission": "todo_list_access"}},
        {"widgetId": 10,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "action_required_access","widgetName": "actionRequired","widgetConfig":""},
        {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},   
        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
        {"widgetId": 48, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "payment_access","widgetName": "tradePaymentWidget","widgetConfig":{
		            "tableConfig": {
		                "listdefName": "core/listdef/customer/MC/openPendingPaymentMCList",
				"colFilterIconEnabled":"false",
				"downloadIconEnabled":"false",
				"paginator":"false",
				"showFilterSection":"false",
				"passBackEnabled":"true"
			    },"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"
		            }
		        }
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
				   Set Dashboard_Data = Data_Blob Where Dashboard_Name In('trade_standard','trade_gold','trade_premium','trade_platinum');
				End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::11::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'BK', '*', '01', '*', '*', '*', '*', '**', 'cash/model/BK/BKFormModel.json', NULL, 'bk_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'CASH', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::12.1::admin
-- WARNING - Execute the below scripts for Action Required widget in Trade dashboard .
-- WARNING - Start of new TRADE Action Required widget .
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
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalTradeList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
		"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"}},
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
        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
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
				   Set Dashboard_Data = Data_Blob Where Dashboard_Name In('trade_standard','trade_gold','trade_premium','trade_platinum');
				   End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::12.2::admin
-- WARNING - Execute the below scripts for Action Required widget in Trade dashboard .
-- WARNING - Start of new TRADE Action Required widget .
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
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalTradeList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
	"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT","viewAllPermission": "todo_list_access"}},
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
        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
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
				   Set Dashboard_Data = Data_Blob Where Dashboard_Name In('trade_standard','trade_gold','trade_premium','trade_platinum');
				End;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::13::admin
INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ft_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_rejected_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ft_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ft_unsigned_maintain'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::14::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Customer Instructions', 'en', '99', '*', '*', '*', '00001', 'Y', 'CUSTINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Consent Response', 'en', '07', '*', '*', '*', '00001', 'Y', 'CONTRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Amendment Response', 'en', '03', '*', '*', '*', '00001', 'Y', 'AMDRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Cancel Response', 'en', '05', '*', '*', '*', '00001', 'Y', 'CANLRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Awaiting Disposal Instruction ', 'en', '12', '*', '*', '*', '00001', 'Y', 'AWTDISINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Discrepancy Clean Response', 'en', '26', '*', '*', '*', '00001', 'Y', 'DISCLNRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Awaiting Instructions', 'en', '80', '*', '*', '*', '00001', 'Y', 'AWAITINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Early Payment Response', 'en', '14', '*', '*', '*', '00001', 'Y', 'ELYPMTRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Financing Response', 'en', '15', '*', '*', '*', '00001', 'Y', 'FINRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Instructions au client', 'fr', '99', '*', '*', '*', '00001', 'Y', 'CUSTINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Réponse de consentement', 'fr', '07', '*', '*', '*', '00001', 'Y', 'CONTRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Réponse aux modifBRations', 'fr', '03', '*', '*', '*', '00001', 'Y', 'AMDRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Annuler la réponse', 'fr', '05', '*', '*', '*', '00001', 'Y', 'CANLRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'En attente des instructions d''élimination', 'fr', '12', '*', '*', '*', '00001', 'Y', 'AWTDISINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Réponse propre à l''écart', 'fr', '26', '*', '*', '*', '00001', 'Y', 'DISCLNRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'En attente d''instructions', 'fr', '80', '*', '*', '*', '00001', 'Y', 'AWAITINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Réponse de paiement anticipé', 'fr', '14', '*', '*', '*', '00001', 'Y', 'ELYPMTRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Financement Réponse', 'fr', '15', '*', '*', '*', '00001', 'Y', 'FINRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'تعليمات العميل', 'ar', '99', '*', '*', '*', '00001', 'Y', 'CUSTINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'استجابة المواٝقة', 'ar', '07', '*', '*', '*', '00001', 'Y', 'CONTRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'استجابة التعديل', 'ar', '03', '*', '*', '*', '00001', 'Y', 'AMDRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'إلغاء الاستجابة', 'ar', '05', '*', '*', '*', '00001', 'Y', 'CANLRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'ٝي انتظار تعليمات التخلص', 'ar', '12', '*', '*', '*', '00001', 'Y', 'AWTDISINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'استجابة تنظيٝ التناقض', 'ar', '26', '*', '*', '*', '00001', 'Y', 'DISCLNRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'ٝي انتظار التعليمات', 'ar', '80', '*', '*', '*', '00001', 'Y', 'AWAITINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'استجابة الدٝع المبكر', 'ar', '14', '*', '*', '*', '00001', 'Y', 'ELYPMTRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Financing Response', 'ar', '15', '*', '*', '*', '00001', 'Y', 'FINRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Customer Instructions', 'us', '99', '*', '*', '*', '00001', 'Y', 'CUSTINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Consent Response', 'us', '07', '*', '*', '*', '00001', 'Y', 'CONTRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Amendment Response', 'us', '03', '*', '*', '*', '00001', 'Y', 'AMDRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Cancel Response', 'us', '05', '*', '*', '*', '00001', 'Y', 'CANLRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Awaiting Disposal Instruction ', 'us', '12', '*', '*', '*', '00001', 'Y', 'AWTDISINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Discrepancy Clean Response', 'us', '26', '*', '*', '*', '00001', 'Y', 'DISCLNRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Awaiting Instructions', 'us', '80', '*', '*', '*', '00001', 'Y', 'AWAITINST', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Early Payment Response', 'us', '14', '*', '*', '*', '00001', 'Y', 'ELYPMTRESP', '1001', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N042', 'Financing Response', 'us', '15', '*', '*', '*', '00001', 'Y', 'FINRESP', '1001', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::17::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'FT', 'TPT', '*', '*', '*', 'approve', 'view', '111111111', 'cash/model/FTTPTFormModel.json', NULL, 'ft_tpt_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'FT', 'TPT', '*', '*', '*', 'return', 'view', '111111111', 'cash/model/FTTPTFormModel.json', NULL, 'ft_tpt_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::18.9::admin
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
        {"widgetId": 8,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "transactions_in_progress_access",
        "widgetName": "transactionInProgress","widgetConfig":{"tableConfig":
        {"listdefName":"core/listdef/customer/MC/openTransactionInProgressMCList","colFilterIconEnabled":"false",
        "downloadIconEnabled":"false",
		"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"}},
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalTradeList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
		"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"}},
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::18.11::admin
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
        {"widgetId": 8,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "transactions_in_progress_access","widgetName": "transactionInProgress","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openTransactionInProgressMCList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
		"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_FEATURES","viewAllPermission": "todo_list_access"}},
        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefChartCommonWidgetComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":{"tableConfig":{"listdefName":"core/listdef/customer/MC/openPendingApprovalTradeList","colFilterIconEnabled":"false","downloadIconEnabled":"false",
	"paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT","viewAllPermission": "todo_list_access"}},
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::19::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'set_entity_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_message_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'set_entity_access'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::20::admin
INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'payments_widget', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'payment_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payments_widget'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'payment_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payments_widget'), 'Widget - Trade Payments');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::21::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'BATCH-DETAILS', '*', '*', '*', '*', '*', '*', '*', '**', 'trade/model/common/BatchDetailsModel.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::22::admin
-- Parameter P99A for COURIER_PARTNERS_API_CONFIGURATION .
Insert into GTP_PARAM_DATA (BRCH_CODE,PARM_ID,COMPANY_ID,KEY_1,KEY_2,KEY_3,KEY_4,KEY_5,KEY_6,KEY_7,KEY_8,KEY_9,WILD_CARD_IND,DATA_1,DATA_2,DATA_3,DATA_4,DATA_5,DATA_6,DATA_7,DATA_8,DATA_9,DATA_10,DATA_11,DATA_12,DATA_13,DATA_14,DATA_15,DATA_16,DATA_17,DATA_18,DATA_19,DATA_20,KEY_10,KEY_11,KEY_12,KEY_13,KEY_14,KEY_15,KEY_16,KEY_17,KEY_18,KEY_19,KEY_20) values ('00001','P99A','*','*','*','*','*','DHL','*','*','**','**','1001000000000000000000','https://api-eu.dhl.com/track/shipments','trackingNumber','{ 
"Content-Type": "application/json", 
"DHL-API-Key": "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx" 
} 
','{ 
"language": "en" 
} 
','**','**','**','**','{    
"awb_no"        : "$[''shipments''][0][''id'']",     
"courier_type"    : "$[''shipments''][0][''service'']",     
"origin_address"    : "$[''shipments''][0][''origin''][''address'']",     
"destination_address"    : "$[''shipments''][0][''destination''][''address'']",     
"status"        : "$[''shipments''][0][''status''][''statusCode'']",     
"expected_delivery" : "$[''shipments''][0][''estimatedTimeOfDelivery'']",      
"timestamp" : "$[''shipments''][0][''status''][''timestamp'']",      
"tracking_details": "$[''shipments''][0][''events''][:10]" 
}','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**');

Insert into GTP_PARAM_DATA (BRCH_CODE,PARM_ID,COMPANY_ID,KEY_1,KEY_2,KEY_3,KEY_4,KEY_5,KEY_6,KEY_7,KEY_8,KEY_9,WILD_CARD_IND,DATA_1,DATA_2,DATA_3,DATA_4,DATA_5,DATA_6,DATA_7,DATA_8,DATA_9,DATA_10,DATA_11,DATA_12,DATA_13,DATA_14,DATA_15,DATA_16,DATA_17,DATA_18,DATA_19,DATA_20,KEY_10,KEY_11,KEY_12,KEY_13,KEY_14,KEY_15,KEY_16,KEY_17,KEY_18,KEY_19,KEY_20) values ('00001','P99A','*','*','*','*','*','FEDEX','POST','Y','**','**','1001000000000000000000','https://apis-sandbox.fedex.com/track/v1/trackingnumbers','#trackingNumber','{ 
"Content-Type": "application/json"
} 
','**','**','{
  "trackingInfo": [
    {
      "trackingNumberInfo": {
        "trackingNumber": "#trackingNumber"
      }
    }
  ],
  "includeDetailedScans": true
}','**','**','{    
"awb_no"        : "$[''output''][''completeTrackResults''][0][''trackingNumber'']",     
"courier_type"    : "$[''output''][''completeTrackResults''][0][''trackResults''][0][''serviceDetail''][''description'']",     
"origin_address"    : "$[''output''][''completeTrackResults''][0][''trackResults''][0][''originLocation''][''locationContactAndAddress''][''address'']",     
"destination_address"    : "$[''output''][''completeTrackResults''][0][''trackResults''][0][''lastUpdatedDestinationAddress'']",     
"status"        : "$[''output''][''completeTrackResults''][0][''trackResults''][0][''latestStatusDetail''][''statusByLocale'']",     
"expected_delivery" : "$[''shipments''][0][''estimatedTimeOfDelivery'']",      
"timestamp" : "$[''shipments''][0][''status''][''timestamp'']",      
"tracking_details": "$[''output''][''completeTrackResults''][0][''trackResults''][0][''scanEvents''][:10]"
}','**','https://apis-sandbox.fedex.com/oauth/token','{
    "grant_type":"client_credentials",
    "client_id":"xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx",
    "client_secret":"xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx"
}
','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::23::admin
UPDATE GTP_CODE_DATA SET LONG_DESC = 'نقل', SHORT_DESC = 'Transfer' WHERE CODE_ID = 'N002' AND CODE_VAL = '09' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'إلغاء', SHORT_DESC = 'Cancel' WHERE CODE_ID = 'N002' AND CODE_VAL = '14' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'قبل', SHORT_DESC = 'Accept' WHERE CODE_ID = 'N002' AND CODE_VAL = '05' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'حل', SHORT_DESC = 'Settle' WHERE CODE_ID = 'N002' AND CODE_VAL = '08' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'مد', SHORT_DESC = 'Extend' WHERE CODE_ID = 'N002' AND CODE_VAL = '04' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Acceptation', SHORT_DESC = 'Accept' WHERE CODE_ID = 'N002' AND CODE_VAL = '05' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Règlement', SHORT_DESC = 'Settle' WHERE CODE_ID = 'N002' AND CODE_VAL = '08' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Annulation', SHORT_DESC = 'Cancel' WHERE CODE_ID = 'N002' AND CODE_VAL = '14' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Extension', SHORT_DESC = 'Extend' WHERE CODE_ID = 'N002' AND CODE_VAL = '04' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'كلمات قيد المراجعة', SHORT_DESC = 'WORDING_UNDER_REVIEW' WHERE CODE_ID = 'N005' AND CODE_VAL = '78' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'تقديم المشورة من وصول بيل - تنظيف', SHORT_DESC = 'BILL_CLEAN' WHERE CODE_ID = 'N005' AND CODE_VAL = '26' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'انتهت', SHORT_DESC = 'EXPIRED' WHERE CODE_ID = 'N005' AND CODE_VAL = '42' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'متعارض', SHORT_DESC = 'Discrepant' WHERE CODE_ID = 'N005' AND CODE_VAL = '12' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'تحديث', SHORT_DESC = 'UPDATED' WHERE CODE_ID = 'N005' AND CODE_VAL = '07' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'كلمات النهائي', SHORT_DESC = 'Final_Wording' WHERE CODE_ID = 'N005' AND CODE_VAL = '79' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'إلغاء بانتظار الاستجابة المستفيد', SHORT_DESC = 'Cancel_Awaiting_Beneficiary_Response' WHERE CODE_ID = 'N005' AND CODE_VAL = '81' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'المطالبة التسوية', SHORT_DESC = 'Claim_Settlement' WHERE CODE_ID = 'N005' AND CODE_VAL = '85' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'طباعة', SHORT_DESC = 'Printed' WHERE CODE_ID = 'N005' AND CODE_VAL = '40' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'في التقدم', SHORT_DESC = 'In_Progress' WHERE CODE_ID = 'N005' AND CODE_VAL = '18' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'عرض مطالبة', SHORT_DESC = 'CLAIM_PRESENTATION' WHERE CODE_ID = 'N005' AND CODE_VAL = '84' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'مقبول' WHERE CODE_ID = 'N005' AND CODE_VAL = '04' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'En discussion', SHORT_DESC = 'In_Progress' WHERE CODE_ID = 'N005' AND CODE_VAL = '18' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Irrégularité', SHORT_DESC = 'Discrepant' WHERE CODE_ID = 'N005' AND CODE_VAL = '12' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Accepter', SHORT_DESC = 'Accept' WHERE CODE_ID = 'N005' AND CODE_VAL = '04' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Amendé' WHERE CODE_ID = 'N005' AND CODE_VAL = '08' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Amendement' WHERE CODE_ID = 'N002' AND CODE_VAL = '03' AND LANGUAGE = 'fr' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'معدل' WHERE CODE_ID = 'N005' AND CODE_VAL = '08' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'تعديل' WHERE CODE_ID = 'N002' AND CODE_VAL = '03' AND LANGUAGE = 'ar' AND PRODUCT_CODE = '*';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::24::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Not Processed', 'en', '01', '*', '*', '*', '00001', 'Y', 'NOT_PROCESSED', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Not Processed', 'us', '01', '*', '*', '*', '00001', 'Y', 'NOT_PROCESSED', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Rejeté', 'fr', '01', '*', '*', '*', '00001', 'Y', 'NOT_PROCESSED', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'لا يتم معالجتها', 'ar', '01', '*', '*', '*', '00001', 'Y', 'NOT_PROCESSED', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/dml.xml::1111::admin
COMMIT;

