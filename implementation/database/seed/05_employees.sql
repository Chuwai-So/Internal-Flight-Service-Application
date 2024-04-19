CREATE USER employee_1 WITH PASSWORD 'employee_1';
GRANT ais_agent TO employee_1;
INSERT INTO ais.employees (id, firstname, lastname) VALUES (1, 'Employee', '1');

CREATE USER employee_2 WITH PASSWORD 'employee_2';
GRANT ais_sales TO employee_2;
INSERT INTO ais.employees (id, firstname, lastname) VALUES (2, 'Employee', '2');

CREATE USER employee_3 WITH PASSWORD 'employee_3';
GRANT ais_manager TO employee_3;
INSERT INTO ais.employees (id, firstname, lastname) VALUES (3, 'Employee', '3');

CREATE USER employee_4 WITH PASSWORD 'employee_4';
GRANT ais_admin, ais_manager, ais_sales, ais_agent TO employee_4;
INSERT INTO ais.employees (id, firstname, lastname) VALUES (4, 'Employee', '4');