
INSERT INTO customer (id, last_name, first_name, birth_date,
                      monthly_income, monthly_debt_payments, outstanding_debt,
                      credit_incident_registered)
VALUES
  ('10000000001', 'Martin', 'Claire', DATE '1988-03-14',
   3200.00, 400.00, 8500.00, FALSE),

  ('10000000002', 'Dubois', 'Karim', DATE '1979-11-02',
   2450.00, 843.00, 21400.00, FALSE),

  ('10000000003', 'Nguyen', 'Alex', DATE '1995-06-27',
   1900.00, 995.00, 33750.00, FALSE),

  ('10000000004', 'Lefevre', 'Sonia', DATE '1983-01-19',
   1750.00, 610.00, 12900.00, TRUE),

  ('10000000005', 'Garnier', 'Michel', DATE '1957-09-08',
   2100.00, 0.00, 0.00, FALSE),

  ('10000000006', 'Rossi', 'Ines', DATE '1991-04-30',
   4100.00, 1250.00, 47200.00, FALSE),

  ('10000000007', 'Bernard', 'Yanis', DATE '1999-12-05',
   0.00, 0.00, 1500.00, FALSE),

  ('10000000008', 'Petit', 'Laura', DATE '1986-07-21',
   NULL, NULL, NULL, FALSE);
