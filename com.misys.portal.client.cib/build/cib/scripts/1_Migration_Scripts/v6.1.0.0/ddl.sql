-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml
-- Ran at: 7/31/25, 4:03 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::1::admin
ALTER TABLE GTP_PRODUCT_LC_TNX ADD deductions NUMBER(22, 0);

COMMENT ON COLUMN GTP_PRODUCT_LC_TNX.deductions IS 'Purchase Order Deductions';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::2::admin
ALTER TABLE GTP_PRODUCT_LC_TNX ADD goods_percentage_value NUMBER(22, 0);

COMMENT ON COLUMN GTP_PRODUCT_LC_TNX.goods_percentage_value IS 'Purchase Order Goods Percentage';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::3::admin
ALTER TABLE GTP_PRODUCT_LT_TNX ADD PO_CREATION_DATE NVARCHAR2(30);

COMMENT ON COLUMN GTP_PRODUCT_LT_TNX.PO_CREATION_DATE IS 'Purchase Order Creation Date';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::4::admin
ALTER TABLE GTP_PRODUCT_LT_TNX ADD LINE_ITEM_CREATION_DATE NVARCHAR2(30);

COMMENT ON COLUMN GTP_PRODUCT_LT_TNX.LINE_ITEM_CREATION_DATE IS 'Purchase Order Line Item Creation Date';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::5::admin
ALTER TABLE GTP_PRODUCT_LT_TNX ADD PO_SORT_ORDER NUMBER(1, 0);

COMMENT ON COLUMN GTP_PRODUCT_LT_TNX.PO_SORT_ORDER IS 'Purchase Order Sort Order';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::6::admin
ALTER TABLE GTP_PRODUCT_LT_TNX ADD LINE_ITEM_SORT_ORDER NUMBER(1, 0);

COMMENT ON COLUMN GTP_PRODUCT_LT_TNX.LINE_ITEM_SORT_ORDER IS 'Purchase Order Line Item Sort Order';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::7::admin
ALTER TABLE GTP_PRODUCT_EL_TNX ADD COURIER_PARTNER NVARCHAR2(255);

ALTER TABLE GTP_PRODUCT_EL_TNX ADD COURIER_PARTNER_WAYBILL_NO NVARCHAR2(255);

COMMENT ON COLUMN GTP_PRODUCT_EL_TNX.COURIER_PARTNER IS 'Courier Company';

COMMENT ON COLUMN GTP_PRODUCT_EL_TNX.COURIER_PARTNER_WAYBILL_NO IS 'Courier Reference';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::8::admin
ALTER TABLE GTP_PRODUCT_LC_TNX ADD COURIER_PARTNER NVARCHAR2(255);

ALTER TABLE GTP_PRODUCT_LC_TNX ADD COURIER_PARTNER_WAYBILL_NO NVARCHAR2(255);

COMMENT ON COLUMN GTP_PRODUCT_LC_TNX.COURIER_PARTNER IS 'Courier Company';

COMMENT ON COLUMN GTP_PRODUCT_LC_TNX.COURIER_PARTNER_WAYBILL_NO IS 'Courier Reference';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::9::admin
ALTER TABLE GTP_PRODUCT_IC_TNX ADD COURIER_PARTNER NVARCHAR2(255);

ALTER TABLE GTP_PRODUCT_IC_TNX ADD COURIER_PARTNER_WAYBILL_NO NVARCHAR2(255);

COMMENT ON COLUMN GTP_PRODUCT_IC_TNX.COURIER_PARTNER IS 'Courier Company';

COMMENT ON COLUMN GTP_PRODUCT_IC_TNX.COURIER_PARTNER_WAYBILL_NO IS 'Courier Reference';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::10::admin
ALTER TABLE GTP_PRODUCT_NARRATIVE ADD UPDATED_TEXT CLOB;

COMMENT ON COLUMN GTP_PRODUCT_NARRATIVE.UPDATED_TEXT IS 'Updated Text';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::11::admin
ALTER TABLE GTP_PRODUCT_BG_TNX ADD COURIER_PARTNER NVARCHAR2(255);

ALTER TABLE GTP_PRODUCT_BG_TNX ADD COURIER_PARTNER_WAYBILL_NO NVARCHAR2(255);

COMMENT ON COLUMN GTP_PRODUCT_BG_TNX.COURIER_PARTNER IS 'Courier Company';

COMMENT ON COLUMN GTP_PRODUCT_BG_TNX.COURIER_PARTNER_WAYBILL_NO IS 'Courier Reference';

ALTER TABLE GTP_PRODUCT_BR_TNX ADD COURIER_PARTNER NVARCHAR2(255);

ALTER TABLE GTP_PRODUCT_BR_TNX ADD COURIER_PARTNER_WAYBILL_NO NVARCHAR2(255);

COMMENT ON COLUMN GTP_PRODUCT_BR_TNX.COURIER_PARTNER IS 'Courier Company';

COMMENT ON COLUMN GTP_PRODUCT_BR_TNX.COURIER_PARTNER_WAYBILL_NO IS 'Courier Reference';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.1.0.0/ddl.xml::1111::admin
COMMIT;

