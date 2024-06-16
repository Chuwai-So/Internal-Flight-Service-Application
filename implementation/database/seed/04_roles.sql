CREATE ROLE ais_agent;
GRANT USAGE ON SCHEMA ais TO ais_agent;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA ais TO ais_agent;
GRANT SELECT ON ALL TABLES IN SCHEMA ais TO ais_agent;
GRANT INSERT, UPDATE, DELETE ON ais.bookings TO ais_agent;
GRANT INSERT, UPDATE, DELETE ON ais.booking_passengers TO ais_agent;
GRANT INSERT, UPDATE, DELETE ON ais.clients TO ais_agent;
GRANT INSERT, UPDATE, DELETE ON ais.tickets TO ais_agent;
GRANT INSERT, UPDATE, DELETE ON ais.ticket_extras TO ais_agent;

CREATE ROLE ais_sales;
GRANT USAGE ON SCHEMA ais TO ais_sales;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA ais TO ais_sales;
GRANT SELECT ON ALL TABLES IN SCHEMA ais TO ais_sales;
GRANT INSERT, UPDATE, DELETE ON ais.discounts_global TO ais_sales;
GRANT INSERT, UPDATE, DELETE ON ais.discounts_timed TO ais_sales;
GRANT INSERT, UPDATE ON ais.flight_prices TO ais_sales;

CREATE ROLE ais_manager;
GRANT USAGE ON SCHEMA ais TO ais_manager;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA ais TO ais_manager;
GRANT SELECT ON ALL TABLES IN SCHEMA ais TO ais_manager;