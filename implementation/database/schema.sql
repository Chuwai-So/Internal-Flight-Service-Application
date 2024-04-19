set search_path to ais;

drop schema if exists public cascade;

drop schema if exists ais cascade;

create schema if not exists ais;

drop type if exists ais.discount_timeframe;

create type ais.discount_timeframe as enum ('AFTER', 'BEFORE');

create table if not exists ais.aircrafts
(
    icao  text,
    iata  text not null
    constraint aircrafts_pk
    primary key,
    model text
);

alter table ais.aircrafts
    owner to postgres;

create table if not exists ais.airlines
(
    name     text,
    iata     text not null
    constraint airlines_pk
    primary key,
    icao     text,
    callsign text,
    country  text
);

alter table ais.airlines
    owner to postgres;

create table if not exists ais.airports
(
    name      text,
    city      text,
    country   text,
    iata      text not null
    constraint airports_pk
    primary key,
    icao      text,
    latitude  double precision,
    longitude double precision,
    altitude  integer,
    timezone  double precision
);

alter table ais.airports
    owner to postgres;

create table if not exists ais.routes
(
    airline     text not null
    constraint routes_airlines_iata_airline_fk
    references ais.airlines,
    source      text not null
    constraint routes_airports_iata_source_fk
    references ais.airports,
    destination text not null
    constraint routes_airports_iata_destination_fk
    references ais.airports,
    codeshare   boolean,
    id          serial
    constraint routes_pk
    primary key,
    constraint routes_uk
    unique (airline, source, destination)
    );

alter table ais.routes
    owner to postgres;

create table if not exists ais.flights
(
    id    serial
    constraint flights_pk
    primary key,
    route integer                  not null
    constraint flights_routes_id_fk
    references ais.routes,
    start timestamp with time zone not null,
    "end" timestamp with time zone not null,
    aircraft text                  not null
    constraint flights_aircrafts_iata_fk
    references ais.aircrafts
);

alter table ais.flights
    owner to postgres;

create table if not exists ais.clients
(
    id        serial
    constraint clients_pk
    primary key,
    firstname text,
    lastname  text
);

alter table ais.clients
    owner to postgres;

create table if not exists ais.employees
(
    id        serial
    constraint employees_pk
    primary key,
    firstname text,
    lastname  text
);

alter table ais.employees
    owner to postgres;

create table if not exists ais.bookings
(
    id       serial
    constraint bookings_pk
    primary key,
    price    double precision not null,
    employee integer
    constraint bookings_employees_id_fk
    references ais.employees,
    discount double precision,
    customer integer          not null
    constraint bookings_clients_id_fk
    references ais.clients
);

alter table ais.bookings
    owner to postgres;

create table if not exists ais.booking_passengers
(
    booking   integer not null
    constraint booking_passengers_bookings_id_fk
    references ais.bookings,
    passenger integer not null
    constraint booking_passengers_clients_id_fk
    references ais.clients,
    constraint booking_passengers_pk
    primary key (booking, passenger)
    );

alter table ais.booking_passengers
    owner to postgres;

create table if not exists ais.discounts_global
(
    id         serial
    constraint discounts_global_pk
    primary key,
    percentage double precision         not null,
    "from"     timestamp with time zone not null,
    until      timestamp with time zone not null,
    employee   integer
    constraint discounts_global_employees_id_fk
    references ais.employees
);

alter table ais.discounts_global
    owner to postgres;

create table ais.discounts_timed
(
    id        serial
        constraint discounts_timed_pk
            primary key,
    delta     integer            not null,
    timeframe ais.discount_timeframe not null,
    employee  integer
        constraint discounts_timed_employees_id_fk
            references employees
);

alter table ais.discounts_timed
    owner to postgres;

create table if not exists ais.flight_prices
(
    id            serial
    constraint    flight_prices_pk
    primary key,
    price_per_km double precision         not null,
    "from"       timestamp with time zone not null,
    until        timestamp with time zone not null,
    employee     integer
    constraint   flight_prices_employees_id_fk
    references   ais.employees
);

alter table ais.flight_prices
    owner to postgres;

create table if not exists ais.extras
(
    name  text             not null
    constraint extras_pk
    primary key,
    price double precision not null
);

alter table ais.extras
    owner to postgres;

create table if not exists ais.tickets
(
    id        serial
    constraint tickets_pk
    primary key,
    seat      text                  not null,
    upgraded  boolean default false not null,
    passenger integer               not null
    constraint tickets_clients_id_fk
    references ais.clients,
    booking   integer               not null
    constraint tickets_bookings_id_fk
    references ais.bookings,
    flight    integer               not null
    constraint tickets_flights_id_fk
    references ais.flights
);

alter table ais.tickets
    owner to postgres;

create table if not exists ais.ticket_extras
(
    extra  text    not null
    constraint ticket_extras_extras_name_fk
    references ais.extras,
    ticket integer not null
    constraint ticket_extras_tickets_id_fk
    references ais.tickets,
    constraint ticket_extras_pk
    primary key (extra, ticket)
    );

alter table ais.ticket_extras
    owner to postgres;

CREATE OR REPLACE FUNCTION ais.roles_for_user(username TEXT)
RETURNS TABLE(role TEXT) AS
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
SELECT REPLACE(LOWER(oid::regrole::text), 'ais_', '') AS role FROM roles_for_user WHERE LOWER(oid::regrole::text) != LOWER(username);
END;
$$
LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION ais.roles_for_users()
RETURNS TABLE(username TEXT, role TEXT) AS
$$
DECLARE
user_record RECORD;
BEGIN
FOR user_record IN SELECT rolname FROM pg_roles WHERE STARTS_WITH(rolname, 'employee_')
    LOOP
        RETURN QUERY
SELECT user_record.rolname::text, roles.role
FROM ais.roles_for_user(user_record.rolname) AS roles;
END LOOP;
END;
$$
LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION ais.roles_for_employee(id INT)
RETURNS TABLE(role TEXT) AS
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
SELECT REPLACE(LOWER(oid::regrole::text), 'ais_', '') AS role FROM roles_for_user WHERE LOWER(oid::regrole::text) != LOWER('employee_' || id);
END;
$$
LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION ais.roles_for_employees()
RETURNS TABLE(employee INT, role TEXT) AS
$$
DECLARE
user_record RECORD;
BEGIN
FOR user_record IN SELECT rolname FROM pg_roles WHERE STARTS_WITH(rolname, 'employee_')
    LOOP
        RETURN QUERY
SELECT REPLACE(user_record.rolname::text, 'employee_', '')::int, roles.role
FROM ais.roles_for_user(user_record.rolname) AS roles;
END LOOP;
END;
$$
LANGUAGE plpgsql;