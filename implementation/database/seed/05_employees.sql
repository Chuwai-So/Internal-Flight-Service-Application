INSERT INTO ais.employees (firstname, lastname)
VALUES ('Employee', '1');
ALTER USER employee_1 WITH PASSWORD 'employee_1'; /* SELECT ais.assign_employee_password(1, 'employee_1'); */
INSERT INTO ais.employee_roles (employee, role)
VALUES (1, 'AGENT');

INSERT INTO ais.employees (firstname, lastname)
VALUES ('Employee', '2');
ALTER USER employee_2 WITH PASSWORD 'employee_2'; /* SELECT ais.assign_employee_password(2, 'employee_2'); */
INSERT INTO ais.employee_roles (employee, role)
VALUES (2, 'SALES');

INSERT INTO ais.employees (firstname, lastname)
VALUES ('Employee', '3');
ALTER USER employee_3 WITH PASSWORD 'employee_3'; /* SELECT ais.assign_employee_password(3, 'employee_3'); */
INSERT INTO ais.employee_roles (employee, role)
VALUES (3, 'MANAGER');

INSERT INTO ais.employees (firstname, lastname)
VALUES ('Employee', '4');
ALTER USER employee_4 WITH PASSWORD 'employee_4'; /* SELECT ais.assign_employee_password(4, 'employee_4'); */
INSERT INTO ais.employee_roles (employee, role)
VALUES (4, 'ADMIN');