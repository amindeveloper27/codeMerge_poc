-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/ddl.xml
-- Ran at: 7/31/25, 4:02 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/ddl.xml::1::admin
ALTER TABLE GTP_TEMPLATE_LC ADD PRINCIPAL_ACT_NO NVARCHAR2(34);

COMMENT ON COLUMN GTP_TEMPLATE_LC.PRINCIPAL_ACT_NO IS 'Principal account no';

ALTER TABLE GTP_TEMPLATE_LC ADD FEE_ACT_NO NVARCHAR2(34);

COMMENT ON COLUMN GTP_TEMPLATE_LC.FEE_ACT_NO IS 'Fee account no';

ALTER TABLE GTP_TEMPLATE_LC ADD CUST_REF_ID NVARCHAR2(64);

COMMENT ON COLUMN GTP_TEMPLATE_LC.CUST_REF_ID IS 'Customer attributed reference id.';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/ddl.xml::2::admin
DROP INDEX GTP_NUDGES_UK_NAME;

CREATE UNIQUE INDEX GTP_NUDGES_UK_NAME ON GTP_NUDGES(WIDGET_NAME, PRODUCT_CODE, SUB_PRODUCT_CODE);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.6.2/ddl.xml::1111::admin
COMMIT;

