-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.3/ddl.xml
-- Ran at: 7/31/25, 4:02 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.3/ddl.xml::1::admin
ALTER TABLE GTP_USER ADD AMT_FORMAT NUMBER(1, 0);

COMMENT ON COLUMN GTP_USER.AMT_FORMAT IS 'LakhsCrores(2)/millionsBillions(3)';

ALTER TABLE GTP_USER_TNX ADD AMT_FORMAT NUMBER(1, 0);

COMMENT ON COLUMN GTP_USER_TNX.AMT_FORMAT IS 'LakhsCrores(2)/millionsBillions(3)';

ALTER TABLE GTP_PRODUCT_BG_TNX ADD ADV_THR_BANK_CONF_REQ NVARCHAR2(1);

COMMENT ON COLUMN GTP_PRODUCT_BG_TNX.ADV_THR_BANK_CONF_REQ IS 'Advise Thru Bank Confirmation Required';

ALTER TABLE GTP_PRODUCT_BG ADD ADV_THR_BANK_CONF_REQ NVARCHAR2(1);

COMMENT ON COLUMN GTP_PRODUCT_BG.ADV_THR_BANK_CONF_REQ IS 'Advise Thru Bank Confirmation Required';

ALTER TABLE GTP_TEMPLATE_BG ADD ADV_THR_BANK_CONF_REQ NVARCHAR2(1);

COMMENT ON COLUMN GTP_TEMPLATE_BG.ADV_THR_BANK_CONF_REQ IS 'Advise Thru Bank Confirmation Required';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.3/ddl.xml::1111::admin
COMMIT;

