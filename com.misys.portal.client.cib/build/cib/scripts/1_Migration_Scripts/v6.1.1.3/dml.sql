-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml
-- Ran at: 7/31/25, 4:04 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{
				  "tableConfig": {
				    "listdefName": "",
				    "colFilterIconEnabled": "false",
				    "downloadIconEnabled": "false",
				    "paginator": "false",
				    "showFilterSection": "false",
				    "passBackEnabled": "false",
				    "checkBoxPermission": "false",
				    "displayDashboard": "false",
				    "filterParamsRequired": "false",
				    "customFilter": "false",
				    "isViewMore": "false",
				    "filterText": "false",
				    "viewAll": "/productListing?option=PAYMENTS&category=FCM",
				    "isDashboardWidget": "true",
				    "allowColumnCustomization": "false",
				    "frozenColMaxLimit": 3,
				    "noRecordsMsg": "noPaymentWidgetRecordsFound",
				    "noRecordsLinkMsg": "paymentListing",
				    "noRecordsIcon": "warning",
				    "noRecordsLink": "productListing?option=PAYMENTS&category=FCM",
				    "totalRecords": 5,
				    "noOfButtons": "02",
				    "showButton": "true",
				    "childTableConfig": {
				        "isViewMore": "true"
				    }
				  },
				  "tabs": [
				    {
				      "tabName": "approveOrReject",
				      "listdefName": "payments/listdef/paymentsApproveRejectWidget",
				      "permission": "fcm_payment_approval_access",
				      "index": 0,
				      "selected": "true"
				    },
				    {
				      "tabName": "sendOrScrap",
				      "listdefName": "payments/listdef/paymentsSendScrapWidget",
				      "permission": "fcm_payment_approval_access",
				      "index": 1,
				      "selected": "false"
				    }
				  ],
				  "enableNudges": "true"
				}')
								where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'paymentApproval';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::5.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG = utl_raw.cast_to_raw('{
	            "tableConfig": {
		                "listdefName": "beneficiary/listdef/beneficiaryApprovedFCMListWidget",
						"colFilterIconEnabled": "false",
						"downloadIconEnabled": "true",
						"paginator": "false",
						"displayDashboard": "false",
						"showPopup": "true",
						"showButton": "true",
						"showNoOfButtons": "3",
						"showFilterSection": "false",
						"passBackEnabled": "true",
						"checkBoxPermission": "false",
						"widgetFilter": "false",
						"columnSort": "false",
						"isViewMore": "true",
						"viewAll": "/#/productListing?option=BENEFICIARY_MASTER_MAINTENANCE_MC&category=FCM",
                        "noRecordsMsg" : "beneWidgetNoRecordsMsg",
                        "noRecordsLinkMsg" : "beneWidgetNoRecorsdMsgLink",
                        "noRecordsIcon" : "warning",
                        "noRecordsLink" : "/productListing?option=BENEFICIARY_MASTER_MAINTENANCE_MC&category=FCM"
		            },
                    "enableNudges": "true"
	        }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'beneficiaryApproval';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::6.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{"tableConfig": {"listdefName": "payments/listdef/paymentStatusWidget","colFilterIconEnabled": "false","downloadIconEnabled": "false","paginator": "false","showFilterSection": "false","passBackEnabled": "true","checkBoxPermission": "false","displayDashboard": "true","showPopup": "true","filterParamsRequired": "true","customFilter": "true","isViewMore":"true","filterText": "true","viewAll": "/#/productListing?option=PAYMENTS&category=FCM","isDashboardWidget": "true","allowColumnCustomization": "false","frozenColMaxLimit": 3,"noRecordsMsg": "noRecordsFoundForLastNDays","noRecordsIcon": "warning","noRecordsMakerPermission": "fcm_save_payments_instrument,fcm_save_payments_batch","noRecordsMakerLinkMsg": "createPayment","noRecordsMakerLink": "commonProductScreen?option=PAYMENTS&operation=ADD_FEATURES&category=FCM","noRecordsCheckerPermission": "fcm_approve_payments_batch,fcm_return_payments_batch,fcm_approve_payments_instrument,fcm_return_payments_instrument","noRecordsCheckerLinkMsg": "paymentsOverview","noRecordsCheckerLink": "tabPanelListing?widgetCode=PAYMENTS_OVERVIEW"}, "enableNudges": "true"}') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'paymentStatus';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::77.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{
  "tableConfig": {
    "listdefName": "payments/listdef/paymentsApproveRejectWidget",
    "colFilterIconEnabled": "false",
    "downloadIconEnabled": "false",
    "paginator": "false",
    "showFilterSection": "false",
    "passBackEnabled": "false",
    "checkBoxPermission": "false",
    "displayDashboard": "false",
    "filterParamsRequired": "false",
    "customFilter": "false",
    "isViewMore": "false",
    "filterText": "false",
    "viewAll": "/productListing?option=PAYMENTS&category=FCM",
    "isDashboardWidget": "true",
    "allowColumnCustomization": "false",
    "frozenColMaxLimit": 3,
    "noRecordsMsg": "noPaymentWidgetRecordsFound",
    "noRecordsLinkMsg": "paymentListing",
    "noRecordsIcon": "warning",
    "noRecordsLink": "productListing?option=PAYMENTS&category=FCM",
    "totalRecords": 5,
    "noOfButtons": "02",
    "showButton": "true",
    "childTableConfig": {
        "isViewMore": "true"
	}
  },
  "tabs": [
			{
				"tabName": "approveOrReject",
				"listdefName": "payments/listdef/paymentsApproveRejectWidget",
				"permission": "fcm_payment_approval_access",
				"index": 0,
				"selected": "true"
			}
	],
  "enableNudges": "true"
}')
				where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'paymentApproval';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::77.5::admin
INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'payment_send_widget', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payment_send_widget'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_send_payments_batch'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payment_send_widget'), 'Widget - Payment Send');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::78::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (47, 9, 9, 'listdefCommonComponent', 'paymentSend', 'fcm_send_payments_batch', 'cash');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::78.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{
  "tableConfig": {
    "listdefName": "payments/listdef/paymentsSendScrapWidget",
    "colFilterIconEnabled": "false",
    "downloadIconEnabled": "false",
    "paginator": "false",
    "showFilterSection": "false",
    "passBackEnabled": "false",
    "checkBoxPermission": "false",
    "displayDashboard": "false",
    "filterParamsRequired": "false",
    "customFilter": "false",
    "isViewMore": "false",
    "filterText": "false",
    "viewAll": "/productListing?option=PAYMENTS&category=FCM",
    "isDashboardWidget": "true",
    "allowColumnCustomization": "false",
    "frozenColMaxLimit": 3,
    "noRecordsMsg": "noPaymentWidgetRecordsFound",
    "noRecordsLinkMsg": "paymentListing",
    "noRecordsIcon": "warning",
    "noRecordsLink": "productListing?option=PAYMENTS&category=FCM",
    "totalRecords": 5,
    "noOfButtons": "02",
    "showButton": "true",
    "childTableConfig": {
        "isViewMore": "true"
	}
  },
  "tabs": [
			{
				"tabName": "sendOrScrap",
				"listdefName": "payments/listdef/paymentsSendScrapWidget",
				"permission": "fcm_send_payments_batch",
				"index": 0,
				"selected": "true"
			}
	],
  "enableNudges": "true"
}')
				where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'paymentSend';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::82::admin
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
			},
			{
			"widgetId": 40,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "payment_status_access",
			"widgetName": "paymentStatus",
			"widgetConfig": ""
			},
			{ 
			"widgetName": "paymentApproval", 
			"widgetRow": 9, 
			"widgetId": 41, 
			"widgetSelector": "listdefCommonComponent", 
			"widgetColumn": 9, 
			"widgetConfig": "", 
			"permissionName": "fcm_payment_approval_access" 
			},
			{ 
			"widgetName": "paymentSend", 
			"widgetRow": 9, 
			"widgetId": 47, 
			"widgetSelector": "listdefCommonComponent", 
			"widgetColumn": 9, 
			"widgetConfig": "", 
			"permissionName": "fcm_send_payments_batch" 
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
				   SET dashboard_data = data_blob where dashboard_name in ('cash_standard');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::86::admin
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
			},
			{
			"widgetId": 40,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "payment_status_access",
			"widgetName": "paymentStatus",
			"widgetConfig": ""
			},
			{ 
			"widgetName": "paymentApproval", 
			"widgetRow": 9, 
			"widgetId": 41, 
			"widgetSelector": "listdefCommonComponent", 
			"widgetColumn": 9, 
			"widgetConfig": "", 
			"permissionName": "fcm_payment_approval_access" 
			},
			{ 
			"widgetName": "paymentSend", 
			"widgetRow": 9, 
			"widgetId": 47, 
			"widgetSelector": "listdefCommonComponent", 
			"widgetColumn": 9, 
			"widgetConfig": "", 
			"permissionName": "fcm_send_payments_batch" 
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
				   SET dashboard_data = data_blob where dashboard_name in ('cash_premium');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::90::admin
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
			},
			{
			"widgetId": 40,
			"widgetColumn": 9,
			"widgetRow": 9,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "payment_status_access",
			"widgetName": "paymentStatus",
			"widgetConfig": ""
			},
			{ 
			"widgetName": "paymentApproval", 
			"widgetRow": 9, 
			"widgetId": 41, 
			"widgetSelector": "listdefCommonComponent", 
			"widgetColumn": 9, 
			"widgetConfig": "", 
			"permissionName": "fcm_payment_approval_access" 
			},
			{ 
			"widgetName": "paymentSend", 
			"widgetRow": 9, 
			"widgetId": 47, 
			"widgetSelector": "listdefCommonComponent", 
			"widgetColumn": 9, 
			"widgetConfig": "", 
			"permissionName": "fcm_send_payments_batch" 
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
				   SET dashboard_data = data_blob where dashboard_name in ('cash_gold');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::94::admin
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
			},
			{
			"widgetId": 40,
			"widgetColumn": 7,
			"widgetRow": 7,
			"widgetSelector": "listdefCommonComponent",
			"permissionName": "payment_status_access",
			"widgetName": "paymentStatus",
			"widgetConfig": ""
			},
			{ 
			"widgetName": "paymentApproval", 
			"widgetRow": 9, 
			"widgetId": 41, 
			"widgetSelector": "listdefCommonComponent", 
			"widgetColumn": 9, 
			"widgetConfig": "", 
			"permissionName": "fcm_payment_approval_access" 
			},
			{ 
			"widgetName": "paymentSend", 
			"widgetRow": 9, 
			"widgetId": 47, 
			"widgetSelector": "listdefCommonComponent", 
			"widgetColumn": 9, 
			"widgetConfig": "", 
			"permissionName": "fcm_send_payments_batch" 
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
				   SET dashboard_data = data_blob where dashboard_name in ('cash_platinum');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::95.1::admin
INSERT INTO gtp_nudges(WIDGET_NAME, NUDGES_BLOB) VALUES ('paymentSend',utl_raw.cast_to_raw('{
            "nudgesList": {
                        "nudgesData": [
                        {
                        "text": "MOREDETAILS",
                        "productProcessor": "FCC",
                        "urlKey": "pay_listing_send",
                        "active": "true"
                        },
                        {
                        "text": "View_Payment_Summary",
                        "productProcessor": "FCC",
                        "urlKey": "pay_summary",
                        "active": "true"
                        }
                        ]
                        }
	        }') );

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::96::admin
INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'pay_listing_send', 'Internal', '/#/productListing?option=PAYMENTS&category=FCM', 'SSO', 'GET', '$Language | $CorpID | $UserID', '$Language | $CorpID | $UserID', 'IFrame', 'fcm_send_payments_batch', 'ANGULAR', 'SEC_TOKEN');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'pay_summary', 'Internal', '/#/tabPanelListing?widgetCode=PAYMENTS_OVERVIEW', 'SSO', 'GET', '$Language | $CorpID | $UserID', '$Language | $CorpID | $UserID', 'IFrame', 'fcm_send_payments_batch', 'ANGULAR', 'SEC_TOKEN');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::102.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{
  "tableConfig": {
    "listdefName": "payments/listdef/paymentsApproveRejectWidget",
    "colFilterIconEnabled": "false",
    "downloadIconEnabled": "false",
    "paginator": "false",
    "showFilterSection": "false",
    "passBackEnabled": "false",
    "checkBoxPermission": "false",
    "displayDashboard": "false",
    "filterParamsRequired": "false",
    "customFilter": "false",
    "isViewMore": "true",
    "filterText": "false",
    "viewAll": "/productListing?option=PAYMENTS&category=FCM",
    "isDashboardWidget": "true",
    "allowColumnCustomization": "false",
    "frozenColMaxLimit": 3,
    "noRecordsMsg": "noPaymentWidgetRecordsFound",
    "noRecordsLinkMsg": "paymentListing",
    "noRecordsIcon": "warning",
    "noRecordsLink": "productListing?option=PAYMENTS&category=FCM",
    "totalRecords": 5,
    "noOfButtons": "02",
    "showButton": "true",
    "childTableConfig": {
        "isViewMore": "true"
	}
  },
  "tabs": [
			{
				"tabName": "approveOrReject",
				"listdefName": "payments/listdef/paymentsApproveRejectWidget",
				"permission": "fcm_payment_approval_access",
				"index": 0,
				"selected": "true"
			}
	],
  "enableNudges": "true"
}')
				where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'paymentApproval';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::103.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{
  "tableConfig": {
    "listdefName": "payments/listdef/paymentsSendScrapWidget",
    "colFilterIconEnabled": "false",
    "downloadIconEnabled": "false",
    "paginator": "false",
    "showFilterSection": "false",
    "passBackEnabled": "false",
    "checkBoxPermission": "false",
    "displayDashboard": "false",
    "filterParamsRequired": "false",
    "customFilter": "false",
    "isViewMore": "true",
    "filterText": "false",
    "viewAll": "/productListing?option=PAYMENTS&category=FCM",
    "isDashboardWidget": "true",
    "allowColumnCustomization": "false",
    "frozenColMaxLimit": 3,
    "noRecordsMsg": "noPaymentWidgetRecordsFound",
    "noRecordsLinkMsg": "paymentListing",
    "noRecordsIcon": "warning",
    "noRecordsLink": "productListing?option=PAYMENTS&category=FCM",
    "totalRecords": 5,
    "noOfButtons": "02",
    "showButton": "true",
    "childTableConfig": {
        "isViewMore": "true"
	}
  },
  "tabs": [
			{
				"tabName": "sendOrScrap",
				"listdefName": "payments/listdef/paymentsSendScrapWidget",
				"permission": "fcm_send_payments_batch",
				"index": 0,
				"selected": "true"
			}
	],
  "enableNudges": "true"
}')
				where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'paymentSend';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::10.1::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES 
	(((select COALESCE(MAX(WIDGET_ID), 0) from gtp_widget_details)+1), 9, 9, 'listdefCommonComponent', 'actionRequired', 'action_required_access', 'all');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::11.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
			utl_raw.cast_to_raw('{"tableConfig":{"listdefName":"core/listdef/customer/MC/openActionRequiredList","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllPermission": "mc_action_required_access"}') where WIDGET_SELECTOR=
			'listdefCommonComponent' and WIDGET_NAME = 'actionRequired' and DASHBOARD_CATEGORY = 'all';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::12.5::admin
DECLARE
			    widgetId      INT;
			    data_blob     BLOB;
			    data_clob     CLOB;
			    l_amt         INTEGER := dbms_lob.lobmaxsize;
			    l_dest_offset INTEGER := 1;
			    l_src_offset  INTEGER := 1;
			    l_csid        INTEGER := dbms_lob.default_csid;
			    l_ctx         INTEGER := dbms_lob.default_lang_ctx;
			    l_warn        INTEGER;
			BEGIN
			    SELECT
			        widget_id
			    INTO widgetId
			    FROM
			        gtp_widget_details
			    WHERE
			            widget_selector = 'listdefCommonComponent'
			        AND widget_name = 'actionRequired'
			        AND dashboard_category = 'all';
			
			    data_clob := rpad('{"widgetDetailsList": [{"widgetId": 20,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "dailyAuthLimitComponent","permissionName": "daily_auth_limit_access","widgetName": "dailyAuthLimit","widgetConfig":""},
			        {"widgetId": 21,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "miniStatementComponent","permissionName": "dashboard_mini_statement_access","widgetName": "miniStatement","widgetConfig":""},
			        {"widgetId": 1,"widgetColumn": 3,"widgetRow": 3,"widgetSelector": "accountBalanceComponent","permissionName": "account_balance_access","widgetName": "accountBalance","widgetConfig":""},
			        {"widgetId": 2,"widgetColumn": 3,"widgetRow": 3,"widgetSelector": "individualAccountBalanceComponent","permissionName": "currency_account_balance_access","widgetName": "individualAccountBalance","widgetConfig":""},
			        {"widgetId": 4,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "calendarEventsComponent","permissionName": "event_access","widgetName": "calendarEvents","widgetConfig":""},
			        {"widgetId": 5,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "currencyConverterComponent","permissionName": "currency_calculator_access","widgetName": "currencyConverter","widgetConfig":""},
			        {"widgetId": 6,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "exchangeRateComponent","permissionName": "xch_rate_portlet","widgetName": "exchangeRate","widgetConfig":""},
			        {"widgetId": 7,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "awbTrackingComponent","permissionName": "sy_awb_tracking","widgetName": "awbTracking","widgetConfig":""},
			        {"widgetId": 8,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "tabMenuComponent","permissionName": "transactions_in_progress_access","widgetName": "transactionInProgress","widgetConfig":""},
			        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":""},
			        {"widgetId": '|| widgetId ||',"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "action_required_access","widgetName": "actionRequired","widgetConfig":""},
			        {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
			        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
			        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},
			        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
			        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
			        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
			        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
			        {"widgetId": 24, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "scriptWidgetComponent","permissionName": "btraccount_widget_access","widgetName": "widget-BTRAccountType","widgetConfig":"" },
			        {"widgetId": 25, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "scriptWidgetComponent","permissionName": "top5payment_widget_access","widgetName": "widget-Top5Payments","widgetConfig":"" },
			        {"widgetId": 29, "widgetColumn": 3,"widgetRow": 6,"widgetSelector": "taskWidgetComponent","permissionName": "collaboration_ongoing_tasks_list","widgetName": "taskWidget","widgetConfig":"" }
			        ]}', 7000);
			    dbms_lob.createtemporary(data_blob, false);
			    dbms_lob.converttoblob(data_blob, data_clob, l_amt, l_dest_offset, l_src_offset,
			                          l_csid, l_ctx, l_warn);
			
			    UPDATE gtp_dashboard_details
			    SET
			        dashboard_data = data_blob
			    WHERE
			        dashboard_category = 'global';
			
			END;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::13::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::14::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.3/dml.xml::1111::admin
COMMIT;

