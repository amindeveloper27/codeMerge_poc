-- *********************************************************************
-- Update Database Script
-- *********************************************************************
-- Change Log: /__w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.2.3/dml.xml
-- Ran at: 7/31/25, 4:06 AM
-- Against: null@offline:oracle?changeLogFile=changelogfile_oracle.csv
-- Liquibase version: 4.3.5
-- *********************************************************************

-- Changeset __w/10/s/XmlToDatabase/clients/tempChangelog/ORACLE/v6.2.2.2.3/dml.xml::1::admin
-- Updating type for en,us and fr language
UPDATE GTP_PRODUCT_BANK SET TYPE = '01' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Issuing Bank') OR lower(NAME) = lower('Banque emettrice'));
UPDATE GTP_PRODUCT_BANK SET TYPE = '02' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Advising Bank') OR lower(NAME) = lower('Banque notificatrice'));
UPDATE GTP_PRODUCT_BANK SET TYPE = '03' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Any Bank') OR lower(NAME) = lower('Toute banque'));
UPDATE GTP_PRODUCT_BANK SET TYPE = '04' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Confirming Bank') OR lower(NAME) = lower('Banque de confirmation'));
UPDATE GTP_PRODUCT_BANK SET TYPE = '05' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Negotiating Bank') OR lower(NAME) = lower('Banque negociatrice'));
UPDATE GTP_PRODUCT_BANK SET TYPE = '06' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Reimbursing Bank') OR lower(NAME) = lower('Banque de remboursement'));
UPDATE GTP_PRODUCT_BANK SET TYPE = '07' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Applicant') OR lower(NAME) = lower('Donneur d ordre'));
UPDATE GTP_PRODUCT_BANK SET TYPE = '08' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Advise Thru Bank') OR lower(NAME) = lower('Aviser par l intermediaire de'));
UPDATE GTP_PRODUCT_BANK SET TYPE = '99' WHERE ROLE_CODE = '05' AND 
lower(NAME) NOT IN (lower('Issuing Bank'),lower('Advising Bank'),lower('Any Bank'),lower('Confirming Bank'),
lower('Negotiating Bank'),lower('Reimbursing Bank'),lower('Applicant'),lower('Advise Thru Bank'),
lower('Banque emettrice'),lower('Banque notificatrice'),lower('Toute banque'),lower('Banque de confirmation'),
lower('Banque negociatrice'),lower('Banque de remboursement'),lower('Donneur d ordre'),lower('Aviser par l intermediaire de'));

UPDATE GTP_PRODUCT_BANK_TNX SET TYPE = '01' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Issuing Bank') OR lower(NAME) = lower('Banque emettrice'));
UPDATE GTP_PRODUCT_BANK_TNX SET TYPE = '02' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Advising Bank') OR lower(NAME) = lower('Banque notificatrice'));
UPDATE GTP_PRODUCT_BANK_TNX SET TYPE = '03' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Any Bank') OR lower(NAME) = lower('Toute banque'));
UPDATE GTP_PRODUCT_BANK_TNX SET TYPE = '04' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Confirming Bank') OR lower(NAME) = lower('Banque de confirmation'));
UPDATE GTP_PRODUCT_BANK_TNX SET TYPE = '05' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Negotiating Bank') OR lower(NAME) = lower('Banque negociatrice'));
UPDATE GTP_PRODUCT_BANK_TNX SET TYPE = '06' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Reimbursing Bank') OR lower(NAME) = lower('Banque de remboursement'));
UPDATE GTP_PRODUCT_BANK_TNX SET TYPE = '07' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Applicant') OR lower(NAME) = lower('Donneur d ordre'));
UPDATE GTP_PRODUCT_BANK_TNX SET TYPE = '08' WHERE ROLE_CODE = '05' AND (lower(NAME) = lower('Advise Thru Bank') OR lower(NAME) = lower('Aviser par l intermediaire de'));
UPDATE GTP_PRODUCT_BANK_TNX SET TYPE = '99' WHERE ROLE_CODE = '05' AND 
lower(NAME) NOT IN (lower('Issuing Bank'),lower('Advising Bank'),lower('Any Bank'),lower('Confirming Bank'),
lower('Negotiating Bank'),lower('Reimbursing Bank'),lower('Applicant'),lower('Advise Thru Bank'),
lower('Banque emettrice'),lower('Banque notificatrice'),lower('Toute banque'),lower('Banque de confirmation'),
lower('Banque negociatrice'),lower('Banque de remboursement'),lower('Donneur d ordre'),lower('Aviser par l intermediaire de'));

