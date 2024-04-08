drop type if exists discount_timeframe;

create type discount_timeframe as enum ('AFTER', 'BEFORE');

create table if not exists public.aircrafts
(
    icao  text,
    iata  text not null
    constraint aircrafts_pk
    primary key,
    model text
);

alter table public.aircrafts
    owner to postgres;

create table if not exists public.airlines
(
    name     text,
    iata     text not null
    constraint airlines_pk
    primary key,
    icao     text,
    callsign text,
    country  text
);

alter table public.airlines
    owner to postgres;

create table if not exists public.airports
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

alter table public.airports
    owner to postgres;

create table if not exists public.routes
(
    airline     text not null
    constraint routes_airlines_iata_airline_fk
    references public.airlines,
    source      text not null
    constraint routes_airports_iata_source_fk
    references public.airports,
    destination text not null
    constraint routes_airports_iata_destination_fk
    references public.airports,
    codeshare   boolean,
    equipments  text[],
    id          serial
    constraint routes_pk
    primary key,
    constraint routes_uk
    unique (airline, source, destination)
    );

alter table public.routes
    owner to postgres;

create table if not exists public.flights
(
    id    serial
    constraint flights_pk
    primary key,
    route integer                  not null
    constraint flights_routes_id_fk
    references public.routes,
    gate  text,
    start timestamp with time zone not null,
    "end" timestamp with time zone not null
);

alter table public.flights
    owner to postgres;

create table if not exists public.clients
(
    id        serial
    constraint clients_pk
    primary key,
    firstname text,
    lastname  text,
    birthdate date
);

alter table public.clients
    owner to postgres;

create table if not exists public.employees
(
    id        serial
    constraint employees_pk
    primary key,
    firstname text,
    lastname  text,
    birthdate date
);

alter table public.employees
    owner to postgres;

create table if not exists public.bookings
(
    id       serial
    constraint bookings_pk
    primary key,
    price    double precision not null,
    employee integer
    constraint bookings_employees_id_fk
    references public.employees,
    discount double precision,
    customer integer          not null
    constraint bookings_clients_id_fk
    references public.clients
);

alter table public.bookings
    owner to postgres;

create table if not exists public.booking_passengers
(
    booking   integer not null
    constraint booking_passengers_bookings_id_fk
    references public.bookings,
    passenger integer not null
    constraint booking_passengers_clients_id_fk
    references public.clients,
    constraint booking_passengers_pk
    primary key (booking, passenger)
    );

alter table public.booking_passengers
    owner to postgres;

create table if not exists public.discounts_global
(
    id         serial
    constraint discounts_global_pk
    primary key,
    percentage double precision         not null,
    "from"     timestamp with time zone not null,
    until      timestamp with time zone not null,
    employee   integer
    constraint discounts_global_employees_id_fk
    references public.employees
);

alter table public.discounts_global
    owner to postgres;

create table public.discounts_timed
(
    id        serial
        constraint discounts_timed_pk
            primary key,
    delta     integer            not null,
    timeframe discount_timeframe not null,
    employee  integer
        constraint discounts_timed_employees_id_fk
            references employees
);

alter table public.discounts_timed
    owner to postgres;

create table if not exists public.extras
(
    name  text             not null
    constraint extras_pk
    primary key,
    price double precision not null
);

alter table public.extras
    owner to postgres;

create table if not exists public.tickets
(
    id        serial
    constraint tickets_pk
    primary key,
    seat      text                  not null,
    upgraded  boolean default false not null,
    passenger integer               not null
    constraint tickets_clients_id_fk
    references public.clients,
    booking   integer               not null
    constraint tickets_bookings_id_fk
    references public.bookings,
    flight    integer               not null
    constraint tickets_flights_id_fk
    references public.flights
);

alter table public.tickets
    owner to postgres;

create table if not exists public.ticket_extras
(
    extra  text    not null
    constraint ticket_extras_extras_name_fk
    references public.extras,
    ticket integer not null
    constraint ticket_extras_tickets_id_fk
    references public.tickets,
    constraint ticket_extras_pk
    primary key (extra, ticket)
    );

alter table public.ticket_extras
    owner to postgres;