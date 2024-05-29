INSERT INTO ais.employees (firstname, lastname)
VALUES ('Employee', '1');
ALTER USER employee_1 WITH PASSWORD 'emp1'; /* SELECT ais.assign_employee_password(1, 'employee_1'); */
INSERT INTO ais.employee_roles (employee, role)
VALUES (1, 'AGENT');

INSERT INTO ais.employees (firstname, lastname)
VALUES ('Employee', '2');
ALTER USER employee_2 WITH PASSWORD 'emp2'; /* SELECT ais.assign_employee_password(2, 'employee_2'); */
INSERT INTO ais.employee_roles (employee, role)
VALUES (2, 'SALES');

INSERT INTO ais.employees (firstname, lastname)
VALUES ('Employee', '3');
ALTER USER employee_3 WITH PASSWORD 'emp3'; /* SELECT ais.assign_employee_password(3, 'employee_3'); */
INSERT INTO ais.employee_roles (employee, role)
VALUES (3, 'MANAGER');

INSERT INTO ais.employees (firstname, lastname)
VALUES ('Employee', '4');
ALTER USER employee_4 WITH PASSWORD 'emp4'; /* SELECT ais.assign_employee_password(4, 'employee_4'); */
INSERT INTO ais.employee_roles (employee, role)
VALUES (4, 'ADMIN');

INSERT INTO ais.employees (id, firstname, lastname)
VALUES (5, 'AllAccess', 'SuperUser');
ALTER USER employee_5 WITH PASSWORD 'emp5'; /* SELECT ais.assign_employee_password(4, 'employee_4'); */
INSERT INTO ais.employee_roles (employee, role)
VALUES (5, 'ADMIN');
INSERT INTO ais.employee_roles (employee, role)
VALUES (5, 'MANAGER');
INSERT INTO ais.employee_roles (employee, role)
VALUES (5, 'SALES');
INSERT INTO ais.employee_roles (employee, role)
VALUES (5, 'AGENT');



