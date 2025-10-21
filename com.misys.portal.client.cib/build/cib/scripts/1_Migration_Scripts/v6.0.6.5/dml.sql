-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.5/dml.xml
-- Ran at: 7/31/25, 4:02 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.5/dml.xml::1::admin
UPDATE GTP_PRODUCT_BG SET RENEWAL_TYPE = NULL WHERE RENEW_FLAG = 'N' and ROLLING_RENEWAL_FLAG = 'N';

UPDATE GTP_PRODUCT_BG_TNX SET RENEWAL_TYPE = NULL WHERE RENEW_FLAG = 'N' and ROLLING_RENEWAL_FLAG = 'N';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.5/dml.xml::2::admin
INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bank_trade_bg_depu_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bg_dgar_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bank_trade_bg_stby_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bg_dgar_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bankgroup_trade_bg_depu_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bg_dgar_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bankgroup_trade_bg_dgar_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bg_dgar_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bankgroup_trade_bg_stby_user_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bg_dgar_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bank_trade_bg_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bg_dgar_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bankgroup_trade_bg_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bg_dgar_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'bankgroup_trade_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'tradeadmin_bg_dgar_access'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.5/dml.xml::3::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P810', '**', '*', 'PB', '*', '*', '*', '*', '*', '*', '*', '**', 'csv,xls,txt,xlsx', '50', '1', '80', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.5/dml.xml::4::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P810', '**', '*', 'BB', '*', '*', '*', '*', '*', '*', '*', '**', 'csv,xls,txt,xlsx', '50', '1', '80', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.5/dml.xml::5::admin
UPDATE GTP_PARAM_DATA SET DATA_1 = 'csv,xls,txt,xlsx' WHERE PARM_ID = 'P810';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.5/dml.xml::59.1::admin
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.5/dml.xml::1111::admin
COMMIT;

