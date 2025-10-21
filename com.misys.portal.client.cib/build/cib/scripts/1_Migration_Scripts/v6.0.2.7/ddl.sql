-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.7/ddl.xml
-- Ran at: 7/31/25, 3:59 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.7/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_BG ADD PERIOD_PRESENTATION_DAYS NUMBER(3, 0);

COMMENT ON COLUMN GTP_PRODUCT_BG.PERIOD_PRESENTATION_DAYS IS 'No.of Days for Presentation Intruction';

ALTER TABLE GTP_PRODUCT_BG_TNX ADD PERIOD_PRESENTATION_DAYS NUMBER(3, 0);

COMMENT ON COLUMN GTP_PRODUCT_BG_TNX.PERIOD_PRESENTATION_DAYS IS 'No.of Days for Presentation Intruction';

ALTER TABLE GTP_TEMPLATE_BG ADD PERIOD_PRESENTATION_DAYS NUMBER(3, 0);

COMMENT ON COLUMN GTP_TEMPLATE_BG.PERIOD_PRESENTATION_DAYS IS 'No.of Days for Presentation Intruction';

ALTER TABLE GTP_PRODUCT_BR ADD PERIOD_PRESENTATION_DAYS NUMBER(3, 0);

COMMENT ON COLUMN GTP_PRODUCT_BR.PERIOD_PRESENTATION_DAYS IS 'No.of Days for Presentation Intruction';

ALTER TABLE GTP_PRODUCT_BR_TNX ADD PERIOD_PRESENTATION_DAYS NUMBER(3, 0);

COMMENT ON COLUMN GTP_PRODUCT_BR_TNX.PERIOD_PRESENTATION_DAYS IS 'No.of Days for Presentation Intruction';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.7/ddl.xml::1111::admin
COMMIT;

