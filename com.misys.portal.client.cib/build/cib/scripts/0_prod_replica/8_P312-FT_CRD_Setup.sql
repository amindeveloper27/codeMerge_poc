/*
------------------------USD accounts for CRD------------------------
*/
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'CA' and key_4 = 'USD'), 'CRD', 'Y', 'Y', 'FT');
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'CN' and key_4 = 'USD'), 'CRD', 'Y', 'Y', 'FT');
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'EA' and key_4 = 'USD'), 'CRD', 'Y', 'Y', 'FT');
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'RE1' and key_4 = 'USD'), 'CRD', 'Y', 'Y', 'FT');
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'SETA' and key_4 = 'USD'), 'CRD', 'Y', 'Y', 'FT');

/*
------------------------EGP accounts for CRD------------------------
*/
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'CA' and key_4 = 'EGP'), 'CRD', 'Y', 'Y', 'FT');

COMMIT;



INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID,BRCH_CODE,COMPANY_ID,KEY_1,KEY_10,KEY_2,KEY_3,KEY_4,KEY_5,KEY_6,KEY_7,KEY_8,KEY_9,KEY_11,KEY_20,KEY_12,KEY_13,KEY_14,KEY_15,KEY_16,KEY_17,KEY_18,KEY_19,PARM_ID,WILD_CARD_IND) values (GTP_PARAM_SEQ.NEXTVAL,'00001','*','CRD','**','*','*','EGP','01','**','**','**','**','**','**','**','**','**','**','**','**','**','**','P312','**');
INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3,DATA_5)
SELECT (GTP_PARAM_SEQ.CURRVAL), DATA_1,	DATA_2,	DATA_3,	DATA_5 FROM GTP_LARGE_PARAM_DATA WHERE PARAM_ID = (select PARAM_ID from GTP_LARGE_PARAM_KEY where KEY_1 = 'CA' and KEY_4 = 'EGP') AND DATA_5 = 'FT';
COMMIT;