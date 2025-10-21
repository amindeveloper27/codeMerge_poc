--Kindly take a backup of : GTP_PARAM_DATA  ,GTP_WIDGET_DETAILS ,GTP_DASHBOARD_DETAILS,GTP_DASHBOARD_TEMPLATE before executing the templates 
--P311 Insert Static insert scripts
Insert into GTP_PARAM_DATA (BRCH_CODE,PARM_ID,COMPANY_ID,KEY_1,KEY_2,KEY_3,KEY_4,KEY_5,KEY_6,KEY_7,KEY_8,KEY_9,WILD_CARD_IND,DATA_1,DATA_2,DATA_3,DATA_4,DATA_5,DATA_6,DATA_7,DATA_8,DATA_9,DATA_10,DATA_11,DATA_12,DATA_13,DATA_14,DATA_15,DATA_16,DATA_17,DATA_18,DATA_19,DATA_20,KEY_10,KEY_11,KEY_12,KEY_13,KEY_14,KEY_15,KEY_16,KEY_17,KEY_18,KEY_19,KEY_20) values ('00001','P311','*','CRD','*','**','**','**','**','**','**','**','**','06','Credit Card Account','N','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**');
commit;

Insert into GTP_PARAM_DATA (BRCH_CODE,PARM_ID,COMPANY_ID,KEY_1,KEY_2,KEY_3,KEY_4,KEY_5,KEY_6,KEY_7,KEY_8,KEY_9,WILD_CARD_IND,DATA_1,DATA_2,DATA_3,DATA_4,DATA_5,DATA_6,DATA_7,DATA_8,DATA_9,DATA_10,DATA_11,DATA_12,DATA_13,DATA_14,DATA_15,DATA_16,DATA_17,DATA_18,DATA_19,DATA_20,KEY_10,KEY_11,KEY_12,KEY_13,KEY_14,KEY_15,KEY_16,KEY_17,KEY_18,KEY_19,KEY_20) values ('00001','P311','*','RLA','*','**','**','**','**','**','**','**','**','19','Retail or Ledger Account','N','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**');
commit;

-- Add new widget entry  into GTP_WIDGET_DETAILS
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES ((select max(WIDGET_ID)+1 from GTP_WIDGET_DETAILS), 9, 9, 'listdefCommonComponent', 'accountSummaryCreditCard', 'ab_current_account_summary_access', 'accSummary');

commit;

INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES ((select max(WIDGET_ID)+1 from GTP_WIDGET_DETAILS), 9, 9, 'listdefCommonComponent', 'accountSummaryRetailLedger', 'ab_current_account_summary_access', 'accSummary');
commit;

-- Update the blob of the newly created widget entry

SET DEFINE OFF;

update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
                utl_raw.cast_to_raw('{
                    "tableConfig": {
                        "listdefName": "client/listdef/customer/MC/genericCRDAccountsList",
                        "colFilterIconEnabled": "true",
                        "accountType": "06",
                        "downloadIconEnabled": "true",
                        "displayDashboard": "false",
                        "paginator": "true",
                        "showFilterSection": "false",
                        "passBackEnabled": "false",
                        "showWidgetOverlay": "false",
                        "checkBoxPermission": "false",
                        "widgetFilter": "false",
                        "isActionIconsRequired": "true",
                        "actionconfig": "true",
                        "loaderEnabled": "false",
                        "isViewMore": "false",
                        "skipRequest": "false",
                        "allowColumnCustomization": "true",
                        "wildsearch": "true",
                        "favouriteFilter": "true",
                        "showCount": "true",
                        "viewAll": "/#/tabPanelListing?productCode=&widgetCode=ALL_ACCOUNTS"
                    }
                }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'accountSummaryCreditCard';




update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
                utl_raw.cast_to_raw('{
                    "tableConfig": {
                        "listdefName": "client/listdef/customer/MC/genericEAAccountsList",
                        "colFilterIconEnabled": "true",
                        "accountType": "**",
                        "downloadIconEnabled": "true",
                        "displayDashboard": "false",
                        "paginator": "true",
                        "showFilterSection": "false",
                        "passBackEnabled": "false",
                        "showWidgetOverlay": "false",
                        "checkBoxPermission": "false",
                        "widgetFilter": "false",
                        "isActionIconsRequired": "true",
                        "actionconfig": "true",
                        "loaderEnabled": "false",
                        "isViewMore": "false",
                        "skipRequest": "false",
                        "allowColumnCustomization": "true",
                        "wildsearch": "true",
                        "favouriteFilter": "true",
                        "showCount": "true",
                        "viewAll": "/#/tabPanelListing?productCode=&widgetCode=ALL_ACCOUNTS"
                    }
                }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'accountSummaryExternal';
				
				
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
                utl_raw.cast_to_raw('{
                    "tableConfig": {
                        "listdefName": "client/listdef/customer/MC/genericRLAccountsList",
                        "colFilterIconEnabled": "true",
                        "accountType": "19",
                        "downloadIconEnabled": "true",
                        "displayDashboard": "false",
                        "paginator": "true",
                        "showFilterSection": "false",
                        "passBackEnabled": "false",
                        "showWidgetOverlay": "false",
                        "checkBoxPermission": "false",
                        "widgetFilter": "false",
                        "isActionIconsRequired": "true",
                        "actionconfig": "true",
                        "loaderEnabled": "false",
                        "isViewMore": "false",
                        "skipRequest": "false",
                        "allowColumnCustomization": "true",
                        "wildsearch": "true",
                        "favouriteFilter": "true",
                        "showCount": "true",
                        "viewAll": "/#/tabPanelListing?productCode=&widgetCode=ALL_ACCOUNTS"
                    }
                }') where WIDGET_SELECTOR= 'listdefCommonComponent' and WIDGET_NAME = 'accountSummaryRetailLedger';
				
				
				
----------------------------- Dynamic script for  GTP_DASHBOARD_TEMPLATE-------------------------------------  


-- Add SQL to update the dashboard template data.

DECLARE
    v_credit_card_id   NUMBER;
    v_external_id      NUMBER;
    v_retail_ledger_id NUMBER;
    v_existing_data    CLOB := EMPTY_CLOB();
    v_new_widgets      CLOB;
    v_updated_data     CLOB;
    v_blob_data        BLOB;
    v_dest_offset      INTEGER := 1;
    v_src_offset       INTEGER := 1;
    v_lang_context     INTEGER := DBMS_LOB.DEFAULT_LANG_CTX;
    v_warning          INTEGER;
    v_chunk            RAW(2000);
    v_str_chunk        VARCHAR2(4000);
    v_pos              INTEGER := 1;
    v_blob_len         INTEGER;
BEGIN
    -- Fetch widget IDs dynamically
    SELECT WIDGET_ID INTO v_credit_card_id
      FROM GTP_WIDGET_DETAILS
     WHERE WIDGET_NAME = 'accountSummaryCreditCard'
       AND WIDGET_SELECTOR = 'listdefCommonComponent';

    SELECT WIDGET_ID INTO v_external_id
      FROM GTP_WIDGET_DETAILS
     WHERE WIDGET_NAME = 'accountSummaryExternal'
       AND WIDGET_SELECTOR = 'listdefCommonComponent';

    SELECT WIDGET_ID INTO v_retail_ledger_id
      FROM GTP_WIDGET_DETAILS
     WHERE WIDGET_NAME = 'accountSummaryRetailLedger'
       AND WIDGET_SELECTOR = 'listdefCommonComponent';

    -- Read BLOB as CLOB in chunks
    SELECT DBMS_LOB.GETLENGTH(DASHBOARD_DATA)
      INTO v_blob_len
      FROM GTP_DASHBOARD_TEMPLATE
     WHERE LAYOUT_NAME = 'layout6'
       AND DASHBOARD_NAME = 'account_summary_dashboard'
       AND DASHBOARD_CATEGORY = 'accSummary';

    WHILE v_pos <= v_blob_len LOOP
        SELECT DBMS_LOB.SUBSTR(DASHBOARD_DATA, 2000, v_pos)
          INTO v_chunk
          FROM GTP_DASHBOARD_TEMPLATE
         WHERE LAYOUT_NAME = 'layout6'
           AND DASHBOARD_NAME = 'account_summary_dashboard'
           AND DASHBOARD_CATEGORY = 'accSummary';
        v_str_chunk := UTL_RAW.CAST_TO_VARCHAR2(v_chunk);
        v_existing_data := v_existing_data || v_str_chunk;
        v_pos := v_pos + 2000;
    END LOOP;

    -- Remove the closing brackets from the JSON array and object
    v_existing_data := RTRIM(v_existing_data, CHR(10) || '    ]}' || CHR(10));
    v_existing_data := RTRIM(v_existing_data, ' ');
    v_existing_data := SUBSTR(v_existing_data, 1, LENGTH(v_existing_data) - 2); -- Remove last ]}

    -- Append new widgets
    v_new_widgets := ',
        {
            "widgetId": ' || v_credit_card_id || ',
            "widgetColumn": 9,
            "widgetRow": 9,
            "widgetSelector": "listdefCommonComponent",
            "permissionName": "ab_current_account_summary_access",
            "widgetName": "accountSummaryCreditCard",
            "widgetConfig": ""
        },
        {
            "widgetId": ' || v_external_id || ',
            "widgetColumn": 9,
            "widgetRow": 9,
            "widgetSelector": "listdefCommonComponent",
            "permissionName": "ab_current_account_summary_access",
            "widgetName": "accountSummaryExternal",
            "widgetConfig": ""
        },
        {
            "widgetId": ' || v_retail_ledger_id || ',
            "widgetColumn": 9,
            "widgetRow": 9,
            "widgetSelector": "listdefCommonComponent",
            "permissionName": "ab_current_account_summary_access",
            "widgetName": "accountSummaryRetailLedger",
            "widgetConfig": ""
        }
    ]}';

    v_updated_data := v_existing_data || v_new_widgets;

    -- Convert CLOB to BLOB
    DBMS_LOB.CREATETEMPORARY(v_blob_data, TRUE);
    DBMS_LOB.CONVERTTOBLOB(v_blob_data, v_updated_data, DBMS_LOB.GETLENGTH(v_updated_data), 
                          v_dest_offset, v_src_offset, NLS_CHARSET_ID('AL32UTF8'), 
                          v_lang_context, v_warning);

    -- Update the table
    UPDATE GTP_DASHBOARD_TEMPLATE
       SET DASHBOARD_DATA = v_blob_data
     WHERE LAYOUT_NAME = 'layout6'
       AND DASHBOARD_NAME = 'account_summary_dashboard'
       AND DASHBOARD_CATEGORY = 'accSummary';

    DBMS_LOB.FREETEMPORARY(v_blob_data);
    COMMIT;

    DBMS_OUTPUT.PUT_LINE('Successfully updated GTP_DASHBOARD_TEMPLATE with new widgets');
END;
/

                
                

-- Dynamic script for GTP_DASHBOARD_TEMPLATE using BLOB to handle large JSON data


-------------------------------Dynamic script for GTP_DASHBOARD_DETAILS   -------------------------------------------------------------------------
-- Dynamic script for GTP_DASHBOARD_DETAILS using BLOB to handle large JSON data
		  DECLARE
    v_Company_id   VARCHAR2(4000) ;
     v_credit_card_id   NUMBER;
    v_external_id      NUMBER;
    v_retail_ledger_id NUMBER;
    v_existing_data    CLOB := EMPTY_CLOB();
    v_new_widgets      CLOB;
    v_updated_data     CLOB;
    v_blob_data        BLOB;
    v_dest_offset      INTEGER := 1;
    v_src_offset       INTEGER := 1;
    v_lang_context     INTEGER := DBMS_LOB.DEFAULT_LANG_CTX;
    v_warning          INTEGER;
    v_chunk            RAW(2000);
    v_str_chunk        VARCHAR2(4000);
    v_pos              INTEGER := 1;
    v_blob_len         INTEGER;
BEGIN


 -- Get latest Company ID
    SELECT MAX(Company_id)
      INTO v_Company_id
      FROM GTP_DASHBOARD_DETAILS
     WHERE LAYOUT_NAME = 'layout6'
       AND DASHBOARD_NAME = 'account_summary_dashboard'
       AND DASHBOARD_CATEGORY = 'accSummary';

    DBMS_OUTPUT.PUT_LINE('Company ID: ' || v_Company_id);

    -- Fetch widget IDs dynamically
    SELECT WIDGET_ID INTO v_credit_card_id
      FROM GTP_WIDGET_DETAILS
     WHERE WIDGET_NAME = 'accountSummaryCreditCard'
       AND WIDGET_SELECTOR = 'listdefCommonComponent';

    SELECT WIDGET_ID INTO v_external_id
      FROM GTP_WIDGET_DETAILS
     WHERE WIDGET_NAME = 'accountSummaryExternal'
       AND WIDGET_SELECTOR = 'listdefCommonComponent';

    SELECT WIDGET_ID INTO v_retail_ledger_id
      FROM GTP_WIDGET_DETAILS
     WHERE WIDGET_NAME = 'accountSummaryRetailLedger'
       AND WIDGET_SELECTOR = 'listdefCommonComponent';

    -- Read BLOB as CLOB in chunks
    SELECT DBMS_LOB.GETLENGTH(DASHBOARD_DATA)
      INTO v_blob_len
      FROM GTP_DASHBOARD_DETAILS
     WHERE LAYOUT_NAME = 'layout6'
       AND DASHBOARD_NAME = 'account_summary_dashboard'
       AND DASHBOARD_CATEGORY = 'accSummary'
       AND COMPANY_ID = v_Company_id;

    WHILE v_pos <= v_blob_len LOOP
        SELECT DBMS_LOB.SUBSTR(DASHBOARD_DATA, 2000, v_pos)
          INTO v_chunk
          FROM GTP_DASHBOARD_DETAILS
         WHERE LAYOUT_NAME = 'layout6'
           AND DASHBOARD_NAME = 'account_summary_dashboard'
           AND DASHBOARD_CATEGORY = 'accSummary'
           AND  COMPANY_ID = v_Company_id;
        v_str_chunk := UTL_RAW.CAST_TO_VARCHAR2(v_chunk);
        v_existing_data := v_existing_data || v_str_chunk;
        v_pos := v_pos + 2000;
    END LOOP;

    -- Remove the closing brackets from the JSON array and object
    v_existing_data := RTRIM(v_existing_data, CHR(10) || '    ]}' || CHR(10));
    v_existing_data := RTRIM(v_existing_data, ' ');
    v_existing_data := SUBSTR(v_existing_data, 1, LENGTH(v_existing_data) - 2); -- Remove last ]}

    -- Append new widgets
    v_new_widgets := ',
        {
            "widgetId": ' || v_credit_card_id || ',
            "widgetColumn": 9,
            "widgetRow": 9,
            "widgetSelector": "listdefCommonComponent",
            "permissionName": "ab_current_account_summary_access",
            "widgetName": "accountSummaryCreditCard",
            "widgetConfig": ""
        },
        {
            "widgetId": ' || v_external_id || ',
            "widgetColumn": 9,
            "widgetRow": 9,
            "widgetSelector": "listdefCommonComponent",
            "permissionName": "ab_current_account_summary_access",
            "widgetName": "accountSummaryExternal",
            "widgetConfig": ""
        },
        {
            "widgetId": ' || v_retail_ledger_id || ',
            "widgetColumn": 9,
            "widgetRow": 9,
            "widgetSelector": "listdefCommonComponent",
            "permissionName": "ab_current_account_summary_access",
            "widgetName": "accountSummaryRetailLedger",
            "widgetConfig": ""
        }
    ]}';

    v_updated_data := v_existing_data || v_new_widgets;

    -- Convert CLOB to BLOB
    DBMS_LOB.CREATETEMPORARY(v_blob_data, TRUE);
    DBMS_LOB.CONVERTTOBLOB(v_blob_data, v_updated_data, DBMS_LOB.GETLENGTH(v_updated_data), 
                          v_dest_offset, v_src_offset, NLS_CHARSET_ID('AL32UTF8'), 
                          v_lang_context, v_warning);

    -- Update the table
    UPDATE GTP_DASHBOARD_DETAILS
       SET DASHBOARD_DATA = v_blob_data
     WHERE LAYOUT_NAME = 'layout6'
       AND DASHBOARD_NAME = 'account_summary_dashboard'
       AND DASHBOARD_CATEGORY = 'accSummary';

    DBMS_LOB.FREETEMPORARY(v_blob_data);
    COMMIT;

    DBMS_OUTPUT.PUT_LINE('Successfully updated GTP_DASHBOARD_TEMPLATE with new widgets');
END;
/
