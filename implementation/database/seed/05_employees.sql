CREATE ROLE employee_1 WITH PASSWORD 'employee_1';
GRANT ais_agent TO employee_1;
INSERT INTO employees (id, firstname, lastname, birthdate) VALUES (1, 'Employee', '1', '1960-01-01');

CREATE ROLE employee_2 WITH PASSWORD 'employee_2';
GRANT ais_sales TO employee_2;
INSERT INTO employees (id, firstname, lastname, birthdate) VALUES (2, 'Employee', '2', '1970-01-01');

CREATE ROLE employee_3 WITH PASSWORD 'employee_3';
GRANT ais_manager TO employee_3;
INSERT INTO employees (id, firstname, lastname, birthdate) VALUES (3, 'Employee', '3', '1980-01-01');

CREATE ROLE employee_4 WITH PASSWORD 'employee_4';
GRANT ais_admin TO employee_4;
INSERT INTO employees (id, firstname, lastname, birthdate) VALUES (4, 'Employee', '4', '1990-01-01');