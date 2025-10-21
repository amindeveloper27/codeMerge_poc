-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.15/dml.xml
-- Ran at: 7/31/25, 4:05 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.15/dml.xml::1::admin
UPDATE GTP_PARAM_DATA SET DATA_3 = 'bk_blfp_access' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 ='BK' AND KEY_4 ='BLFP' AND KEY_5 ='01';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.1.1.15/dml.xml::1111::admin
COMMIT;

