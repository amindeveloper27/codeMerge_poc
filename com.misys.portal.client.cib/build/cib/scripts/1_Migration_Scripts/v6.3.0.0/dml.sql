-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml
-- Ran at: 7/31/25, 4:07 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1::admin
BEGIN
		    FOR records IN (
		        SELECT beneficiary_id FROM GTP_MASTER_BENEFICIARY
		    )
		    LOOP
		        -- Update the GTP_MASTER_BENEFICIARY table
		        UPDATE gtp_master_beneficiary
		        SET bank_street_name = (
		            SELECT string_value
		            FROM gtp_master_objectdata
		            WHERE element_id = records.beneficiary_id
		            AND name = 'bank_address_line_1'
		        ),
		        bank_town_name = (
		            SELECT string_value
		            FROM gtp_master_objectdata
		            WHERE element_id = records.beneficiary_id
		            AND name = 'bank_address_line_2'
		        ),
		        bank_country_sub_division = (
		            SELECT string_value
		            FROM gtp_master_objectdata
		            WHERE element_id = records.beneficiary_id
		            AND name = 'bank_dom'
		        )
		        WHERE records.beneficiary_id = gtp_master_beneficiary.BENEFICIARY_ID;
		    END LOOP;
		END;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::2::admin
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
	                WHERE ( (o.name = 'bank_dom' AND b.bank_country_sub_division = o.string_value)
	                  OR (o.name = 'bank_address_line_1' AND b.bank_street_name = o.string_value)
	                  OR (o.name = 'bank_address_line_2' AND b.bank_town_name = o.string_value)
	                )
	            );
	
	            IF v_exists > 0 THEN
	                -- Delete the corresponding records from the GTP_MASTER_OBJECTDATA table
	                DELETE FROM GTP_MASTER_OBJECTDATA
	                WHERE element_id = records.beneficiary_id
	                  AND name IN ('bank_dom', 'bank_address_line_1', 'bank_address_line_2');
	            END IF;
	        END;
	    END LOOP;
	END;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::8::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C096', 'Import Loan LC', 'en', 'ILNLC', 'TF', '*', '*', '00001', 'Y', 'ILNLC', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C096', 'Import Loan LC', 'us', 'ILNLC', 'TF', '*', '*', '00001', 'Y', 'ILNLC', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C096', 'Prêt Import LC', 'fr', 'ILNLC', 'TF', '*', '*', '00001', 'Y', 'ILNLC', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C096', 'LC قرض الاستيراد', 'ar', 'ILNLC', 'TF', '*', '*', '00001', 'Y', 'ILNLC', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::9::admin
UPDATE GTP_CODE_DATA SET long_desc = 'En attente' WHERE CODE_ID = 'N005' AND CODE_VAL = '02' AND language = 'fr';

UPDATE GTP_CODE_DATA SET long_desc = 'Non traité' WHERE CODE_ID = 'N005' AND CODE_VAL = '01' AND language = 'fr';

UPDATE GTP_CODE_DATA SET long_desc = 'Prolongé' WHERE CODE_ID = 'N005' AND CODE_VAL = '09' AND language = 'fr';

UPDATE GTP_CODE_DATA SET long_desc = 'Irrégularité' WHERE CODE_ID = 'N005' AND CODE_VAL = '12' AND language = 'fr';

UPDATE GTP_CODE_DATA SET long_desc = 'Modification en attente d''approbation par le bénéficiaire' WHERE CODE_ID = 'N005' AND CODE_VAL = '31' AND language = 'fr';

UPDATE GTP_CODE_DATA SET long_desc = 'Accepté' WHERE CODE_ID = 'N005' AND CODE_VAL = '04' AND language = 'fr';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::10::admin
DELETE FROM GTP_LARGE_PARAM_DATA WHERE param_id IN (SELECT param_id FROM GTP_LARGE_PARAM_KEY WHERE parm_id = 'P243' AND KEY_1 = 'SG' AND KEY_7 = 'en' AND
            WILD_CARD_IND = '1111111111111111111111');

DELETE FROM GTP_LARGE_PARAM_KEY WHERE PARM_ID = 'P243' AND
            BRCH_CODE = '00001' AND
            COMPANY_ID = '*' AND
            KEY_1 = 'SG' AND
            KEY_7 = 'en' AND
            WILD_CARD_IND = '1111111111111111111111';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::11::admin
DECLARE
            company_abbv_name VARCHAR2(255 CHAR);
        BEGIN
            SELECT ABBV_NAME INTO company_abbv_name 
            FROM (
                SELECT ABBV_NAME 
                FROM GTP_COMPANY 
                WHERE TYPE = '02'
                UNION ALL
                SELECT ABBV_NAME 
                FROM GTP_COMPANY 
                WHERE TYPE = '01'
            )
            WHERE ROWNUM = 1;

            INSERT INTO gtp_alert_template (
                TEMPLATE_ALERT_ID, TEMPLATE_NAME, TEMPLATE_DESCRIPTION, ALERT_TYPE, PRODUCT_CODE, OWNER, ALERT_COMPANY_TYPE, ACTIVE_FLAG, CREATED_BY, CREATED_TIMESTAMP, UPDATED_BY, UPDATED_TIMESTAMP, DEFAULT_FLAG, COMPANY_ID, CHANNELS
            ) VALUES (
                'ALTemplate29', 'Calendar Alert Mail Bank', 'Alert Standard Template - Calendar Alert Mail Bank', 'P201', '*', company_abbv_name, '01', 'Y', 2, null, 2, null, 'Y', 2, '01'
            );

            INSERT INTO gtp_alert_template (
                TEMPLATE_ALERT_ID, TEMPLATE_NAME, TEMPLATE_DESCRIPTION, ALERT_TYPE, PRODUCT_CODE, OWNER, ALERT_COMPANY_TYPE, ACTIVE_FLAG, CREATED_BY, CREATED_TIMESTAMP, UPDATED_BY, UPDATED_TIMESTAMP, DEFAULT_FLAG, COMPANY_ID, CHANNELS
            ) VALUES (
                'ALTemplate30', 'Calendar Alert Mail Bank', 'Alert Standard Template - Calendar Alert Mail Bank', 'P201', '*', company_abbv_name, '01', 'Y', 2, null, 2, null, 'Y', 2, '01'
            );

            INSERT INTO gtp_alert_template (
                TEMPLATE_ALERT_ID, TEMPLATE_NAME, TEMPLATE_DESCRIPTION, ALERT_TYPE, PRODUCT_CODE, OWNER, ALERT_COMPANY_TYPE, ACTIVE_FLAG, CREATED_BY, CREATED_TIMESTAMP, UPDATED_BY, UPDATED_TIMESTAMP, DEFAULT_FLAG, COMPANY_ID, CHANNELS
            ) VALUES (
                'ALTemplate31', 'التقويم تنبيه بنك البريد', 'قالب التنبيه القياسي - بنك بريد تنبيه التقويم', 'P201', '*', company_abbv_name, '01', 'Y', 2, null, 2, null, 'Y', 2, '01'
            );

            INSERT INTO gtp_alert_template (
                TEMPLATE_ALERT_ID, TEMPLATE_NAME, TEMPLATE_DESCRIPTION, ALERT_TYPE, PRODUCT_CODE, OWNER, ALERT_COMPANY_TYPE, ACTIVE_FLAG, CREATED_BY, CREATED_TIMESTAMP, UPDATED_BY, UPDATED_TIMESTAMP, DEFAULT_FLAG, COMPANY_ID, CHANNELS
            ) VALUES (
                'ALTemplate32', 'Banque de courrier d''alerte de calendrier', 'Modèle standard d''alerte - Banque de courrier d''alerte de calendrier', 'P201', '*', company_abbv_name, '01', 'Y', 2, null, 2, null, 'Y', 2, '01'
            );

            INSERT INTO gtp_alert_template (
                TEMPLATE_ALERT_ID, TEMPLATE_NAME, TEMPLATE_DESCRIPTION, ALERT_TYPE, PRODUCT_CODE, OWNER, ALERT_COMPANY_TYPE, ACTIVE_FLAG, CREATED_BY, CREATED_TIMESTAMP, UPDATED_BY, UPDATED_TIMESTAMP, DEFAULT_FLAG, COMPANY_ID, CHANNELS
            ) VALUES (
                'ALTemplate33', 'Calendar Alert Mail Bank', 'Alert Standard Template - Calendar Alert Mail Bank', 'P201', '*', company_abbv_name, '02', 'Y', 2, null, 2, null, 'Y', 2, '01'
            );
            
                        INSERT INTO gtp_alert_template (
                TEMPLATE_ALERT_ID, TEMPLATE_NAME, TEMPLATE_DESCRIPTION, ALERT_TYPE, PRODUCT_CODE, OWNER, ALERT_COMPANY_TYPE, ACTIVE_FLAG, CREATED_BY, CREATED_TIMESTAMP, UPDATED_BY, UPDATED_TIMESTAMP, DEFAULT_FLAG, COMPANY_ID, CHANNELS
            ) VALUES (
                'ALTemplate34', 'Calendar Alert Mail Bank', 'Alert Standard Template - Calendar Alert Mail Bank', 'P201', '*', company_abbv_name, '02', 'Y', 2, null, 2, null, 'Y', 2, '01'
            );

            INSERT INTO gtp_alert_template (
                TEMPLATE_ALERT_ID, TEMPLATE_NAME, TEMPLATE_DESCRIPTION, ALERT_TYPE, PRODUCT_CODE, OWNER, ALERT_COMPANY_TYPE, ACTIVE_FLAG, CREATED_BY, CREATED_TIMESTAMP, UPDATED_BY, UPDATED_TIMESTAMP, DEFAULT_FLAG, COMPANY_ID, CHANNELS
            ) VALUES (
                'ALTemplate35', 'التقويم تنبيه بنك البريد', 'قالب التنبيه القياسي - بنك بريد تنبيه التقويم', 'P201', '*', company_abbv_name, '02', 'Y', 2, null, 2, null, 'Y', 2, '01'
            );

            INSERT INTO gtp_alert_template (
                TEMPLATE_ALERT_ID, TEMPLATE_NAME, TEMPLATE_DESCRIPTION, ALERT_TYPE, PRODUCT_CODE, OWNER, ALERT_COMPANY_TYPE, ACTIVE_FLAG, CREATED_BY, CREATED_TIMESTAMP, UPDATED_BY, UPDATED_TIMESTAMP, DEFAULT_FLAG, COMPANY_ID, CHANNELS
            ) VALUES (
                'ALTemplate36', 'Banque de courrier d''alerte de calendrier', 'Modèle standard d''alerte - Banque de courrier d''alerte de calendrier', 'P201', '*', company_abbv_name, '02', 'Y', 2, null, 2, null, 'Y', 2, '01'
            );           
        END;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::12::admin
INSERT INTO gtp_company_alerts_template (TEMPLATE_ALERT_ID, COMPANY_ID, COMPANY_ABBV_NAME, ENTITY_ID) VALUES ('ALTemplate29', '*', '*', '*');

INSERT INTO gtp_company_alerts_template (TEMPLATE_ALERT_ID, COMPANY_ID, COMPANY_ABBV_NAME, ENTITY_ID) VALUES ('ALTemplate30', '*', '*', '*');

INSERT INTO gtp_company_alerts_template (TEMPLATE_ALERT_ID, COMPANY_ID, COMPANY_ABBV_NAME, ENTITY_ID) VALUES ('ALTemplate31', '*', '*', '*');

INSERT INTO gtp_company_alerts_template (TEMPLATE_ALERT_ID, COMPANY_ID, COMPANY_ABBV_NAME, ENTITY_ID) VALUES ('ALTemplate32', '*', '*', '*');

INSERT INTO gtp_company_alerts_template (TEMPLATE_ALERT_ID, COMPANY_ID, COMPANY_ABBV_NAME, ENTITY_ID) VALUES ('ALTemplate33', '*', '*', '*');

INSERT INTO gtp_company_alerts_template (TEMPLATE_ALERT_ID, COMPANY_ID, COMPANY_ABBV_NAME, ENTITY_ID) VALUES ('ALTemplate34', '*', '*', '*');

INSERT INTO gtp_company_alerts_template (TEMPLATE_ALERT_ID, COMPANY_ID, COMPANY_ABBV_NAME, ENTITY_ID) VALUES ('ALTemplate35', '*', '*', '*');

INSERT INTO gtp_company_alerts_template (TEMPLATE_ALERT_ID, COMPANY_ID, COMPANY_ABBV_NAME, ENTITY_ID) VALUES ('ALTemplate36', '*', '*', '*');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::13.0::admin
DECLARE
    body_clob1 clob := '<html><body>Bank <input id="MainBank@abbv_name" type="button" disabled="" class="editor-product-field" value="Main Bank Abbreviated Name" field-type="String"> informs you of the following event with reference <input id="ref_id" type="button" disabled="" class="editor-product-field" value="Reference ID" field-type="String"> having Customer reference <input id="cust_ref_id" type="button" disabled="" class="editor-product-field" value="Customer Reference ID" field-type="String"> <br/><br/><br/>Regards,<br/>FusionBanking Corporate Channels<br/><img src="cid:image:logo.png"></body></html>';
	subject_clob1 clob:= 'Notification: Calender alert for Transaction ID - <input id="ref_id" type="button" disabled="" class="editor-product-field" value="Reference ID" field-type="String">';	
    body_clob2 clob := '<html><body>Bank <input id="MainBank@abbv_name" type="button" disabled="" class="editor-product-field" value="Main Bank Abbreviated Name" field-type="String"> informs you of the following event with reference <input id="ref_id" type="button" disabled="" class="editor-product-field" value="Reference ID" field-type="String"> having Customer reference <input id="cust_ref_id" type="button" disabled="" class="editor-product-field" value="Customer Reference ID" field-type="String"> <br/><br/><br/>Regards,<br/>FusionBanking Corporate Channels<br/><img src="cid:image:logo.png"></body></html>';
	subject_clob2 clob:= 'Notification: Calender alert for Transaction ID - <input id="ref_id" type="button" disabled="" class="editor-product-field" value="Reference ID" field-type="String">';	
    body_clob3 clob := '<html><body>البنك <input id="MainBank@abbv_name" type="button" disabled="" class="editor-product-field" value="الاسم المختصر للبنك الرئيسي" field-type="String"> يُعلمك بالحدث التالي بالمرجع <input id="ref_id" type="button" disabled="" class="editor-product-field" value="معرف المرجع" field-type="String"> الذي يحتوي على مرجع العميل <input id="cust_ref_id" type="button" disabled="" class="editor-product-field" value="معرف مرجع العميل" field-type="String"> <br/><br/><br/>مع تحياتي،<br/>FusionBanking Corporate Channels<br/><img src="cid:image:logo.png"></body></html>';
	subject_clob3 clob:= 'إشعار: تنبيه التقويم لمعرف المعاملة - <input id="ref_id" type="button" disabled="" class="editor-product-field" value="Reference ID" field-type="String">';
    body_clob4 clob := '<html><body>Banque <input id="MainBank@abbv_name" type="button" disabled="" class="editor-product-field" value="Nom abrégé de la banque principale" field-type="String"> vous informe de l''événement suivant avec la référence <input id="ref_id" type="button" disabled="" class="editor-product-field" value="ID de référence" field-type="String"> ayant une référence client <input id="cust_ref_id" type="button" disabled="" class="editor-product-field" value="ID de référence client" field-type="String"> <br/><br/><br/>Cordialement,<br/>FusionBanking Corporate Channels<br/><img src="cid:image:logo.png"></body></html>';
	subject_clob4 clob:= 'Notification : alerte de calendrier pour l''ID de transaction - <input id="ref_id" type="button" disabled="" class="editor-product-field" value="Reference ID" field-type="String">';
BEGIN
    INSERT INTO gtp_alert_template_details (
        TEMPLATE_ALERT_ID, LANGUAGE, CHANNELS, SUBJECT, BODY, SIGNATURE, LOGO
    ) VALUES (
       'ALTemplate29', 'en', '01', subject_clob1, body_clob1, NULL, NULL
    );
   	INSERT INTO gtp_alert_template_details (
        TEMPLATE_ALERT_ID, LANGUAGE, CHANNELS, SUBJECT, BODY, SIGNATURE, LOGO
    ) VALUES (
       'ALTemplate30', 'us', '01', subject_clob2, body_clob2, NULL, NULL
    );
    INSERT INTO gtp_alert_template_details (
        TEMPLATE_ALERT_ID, LANGUAGE, CHANNELS, SUBJECT, BODY, SIGNATURE, LOGO
    ) VALUES (
       'ALTemplate31', 'ar', '01', subject_clob3, body_clob3, NULL, NULL
    );
    INSERT INTO gtp_alert_template_details (
        TEMPLATE_ALERT_ID, LANGUAGE, CHANNELS, SUBJECT, BODY, SIGNATURE, LOGO
    ) VALUES (
       'ALTemplate32', 'fr', '01', subject_clob4, body_clob4, NULL, NULL
    );
        INSERT INTO gtp_alert_template_details (
        TEMPLATE_ALERT_ID, LANGUAGE, CHANNELS, SUBJECT, BODY, SIGNATURE, LOGO
    ) VALUES (
       'ALTemplate33', 'en', '01', subject_clob1, body_clob1, NULL, NULL
    );
   	INSERT INTO gtp_alert_template_details (
        TEMPLATE_ALERT_ID, LANGUAGE, CHANNELS, SUBJECT, BODY, SIGNATURE, LOGO
    ) VALUES (
       'ALTemplate34', 'us', '01', subject_clob2, body_clob2, NULL, NULL
    );
    INSERT INTO gtp_alert_template_details (
        TEMPLATE_ALERT_ID, LANGUAGE, CHANNELS, SUBJECT, BODY, SIGNATURE, LOGO
    ) VALUES (
       'ALTemplate35', 'ar', '01', subject_clob3, body_clob3, NULL, NULL
    );
    INSERT INTO gtp_alert_template_details (
        TEMPLATE_ALERT_ID, LANGUAGE, CHANNELS, SUBJECT, BODY, SIGNATURE, LOGO
    ) VALUES (
       'ALTemplate36', 'fr', '01', subject_clob4, body_clob4, NULL, NULL
    );
END;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::14.5::admin
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{"widgetName": "accountBalanceSummaryCategories", "widgetRow": 7, "widgetId": 34, "widgetSelector": "accountBalanceSummaryComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "ab_access" },
				  {"widgetName": "calendarEvents", "widgetRow": 7, "widgetId": 4, "widgetSelector": "calendarEventsComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "event_access" },
					{ "widgetName": "dailyAuthLimit", "widgetRow": 7, "widgetId": 20, "widgetSelector": "dailyAuthLimitComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "daily_auth_limit_access" },
					{ "widgetName": "accountBalance", "widgetRow": 3, "widgetId": 1, "widgetSelector": "accountBalanceComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "account_balance_access" },
					{ "widgetName": "loansOutstanding", "widgetRow": 7, "widgetId": 13, "widgetSelector": "loansOutstandingComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "loan_outstanding_access" },
					{ "widgetName": "miniStatement", "widgetRow": 3, "widgetId": 21, "widgetSelector": "miniStatementComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "dashboard_mini_statement_access" },
					{ "widgetName": "beneficiaryApproval", "widgetRow": 9, "widgetId": 39, "widgetSelector": "listdefCommonComponent", "widgetColumn": 9, "widgetConfig": "", "permissionName": "beneficiary_approval_access" },
					{ "widgetName": "mostActiveAccountsList", "widgetRow": 7, "widgetId": 35, "widgetSelector": "listdefCommonComponent", "widgetColumn": 7, "widgetConfig": "", "permissionName": "most_active_accounts_access" }]}',6000);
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
				   UPDATE GTP_DASHBOARD_TEMPLATE 
				   SET dashboard_data = data_blob where dashboard_name in('platinum');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::15::admin
DELETE FROM GTP_CODE_DATA WHERE CODE_ID = 'N117' AND CODE_VAL = 'TTPT';

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Outgoing Fund Transfer (Trade)', 'en', 'TTPT', '*', '*', '*', '00001', 'Y', 'TTPT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Transfert de fonds sortant (commerce)', 'fr', 'TTPT', '*', '*', '*', '00001', 'Y', 'TTPT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'تحويل الأموال الصادرة (التجارة)', 'ar', 'TTPT', '*', '*', '*', '00001', 'Y', 'TTPT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Outgoing Fund Transfer (Trade)', 'us', 'TTPT', '*', '*', '*', '00001', 'Y', 'TTPT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Remittance', 'en', 'TTPT', '*', '*', '*', '00001', 'Y', 'TTPT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Remise', 'fr', 'TTPT', '*', '*', '*', '00001', 'Y', 'TTPT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'الحوالات المالية', 'ar', 'TTPT', '*', '*', '*', '00001', 'Y', 'TTPT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N117', 'Remittance', 'us', 'TTPT', '*', '*', '*', '00001', 'Y', 'TTPT', '1000', NULL);

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Cashier''s Order' WHERE CODE_ID = 'N117' AND CODE_VAL = 'PICO' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Demand Draft' WHERE CODE_ID = 'N117' AND CODE_VAL = 'PIDD' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Domestic Fund Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'DOM' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Hong Kong Domestic Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'RTGS' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'India Domestic Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MUPS' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Internal Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'INT' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 101 Telegraphic Transfer Request' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MT101' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 103 Telegraphic Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MT103' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 103 for Financial Institutions' WHERE CODE_ID = 'N117' AND CODE_VAL = 'FI103' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 202 for Financial Institutions' WHERE CODE_ID = 'N117' AND CODE_VAL = 'FI202' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Own Account' WHERE CODE_ID = 'N117' AND CODE_VAL = 'TINT' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Singapore Domestic Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MEPS' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Third Party Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'TPT' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Ordre du caissier' WHERE CODE_ID = 'N117' AND CODE_VAL = 'PICO' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Brouillon à la demande' WHERE CODE_ID = 'N117' AND CODE_VAL = 'PIDD' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Transfert de fonds national' WHERE CODE_ID = 'N117' AND CODE_VAL = 'DOM' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Transfert domestique de Hong Kong' WHERE CODE_ID = 'N117' AND CODE_VAL = 'RTGS' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Transfert domestique en Inde' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MUPS' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Transfert interne' WHERE CODE_ID = 'N117' AND CODE_VAL = 'INT' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Demande de transfert télégraphique MT 101' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MT101' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Transfert télégraphique MT 103' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MT103' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 103 pour les institutions financières' WHERE CODE_ID = 'N117' AND CODE_VAL = 'FI103' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 202 pour les institutions financières' WHERE CODE_ID = 'N117' AND CODE_VAL = 'FI202' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Propre compte' WHERE CODE_ID = 'N117' AND CODE_VAL = 'TINT' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Transfert domestique de Singapour' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MEPS' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Transfert à un tiers' WHERE CODE_ID = 'N117' AND CODE_VAL = 'TPT' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'أمر أمين الصندوق' WHERE CODE_ID = 'N117' AND CODE_VAL = 'PICO' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'مشروع الطلب' WHERE CODE_ID = 'N117' AND CODE_VAL = 'PIDD' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'تحويل الأموال المحلي' WHERE CODE_ID = 'N117' AND CODE_VAL = 'DOM' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'نقل هونغ كونغ المحلي' WHERE CODE_ID = 'N117' AND CODE_VAL = 'RTGS' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'التحويل المحلي في الهند' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MUPS' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'التحويل الداخلي' WHERE CODE_ID = 'N117' AND CODE_VAL = 'INT' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'طلب التحويل البرقي MT 101' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MT101' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 103 التحويل البرقي' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MT103' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 103 للمؤسسات المالية' WHERE CODE_ID = 'N117' AND CODE_VAL = 'FI103' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 202 للمؤسسات المالية' WHERE CODE_ID = 'N117' AND CODE_VAL = 'FI202' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'حسابي' WHERE CODE_ID = 'N117' AND CODE_VAL = 'TINT' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'النقل المحلي في سنغافورة' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MEPS' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'تحويل طرف ثالث' WHERE CODE_ID = 'N117' AND CODE_VAL = 'TPT' AND LANGUAGE = 'ar';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Cashier''s Order' WHERE CODE_ID = 'N117' AND CODE_VAL = 'PICO' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Demand Draft' WHERE CODE_ID = 'N117' AND CODE_VAL = 'PIDD' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Domestic Fund Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'DOM' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Hong Kong Domestic Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'RTGS' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'India Domestic Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MUPS' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Internal Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'INT' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 101 Telegraphic Transfer Request' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MT101' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 103 Telegraphic Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MT103' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 103 for Financial Institutions' WHERE CODE_ID = 'N117' AND CODE_VAL = 'FI103' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'MT 202 for Financial Institutions' WHERE CODE_ID = 'N117' AND CODE_VAL = 'FI202' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Own Account' WHERE CODE_ID = 'N117' AND CODE_VAL = 'TINT' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Singapore Domestic Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'MEPS' AND LANGUAGE = 'us';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Third Party Transfer' WHERE CODE_ID = 'N117' AND CODE_VAL = 'TPT' AND LANGUAGE = 'us';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::16::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'E-mail', 'en', '05', 'IC', '*', '*', '00001', 'Y', 'E-mail', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'E-mail', 'us', '05', 'IC', '*', '*', '00001', 'Y', 'E-mail', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'E-mail', 'fr', '05', 'IC', '*', '*', '00001', 'Y', 'E-mail', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'بريد إلكتروني', 'ar', '05', 'IC', '*', '*', '00001', 'Y', 'بريد إلكتروني', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::17::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BG'  AND LIST_NAME = '/trade/listdef/customer/UI/customerDraftUIList';

DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BG'  AND LIST_NAME = '/trade/listdef/customer/UI/customerLiveUIList';

DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BG'  AND LIST_NAME = '/trade/listdef/customer/UI/customerOthersUIList';

DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BG'  AND LIST_NAME = '/trade/listdef/customer/UI/customerPendingActionUIList';

DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BG'  AND LIST_NAME = '/trade/listdef/customer/UI/customerPendingBankUIList';

DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BG'  AND LIST_NAME = '/trade/listdef/customer/UI/customerPendingClientUIList';

DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BG'  AND LIST_NAME = '/trade/listdef/customer/UI/customerRejectedUIList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::18::admin
DELETE FROM GTP_ROLE_PERMISSION WHERE ROLE_ID = (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME =
				'trade_ec_user_entity')
				and Permission_id = (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE
				PERMISSION = 'ec_direct');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::19::admin
DELETE FROM GTP_CUSTOMIZED_COLUMN WHERE OPTION_NAME='GENERAL' AND PRODUCT_CODE= 'BR'  AND LIST_NAME = '/trade/listdef/customer/UA/customerDraftUAList';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::20.1::admin
update GTP_WIDGET_DETAILS set WIDGET_CONFIG =
				utl_raw.cast_to_raw('{"tableConfig": {"listdefName": "cash/listdef/customer/AB/listWidgetAccountSummary","colFilterIconEnabled": "false","downloadIconEnabled": "false","paginator": "false","showFilterSection": "false","passBackEnabled": "true","checkBoxPermission": "false","displayDashboard": "true","filterParamsRequired": "true","customFilter": "true","isViewMore":"true","filterText":"true","viewAll":"/#/dashboard/accSummary?option=ACCOUNTS","isDashboardWidget":"true","allowColumnCustomization":"false","frozenColMaxLimit":3},"accountSummaryDetails":{"Categories": [{"Assets": [{"accountType": "CA","accountProductType": "*"},{"accountType": "EA","accountProductType": "*"},{"accountType": "RE1","accountProductType": "*"}]},{"Liabilites": [{"accountType": "XD1","accountProductType": "*"}]}]}, "enableNudges": "true", "nudgesList":{"nudgesData":[{"text":"ALL_ACCOUNTS","url":"/#/dashboard/accSummary?option=ACCOUNTS","urlScreenType":"ANGULAR","urlType":"Internal"}]}}')
				where WIDGET_SELECTOR= 'accountBalanceSummaryComponent' and WIDGET_NAME = 'accountBalanceSummaryCategories';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::21::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Reversed', 'en', 'G7', 'LN', '*', '*', '00001', 'Y', 'Reversed', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Reversed', 'us', 'G7', 'LN', '*', '*', '00001', 'Y', 'Reversed', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'Renversé', 'fr', 'G7', 'LN', '*', '*', '00001', 'Y', 'Renversé', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('N005', 'عكس', 'ar', 'G7', 'LN', '*', '*', '00001', 'Y', 'عكس', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::22::admin
UPDATE GTP_WIDGET_DETAILS SET DASHBOARD_CATEGORY = 'trade' WHERE WIDGET_SELECTOR = 'loansOutstandingComponent';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::23::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Bid Bond', 'en', '01', 'SI', '*', '*', '00001', 'Y', 'Bid Bond', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Performance Bond', 'en', '02', 'SI', '*', '*', '00001', 'Y', 'Performance Bond', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Payment Bond', 'en', '03', 'SI', '*', '*', '00001', 'Y', 'Payment Bond', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Advanced Payment Bond', 'en', '04', 'SI', '*', '*', '00001', 'Y', 'Advanced Payment Bond', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Guarantee Deposit', 'en', '05', 'SI', '*', '*', '00001', 'Y', 'Guarantee Deposit', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Temporary Admission Permit', 'en', '06', 'SI', '*', '*', '00001', 'Y', 'Temporary Admission Permit', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Repayment', 'en', '08', 'SI', '*', '*', '00001', 'Y', 'Repayment', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Retention', 'en', '09', 'SI', '*', '*', '00001', 'Y', 'Retention', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Shipping guarantee', 'en', '40', 'SI', '*', '*', '00001', 'Y', 'Shipping guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Local overdraft facility guarantee', 'en', '41', 'SI', '*', '*', '00001', 'Y', 'Local overdraft facility guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Customs guarantee', 'en', '42', 'SI', '*', '*', '00001', 'Y', 'Customs guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Financial guarantee', 'en', '43', 'SI', '*', '*', '00001', 'Y', 'Financial guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Fiscal guarantee', 'en', '44', 'SI', '*', '*', '00001', 'Y', 'Fiscal guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Judicial guarantee', 'en', '45', 'SI', '*', '*', '00001', 'Y', 'Judicial guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Rental guarantee', 'en', '46', 'SI', '*', '*', '00001', 'Y', 'Rental guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Subcontract payment guarantee', 'en', '47', 'SI', '*', '*', '00001', 'Y', 'Subcontract payment guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Undertaking to issue a guarantee', 'en', '48', 'SI', '*', '*', '00001', 'Y', 'Undertaking to issue a guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Transit guarantee', 'en', '49', 'SI', '*', '*', '00001', 'Y', 'Transit guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Public Submission Guarantee', 'en', '50', 'SI', '*', '*', '00001', 'Y', 'Public Submission Guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Estate Guarantee', 'en', '51', 'SI', '*', '*', '00001', 'Y', 'Estate Guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Environmental Guarantee', 'en', '52', 'SI', '*', '*', '00001', 'Y', 'Environmental Guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Other', 'en', '99', 'SI', '*', '*', '00001', 'Y', 'Other', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Bid Bond', 'us', '01', 'SI', '*', '*', '00001', 'Y', 'Bid Bond', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Caution de soumission', 'fr', '01', 'SI', '*', '*', '00001', 'Y', 'Caution de soumission', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان المناقصة', 'ar', '01', 'SI', '*', '*', '00001', 'Y', 'ضمان المناقصة', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Performance Bond', 'us', '02', 'SI', '*', '*', '00001', 'Y', 'Performance Bond', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Caution de bonne exécution', 'fr', '02', 'SI', '*', '*', '00001', 'Y', 'Caution de bonne exécution', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان حسن التنفيذ', 'ar', '02', 'SI', '*', '*', '00001', 'Y', 'ضمان حسن التنفيذ', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Payment Bond', 'us', '03', 'SI', '*', '*', '00001', 'Y', 'Payment Bond', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Caution de paiement', 'fr', '03', 'SI', '*', '*', '00001', 'Y', 'Caution de paiement', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان الدفع', 'ar', '03', 'SI', '*', '*', '00001', 'Y', 'ضمان الدفع', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Advanced Payment Bond', 'us', '04', 'SI', '*', '*', '00001', 'Y', 'Advanced Payment Bond', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Caution de paiement anticipé', 'fr', '04', 'SI', '*', '*', '00001', 'Y', 'Caution de paiement anticipé', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان الدفع المسبق', 'ar', '04', 'SI', '*', '*', '00001', 'Y', 'ضمان الدفع المسبق', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Guarantee Deposit', 'us', '05', 'SI', '*', '*', '00001', 'Y', 'Guarantee Deposit', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Dépôt de garantie', 'fr', '05', 'SI', '*', '*', '00001', 'Y', 'Dépôt de garantie', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'وديعة ضمان', 'ar', '05', 'SI', '*', '*', '00001', 'Y', 'وديعة ضمان', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Temporary Admission Permit', 'us', '06', 'SI', '*', '*', '00001', 'Y', 'Temporary Admission Permit', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Permis d''admission temporaire', 'fr', '06', 'SI', '*', '*', '00001', 'Y', 'Permis d''admission temporaire', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'تصريح القبول المؤقت', 'ar', '06', 'SI', '*', '*', '00001', 'Y', 'تصريح القبول المؤقت', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Repayment', 'us', '08', 'SI', '*', '*', '00001', 'Y', 'Repayment', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Remboursement', 'fr', '08', 'SI', '*', '*', '00001', 'Y', 'Remboursement', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'السداد', 'ar', '08', 'SI', '*', '*', '00001', 'Y', 'السداد', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Retention', 'us', '09', 'SI', '*', '*', '00001', 'Y', 'Retention', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Rétention', 'fr', '09', 'SI', '*', '*', '00001', 'Y', 'Rétention', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'الاحتفاظ', 'ar', '09', 'SI', '*', '*', '00001', 'Y', 'الاحتفاظ', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Shipping guarantee', 'us', '40', 'SI', '*', '*', '00001', 'Y', 'Shipping guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie d''expédition', 'fr', '40', 'SI', '*', '*', '00001', 'Y', 'Garantie d''expédition', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان الشحن', 'ar', '40', 'SI', '*', '*', '00001', 'Y', 'ضمان الشحن', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Local overdraft facility guarantee', 'us', '41', 'SI', '*', '*', '00001', 'Y', 'Local overdraft facility guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie de facilité de découvert local', 'fr', '41', 'SI', '*', '*', '00001', 'Y', 'Garantie de facilité de découvert local', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان تسهيلات السحب على المكشوف', 'ar', '41', 'SI', '*', '*', '00001', 'Y', 'ضمان تسهيلات السحب على المكشوف', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Customs guarantee', 'us', '42', 'SI', '*', '*', '00001', 'Y', 'Customs guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان الجمارك', 'ar', '42', 'SI', '*', '*', '00001', 'Y', 'ضمان الجمارك', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie douanière', 'fr', '42', 'SI', '*', '*', '00001', 'Y', 'Garantie douanière', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Financial guarantee', 'us', '43', 'SI', '*', '*', '00001', 'Y', 'Financial guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Fiscal guarantee', 'us', '44', 'SI', '*', '*', '00001', 'Y', 'Fiscal guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Judicial guarantee', 'us', '45', 'SI', '*', '*', '00001', 'Y', 'Judicial guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Rental guarantee', 'us', '46', 'SI', '*', '*', '00001', 'Y', 'Rental guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان مالي', 'ar', '43', 'SI', '*', '*', '00001', 'Y', 'ضمان مالي', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان ضريبي', 'ar', '44', 'SI', '*', '*', '00001', 'Y', 'ضمان ضريبي', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان قضائي', 'ar', '45', 'SI', '*', '*', '00001', 'Y', 'ضمان قضائي', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان الإيجار', 'ar', '46', 'SI', '*', '*', '00001', 'Y', 'ضمان الإيجار', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie financière', 'fr', '43', 'SI', '*', '*', '00001', 'Y', 'Garantie financière', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie fiscale', 'fr', '44', 'SI', '*', '*', '00001', 'Y', 'Garantie fiscale', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie judiciaire', 'fr', '45', 'SI', '*', '*', '00001', 'Y', 'Garantie judiciaire', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie locative', 'fr', '46', 'SI', '*', '*', '00001', 'Y', 'Garantie locative', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Subcontract payment guarantee', 'us', '47', 'SI', '*', '*', '00001', 'Y', 'Subcontract payment guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Undertaking to issue a guarantee', 'us', '48', 'SI', '*', '*', '00001', 'Y', 'Undertaking to issue a guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Transit guarantee', 'us', '49', 'SI', '*', '*', '00001', 'Y', 'Transit guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Public Submission Guarantee', 'us', '50', 'SI', '*', '*', '00001', 'Y', 'Public Submission Guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Estate Guarantee', 'us', '51', 'SI', '*', '*', '00001', 'Y', 'Estate Guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Environmental Guarantee', 'us', '52', 'SI', '*', '*', '00001', 'Y', 'Environmental Guarantee', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Other', 'us', '99', 'SI', '*', '*', '00001', 'Y', 'Other', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان دفع المقاول الفرعي', 'ar', '47', 'SI', '*', '*', '00001', 'Y', 'ضمان دفع المقاول الفرعي', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie de paiement du sous-traitant', 'fr', '47', 'SI', '*', '*', '00001', 'Y', 'Garantie de paiement du sous-traitant', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Engagement d''émettre une garantie', 'fr', '48', 'SI', '*', '*', '00001', 'Y', 'Engagement d''émettre une garantie', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'التزام بإصدار ضمان', 'ar', '48', 'SI', '*', '*', '00001', 'Y', 'التزام بإصدار ضمان', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان العبور', 'ar', '49', 'SI', '*', '*', '00001', 'Y', 'ضمان العبور', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie de transit', 'fr', '49', 'SI', '*', '*', '00001', 'Y', 'Garantie de transit', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie de soumission publique', 'fr', '50', 'SI', '*', '*', '00001', 'Y', 'Garantie de soumission publique', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان التقديم العام', 'ar', '50', 'SI', '*', '*', '00001', 'Y', 'ضمان التقديم العام', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان العقارات', 'ar', '51', 'SI', '*', '*', '00001', 'Y', 'ضمان العقارات', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie immobilière', 'fr', '51', 'SI', '*', '*', '00001', 'Y', 'Garantie immobilière', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Garantie environnementale', 'fr', '52', 'SI', '*', '*', '00001', 'Y', 'Garantie environnementale', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'ضمان بيئي', 'ar', '52', 'SI', '*', '*', '00001', 'Y', 'ضمان بيئي', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'آخر', 'ar', '99', 'SI', '*', '*', '00001', 'Y', 'آخر', '1000');

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND) VALUES ('N805', 'Autre', 'fr', '99', 'SI', '*', '*', '00001', 'Y', 'Autre', '1000');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::39.1::admin
SET DEFINE OFF;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::39::admin
UPDATE GTP_LARGE_PARAM_DATA SET DATA_10 = 'ANGULAR', DATA_3 = '/#/productListing?productCode=BM&option=BENEFICIARY_MASTER_MAINTENANCE_MC&category=CSF', DATA_9 = 'access_customer_beneficiary_mc' WHERE PARAM_ID IN (select PARAM_ID from GTP_LARGE_PARAM_KEY where parm_id='P710') AND DATA_1='beneficiaries_url_key';

UPDATE GTP_LARGE_PARAM_DATA SET DATA_3 = '/#/productListing?productCode=FT&category=CASH&option=GENERAL', DATA_9 = 'cash_ft_access' WHERE PARAM_ID IN (select PARAM_ID from GTP_LARGE_PARAM_KEY where parm_id='P710') AND DATA_1='payments_url_key';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::41::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C047', 'Static Phrase', 'us', '01', '*', '*', '*', '00001', 'Y', 'STATIC', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C047', 'Dynamic Phrase', 'us', '02', '*', '*', '*', '00001', 'Y', 'DYNAMIC', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C048', '*', 'us', '99', '*', '*', '*', '00001', 'Y', '*', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C048', '*', 'ar', '99', '*', '*', '*', '00001', 'Y', '*', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::41.1::admin
-- PLEASE EXECUTE THESE INSERT SCRIPTS FOR C047 IN EN AND FR LANGUAGES ONLY IF THEY ARE NOT ALREADY PRESENT IN THE DATABASE
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C047', 'Static Phrase', 'en', '01', '*', '*', '*', '00001', 'Y', 'STATIC', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C047', 'Dynamic Phrase', 'en', '02', '*', '*', '*', '00001', 'Y', 'DYNAMIC', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C047', 'Phrase Statique', 'fr', '01', '*', '*', '*', '00001', 'Y', 'STATIC', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C047', 'Phrase Dynamique', 'fr', '02', '*', '*', '*', '00001', 'Y', 'DYNAMIC', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::42::admin
DELETE FROM GTP_CODE_DATA WHERE CODE_ID = 'C063' AND CODE_VAL = '04' AND PRODUCT_CODE = 'EC' AND LANGUAGE = 'ar';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::43::admin
DELETE FROM GTP_CODE_DATA WHERE CODE_ID = 'C063' AND PRODUCT_CODE = 'EC' AND LANGUAGE = '*';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::44::admin
UPDATE GTP_LOCK SET GROUP_NAME = 'GLOBAL' WHERE ID = 1;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::45::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'فاتورة الصرف', 'ar', '01', 'EC', '*', '*', '00001', 'Y', 'BOE', '1000', 1);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'فاتورة تجارية', 'ar', '02', 'EC', '*', '*', '00001', 'Y', 'COI', '1000', 2);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'شهادة/بوليصة التأمين', 'ar', '03', 'EC', '*', '*', '00001', 'Y', 'INS', '1000', 3);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'قائمة التعبئة', 'ar', '04', 'EC', '*', '*', '00001', 'Y', 'PKL', '1000', 4);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'شهادة المنشأ', 'ar', '05', 'EC', '*', '*', '00001', 'Y', 'COO', '1000', 5);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'شهادة التفتيش', 'ar', '06', 'EC', '*', '*', '00001', 'Y', 'INC', '1000', 6);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'بوليصة الشحن', 'ar', '07', 'EC', '*', '*', '00001', 'Y', 'BOL', '1000', 7);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'بوليصة شحن غير قابلة للتفاوض', 'ar', '08', 'EC', '*', '*', '00001', 'Y', 'NBL', '1000', 8);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'بوليصة الشحن الجوي', 'ar', '09', 'EC', '*', '*', '00001', 'Y', 'AWB', '1000', 9);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'الفاتورة الجمركية', 'ar', '10', 'EC', '*', '*', '00001', 'Y', 'CUI', '1000', 10);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'الفاتورة القنصلية', 'ar', '11', 'EC', '*', '*', '00001', 'Y', 'CSI', '1000', 11);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'إيصالات البريد الطرود', 'ar', '12', 'EC', '*', '*', '00001', 'Y', 'PPR', '1000', 12);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'بوليصة شحن السكك الحديدية', 'ar', '13', 'EC', '*', '*', '00001', 'Y', 'RBL', '1000', 13);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'وثيقة النقل المشترك', 'ar', '14', 'EC', '*', '*', '00001', 'Y', 'CTD', '1000', 14);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'وثيقة عامة', 'ar', '15', 'EC', '*', '*', '00001', 'Y', 'GEN', '1000', 15);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'آخر', 'ar', '99', 'EC', '*', '*', '00001', 'Y', 'OTH', '1000', 16);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'فاتورة الصرف', 'ar', '01', 'IC', '*', '*', '00001', 'Y', 'BOE', '1000', 1);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'فاتورة تجارية', 'ar', '02', 'IC', '*', '*', '00001', 'Y', 'COI', '1000', 2);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'شهادة/بوليصة التأمين', 'ar', '03', 'IC', '*', '*', '00001', 'Y', 'INS', '1000', 3);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'قائمة التعبئة', 'ar', '04', 'IC', '*', '*', '00001', 'Y', 'PKL', '1000', 4);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'شهادة المنشأ', 'ar', '05', 'IC', '*', '*', '00001', 'Y', 'COO', '1000', 5);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'شهادة التفتيش', 'ar', '06', 'IC', '*', '*', '00001', 'Y', 'INC', '1000', 6);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'بوليصة الشحن', 'ar', '07', 'IC', '*', '*', '00001', 'Y', 'BOL', '1000', 7);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'بوليصة شحن غير قابلة للتفاوض', 'ar', '08', 'IC', '*', '*', '00001', 'Y', 'NBL', '1000', 8);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'بوليصة الشحن الجوي', 'ar', '09', 'IC', '*', '*', '00001', 'Y', 'AWB', '1000', 9);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'الفاتورة الجمركية', 'ar', '10', 'IC', '*', '*', '00001', 'Y', 'CUI', '1000', 10);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'الفاتورة القنصلية', 'ar', '11', 'IC', '*', '*', '00001', 'Y', 'CSI', '1000', 11);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'إيصالات البريد الطرود', 'ar', '12', 'IC', '*', '*', '00001', 'Y', 'PPR', '1000', 12);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'بوليصة شحن السكك الحديدية', 'ar', '13', 'IC', '*', '*', '00001', 'Y', 'RBL', '1000', 13);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'وثيقة النقل المشترك', 'ar', '14', 'IC', '*', '*', '00001', 'Y', 'CTD', '1000', 14);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'وثيقة عامة', 'ar', '15', 'IC', '*', '*', '00001', 'Y', 'GEN', '1000', 15);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'آخر', 'ar', '99', 'IC', '*', '*', '00001', 'Y', 'OTH', '1000', 16);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'سويفت', 'ar', '01', 'IC', '*', '*', '00001', 'Y', 'سويفت', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'التلكس', 'ar', '02', 'IC', '*', '*', '00001', 'Y', 'التلكس', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'البريد السريع', 'ar', '03', 'IC', '*', '*', '00001', 'Y', 'البريد السريع', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'آخر', 'ar', '99', 'IC', '*', '*', '00001', 'Y', 'آخر', '1000', NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::48::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'SWIFT', 'us', '01', 'IC', '*', '*', '00001', 'Y', 'SWIFT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'Telex', 'us', '02', 'IC', '*', '*', '00001', 'Y', 'Telex', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'Courier/Mail', 'us', '03', 'IC', '*', '*', '00001', 'Y', 'Courier/Mail', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'Other', 'us', '03', 'IC', '*', '*', '00001', 'Y', 'Other', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'SWIFT', 'us', '01', 'EC', '*', '*', '00001', 'Y', 'SWIFT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'Telex', 'us', '02', 'EC', '*', '*', '00001', 'Y', 'Telex', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'Courier/Mail', 'us', '03', 'EC', '*', '*', '00001', 'Y', 'Courier/Mail', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'SWIFT', 'en', '01', 'EC', '*', '*', '00001', 'Y', 'SWIFT', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'Telex', 'en', '02', 'EC', '*', '*', '00001', 'Y', 'Telex', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C063', 'Courier/Mail', 'en', '03', 'EC', '*', '*', '00001', 'Y', 'Courier/Mail', '1000', NULL);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Bill of exchange', 'us', '01', 'IC', '*', '*', '00001', 'Y', 'BOE', '1000', 1);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Commercial invoice', 'us', '02', 'IC', '*', '*', '00001', 'Y', 'COI', '1000', 2);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Insurance certificate/policy', 'us', '03', 'IC', '*', '*', '00001', 'Y', 'INS', '1000', 3);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Packing list', 'us', '04', 'IC', '*', '*', '00001', 'Y', 'PKL', '1000', 4);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Certificate of origin', 'us', '05', 'IC', '*', '*', '00001', 'Y', 'COO', '1000', 5);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Inspection certificate', 'us', '06', 'IC', '*', '*', '00001', 'Y', 'INC', '1000', 6);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Bill of Lading', 'us', '07', 'IC', '*', '*', '00001', 'Y', 'BOL', '1000', 7);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Non-negotiable bill of lading', 'us', '08', 'IC', '*', '*', '00001', 'Y', 'NBL', '1000', 8);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Air waybill', 'us', '09', 'IC', '*', '*', '00001', 'Y', 'AWB', '1000', 9);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Customs invoice', 'us', '10', 'IC', '*', '*', '00001', 'Y', 'CUI', '1000', 10);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Consular invoice', 'us', '11', 'IC', '*', '*', '00001', 'Y', 'CSI', '1000', 11);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Parcel post receipts', 'us', '12', 'IC', '*', '*', '00001', 'Y', 'PPR', '1000', 12);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Rail bill of lading', 'us', '13', 'IC', '*', '*', '00001', 'Y', 'RBL', '1000', 13);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Combined transport document', 'us', '14', 'IC', '*', '*', '00001', 'Y', 'CTD', '1000', 14);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'General document', 'us', '15', 'IC', '*', '*', '00001', 'Y', 'GEN', '1000', 15);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', 'Other', 'us', '99', 'IC', '*', '*', '00001', 'Y', 'OTH', '1000', 16);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::88::admin
INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', '*', 'en', '*', 'EL', '*', '*', '00001', 'Y', '*', '1000', 17);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', '*', 'fr', '*', 'EL', '*', '*', '00001', 'Y', '*', '1000', 17);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', '*', 'ar', '*', 'EL', '*', '*', '00001', 'Y', '*', '1000', 17);

INSERT INTO GTP_CODE_DATA (CODE_ID, LONG_DESC, LANGUAGE, CODE_VAL, PRODUCT_CODE, SUB_PRODUCT_CODE, COMPANY_ID, BRCH_CODE, IN_USE_FLAG, SHORT_DESC, WILD_CARD_IND, PREFERRED_ORDER) VALUES ('C064', '*', 'us', '*', 'EL', '*', '*', '00001', 'Y', '*', '1000', 17);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::46::admin
DELETE FROM GTP_CODE_DATA WHERE CODE_ID = 'C063' AND CODE_VAL = '02' AND PRODUCT_CODE = 'EC';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::47::admin
UPDATE GTP_CODE_DATA SET LONG_DESC = 'Updated' WHERE CODE_ID = 'N005' AND CODE_VAL = '07' AND LANGUAGE = 'en';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Mis à jour' WHERE CODE_ID = 'N005' AND CODE_VAL = '07' AND LANGUAGE = 'fr';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'تم التحديث' WHERE CODE_ID = 'N005' AND CODE_VAL = '07' AND LANGUAGE = 'ar';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::24::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_4, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P608', '*', '**', '**', '**', '**', 'SF', '**', '**', '**', '**', '100000100000', 'townName,country', 'hybridLine3,hybridLine4', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::49::admin
UPDATE GTP_CODE_DATA SET CODE_VAL = '46', LONG_DESC = 'Accepted' WHERE CODE_ID = 'N003' AND LANGUAGE = 'en' AND CODE_VAL = '66' AND product_code in ('EL','SR');

UPDATE GTP_CODE_DATA SET CODE_VAL = '46', LONG_DESC = 'Accepté' WHERE CODE_ID = 'N003' AND LANGUAGE = 'fr' AND CODE_VAL = '66' AND product_code in ('EL','SR');

UPDATE GTP_CODE_DATA SET CODE_VAL = '46', LONG_DESC = 'مقبول' WHERE CODE_ID = 'N003' AND LANGUAGE = 'ar' AND CODE_VAL = '66' AND product_code in ('EL','SR');

UPDATE GTP_CODE_DATA SET CODE_VAL = '46', LONG_DESC = 'Accepted' WHERE CODE_ID = 'N003' AND LANGUAGE = 'us' AND CODE_VAL = '66' AND product_code in ('EL','SR');

UPDATE GTP_CODE_DATA SET CODE_VAL = '47', LONG_DESC = 'Rejected' WHERE CODE_ID = 'N003' AND LANGUAGE = 'en' AND CODE_VAL = '67' AND product_code in ('EL','SR');

UPDATE GTP_CODE_DATA SET CODE_VAL = '47', LONG_DESC = 'Rejetée' WHERE CODE_ID = 'N003' AND LANGUAGE = 'fr' AND CODE_VAL = '67' AND product_code in ('EL','SR');

UPDATE GTP_CODE_DATA SET CODE_VAL = '47', LONG_DESC = 'مرفوض' WHERE CODE_ID = 'N003' AND LANGUAGE = 'ar' AND CODE_VAL = '67' AND product_code in ('EL','SR');

UPDATE GTP_CODE_DATA SET CODE_VAL = '47', LONG_DESC = 'Accepted' WHERE CODE_ID = 'N003' AND LANGUAGE = 'us' AND CODE_VAL = '67' AND product_code in ('EL','SR');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::52::admin
DELETE FROM GTP_USER_GROUP_ROLE WHERE ROLE_ID IN (select role_id from gtp_role where ROLENAME in('ln_repayment','ln_drawdown','ln_drawdown_entity'));

DELETE FROM GTP_ROLE_PERMISSION WHERE role_id in (select role_id from gtp_role where ROLENAME in
			('ln_repayment','ln_drawdown','ln_drawdown_entity'));

DELETE FROM GTP_COMPANY_ROLE WHERE ROLE_ID IN (select role_id from gtp_role where ROLENAME
			in('ln_repayment','ln_drawdown','ln_drawdown_entity'));

DELETE FROM GTP_ROLE WHERE ROLENAME in
			('ln_repayment','ln_drawdown','ln_drawdown_entity');

DELETE FROM GTP_PERMISSION WHERE PERMISSION in ('ln_view_repayment');

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_swg_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_drawdown_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_drawdown'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_drawdown_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_drawdown'));

INSERT INTO GTP_PERMISSION(PERMISSION_ID, PERMISSION)( SELECT MAX(PERMISSION_ID)+1, 'ln_lndr_quick_rollover' FROM GTP_PERMISSION  WHERE PERMISSION_ID < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_quick_rollover_initiate', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_quick_rollover_initiate_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_quick_rollover_approve', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_quick_rollover_approve_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_quick_rollover'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_quick_rollover'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_save'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_upload'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'cust_sy_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate'), 'Loan Quick Rollover - Initiate');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve'), 'Loan Quick Rollover - Approve');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_initiate_entity'), 'Loan Quick Rollover - Initiate (Entity)');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_quick_rollover_approve_entity'), 'Loan Quick Rollover - Approve (Entity)');

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_increase_approve', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_increase_approve_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve'), 'Loan Increase - Approve');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_increase_approve_entity'), 'Loan Increase - Approve Entity');

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_payment_approve', '03', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE (ROLE_ID, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID)( SELECT MAX(ROLE_ID)+1, 'ln_payment_approve_entity', '04', '01', 2 FROM GTP_ROLE  WHERE role_id < 90000);

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve_entity'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_approve'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_access'));

INSERT INTO GTP_ROLE_PERMISSION (ROLE_ID, PERMISSION_ID) VALUES ((SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve'), (SELECT PERMISSION_ID FROM GTP_PERMISSION WHERE PERMISSION = 'ln_lndr_approve'));

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve'), 'Loan Payment - Approve');

INSERT INTO GTP_COMPANY_ROLE (COMPANY_ID, ROLE_ID, ROLE_DESCRIPTION) VALUES (2, (SELECT ROLE_ID FROM GTP_ROLE WHERE ROLENAME = 'ln_payment_approve_entity'), 'Loan Payment - Approve Entity');

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan - Maintain' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Maintain';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan - Maintain (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Maintain (Entity)';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan - Sender' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Sender';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan - Sender (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Sender (Entity)';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan - Verifier - Only' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Verifier - Only';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan - Verifier - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Verifier - Only (Entity)';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan - View User' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - View User';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan - View User (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - View User (Entity)';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Initiate' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Initiate';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Verifier - Only' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Verifier - Only';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Approve' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Approve';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Sender - Only' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Sender - Only';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - View User' WHERE ROLE_DESCRIPTION = 'Loan Rollover - View User';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Maintain' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Maintain';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Initiate (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Initiate (Entity)';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Verifier - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Verifier - Only (Entity)';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Approve (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Approve (Entity)';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Sender - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Sender - Only (Entity)';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - View User (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - View User (Entity)';

UPDATE GTP_COMPANY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Maintain (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Maintain (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - Maintain' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Maintain';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - Maintain (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Maintain (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - Sender' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Sender';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - Sender (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Sender (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - Verifier - Only' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Verifier - Only';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - Verifier - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Verifier - Only (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - View User' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - View User';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - View User (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - View User (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Initiate' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Initiate';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Verifier - Only' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Verifier - Only';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Approve' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Approve';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Sender - Only' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Sender - Only';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - View User' WHERE ROLE_DESCRIPTION = 'Loan Rollover - View User';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Maintain' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Maintain';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Initiate (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Initiate (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Verifier - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Verifier - Only (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Approve (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Approve (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Sender - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Sender - Only (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - View User (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - View User (Entity)';

UPDATE GTP_COMPANY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Maintain (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Maintain (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan - Maintain (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Maintain (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan - Sender (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Sender (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan - Verifier - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Verifier - Only (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan - View User (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - View User (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Initiate (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Initiate (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Verifier - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Verifier - Only (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Approve (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Approve (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Sender - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Sender - Only (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - View User (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - View User (Entity)';

UPDATE GTP_ENTITY_ROLE SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Maintain (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Maintain (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - Maintain (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Maintain (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - Sender (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Sender (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - Verifier - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - Verifier - Only (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan - View User (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Drawdown - View User (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Initiate (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Initiate (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Verifier - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Verifier - Only (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Approve (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Approve (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Sender - Only (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Sender - Only (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - View User (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - View User (Entity)';

UPDATE GTP_ENTITY_ROLE_TNX SET ROLE_DESCRIPTION = 'Loan Comprehensive Rollover - Maintain (Entity)' WHERE ROLE_DESCRIPTION = 'Loan Rollover - Maintain (Entity)';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::53::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'FORM', 'LN', '*', '88', 'B6', '*', '*', '*', '**', 'loan/model/LN/LNFormModel.json', 'ln_access', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::54::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P768', '*', 'CIB', 'TERM', 'QUICKROLLOVER', '**', '**', '**', '**', '**', '**', '**', 'LN_QUICKROLLOVER_TERM_LEGAL_TEXT', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::55::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_3, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P768', '*', 'CIB', 'REV', 'QUICKROLLOVER', '**', '**', '**', '**', '**', '**', '**', 'LN_QUICKROLLOVER_REV_LEGAL_TEXT', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::56::admin
UPDATE GTP_USER_PROFILE SET PROFILE = '<?xml version="1.0" encoding="iso-8859-1"?> <portlets user="default">  <controller name="com.misys.portal.core.portal.controllers.CardPortletController">   <parameter name="parameter" value="pane"/>  </controller>  <portlets>   <controller name="com.misys.portal.core.portal.controllers.RowColumnPortletController">    <parameter name="sizes" value="250,*"/>    <parameter name="mode" value="row"/>   </controller>   <layout position="0"/>   <metainfo>    <title>Home Page</title>   </metainfo>   <portlets>    <controller name="com.misys.portal.core.portal.controllers.RowColumnPortletController"/>    <layout position="1"/>    <entry type="ref" parent="WelcomeAdmin_en">     <control name="com.misys.portal.core.portal.controls.BorderPortletControl"/>     <layout position="0"/>     <parameter name="menu" value="true"/>    </entry>    <entry type="ref" parent="TradeApplicationsAdminPortlet">     <layout position="1"/>     <parameter name="menu" value="true"/>    </entry>    <entry parent="BookmarkPortlet" type="ref">     <parameter name="menu" value="true"/>     <metainfo>      <title>My Favorites</title>      <description>My Favorites</description>     </metainfo>     <layout position="2" size="NORMAL"/>    </entry>   </portlets>   <portlets>    <controller name="com.misys.portal.core.portal.controllers.RowColumnPortletController"/>    <layout position="2"/>    <entry type="ref" parent="BankOngoingTasksList">     <layout position="0"/>    </entry>    <entry type="ref" parent="TradeRecentApps">     <parameter name="max_apps" value="10" type="int"/>     <layout position="1"/>    </entry>    <entry type="ref" parent="TradeRecentRequests">     <parameter name="max_requests" value="10" type="int"/>     <layout position="2"/>    </entry>    <entry parent="PendingCompanyActivationPortlet" type="ref">     <parameter name="max_apps" value="10" />     <layout position="3" size="NORMAL" />    </entry>    <entry parent="PendingCompanyEntityPortlet" type="ref">     <parameter name="max_apps" value="10" />     <layout position="3" size="NORMAL" />    </entry>    <entry parent="PendingCompanyAuthorizationPortlet" type="ref">     <parameter name="max_apps" value="10" />     <layout position="3" size="NORMAL" />    </entry>    <entry parent="PendingCompanyUsersActivationPortlet" type="ref">     <parameter name="max_apps" value="10" />     <layout position="3" size="NORMAL" />    </entry>    <entry parent="PendingCompanyUserAccountActivationPortlet" type="ref">     <parameter name="max_apps" value="10" />     <layout position="3" size="NORMAL" />    </entry>    <entry parent="PendingCounterpartiesActivationPortlet" type="ref">     <parameter name="max_apps" value="10"/>     <layout position="3" size="NORMAL"/>    </entry>    <entry parent="BankDefaultContent" type="ref">     <layout position="4" size="NORMAL" />    </entry>    <entry parent="BankInternalNewsPortlet" type="ref">     <layout position="5" size="NORMAL" />    </entry>    <entry parent="PendingApprovalRequestsPortlet" type="ref">     <parameter name="max_apps" value="10" />     <layout position="6" size="NORMAL" />    </entry>   </portlets>  </portlets> </portlets>         ' WHERE company_name in ( select abbv_name from gtp_company where type in ('01','02'));

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::57::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P940', '*', 'EL', 'Draftterm_Narrative', '01', '**', '**', '**', '**', '**', '**', '**', '35', 'Draftterm_Narrative', '4', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P940', '*', 'EL', 'Draftterm_Narrative', '**', '**', '**', '**', '**', '**', '**', '**', '35', 'Draftterm_Narrative', '4', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::58::admin
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P897', '*', 'CIB', 'LN', 'LNDR', '**', '**', '**', '**', '**', '**', '**', 'N', 'BASE', 'ERROR', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::59::admin
UPDATE GTP_PRODUCT_LC_TNX SET standby_rule_code = '99', standby_rule_other = 'EUCP LATEST VERSION' WHERE standby_rule_code = '01' and ref_id like 'SI%';

UPDATE GTP_PRODUCT_LC SET standby_rule_code = '99', standby_rule_other = 'EUCP LATEST VERSION' WHERE standby_rule_code = '01' and ref_id like 'SI%';

UPDATE GTP_PRODUCT_EL_TNX SET applicable_rules = '99', applicable_rules_text = 'EUCP LATEST VERSION' WHERE applicable_rules = '01' and ref_id like 'SR%';

UPDATE GTP_PRODUCT_EL SET applicable_rules = '99', applicable_rules_text = 'EUCP LATEST VERSION' WHERE applicable_rules = '01' and ref_id like 'SR%';

UPDATE GTP_PRODUCT_LC_TNX SET standby_rule_code = '99', standby_rule_other = 'EUCPURR LATEST VERSION' WHERE standby_rule_code = '02' and ref_id like 'SI%';

UPDATE GTP_PRODUCT_LC SET standby_rule_code = '99', standby_rule_other = 'EUCPURR LATEST VERSION' WHERE standby_rule_code = '02' and ref_id like 'SI%';

UPDATE GTP_PRODUCT_EL_TNX SET applicable_rules = '99', applicable_rules_text = 'EUCPURR LATEST VERSION' WHERE applicable_rules = '02' and ref_id like 'SR%';

UPDATE GTP_PRODUCT_EL SET applicable_rules = '99', applicable_rules_text = 'EUCPURR LATEST VERSION' WHERE applicable_rules = '02' and ref_id like 'SR%';

UPDATE GTP_PRODUCT_LC_TNX SET standby_rule_code = '99', standby_rule_other = 'UCP LATEST VERSION' WHERE standby_rule_code = '04' and ref_id like 'SI%';

UPDATE GTP_PRODUCT_LC SET standby_rule_code = '99', standby_rule_other = 'UCP LATEST VERSION' WHERE standby_rule_code = '04' and ref_id like 'SI%';

UPDATE GTP_PRODUCT_EL_TNX SET applicable_rules = '99', applicable_rules_text = 'UCP LATEST VERSION' WHERE applicable_rules = '04' and ref_id like 'SR%';

UPDATE GTP_PRODUCT_EL SET applicable_rules = '99', applicable_rules_text = 'UCP LATEST VERSION' WHERE applicable_rules = '04' and ref_id like 'SR%';

UPDATE GTP_PRODUCT_LC_TNX SET standby_rule_code = '99', standby_rule_other = 'UCPURR LATEST VERSION' WHERE standby_rule_code = '05' and ref_id like 'SI%';

UPDATE GTP_PRODUCT_LC SET standby_rule_code = '99', standby_rule_other = 'UCPURR LATEST VERSION' WHERE standby_rule_code = '05' and ref_id like 'SI%';

UPDATE GTP_PRODUCT_EL_TNX SET applicable_rules = '99', applicable_rules_text = 'UCPURR LATEST VERSION' WHERE applicable_rules = '05' and ref_id like 'SR%';

UPDATE GTP_PRODUCT_EL SET applicable_rules = '99', applicable_rules_text = 'UCPURR LATEST VERSION' WHERE applicable_rules = '05' and ref_id like 'SR%';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1111::admin
COMMIT;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1112.5::admin
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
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
						"quickrollover":[{"field":"entity","width":"8em","header":"entity"},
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

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1113.4::admin
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{"widgetId":4,"widgetName":"calendarEvents","widgetColumn":3,"widgetRow":6,"widgetSelector":"calendarEventsComponent","permissionName":"event_access"},
				   {"widgetId":6,"widgetName":"exchangeRate","widgetColumn":3,"widgetRow":6,"widgetSelector":"exchangeRateComponent","permissionName":"xch_rate_portlet"},{"widgetId":20,"widgetColumn":3,"widgetRow":6,"widgetSelector":"dailyAuthLimitComponent","permissionName":"daily_auth_limit_access","widgetName":"awbTracking","widgetConfig":""},
				   {"widgetId":26,"widgetColumn":9,"widgetRow":9,"widgetSelector":"loanDealSummaryComponent","permissionName":"ln_deal_summary_access","widgetName":"loanDealSummary","widgetConfig":""},{"widgetId":27,"widgetColumn":9,"widgetRow":9,"widgetSelector":"listdefChartCommonWidgetComponent","permissionName":"pending_approval_loan_access","widgetName":"pendingApproval",
				   "widgetConfig":{"tableConfig":{"listdefName":"loan/listdef/customer/LN/csPendingApprovalLNList","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT&option=TODO","columngrouping":{"drawdown":[{"field":"entity","width":"8em","header":"entity"},
				   {"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],"rollover":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},
				   {"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],"increase":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],
				   "secure_email":[{"field":"entity","width":"8em","header":"entity"},{"field":"refId","width":"14em","header":"refId"},{"field":"topicVal","width":"13em","header":"TOPIC_VAL"},{"field":"objectdatastringUploadFileType","width":"13em","header":"FileType"}],"repayment":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},
				   {"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],"quickrollover":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},
				   {"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],"feepayment":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},
				   {"field":"tnxAmt","width":"8em","header":"tnxAmt"}]},"chartname":"polarArea","defalugroup":"drawdown","viewAllPermission":"todo_list_access"}},{"widgetId":28,"widgetColumn":9,"widgetRow":9,"widgetSelector":"listdefChartCommonWidgetComponent","permissionName":"upcoming_events_loan_access",
				   "widgetName":"upcomingEventsLoan","widgetConfig":{"tableConfig":{"listdefName":"loan/listdef/customer/LN/upcomingEventsLNMaturity,loan/listdef/customer/LN/upcomingEventsLNRepricing","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},
				   "viewAllTnxUrl":"FullEventsScreen?operation=LIST_FEATURES&date=","columngrouping":{"maturityloans":[{"field":"lnMaturityDate","width":"10em","header":"lnMaturityDate"},{"field":"boFacilityName","width":"6em","header":"boFacilityName"},{"field":"boRefId","width":"10em","header":"boRefId"},
				   {"field":"refId","width":"12em","header":"refId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"liabAmt","width":"8em","header":"tnxAmt"}],"rollover":[{"field":"repricingDate","width":"10em","header":"repricingDate"},{"field":"boFacilityName","width":"6em","header":"boFacilityName"},
				   {"field":"boRefId","width":"10em","header":"boRefId"},{"field":"refId","width":"12em","header":"refId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"liabAmt","width":"8em","header":"tnxAmt"}]},"chartname":"polarArea","defalugroup":"maturityloans","daterange":"15","viewAllPermission":"todo_list_access"}},
				   {"widgetSelector":"approvedTransactionsByBankComponent","widgetName":"approvedTransactionsByBank","widgetRow":9,"widgetColumn":9,"widgetId":22,"permissionName":"bank_approved_transactions_access"},{"widgetSelector":"rejectedTransactionsByBankComponent","widgetName":"rejectedTransactions","widgetRow":9,"widgetColumn":9,"widgetId":23,"permissionName":"bank_rejected_transactions_access"}]}',6000);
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
				   UPDATE GTP_DASHBOARD_TEMPLATE
				   SET dashboard_data = data_blob where dashboard_name in('loan_standard','loan_gold','loan_premium');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1114.4::admin
-- WARNING - EACH UPDATE BLOCK NEEDS TO BE EXECUTED INDIVIDUALLY
declare
				   data_blob      blob;
				  data_clob        clob := rpad('{"widgetDetailsList":[{"widgetId":4,"widgetName":"calendarEvents","widgetColumn":3,"widgetRow":6,"widgetSelector":"calendarEventsComponent","permissionName":"event_access"},
				   {"widgetId":6,"widgetName":"exchangeRate","widgetColumn":3,"widgetRow":6,"widgetSelector":"exchangeRateComponent","permissionName":"xch_rate_portlet"},{"widgetId":20,"widgetColumn":3,"widgetRow":6,"widgetSelector":"dailyAuthLimitComponent","permissionName":"daily_auth_limit_access","widgetName":"awbTracking","widgetConfig":""},
				   {"widgetId":26,"widgetColumn":9,"widgetRow":9,"widgetSelector":"loanDealSummaryComponent","permissionName":"ln_deal_summary_access","widgetName":"loanDealSummary","widgetConfig":""},{"widgetId":27,"widgetColumn":9,"widgetRow":9,"widgetSelector":"listdefChartCommonWidgetComponent","permissionName":"pending_approval_loan_access","widgetName":"pendingApproval",
				   "widgetConfig":{"tableConfig":{"listdefName":"loan/listdef/customer/LN/csPendingApprovalLNList","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},"viewAllTnxUrl":"MessageCenterScreen?operation=LIST_SUBMIT&option=TODO","columngrouping":{"drawdown":[{"field":"entity","width":"8em","header":"entity"},
				   {"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],"rollover":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},
				   {"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],"increase":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],
				   "secure_email":[{"field":"entity","width":"8em","header":"entity"},{"field":"refId","width":"14em","header":"refId"},{"field":"topicVal","width":"13em","header":"TOPIC_VAL"},{"field":"objectdatastringUploadFileType","width":"13em","header":"FileType"}],"repayment":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},
				   {"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],"quickrollover":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},
				   {"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"tnxAmt","width":"8em","header":"tnxAmt"}],"feepayment":[{"field":"entity","width":"8em","header":"entity"},{"field":"boFacilityName","width":"10em","header":"boFacilityName"},{"field":"refId","width":"14em","header":"boRefId"},{"field":"curCode","width":"6em","header":"curCode"},
				   {"field":"tnxAmt","width":"8em","header":"tnxAmt"}]},"chartname":"polarArea","defalugroup":"drawdown","viewAllPermission":"todo_list_access"}},{"widgetId":28,"widgetColumn":9,"widgetRow":9,"widgetSelector":"listdefChartCommonWidgetComponent","permissionName":"upcoming_events_loan_access",
				   "widgetName":"upcomingEventsLoan","widgetConfig":{"tableConfig":{"listdefName":"loan/listdef/customer/LN/upcomingEventsLNMaturity,loan/listdef/customer/LN/upcomingEventsLNRepricing","colFilterIconEnabled":"false","downloadIconEnabled":"false","paginator":"false","showFilterSection":"false","passBackEnabled":"true"},
				   "viewAllTnxUrl":"FullEventsScreen?operation=LIST_FEATURES&date=","columngrouping":{"maturityloans":[{"field":"lnMaturityDate","width":"10em","header":"lnMaturityDate"},{"field":"boFacilityName","width":"6em","header":"boFacilityName"},{"field":"boRefId","width":"10em","header":"boRefId"},
				   {"field":"refId","width":"12em","header":"refId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"liabAmt","width":"8em","header":"tnxAmt"}],"rollover":[{"field":"repricingDate","width":"10em","header":"repricingDate"},{"field":"boFacilityName","width":"6em","header":"boFacilityName"},
				   {"field":"boRefId","width":"10em","header":"boRefId"},{"field":"refId","width":"12em","header":"refId"},{"field":"curCode","width":"6em","header":"curCode"},{"field":"liabAmt","width":"8em","header":"tnxAmt"}]},"chartname":"polarArea","defalugroup":"maturityloans","daterange":"15","viewAllPermission":"todo_list_access"}},
				   {"widgetSelector":"approvedTransactionsByBankComponent","widgetName":"approvedTransactionsByBank","widgetRow":9,"widgetColumn":9,"widgetId":22,"permissionName":"bank_approved_transactions_access"},{"widgetSelector":"rejectedTransactionsByBankComponent","widgetName":"rejectedTransactions","widgetRow":9,"widgetColumn":9,"widgetId":23,"permissionName":"bank_rejected_transactions_access"}]}',6000);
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
				   UPDATE GTP_DASHBOARD_DETAILS
				   SET dashboard_data = data_blob where dashboard_name in('loan_standard','loan_gold','loan_premium');
				end;

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1115::admin
DELETE FROM gtp_large_param_data
			WHERE data_1 = '/trade/xsl/fo/ec_boe.xsl'
   			OR data_1 = '/trade/xsl/fo/ec_coverletter.xsl';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1115.1::admin
DELETE FROM gtp_large_param_key
			WHERE key_1 = 'EC' AND parm_id = 'P243';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1116.1::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'EC', 'Y', 'CIB', '03', '01', '02', '03', 'en', '03', 'Y', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P243', '1111111111111111111110');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5, DATA_4, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) VALUES (GTP_PARAM_SEQ.CURRVAL, '/trade/xsl/fo/ec_coverletter.xsl', 'coverletter.pdf', 'Cover Letter', '05', 'application/pdf', 'en', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5, DATA_4, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) VALUES (GTP_PARAM_SEQ.CURRVAL, '/trade/xsl/fo/ec_boe.xsl', 'billOfExchange.pdf', 'Bill of Exchange', '07', 'application/pdf', 'en', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1116.3::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'EC', 'Y', 'CIB', '03', '01', '02', '03', 'en', '01', 'N', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P243', '1111111111111111111110');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5, DATA_4, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) VALUES (GTP_PARAM_SEQ.CURRVAL, '/trade/xsl/fo/ec_boe.xsl', 'billOfExchange.pdf', 'Bill of Exchange', '07', 'application/pdf', 'en', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1116.5::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'EC', 'N', 'CIB', '03', '01', '02', '03', 'en', '03', 'Y', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P243', '1111111111111111111110');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5, DATA_4, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) VALUES (GTP_PARAM_SEQ.CURRVAL, '/trade/xsl/fo/ec_coverletter.xsl', 'coverletter.pdf', 'Cover Letter', '05', 'application/pdf', 'en', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1116.7::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'EC', 'Y', 'CIB', '03', '01', '02', '03', 'en', '02', 'N', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P243', '1111111111111111111110');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5, DATA_4, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) VALUES (GTP_PARAM_SEQ.CURRVAL, '/trade/xsl/fo/ec_boe.xsl', 'billOfExchange.pdf', 'Bill of Exchange', '07', 'application/pdf', 'en', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.3.0.0/dml.xml::1116.9::admin
INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID, BRCH_CODE, COMPANY_ID, KEY_1, KEY_10, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, KEY_11, KEY_20, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, PARM_ID, WILD_CARD_IND) VALUES (GTP_PARAM_SEQ.NEXTVAL, '00001', '*', 'EC', 'Y', 'CIB', '03', '01', '02', '03', 'en', '03', 'N', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', 'P243', '1111111111111111111110');

INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3, DATA_5, DATA_4, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20) VALUES (GTP_PARAM_SEQ.CURRVAL, '/trade/xsl/fo/ec_boe.xsl', 'billOfExchange.pdf', 'Bill of Exchange', '07', 'application/pdf', 'en', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

