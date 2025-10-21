-----------------------------Missing Dashboard Widget Permissions-----------------------------
INSERT INTO gtp_permission (permission_id,PERMISSION) VALUES (90800, 'bank_rejected_transactions_access');
INSERT INTO gtp_permission (permission_id,PERMISSION) VALUES (90801, 'bank_approved_transactions_access');
INSERT INTO gtp_permission (permission_id,PERMISSION) VALUES (90802, 'upcoming_events_loan_access');

INSERT INTO gtp_role (role_id, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID) VALUES (101300, 'bank_rejected_transactions_widget', '03', '01', 2);
INSERT INTO gtp_role (role_id, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID) VALUES (101301, 'bank_approved_transactions_widget', '03', '01', 2);
INSERT INTO gtp_role (role_id, ROLENAME, ROLEDEST, ROLETYPE, OWNER_ID) VALUES (101302, 'upcoming_events_loan_widget', '03', '01', 2);

INSERT INTO gtp_role_permission (role_id, permission_id) VALUES ((SELECT role_id FROM GTP_ROLE WHERE rolename = 'bank_rejected_transactions_widget'),  (SELECT permission_id FROM  GTP_PERMISSION WHERE permission = 'bank_rejected_transactions_access'));
INSERT INTO gtp_role_permission (role_id, permission_id) VALUES ((SELECT role_id FROM GTP_ROLE WHERE rolename = 'bank_approved_transactions_widget'),  (SELECT permission_id FROM  GTP_PERMISSION WHERE permission = 'bank_approved_transactions_access'));
INSERT INTO gtp_role_permission (role_id, permission_id) VALUES ((SELECT role_id FROM GTP_ROLE WHERE rolename = 'upcoming_events_loan_widget'),  (SELECT permission_id FROM  GTP_PERMISSION WHERE permission = 'upcoming_events_loan_access'));

INSERT INTO gtp_company_role (company_id, role_id, role_description) VALUES (2, (select role_id from GTP_ROLE  where rolename = 'bank_rejected_transactions_widget'), 'Widget - Rejected Transaction by Bank');
INSERT INTO gtp_company_role (company_id, role_id, role_description) VALUES (2, (select role_id from GTP_ROLE  where rolename = 'bank_approved_transactions_widget'), 'Widget - Approved Transaction by Bank');
INSERT INTO gtp_company_role (company_id, role_id, role_description) VALUES (2, (select role_id from GTP_ROLE  where rolename = 'upcoming_events_loan_widget'), 'Widget - Upcoming Events Loan');

COMMIT;