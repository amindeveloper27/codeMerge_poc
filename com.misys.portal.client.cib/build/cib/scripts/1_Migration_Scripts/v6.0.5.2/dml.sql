-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.2/dml.xml
-- Ran at: 7/31/25, 4:01 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.2/dml.xml::1::admin
UPDATE GTP_PRODUCT_BG SET RENEWAL_TYPE = '01' WHERE RENEW_FLAG = 'Y' and ROLLING_RENEWAL_FLAG = 'N';

UPDATE GTP_PRODUCT_BG SET RENEWAL_TYPE = '02' WHERE RENEW_FLAG = 'Y' and ROLLING_RENEWAL_FLAG = 'Y';

UPDATE GTP_PRODUCT_BG_TNX SET RENEWAL_TYPE = '01' WHERE RENEW_FLAG = 'Y' and ROLLING_RENEWAL_FLAG = 'N';

UPDATE GTP_PRODUCT_BG_TNX SET RENEWAL_TYPE = '02' WHERE RENEW_FLAG = 'Y' and ROLLING_RENEWAL_FLAG = 'Y';

UPDATE GTP_PRODUCT_NARRATIVE SET TYPE_CODE = '54' WHERE TYPE_CODE = '03' and REF_ID LIKE 'BG%';

UPDATE GTP_PRODUCT_NARRATIVE_TNX SET TYPE_CODE = '54' WHERE TYPE_CODE = '03' and REF_ID LIKE 'BG%';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.5.2/dml.xml::1111::admin
COMMIT;

