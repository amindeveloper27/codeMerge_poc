-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml
-- Ran at: 7/31/25, 4:00 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::1.1::admin
update GTP_LAYOUT set LAYOUT_JSON =
                utl_raw.cast_to_raw('{"layoutOfType":"layout1","firstLayout":{"width":"12","height": "","division": "","child": [{"width": "3","height":"","smallDevice": "12","mediumDevice": "3",
                "largeDevice": "3","xtraLargeDevice": "3","division": "vertical","child":[]},{"width": "9","height": "","smallDevice": "12","mediumDevice":"12","largeDevice": "9",
                "xtraLargeDevice": "9","division": "vertical","child": [{"width": "12","height":"3","division": "horizontal","smallDevice": "12","mediumDevice":"4","largeDevice": "4",
                "xtraLargeDevice": "4"},{"width": "12","height": "9","division":"horizontal","smallDevice": "12","mediumDevice": "12","largeDevice":"12","xtraLargeDevice": "12 "}
                ]}]}}') where LAYOUT_NAME= 'layout1';

update GTP_LAYOUT set LAYOUT_JSON =
                utl_raw.cast_to_raw('{"layoutOfType":"layout2","firstLayout":{"width":"12","height":"","division":"","child":[{"width":"3","height":"","smallDevice":"12","mediumDevice":"3","largeDevice":"3",
                "xtraLargeDevice":"3","division":"vertical","child":[]},{"width":"9","height":"","smallDevice":"12","mediumDevice":"12","largeDevice":"9","xtraLargeDevice":"9",
                "division":"vertical","child":[{"width":"12","height":"3","division":"horizontal","smallDevice":"12","mediumDevice":"4","largeDevice":"4","xtraLargeDevice":"4"},
                {"width":"12","height":"9","division":"horizontal","smallDevice":"12","mediumDevice":"12","largeDevice":"12","xtraLargeDevice":"12"}]}]}}')
                where LAYOUT_NAME= 'layout2';

update GTP_LAYOUT set LAYOUT_JSON =
                utl_raw.cast_to_raw('{"layoutOfType":"layout3","firstLayout":{"width":"p-col-10 p-offset-1","height":"","division":"","child":[{"width":"12","height":"","smallDevice":"12",
                "mediumDevice":"12","largeDevice":"9","xtraLargeDevice":"9","division":"vertical","child":[]},{"width":"12","height":"","smallDevice":"12","mediumDevice":"12",
                "largeDevice":"9","xtraLargeDevice":"9","division":"vertical","child":[]},{"width":"12","height":"","smallDevice":"12","mediumDevice":"12","largeDevice":"9",
                "xtraLargeDevice":"9","division":"vertical","child":[]}]}}
                ') where LAYOUT_NAME= 'layout3';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::2.1::admin
INSERT INTO GTP_LAYOUT (LAYOUT_ID, LAYOUT_NAME, COMPANY_ID, LAYOUT_CATEGORY, LAYOUT_JSON) VALUES (GTP_LAYOUT_SEQ.nextval, 'layout4', '2', 'global',
				utl_raw.cast_to_raw('{
					"layoutOfType": "layout4",
					"firstLayout": {
						"width": "12",
						"height": "",
						"division": "",
						"styles": {
							"layoutClass": "dashboard-background",
							"gridClass": "p-grid",
							"hideBodyScroll": true,
							"widgetClass": "dynamicCompStyle",
							"addWidgetIcon": "pi pi-plus",
							"overlayClass": "p-col-12",
							"addWidgetClass": "sphereDiv",
							"addWidgetChildClass": "sphere",
							"widgetCardClass": "overlayMainClass",
							"widgetChildCardClass": "overlayCardClass",
							"cardIcon": "pi pi-plus-circle",
							"checkIcon": "pi pi-check",
							"panelBGColor": "whiteBackground", 
							"paddingClass": "paddingClass",
							"actionClass": "actionIcons",
							"centerPanelStyle": "centerPanelStyle",
							"leftPanelStyle": "leftPanelStyle",
							"dynamicClass": "dynamicField",
							"rigthPanelStyle": "rigthPanelStyle"
						},	  
						"domNodes": {
							"customizeOptionCenter": true
						},	  
						"child": [
							{
								"width": "9",
								"height": "",
								"smallDevice": "12",
								"mediumDevice": "12",
								"largeDevice": "9",
								"xtraLargeDevice": "9",
								"alwaysVisible": true,
								"division": "vertical",
								"cdkClass": "center-panel-boundary2",
								"child": []
							},
							{
								"width": "3",
								"height": "",
								"smallDevice": "3",
								"mediumDevice": "3",
								"largeDevice": "3",
								"xtraLargeDevice": "3",
								"alwaysVisible": true,
								"cdkClass": "right-panel-boundary2",
								"division": "vertical",
								"child": []
							}
						]
					}
				}'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::4::admin
INSERT INTO GTP_DASHBOARD_TEMPLATE ( DASHBOARD_TEMPLATE_ID,COMPANY_ID,
			DASHBOARD_TYPE, CREATED_USER_ID, DASHBOARD_NAME,LAYOUT_NAME ,LAYOUT_ID,
			DASHBOARD_CATEGORY ,DASHBOARD_DATA) values(GTP_DASHBOARD_TEMPLATE_SEQ.nextval,02, '',
			'1727' , 'platinum' , 'layout4' ,(select LAYOUT_ID from GTP_LAYOUT
			where LAYOUT_NAME = 'layout4') ,'global' , utl_raw.cast_to_raw ('{
			"widgetDetailsList": [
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
			"widgetName": "loansOutstanding",
			"widgetRow": 3,
			"widgetId": 13,
			"widgetSelector": "loansOutstandingComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "loan_outstanding_access"
			},
			{
			"widgetName": "miniStatement",
			"widgetRow": 3,
			"widgetId": 21,
			"widgetSelector": "miniStatementComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "dashboard_mini_statement_access"
			}
			]
        	}'));

INSERT INTO GTP_DASHBOARD_TEMPLATE ( DASHBOARD_TEMPLATE_ID,COMPANY_ID,
			DASHBOARD_TYPE, CREATED_USER_ID, DASHBOARD_NAME,LAYOUT_NAME ,LAYOUT_ID,
			DASHBOARD_CATEGORY ,DASHBOARD_DATA) values(GTP_DASHBOARD_TEMPLATE_SEQ.nextval,02, '',
			'1727' , 'trade_platinum' , 'layout4' ,(select LAYOUT_ID from GTP_LAYOUT
			where LAYOUT_NAME = 'layout4') ,'trade' , utl_raw.cast_to_raw ('{
			"widgetDetailsList": [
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
			"widgetName": "loansOutstanding",
			"widgetRow": 3,
			"widgetId": 13,
			"widgetSelector": "loansOutstandingComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "loan_outstanding_access"
			},
			{
			"widgetName": "miniStatement",
			"widgetRow": 3,
			"widgetId": 21,
			"widgetSelector": "miniStatementComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "dashboard_mini_statement_access"
			}
			]
        	}'));

INSERT INTO GTP_DASHBOARD_TEMPLATE ( DASHBOARD_TEMPLATE_ID,COMPANY_ID,
			DASHBOARD_TYPE, CREATED_USER_ID, DASHBOARD_NAME,LAYOUT_NAME ,LAYOUT_ID,
			DASHBOARD_CATEGORY ,DASHBOARD_DATA) values(GTP_DASHBOARD_TEMPLATE_SEQ.nextval,02, '',
			'1727' , 'loan_platinum' , 'layout4' ,(select LAYOUT_ID from GTP_LAYOUT
			where LAYOUT_NAME = 'layout4') ,'loan' , utl_raw.cast_to_raw ('{
			"widgetDetailsList": [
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
			"widgetName": "loansOutstanding",
			"widgetRow": 3,
			"widgetId": 13,
			"widgetSelector": "loansOutstandingComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "loan_outstanding_access"
			},
			{
			"widgetName": "miniStatement",
			"widgetRow": 3,
			"widgetId": 21,
			"widgetSelector": "miniStatementComponent",
			"widgetColumn": 7,
			"widgetConfig": "",
			"permissionName": "dashboard_mini_statement_access"
			}
			]
        	}'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::5::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'HEADER', '*', '*', '*', '*', '*', '*', '*', '**', 'trade/model/common/HeaderModel.json', 'no_permission', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::5.4::admin
-- WARNING - EACH INSERT BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{"widgetName": "accountBalanceSummaryCategories", "widgetRow": 7, "widgetId": 34, "widgetSelector": "accountBalanceSummaryComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "ab_access" },
				  {"widgetName": "calendarEvents", "widgetRow": 7, "widgetId": 4, "widgetSelector": "calendarEventsComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "event_access" },
					{ "widgetName": "dailyAuthLimit", "widgetRow": 7, "widgetId": 20, "widgetSelector": "dailyAuthLimitComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "daily_auth_limit_access" },
					{ "widgetName": "accountBalance", "widgetRow": 3, "widgetId": 1, "widgetSelector": "accountBalanceComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "account_balance_access" },
					{ "widgetName": "loansOutstanding", "widgetRow": 3, "widgetId": 13, "widgetSelector": "loansOutstandingComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "loan_outstanding_access" },
					{ "widgetName": "miniStatement", "widgetRow": 3, "widgetId": 21, "widgetSelector": "miniStatementComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "dashboard_mini_statement_access" },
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
				   SET dashboard_data = data_blob where dashboard_name in('platinum','trade_platinum','loan_platinum');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::6::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (34, 7, 7, 'accountBalanceSummaryComponent', 'accountBalanceSummaryCategories', 'ab_access', 'all');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::6.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{"tableConfig": {"listdefName": "cash/listdef/customer/AB/listWidgetAccountSummary","colFilterIconEnabled": "false","downloadIconEnabled": "false","paginator": "false","showFilterSection": "false","passBackEnabled": "true","checkBoxPermission": "false","displayDashboard": "true","filterParamsRequired": "true","customFilter": "true","isViewMore":"true","filterText":"true","viewAll":"/tabPanelListing?widgetCode=ALL_ACCOUNTS","isDashboardWidget":"true","allowColumnCustomization":"false","frozenColMaxLimit":3},"accountSummaryDetails":{"Categories": [{"Assets": [{"accountType": "CA","accountProductType": "*"},{"accountType": "EA","accountProductType": "*"},{"accountType": "RE1","accountProductType": "*"}]},{"Liabilites": [{"accountType": "XD1","accountProductType": "*"}]}]}, "enableNudges": "true", "nudgesList":{"nudgesData":[{"text":"ALL_ACCOUNTS","url":"/tabPanelListing?widgetCode=ALL_ACCOUNTS","urlScreenType":"ANGULAR","urlType":"Internal"}]}}')
				where WIDGET_SELECTOR= 'accountBalanceSummaryComponent' and WIDGET_NAME = 'accountBalanceSummaryCategories';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::7::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'most_active_accounts_access' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'most_active_accounts_widget', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'most_active_accounts_widget'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'most_active_accounts_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'most_active_accounts_widget'), 'Widget - Most Active Accounts');

INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (35, 7, 7, 'listdefCommonComponent', 'mostActiveAccountsList', 'most_active_accounts_access', 'all');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::7.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{"tableConfig": {"listdefName": "core/listdef/customer/MC/mostActiveAccountsList","colFilterIconEnabled": "false","downloadIconEnabled": "true","paginator": "false","showFilterSection": "false","passBackEnabled": "true","checkBoxPermission": "false","displayDashboard": "true","widgetFilter":"true","accountType": ["03","01"],"periodConfig": "2D","isViewMore": "true","viewAll": "/#/tabPanelListing?productCode=&widgetCode=ALL_ACCOUNTS&tabIndex=1"}}') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'mostActiveAccountsList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::8::admin
UPDATE GTP_PERMISSION SET PERMISSION = 'bk_lnrpn_upload' WHERE PERMISSION = 'bk_lnprn_upload';

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_approve', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_verifier_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_sender_only', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_view_user', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_maintain', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_approve_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_verifier_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_sender_entity_only', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_view_user_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_rollover_maintain_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_purged_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_rejected_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_entity_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_verify'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_entity_only'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_send'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_view_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_view_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_lnrpn_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_purged_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_rejected_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_unsigned_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bk_entity_maintain'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate'), 'Loan Rollover - Initiate');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_only'), 'Loan Rollover - Verifier - Only');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve'), 'Loan Rollover - Approve');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_only'), 'Loan Rollover - Sender');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_view_user'), 'Loan Rollover - View User');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain'), 'Loan Rollover - Maintain');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_initiate_entity'), 'Loan Rollover - Initiate (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_verifier_entity_only'), 'Loan Rollover - Verifier - Only (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_approve_entity'), 'Loan Rollover - Approve (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_sender_entity_only'), 'Loan Rollover - Sender (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_view_user_entity'), 'Loan Rollover - View User (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_rollover_maintain_entity'), 'Loan Rollover - Maintain (Entity)');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::9::admin
DELETE FROM GTP_ROLE_PERMISSION WHERE role_id in (select role_id from gtp_role where ROLENAME in ('ln_drawdown_approve','ln_drawdown_maintain','ln_drawdown_view_user','ln_drawdown_initiate_entity','ln_drawdown_verifier_entity_only','ln_drawdown_sender_only','ln_drawdown_approve_entity','ln_drawdown_sender_entity_only','ln_drawdown_verifier_only','ln_drawdown_maintain_entity','ln_drawdown_initiate')) and PERMISSION_ID in (select permission_id from gtp_permission where permission in ('bk_save','bk_lnrpn_save','bk_access','bk_lnrpn_access','bk_approve','bk_lnrpn_approve','bk_send','bk_lnrpn_send','bk_lnrpn_send','bk_upload','bk_lnrpn_upload'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::10::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'LN', '*', '03', 'B2', '*', '*', '*', '**', 'loan/model/LN/LNFormModel.json', 'ln_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::11::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'LN', '*', '13', '16', '*', '*', '*', '**', 'loan/model/LN/LNFormModel.json', 'ln_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::12::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C099', 'Cash Management Services', 'en', '01', '*', '*', '*', '00001', 'Y', 'CMS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C099', 'Cash Management Services', 'us', '01', '*', '*', '*', '00001', 'Y', 'CMS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C099', 'Services de gestion de trésorerie', 'fr', '01', '*', '*', '*', '00001', 'Y', 'CMS', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C099', 'خدمات إدارة النقد', 'ar', '01', '*', '*', '*', '00001', 'Y', 'CMS', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::13::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES (36, 7, 7, 'summaryComponent', 'individualRecordSummary', 'no_permission', 'all');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::14::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'All', 'en', 'all', '*', '*', '*', '00001', 'Y', 'ALL', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'Yes', 'en', 'Y', '*', '*', '*', '00001', 'Y', 'YES', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'No', 'en', 'N', '*', '*', '*', '00001', 'Y', 'NO', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'All', 'us', 'all', '*', '*', '*', '00001', 'Y', 'ALL', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'Yes', 'us', 'Y', '*', '*', '*', '00001', 'Y', 'YES', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'No', 'us', 'N', '*', '*', '*', '00001', 'Y', 'NO', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'Tout', 'fr', 'all', '*', '*', '*', '00001', 'Y', 'ALL', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'Oui', 'fr', 'Y', '*', '*', '*', '00001', 'Y', 'YES', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'Non', 'fr', 'N', '*', '*', '*', '00001', 'Y', 'NO', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'الجميع', 'ar', 'all', '*', '*', '*', '00001', 'Y', 'ALL', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'نعم', 'ar', 'Y', '*', '*', '*', '00001', 'Y', 'YES', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('C065', 'نعم', 'ar', 'N', '*', '*', '*', '00001', 'Y', 'NO', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::15::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'BK', 'LNRPN', '*', '*', '*', '*', 'view', '111111100', 'loan/model/BK/BKLNRPNFormModel.json', NULL, 'bk_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::16::admin
UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management Service' WHERE ROLE_DESCRIPTION = 'cash_fcm_user';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Cash Management Service Entity' WHERE ROLE_DESCRIPTION = 'cash_fcm_entity_user';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Cash Management Service' WHERE ROLE_DESCRIPTION = 'cash_fcm_user';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Cash Management Service Entity' WHERE ROLE_DESCRIPTION = 'cash_fcm_entity_user';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Cash Management Service Entity' WHERE ROLE_DESCRIPTION = 'cash_fcm_entity_user';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Cash Management Service Entity' WHERE ROLE_DESCRIPTION = 'cash_fcm_entity_user';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.3.0/dml.xml::1111::admin
COMMIT;

