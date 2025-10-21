-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/dml.xml
-- Ran at: 7/31/25, 4:02 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/dml.xml::1::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'fcm_verify_payments_instrument' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'fcm_payments_instrument_verifier', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_instrument_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_access_payments'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_instrument_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_access_payments_instrument'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_instrument_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_view_payments_instrument'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_instrument_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_verify_payments_instrument'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_instrument_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_return_payments_instrument'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_instrument_verifier'), 'FCM - Payments Instrument - Verifier');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/dml.xml::2::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'fcm_verify_payments_batch' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'fcm_payments_batch_verifier', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_batch_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_access_payments'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_batch_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_access_payments_batch'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_batch_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_view_payments_batch'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_batch_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_verify_payments_batch'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_batch_verifier'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_return_payments_batch'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_batch_verifier'), 'FCM - Payments Batch - Verifier');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/dml.xml::3::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'fcm_repair_payments_instrument' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'fcm_repair_payments_batch' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_instrument_maker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_repair_payments_instrument'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_batch_maker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_repair_payments_batch'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/dml.xml::4::admin
INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'fcm_send_reminder_payments_instrument' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'fcm_send_reminder_payments_batch' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_instrument_maker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_send_reminder_payments_instrument'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'fcm_payments_batch_maker'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'fcm_send_reminder_payments_batch'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/dml.xml::5::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{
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
                        "noRecordsMsg" : "beneNoRecordsMsg",
                        "noRecordsLinkMsg" : "beneNoRecorsdMsgLink",
                        "noRecordsIcon" : "warning",
                        "noRecordsLink" : "/productListing?option=BENEFICIARY_MASTER_MAINTENANCE_MC&category=FCM"
		            },
                    "enableNudges": "true"
                 }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'beneficiaryApproval';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/dml.xml::9::admin
CREATE INDEX ROLE_TNX_OWNER_ID_IND ON GTP_ROLE_TNX(OWNER_ID);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/dml.xml::1111::admin
COMMIT;

