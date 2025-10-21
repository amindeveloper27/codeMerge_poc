/*
------------------------USD accounts for MF------------------------
*/
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'CA' and key_4 = 'USD'), 'MF', 'Y', 'Y', 'FT');
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'CN' and key_4 = 'USD'), 'MF', 'Y', 'Y', 'FT');
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'EA' and key_4 = 'USD'), 'MF', 'Y', 'Y', 'FT');
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'RE1' and key_4 = 'USD'), 'MF', 'Y', 'Y', 'FT');
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'SETA' and key_4 = 'USD'), 'MF', 'Y', 'Y', 'FT');

/*
------------------------EGP accounts for MF------------------------
*/
Insert into 
GTP_LARGE_PARAM_DATA(param_id, data_1, data_2, data_3, data_5) values
((select param_id from GTP_LARGE_PARAM_KEY where key_1 = 'CA' and key_4 = 'EGP'), 'MF', 'Y', 'Y', 'FT');

COMMIT;