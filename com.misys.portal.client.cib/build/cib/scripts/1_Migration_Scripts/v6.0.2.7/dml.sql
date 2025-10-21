-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.7/dml.xml
-- Ran at: 7/31/25, 4:00 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.7/dml.xml::2::admin
-- if there are any duplicate records in GTP_CODE_DATA for CODE_ID = 'C082', Please delete the duplicate records.
UPDATE GTP_CODE_DATA SET LONG_DESC = 'Paiement anticipé' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '01' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Connaissement' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '02' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Douane' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '03' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Paiement direct' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '04' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Assurance' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '05' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Judiciaire' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '06' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Bail' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '07' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Paiement' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '08' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Performances' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '09' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Rétention' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '10' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'livraison' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '11' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Appel d`offres/ offre' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '12' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Garantie / entretien' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '13' AND PRODUCT_CODE = 'BG';

UPDATE GTP_CODE_DATA SET LONG_DESC = 'Tout autre type d`entreprise locale' WHERE CODE_ID = 'C082' AND LANGUAGE = 'fr' AND CODE_VAL = '99' AND PRODUCT_CODE = 'BG';

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.0.2.7/dml.xml::1111::admin
COMMIT;

