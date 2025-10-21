-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml
-- Ran at: 7/31/25, 4:01 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::3::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'payment_status_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'payment_status_widget', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payment_status_widget'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'payment_status_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payment_status_widget'), 'Widget - Payment Status');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::4::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{"tableConfig": {"listdefName": "payments/listdef/paymentStatusWidget","colFilterIconEnabled": "false","downloadIconEnabled": "false","paginator": "false","showFilterSection": "false","passBackEnabled": "true","checkBoxPermission": "false","displayDashboard": "true","showPopup": "true","filterParamsRequired": "true","customFilter": "true","isViewMore":"true","filterText": "true","viewAll": "/#/productListing?option=PAYMENTS&category=FCM","isDashboardWidget": "true","allowColumnCustomization": "false","frozenColMaxLimit": 3,"noRecordsMsg": "noRecordsFoundForLastNDays","noRecordsIcon": "warning","noRecordsMakerPermission": "fcm_save_payments_instrument,fcm_save_payments_batch","noRecordsMakerLinkMsg": "createPayment","noRecordsMakerLink": "commonProductScreen?option=PAYMENTS&operation=ADD_FEATURES&category=FCM","noRecordsCheckerPermission": "fcm_approve_payments_batch,fcm_return_payments_batch,fcm_approve_payments_instrument,fcm_return_payments_instrument","noRecordsCheckerLinkMsg": "paymentListing","noRecordsCheckerLink": "productListing?option=PAYMENTS&category=FCM"}, "enableNudges": "true"}') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'paymentStatus';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::11::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::15::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::19::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::23::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::24.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG = utl_raw.cast_to_raw('{
	            "tableConfig": {
		                "listdefName": "beneficiary/listdef/beneficiaryApprovedFCMListWidget",
						"colFilterIconEnabled": "false",
						"downloadIconEnabled": "true",
						"paginator": "false",
						"displayDashboard": "false",
						"showButton": "true",
						"showNoOfButtons": "3",
						"showFilterSection": "false",
						"passBackEnabled": "true",
						"checkBoxPermission": "false",
						"widgetFilter": "false",
						"columnSort": "false",
						"isViewMore": "true",
						"viewAll": "/#/productListing?option=BENEFICIARY_MASTER_MAINTENANCE_MC&category=FCM",
                        "noRecordsMsg" : "beneNoRecordsMsg",
                        "noRecordsLinkMsg" : "beneNoRecorsdMsgLink",
                        "noRecordsIcon" : "warning",
                        "noRecordsLink" : "/productListing?option=BENEFICIARY_MASTER_MAINTENANCE_MC&category=FCM"
		            },
                    "enableNudges": "true"
	        }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'beneficiaryApproval';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::25.1::admin
INSERT INTO gtp_nudges(WIDGET_NAME, NUDGES_BLOB) VALUES ('beneficiaryApproval',utl_raw.cast_to_raw('{
            "nudgesList": {
                        "nudgesData": [
                        {
                        "text": "More Details",
                        "productProcessor": "FCC",
                        "urlKey": "bene_listing"
                        },
                        {
                        "text": "View Top Beneficiaries",
                        "productProcessor": "FCC",
                        "urlKey": "top_bene"
                        }
                        ]
                        }
	        }') );

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::26::admin
INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'bene_listing', 'Internal', '/#/productListing?option=BENEFICIARY_MASTER_MAINTENANCE_MC&category=FCM&activeTab=2', 'SSO', 'GET', '$Language | $CorpID | $UserID', '$Language | $CorpID | $UserID', 'IFrame', 'fcm_access_customer_beneficiary_mc', 'ANGULAR', 'SEC_TOKEN');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'top_bene', 'Internal', '/#/tabPanelListing?productCode=&widgetCode=PAYMENTS_OVERVIEW&tabIndex=2', 'SSO', 'GET', '$Language | $CorpID | $UserID', '$Language | $CorpID | $UserID', 'IFrame', 'fcm_access_customer_beneficiary_mc', 'ANGULAR', 'SEC_TOKEN');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5, DATA_9, DATA_10) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'payment_listing_url_key', 'Internal', '/#/productListing?option=PAYMENTS&category=FCM', 'GET', 'fcm_access_payments', 'ANGULAR');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5, DATA_9, DATA_10) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'payment_overview_url_key', 'Internal', '/#/tabPanelListing?productCode=&widgetCode=PAYMENTS_OVERVIEW&tabIndex=1', 'GET', 'upcoming_payments_access', 'ANGULAR');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::27::admin
INSERT INTO GTP_NUDGES (WIDGET_NAME, NUDGES_BLOB) VALUES ('paymentStatus', '');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::28.1::admin
update GTP_NUDGES set NUDGES_BLOB =
				utl_raw.cast_to_raw('{
			     "nudgesList": {
			         "nudgesData": [
			            {
			                 "text": "MOREDETAILS",
			                 "productProcessor": "FCC",
			                 "urlKey": "payment_listing_url_key"
			             },
			             {
			                 "text": "upcomingPayments",
			                 "productProcessor": "FCC",
			                 "urlKey": "payment_overview_url_key"
			             }
			         ]
			     }
			 }') where WIDGET_NAME = 'paymentStatus';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::29::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', 'BB', '*', '*', '*', 'BENEFICIARY_MASTER_MAINTENANCE_MC', '*', '*', '**', 'cash/model/BeneBulkFileUploadAPIMapping.json', NULL, 'fcm_access_beneficiary_file_upload_mc', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'FCM', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::30::admin
UPDATE GTP_PARAM_DATA SET KEY_3 = 'BB' WHERE DATA_1 = 'cash/model/BeneBulkFileUploadFormModel.json';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::31::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P808', '**', '*', '*', '*', '*', '*', '*', '*', '*', '*', '1000000000000000000000', '3', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P808', '**', 'CIB', '*', '*', '*', '*', '*', '*', '*', '*', '1010000000000000000000', '2', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::32::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P809', '**', 'CIB', '*', '*', '*', '*', '*', '*', '*', '*', '*', 'y', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::33::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'fcm_payment_approval_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'payment_approval_widget', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payment_approval_widget'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_payment_approval_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payment_approval_widget'), 'Widget - Payment Approval');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::34::admin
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
    "noRecordsMsg": "noRecordsFound",
    "noRecordsLinkMsg": "paymentListing",
    "noRecordsIcon": "warning",
    "noRecordsLink": "productListing?option=PAYMENTS&category=FCM",
    "totalRecords": 5,
    "noOfButtons": "02",
    "showButton": "true"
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
  "enableNudges": "true",
  "nudgesList": {
    "nudgesData": [
      {
        "text": "ALL_ACCOUNTS",
        "url": "/productListing?option=PAYMENTS&category=FCM",
        "urlScreenType": "ANGULAR",
        "urlType": "Internal"
      }
    ]
  }
}')
				where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'paymentApproval';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::41::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::45::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::49::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::53::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::54::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P754', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '00000', '10', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::55::admin
UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '11110000' WHERE DATA_1 = 'cash/model/FCMBeneficiaryFormAPIMapping.json';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::56.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG = utl_raw.cast_to_raw('{
  "tableConfig": {
    "listdefName": "",
    "colFilterIconEnabled": "false",
    "downloadIconEnabled": "false",
    "paginator": "false",
    "showFilterSection": "false",
    "passBackEnabled": "true",
    "checkBoxPermission": "false",
    "displayDashboard": "false",
    "filterParamsRequired": "false",
    "customFilter": "false",
    "isViewMore": "false",
    "filterText": "false",
    "viewAll": "/#/productListing?option=PAYMENTS&operation=ADD_FEATURES&category=FCM",
    "isDashboardWidget": "true",
    "allowColumnCustomization": "false",
    "frozenColMaxLimit": 3,
    "noRecordsMsg": "noRecordsFound",
    "noRecordsLinkMsg": "paymentListing",
    "noRecordsIcon": "warning",
    "noRecordsLink": "productListing?option=PAYMENTS&operation=ADD_FEATURES&category=FCM",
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
}') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'paymentApproval';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::57.1::admin
INSERT INTO gtp_nudges(WIDGET_NAME, NUDGES_BLOB) VALUES ('paymentApproval',utl_raw.cast_to_raw('{
            "nudgesList": {
                        "nudgesData": [
                        {
                        "text": "MOREDETAILS",
                        "productProcessor": "FCC",
                        "urlKey": "pay_listing",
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::58::admin
INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'pay_listing', 'Internal', '/#/productListing?option=PAYMENTS&operation=ADD_FEATURES&category=FCM&activeTab=2', 'SSO', 'GET', '$Language | $CorpID | $UserID', '$Language | $CorpID | $UserID', 'IFrame', 'fcm_payment_approval_access', 'ANGULAR', 'SEC_TOKEN');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P710'), 'pay_summary', 'Internal', '/#/tabPanelListing?productCode=&widgetCode=PAYMENTS_OVERVIEW', 'SSO', 'GET', '$Language | $CorpID | $UserID', '$Language | $CorpID | $UserID', 'IFrame', 'fcm_payment_approval_access', 'ANGULAR', 'SEC_TOKEN');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::59::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)
				( SELECT MAX(PERMISSION_ID)+1, 'fcm_summary_widget_access' FROM GTP_PERMISSION WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payments_overview_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_summary_widget_access'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::60::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (40, 9, 9, 'listdefCommonComponent', 'paymentStatus', 'payment_status_access', 'cash');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::62::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (41, 9, 9, 'listdefCommonComponent', 'paymentApproval', 'fcm_payment_approval_access', 'cash');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::64::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'payments_overview_menu_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'payments_overview_menu', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payments_overview_menu'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'payments_overview_menu_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'payments_overview_menu'), 'Payments Overview Menu');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::65::admin
INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'se_cqs_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'se_cocqs_send'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.0/dml.xml::1111::admin
COMMIT;

