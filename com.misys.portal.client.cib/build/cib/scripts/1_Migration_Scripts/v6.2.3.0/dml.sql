-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.3.0/dml.xml
-- Ran at: 7/31/25, 4:06 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.3.0/dml.xml::1::admin
INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ec_regular'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ec_direct'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_view_user'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ec_direct_alt'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_view_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ec_regular'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_view_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ec_direct'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_ec_view_user_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ec_direct_alt'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.3.0/dml.xml::2::admin
DELETE FROM GTP_PARAM_DATA WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'FT' AND KEY_4 = 'TPT' AND KEY_10 = '**' AND KEY_8 = 'approve';

DELETE FROM GTP_PARAM_DATA WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'FT' AND KEY_4 = 'TPT' AND KEY_10 = '**' AND KEY_8 = 'return';

UPDATE GTP_PARAM_DATA SET DATA_3 = 'ft_tpt_save', KEY_10 = '*', KEY_5 = '01', WILD_CARD_IND = '1001111000000000000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'FT' AND KEY_4 = 'TPT' AND KEY_10 = '**' AND DATA_3 = 'ft_tpt_access' AND KEY_9 = '*';

UPDATE GTP_PARAM_DATA SET DATA_3 = 'ft_tpt_access', KEY_10 = '*', WILD_CARD_IND = '1001110000100000000000' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 = 'FT' AND KEY_4 = 'TPT' AND KEY_10 = '**' AND DATA_3 = 'ft_tpt_access' AND KEY_9 = 'view';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.3.0/dml.xml::1111::admin
COMMIT;

