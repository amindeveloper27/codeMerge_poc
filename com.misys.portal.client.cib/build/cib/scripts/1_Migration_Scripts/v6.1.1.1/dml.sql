-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.1/dml.xml
-- Ran at: 7/31/25, 4:03 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.1/dml.xml::1::admin
INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'trade_license_access', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_license_access'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ls_access'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'trade_license_access'), 'trade_license_access');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.1.1/dml.xml::1111::admin
COMMIT;

