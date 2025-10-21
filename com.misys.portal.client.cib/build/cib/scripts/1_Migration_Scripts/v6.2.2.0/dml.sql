-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml
-- Ran at: 7/31/25, 4:05 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::1::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P608', '*', '*', '*', '*', '*', '**', '**', '**', '**', '**', '10000000000', 'townName,country', 'streetName,townName,postCode,districtName,countrySubDiv,country', 'department,subDepartment,buildingNumber,buildingName,floor,postBox,room,townLocation', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::2::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P347', '*', '*', '*', 'swiftBank', '*', '*', '*', '*', '*', '*', '10001000000', '*', 'streetName', 'postCode', 'townName', 'department', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::3::admin
UPDATE GTP_PARAM_DATA SET KEY_2 = '*', WILD_CARD_IND = '10000000000' WHERE PARM_ID = 'P347' AND BRCH_CODE = '00001' AND COMPANY_ID = '*' AND KEY_1 = '*' AND (KEY_2 = '**' OR KEY_2 = '*') AND (KEY_3 = '**' OR KEY_3 = '*');

UPDATE GTP_PARAM_DATA SET KEY_2 = '*', WILD_CARD_IND = '10100000000' WHERE PARM_ID = 'P347' AND  BRCH_CODE = '00001' AND COMPANY_ID = '*' AND KEY_1 = 'EC' AND (KEY_2 = '**' OR KEY_2 = '*') AND (KEY_3 = '**' OR KEY_3 = '*');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::4::admin
UPDATE GTP_PARAM_DATA SET KEY_2 = '*', WILD_CARD_IND = '10100000000' WHERE PARM_ID = 'P347' AND  BRCH_CODE = '00001' AND COMPANY_ID = '*' AND KEY_1 = 'FT' AND (KEY_2 = '**' OR KEY_2 = '*') AND (KEY_3 = '**' OR KEY_3 = '*');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::6::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P347', '*', 'FT', '*', '*', '**', '**', '**', '**', '**', '**', '10100000000', 'PA', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::7::admin
UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '10110000000' WHERE PARM_ID = 'P347' AND  BRCH_CODE = '00001' AND COMPANY_ID = '*' AND KEY_1 = 'FT' AND (KEY_2 != '**' AND KEY_2 != '*') AND (KEY_3 = '**' OR KEY_3 = '*');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::8::admin
INSERT INTO GTP_SCHEDULED_JOB (JOB_ID, DAY_OF_MONTH, EMAIL, HOUR, MINUTE, PROPERTY, SECOND, TASK, WEEK_DAY, BANK_ABBV_NAME, TIME_ZONE) VALUES (GTP_SCHEDULED_JOB_SEQ.NEXTVAL, -1, NULL, 10, 1, NULL, 0, 'SiteLicenseValidityCheckScheduler', -1, NULL, 'Asia/Calcutta');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::GPD-8a::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12,DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) 
			VALUES ('00001', 'P600', '2', (select JOB_ID from GTP_SCHEDULED_JOB where TASK = 'SiteLicenseValidityCheckScheduler'), 'SiteLicenseValidityCheckScheduler', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', ' 11111111111111','31/03/2024', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::9::admin
UPDATE GTP_CODE_DATA SET SHORT_DESC = 'BILL_CLEAN' WHERE CODE_ID = 'N005' AND PRODUCT_CODE = '*' AND CODE_VAL = '26';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::10::admin
UPDATE GTP_PARAM_DATA SET KEY_2 = '*' WHERE PARM_ID = 'P347' AND BRCH_CODE = '00001' AND COMPANY_ID = '*' AND KEY_1 = 'TF' AND (KEY_2 = '**' OR KEY_2 = '*') AND (KEY_3 = '**' OR KEY_3 = '*');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::11::admin
UPDATE GTP_PARAM_DATA SET KEY_2 = '*' WHERE PARM_ID = 'P347' AND BRCH_CODE = '00001' AND COMPANY_ID = '*' AND KEY_1 = 'LS' AND (KEY_2 = '**' OR KEY_2 = '*') AND (KEY_3 = '**' OR KEY_3 = '*');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::12::admin
BEGIN
    FOR records IN (
        SELECT beneficiary_id FROM GTP_MASTER_BENEFICIARY
    )
    LOOP
        -- Update the GTP_MASTER_BENEFICIARY table
        UPDATE gtp_master_beneficiary
        SET street_name = (
            SELECT string_value
            FROM gtp_master_objectdata
            WHERE element_id = records.beneficiary_id
            AND name = 'street_name'
        ),
        post_code = (
            SELECT string_value
            FROM gtp_master_objectdata
            WHERE element_id = records.beneficiary_id
            AND name = 'post_code'
        ),
        town_name = (
            SELECT string_value
            FROM gtp_master_objectdata
            WHERE element_id = records.beneficiary_id
            AND name = 'town_name'
        ),
        country_sub_division = (
            SELECT string_value
            FROM gtp_master_objectdata
            WHERE element_id = records.beneficiary_id
            AND name = 'country_sub_div'
        )
        WHERE records.beneficiary_id = gtp_master_beneficiary.BENEFICIARY_ID;
    END LOOP;
END;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::13::admin
BEGIN
    FOR records IN (
        SELECT bank_id FROM GTP_MASTER_BANK
    )
    LOOP
        -- Update the GTP_MASTER_BANK table
        UPDATE gtp_master_bank
        SET street_name = (
            SELECT string_value
            FROM gtp_master_objectdata
            WHERE element_id = records.bank_id
            AND name = 'street_name'
        ),
        post_code = (
            SELECT string_value
            FROM gtp_master_objectdata
            WHERE element_id = records.bank_id
            AND name = 'post_code'
        ),
        town_name = (
            SELECT string_value
            FROM gtp_master_objectdata
            WHERE element_id = records.bank_id
            AND name = 'town_name'
        ),
        country_sub_division = (
            SELECT string_value
            FROM gtp_master_objectdata
            WHERE element_id = records.bank_id
            AND name = 'country_sub_div'
        )
        WHERE records.bank_id = gtp_master_bank.BANK_ID;
    END LOOP;
END;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::10.1::admin
INSERT INTO GTP_WIDGET_DETAILS (WIDGET_ID, WIDGET_COLUMN, WIDGET_ROW, WIDGET_SELECTOR, WIDGET_NAME, PERMISSION_NAME, DASHBOARD_CATEGORY) VALUES 
	(((select COALESCE(MAX(WIDGET_ID), 0) from gtp_widget_details)+1), 9, 9, 'listdefCommonComponent', 'actionRequired', 'action_required_access', 'all');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::11.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
			utl_raw.cast_to_raw('{"tableConfig":{"listdefName":"core/listdef/customer/MC/openActionRequiredList","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllPermission": "mc_action_required_access"}') where WIDGET_SELECTOR=
			'listdefCommonComponent' and WIDGET_NAME = 'actionRequired' and DASHBOARD_CATEGORY = 'all';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::12.5::admin
DECLARE
			    widgetId      INT;
			    data_blob     BLOB;
			    data_clob     CLOB;
			    l_amt         INTEGER := dbms_lob.lobmaxsize;
			    l_dest_offset INTEGER := 1;
			    l_src_offset  INTEGER := 1;
			    l_csid        INTEGER := dbms_lob.default_csid;
			    l_ctx         INTEGER := dbms_lob.default_lang_ctx;
			    l_warn        INTEGER;
			BEGIN
			    SELECT
			        widget_id
			    INTO widgetId
			    FROM
			        gtp_widget_details
			    WHERE
			            widget_selector = 'listdefCommonComponent'
			        AND widget_name = 'actionRequired'
			        AND dashboard_category = 'all';
			
			    data_clob := rpad('{"widgetDetailsList": [{"widgetId": 20,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "dailyAuthLimitComponent","permissionName": "daily_auth_limit_access","widgetName": "dailyAuthLimit","widgetConfig":""},
			        {"widgetId": 21,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "miniStatementComponent","permissionName": "dashboard_mini_statement_access","widgetName": "miniStatement","widgetConfig":""},
			        {"widgetId": 1,"widgetColumn": 3,"widgetRow": 3,"widgetSelector": "accountBalanceComponent","permissionName": "account_balance_access","widgetName": "accountBalance","widgetConfig":""},
			        {"widgetId": 2,"widgetColumn": 3,"widgetRow": 3,"widgetSelector": "individualAccountBalanceComponent","permissionName": "currency_account_balance_access","widgetName": "individualAccountBalance","widgetConfig":""},
			        {"widgetId": 4,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "calendarEventsComponent","permissionName": "event_access","widgetName": "calendarEvents","widgetConfig":""},
			        {"widgetId": 5,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "currencyConverterComponent","permissionName": "currency_calculator_access","widgetName": "currencyConverter","widgetConfig":""},
			        {"widgetId": 6,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "exchangeRateComponent","permissionName": "xch_rate_portlet","widgetName": "exchangeRate","widgetConfig":""},
			        {"widgetId": 7,"widgetColumn": 3,"widgetRow": 6,"widgetSelector": "awbTrackingComponent","permissionName": "sy_awb_tracking","widgetName": "awbTracking","widgetConfig":""},
			        {"widgetId": 8,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "tabMenuComponent","permissionName": "transactions_in_progress_access","widgetName": "transactionInProgress","widgetConfig":""},
			        {"widgetId": 9,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "pending_approval_access","widgetName": "pendingApproval","widgetConfig":""},
			        {"widgetId": '|| widgetId ||',"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "listdefCommonComponent","permissionName": "action_required_access","widgetName": "actionRequired","widgetConfig":""},
			        {"widgetId": 11,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "fccNewsComponent","permissionName": "internal_news_portlet_access","widgetName": "fccNews","widgetConfig":""},
			        {"widgetId": 12,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "outstandingBalanceComponent","permissionName": "outstanding_chart_portlet_access","widgetName": "outstandingBalance","widgetConfig":""},
			        {"widgetId": 13,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "loansOutstandingComponent","permissionName": "loan_outstanding_access","widgetName": "loansOutstanding", "widgetConfig":""},
			        {"widgetId": 14,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountImportComponent","permissionName": "available_amount_import_access","widgetName": "availableAmountImport","widgetConfig":""},
			        {"widgetId": 15,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "availableAmountExportComponent","permissionName": "available_amount_export_access","widgetName": "availableAmountExport","widgetConfig":""},
			        {"widgetId": 22,"widgetColumn": 9,"widgetRow": 9,"widgetSelector": "approvedTransactionsByBankComponent","permissionName": "bank_approved_transactions_access","widgetName": "approvedTransactionsByBank","widgetConfig":""},
			        {"widgetId": 23, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "rejectedTransactionsByBankComponent","permissionName": "bank_rejected_transactions_access","widgetName": "rejectedTransactions","widgetConfig":"" },
			        {"widgetId": 24, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "scriptWidgetComponent","permissionName": "btraccount_widget_access","widgetName": "widget-BTRAccountType","widgetConfig":"" },
			        {"widgetId": 25, "widgetColumn": 9,"widgetRow": 9,"widgetSelector": "scriptWidgetComponent","permissionName": "top5payment_widget_access","widgetName": "widget-Top5Payments","widgetConfig":"" },
			        {"widgetId": 29, "widgetColumn": 3,"widgetRow": 6,"widgetSelector": "taskWidgetComponent","permissionName": "collaboration_ongoing_tasks_list","widgetName": "taskWidget","widgetConfig":"" }
			        ]}', 7000);
			    dbms_lob.createtemporary(data_blob, false);
			    dbms_lob.converttoblob(data_blob, data_clob, l_amt, l_dest_offset, l_src_offset,
			                          l_csid, l_ctx, l_warn);
			
			    UPDATE gtp_dashboard_details
			    SET
			        dashboard_data = data_blob
			    WHERE
			        dashboard_category = 'global';
			
			END;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::22::admin
BEGIN
	    FOR records IN (
	        SELECT beneficiary_id FROM gtp_master_beneficiary
	    )
	    LOOP
	        -- Check if the values match in GTP_MASTER_BENEFICIARY and GTP_MASTER_OBJECTDATA
	        DECLARE
	            v_exists NUMBER;
	        BEGIN
	            SELECT COUNT(*)
	            INTO v_exists
	            FROM GTP_MASTER_BENEFICIARY b
	            WHERE b.beneficiary_id IN (
	                SELECT o.element_id
	                FROM GTP_MASTER_OBJECTDATA o
	                WHERE ( (o.name = 'street_name' AND b.street_name = o.string_value)
	                  OR (o.name = 'post_code' AND b.post_code = o.string_value)
	                  OR (o.name = 'town_name' AND b.town_name = o.string_value)
	                  OR (o.name = 'country_sub_div' AND b.country_sub_division = o.string_value)
	                )
	            );
	
	            IF v_exists > 0 THEN
	                -- Delete the corresponding records from the GTP_MASTER_OBJECTDATA table
	                DELETE FROM GTP_MASTER_OBJECTDATA
	                WHERE element_id = records.beneficiary_id
	                  AND name IN ('street_name', 'post_code', 'town_name', 'country_sub_div');
	            END IF;
	        END;
	    END LOOP;
	END;

BEGIN
		    FOR records IN (
		        SELECT bank_id FROM gtp_master_bank
		    )
		    LOOP
		        -- Check if the values match in GTP_MASTER_BANK and GTP_MASTER_OBJECTDATA
		        DECLARE
		            v_exists NUMBER;
		        BEGIN
		            SELECT COUNT(*)
		            INTO v_exists
		            FROM GTP_MASTER_BANK b
		            WHERE b.bank_id IN (
		                SELECT o.element_id
		                FROM GTP_MASTER_OBJECTDATA o
		                WHERE ( (o.name = 'street_name' AND b.street_name = o.string_value)
		                  OR (o.name = 'post_code' AND b.post_code = o.string_value)
		                  OR (o.name = 'town_name' AND b.town_name = o.string_value)
		                  OR (o.name = 'country_sub_div' AND b.country_sub_division = o.string_value)
		                )
		            );
		
		            IF v_exists > 0 THEN
		                -- Delete the corresponding records from the GTP_MASTER_OBJECTDATA table
		                DELETE FROM GTP_MASTER_OBJECTDATA
		                WHERE element_id = records.bank_id
		                  AND name IN ('street_name', 'post_code', 'town_name', 'country_sub_div');
		            END IF;
		        END;
		    END LOOP;
		END;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::25::admin
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"tableConfig":{"listdefName":"loan/listdef/customer/LN/csPendingApprovalLNList","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},
						"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT&option=TODO","columngrouping":{"drawdown":[{"field":"entity","width":"8em","header":"entity"},
						{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],
						"rollover":[{"field":"entity","width":"8em","header":"entity"},
						{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],
						"increase":[{"field":"entity","width":"8em","header":"entity"},
						{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],
						"secure_email":[{"field":"entity","width":"8em","header":"entity"},{"field":"refId","width":"14em","header":"refId"},{"field":"topicVal","width":"13em","header":"TOPIC_VAL"},
						{"field":"objectdatastringUploadFileType","width":"13em","header":"FileType"}],
						"repayment":[{"field":"entity","width":"8em","header":"entity"},
						{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],
						"feepayment":[{"field":"entity","width":"8em","header":"entity"},
						{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}]},"chartname":"polarArea","defalugroup":"drawdown","viewAllPermission": "todo_list_access"}',6000);
				  l_amt integer := dbms_lob.lobmaxsize;  l_dest_offset integer := 1;  l_src_offset  integer := 1;  l_csid integer := dbms_lob.default_csid;l_ctx integer := dbms_lob.default_lang_ctx;l_warn integer;
				begin
				  dbms_lob.createTemporary( data_blob, false );
				  dbms_lob.convertToBlob( data_blob,
				                          data_clob,
				                          l_amt,
				                          l_dest_offset,
				                          l_src_offset,
				                          l_csid,
				                          l_ctx,
				                          l_warn );
				 	UPDATE GTP_WIDGET_DETAILS
				   SET WIDGET_CONFIG = data_blob where WIDGET_SELECTOR= 'listdefChartCommonWidgetComponent' and permission_name = 'pending_approval_loan_access';
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::26::admin
UPDATE GTP_PARAM_DATA SET WILD_CARD_IND = '100110000000' WHERE KEY_3 = 'AL' AND KEY_2 = 'SUBMIT' AND WILD_CARD_IND = '**' AND PARM_ID = 'P707';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::27.1::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'CIB', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P715', '101');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::27.2::admin
INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P715' AND KEY_1 = 'CIB'), 'USD', '1', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P715' AND KEY_1 = 'CIB'), 'EUR', '2', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P715' AND KEY_1 = 'CIB'), 'JPY', '3', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P715' AND KEY_1 = 'CIB'), 'GBP', '4', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES ((SELECT PARAM_ID FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P715' AND KEY_1 = 'CIB'), 'CNY', '5', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::28::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'P251', 'ALERT', 'Counterparty Created', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P99C', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '01', '**', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '02', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::29::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'P276', 'ALERT', 'User First Login', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P99C', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '01', '**', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '02', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::30::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'P277', 'ALERT', 'Send Mail To User', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P99C', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '01', '**', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '02', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::31::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'P278', 'ALERT', 'User Next Auth', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P99C', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '01', '**', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '02', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::32::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'P279', 'ALERT', 'Counterparty Activation', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P99C', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '01', '**', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '02', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::33::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'P280', 'ALERT', 'Counterparty Assosiation', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P99C', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '01', '**', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '02', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::34::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'P281', 'ALERT', 'Beneficiary', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P99C', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '01', '**', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '02', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::35::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', '*', '**', 'P282', 'ALERT', 'Contact Helpdesk', '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P99C', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '01', '**', '**', '**', '**');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5) VALUES (GTP_PARAM_SEQ.CURRVAL, '02', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::36::admin
DECLARE
				    v_job_id GTP_SCHEDULED_JOB.JOB_ID%TYPE;
				BEGIN
				    -- Attempt to retrieve the JOB_ID
				    SELECT JOB_ID INTO v_job_id
				    FROM GTP_SCHEDULED_JOB
				    WHERE TASK = 'EntitlementManagementScheduler';
				
				    -- If JOB_ID is found, insert the record
				    IF v_job_id IS NOT NULL THEN
				        INSERT INTO GTP_PARAM_DATA (
				            BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20
				        ) VALUES (
				            '00001', 'P600', '2', TO_CHAR(v_job_id), 'EntitlementManagementScheduler', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '111111111111111111111', '31/03/2024', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**'
				        );
				    
				    END IF;
				END;
/

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::40::admin
UPDATE GTP_PARAM_DATA SET DATA_3 = 'bk_blfp_access' WHERE PARM_ID = 'P707' AND KEY_2 = 'FORM' AND KEY_3 ='BK' AND KEY_4 ='BLFP' AND KEY_5 ='01';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::42.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG = utl_raw.cast_to_raw('{"tableConfig":{"listdefName":"loan/listdef/customer/LN/upcomingEventsLNMaturity,loan/listdef/customer/LN/upcomingEventsLNRepricing","colFilterIconEnabled":"false",
				"downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"FullEventsScreen?operation=LIST_FEATURES&date=",
				"columngrouping":{"maturityloans":[{"field":"lnMaturityDate","width":"10em","header":"lnMaturityDate"},{"field":"boFacilityName","width":"6em","header":"boFacilityName"},{"field":"boRefId","width":"10em","header":"boRefId"},{"field":"refId","width":"12em","header":"refId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"liabAmt","width":"8em","header":"tnxAmt"}],
				"rollover":[{"field":"repricingDate","width":"10em","header":"repricingDate"},{"field":"boFacilityName","width":"6em","header":"boFacilityName"},{"field":"boRefId","width":"10em","header":"boRefId"},{"field":"refId","width":"12em","header":"refId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"liabAmt","width":"8em","header":"tnxAmt"}]},"chartname":"polarArea","defalugroup":"maturityloans","daterange":"15","viewAllPermission":"todo_list_access"}')
	    		where WIDGET_SELECTOR= 'listdefChartCommonWidgetComponent' and permission_name = 'upcoming_events_loan_access';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::43::admin
UPDATE GTP_PARAM_DATA SET KEY_10 = 'CASH', KEY_3 = '*', WILD_CARD_IND = '100100000001' WHERE KEY_2 = 'SUBMIT' AND data_1 = 'cash/model/common/SubmitModel.json' AND KEY_3 = 'CASH' AND PARM_ID = 'P707';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::45::admin
UPDATE GTP_REPORT SET DEFINITION = REPLACE(DEFINITION, 'RP0000', 'RPST00') WHERE DEFINITION LIKE '%RP0000%' and STANDARD_REPORT = 'Y';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::46::admin
UPDATE GTP_REPORT SET REPORT_ID = REPLACE(REPORT_ID, 'RP0000', 'RPST00') WHERE REPORT_ID LIKE '%RP0000%' and STANDARD_REPORT = 'Y';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.0/dml.xml::1111::admin
COMMIT;

