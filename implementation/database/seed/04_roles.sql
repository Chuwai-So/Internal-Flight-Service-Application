ALTER USER postgres WITH SUPERUSER;

CREATE ROLE ais_agent;
GRANT SELECT ON ALL TABLES IN SCHEMA ais TO ais_agent;
GRANT INSERT, UPDATE ON ais.bookings TO ais_agent;
GRANT INSERT, UPDATE ON ais.booking_passengers TO ais_agent;
GRANT INSERT, UPDATE ON ais.clients TO ais_agent;
GRANT INSERT, UPDATE ON ais.tickets TO ais_agent;
GRANT INSERT, UPDATE ON ais.ticket_extras TO ais_agent;

CREATE ROLE ais_sales;
GRANT SELECT ON ALL TABLES IN SCHEMA ais TO ais_sales;
GRANT INSERT, UPDATE ON ais.discounts_global TO ais_sales;
GRANT INSERT, UPDATE, DELETE ON ais.discounts_timed TO ais_sales;
GRANT INSERT, UPDATE ON ais.flight_prices TO ais_sales;

CREATE ROLE ais_manager;
GRANT SELECT ON ALL TABLES IN SCHEMA ais TO ais_manager;

CREATE ROLE ais_admin WITH SUPERUSER;
GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA ais TO ais_admin;