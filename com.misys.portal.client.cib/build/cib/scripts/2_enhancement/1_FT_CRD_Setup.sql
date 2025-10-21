/*
------------------------Add Card(CC transfer) Under Initiate Fund Transfer Popup------------------------
*/
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P813', '**', 'CIB', 'FT', 'CRD', '*', 'y', 'y', '**', '**', '**', '1011101100000000000000', 'ft_crd_save', '/content/FCCUI/assets/icons/internal_2.svg', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '**', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');


/*
===================================================================================================
=========================================FT CRD Model JSONs=========================================
===================================================================================================
*/

/*
------------------------FT CRD APIModelMapping JSON------------------------
*/
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'API-MAPPING', 'FT', 'CRD', '*', '*', '*', '*', '*', '111111110', 'cash/model/FTCRDAPIModelMapping.json', NULL, 'ft_crd_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'CASH', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**'); 

/*
------------------------FT CRD EnquiryModel JSON------------------------
*/
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '*', '*', 'ENQUIRY', 'FT', 'CRD', '*', '*', '*', '*', '*', '1111111111110000000000', 'cash/model/FTCRDEnquiryModel.json', NULL, 'no_permission', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'CASH', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**'); 

/*
------------------------FT CRD FormModel JSON------------------------
*/
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'FT', 'CRD', '01', '*', '*', '*', '*', '1111111111110000000000', 'cash/model/FTCRDFormModel.json', NULL, 'ft_crd_save', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'CASH', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'FT', 'CRD', '01', '*', '*', '*', 'view', '1111111111110000000000', 'cash/model/FTCRDFormModel.json', NULL, 'ft_crd_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'CASH', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');
INSERT INTO GTP_PARAM_DATA (BRCH_CODE, PARM_ID, COMPANY_ID, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9, WILD_CARD_IND, DATA_1, DATA_2, DATA_3, DATA_4, DATA_5, DATA_6, DATA_7, DATA_8, DATA_9, DATA_10, DATA_11, DATA_12, DATA_13, DATA_14, DATA_15, DATA_16, DATA_17, DATA_18, DATA_19, DATA_20, KEY_10, KEY_11, KEY_12, KEY_13, KEY_14, KEY_15, KEY_16, KEY_17, KEY_18, KEY_19, KEY_20) VALUES ('00001', 'P707', '**', '*', 'FORM', 'FT', 'CRD', '54', '*', '*', '*', 'view', '1001111000100000000000', 'cash/model/FTCRDFormModel.json', NULL, 'ft_crd_access', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '*', '**', '**', '**', '**', '**', '**', '**', '**', '**', '**');

COMMIT;