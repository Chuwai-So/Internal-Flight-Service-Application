CREATE OR REPLACE FUNCTION ais.roles_for_user(username TEXT)
RETURNS TABLE(rolename TEXT) AS
$$
BEGIN
RETURN QUERY
    WITH RECURSIVE roles_for_user AS (
        SELECT oid FROM pg_roles WHERE rolname = username

        UNION ALL

        SELECT pg_auth_members.roleid
        FROM   roles_for_user
        JOIN   pg_auth_members ON pg_auth_members.member = roles_for_user.oid
    )
SELECT REPLACE(LOWER(oid::regrole::text), 'ais_', '') AS rolename FROM roles_for_user WHERE LOWER(oid::regrole::text) != LOWER(username);
END;
$$
LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION ais.roles_for_users()
RETURNS TABLE(username TEXT, rolename TEXT) AS
$$
DECLARE
user_record RECORD;
BEGIN
FOR user_record IN SELECT rolname FROM pg_roles WHERE STARTS_WITH(rolname, 'employee_')
    LOOP
        RETURN QUERY
        SELECT user_record.rolname::text, roles.rolename
        FROM ais.roles_for_user(user_record.rolname) AS roles;
    END LOOP;
END;
$$
LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION ais.roles_for_employee(id INT)
RETURNS TABLE(rolename TEXT) AS
$$
BEGIN
RETURN QUERY
    WITH RECURSIVE roles_for_user AS (
        SELECT oid FROM pg_roles WHERE rolname = 'employee_' || id

        UNION ALL

        SELECT pg_auth_members.roleid
        FROM   roles_for_user
        JOIN   pg_auth_members ON pg_auth_members.member = roles_for_user.oid
    )
SELECT REPLACE(LOWER(oid::regrole::text), 'ais_', '') AS rolename FROM roles_for_user WHERE LOWER(oid::regrole::text) != LOWER(username);
END;
$$
LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION ais.roles_for_users()
RETURNS TABLE(employee INT, rolename TEXT) AS
$$
DECLARE
user_record RECORD;
BEGIN
FOR user_record IN SELECT rolname FROM pg_roles WHERE STARTS_WITH(rolname, 'employee_')
    LOOP
        RETURN QUERY
SELECT REPLACE(user_record.rolname::text, 'employee_', '')::int, roles.rolename
FROM ais.roles_for_user(user_record.rolname) AS roles;
END LOOP;
END;
$$
LANGUAGE plpgsql;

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