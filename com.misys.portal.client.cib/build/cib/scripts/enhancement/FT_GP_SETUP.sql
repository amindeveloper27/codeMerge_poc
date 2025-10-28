
/*
------------------------Add New Account Type 'CRD'------------------------
*/
Insert into GTP_PARAM_DATA (BRCH_CODE,PARM_ID,COMPANY_ID,KEY_1,KEY_2,KEY_3,KEY_4,KEY_5,KEY_6,KEY_7,KEY_8,KEY_9,WILD_CARD_IND,DATA_1,DATA_2,DATA_3,DATA_4,DATA_5,DATA_6,DATA_7,DATA_8,DATA_9,DATA_10,DATA_11,DATA_12,DATA_13,DATA_14,DATA_15,DATA_16,DATA_17,DATA_18,DATA_19,DATA_20,KEY_10,KEY_11,KEY_12,KEY_13,KEY_14,KEY_15,KEY_16,KEY_17,KEY_18,KEY_19,KEY_20) values ('00001','P311','*','GP','*','**','**','**','**','**','**','**','**','06','Government Payment','N','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**','**');
commit;

/*
------------------------Asign Products to GP Account types------------------------
*/

INSERT INTO GTP_LARGE_PARAM_KEY (PARAM_ID,BRCH_CODE,COMPANY_ID,KEY_1,KEY_10,KEY_2,KEY_3,KEY_4,KEY_5,KEY_6,KEY_7,KEY_8,KEY_9,KEY_11,KEY_20,KEY_12,KEY_13,KEY_14,KEY_15,KEY_16,KEY_17,KEY_18,KEY_19,PARM_ID,WILD_CARD_IND) values (GTP_PARAM_SEQ.NEXTVAL,'00001','*','GP','**','*','*','EGP','01','**','**','**','**','**','**','**','**','**','**','**','**','**','**','P312','**');
INSERT INTO GTP_LARGE_PARAM_DATA (PARAM_ID, DATA_1, DATA_2, DATA_3,DATA_5)
SELECT (GTP_PARAM_SEQ.CURRVAL), DATA_1,	DATA_2,	DATA_3,	DATA_5 FROM GTP_LARGE_PARAM_DATA WHERE PARAM_ID = (select PARAM_ID from GTP_LARGE_PARAM_KEY where KEY_1 = 'CA' and KEY_4 = 'EGP') AND DATA_5 = 'FT' AND DATA_1 IN ('BILLP', 'BILLS');
COMMIT;