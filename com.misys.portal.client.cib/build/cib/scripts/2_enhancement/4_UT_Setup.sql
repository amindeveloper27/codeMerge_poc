/*
------------------------- Rename Multi to Fund Transfer and Single to Cashier Order/Demand Draft------------------------
*/
UPDATE GTP_CODE_DATA SET LONG_DESC = 'PICOPIDD', SHORT_DESC = 'PICOPIDD' WHERE CODE_ID = 'C110' AND PRODUCT_CODE = 'UT' AND CODE_VAL = 'Single';
UPDATE GTP_CODE_DATA SET LONG_DESC = 'FT', SHORT_DESC = 'FT' WHERE CODE_ID = 'C110' AND PRODUCT_CODE = 'UT' AND CODE_VAL = 'Multi';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Cashier Order/Demand Draft', SHORT_DESC = 'Cashier Order/Demand Draft' WHERE CODE_ID = 'C822' AND LANGUAGE = 'en' AND CODE_VAL = 'Single';
UPDATE GTP_CODE_DATA SET LONG_DESC = 'Fund Transfer', SHORT_DESC = 'Fund Transfer' WHERE CODE_ID = 'C822' AND LANGUAGE = 'en' AND CODE_VAL = 'Multi';

COMMIT;
