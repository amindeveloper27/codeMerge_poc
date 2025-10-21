-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.7/dml.xml
-- Ran at: 7/31/25, 4:01 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.7/dml.xml::1::admin
INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_undertaking_bg_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bg_dgar_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_undertaking_bg_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bg_depu_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_undertaking_bg_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bg_stby_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_undertaking_bg_view_entity_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bg_dgar_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_undertaking_bg_view_entity_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bg_depu_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_undertaking_bg_view_entity_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'bg_stby_access'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.4.7/dml.xml::1111::admin
COMMIT;

