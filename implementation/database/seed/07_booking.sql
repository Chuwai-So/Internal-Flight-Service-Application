DELETE From ais.bookings where id between 1 and 9999;
DELETE FROM ais.booking_passengers where booking between 1 and 9999;
DELETE FROM ais.tickets where booking between 1 and 9999;
DELETE FROM ais.ticket_extras where ticket between 1 and 9999;




SELECT * from ais.bookings;
SELECT * from ais.employees;
SELECT * from ais.employee_roles;
SELECT * from ais.booking_passengers;
SELECT * FROM ais.clients;
SELECT * FROM ais.tickets;
SELECT * FROM ais.flights;
SELECT * FROM ais.extras;
SELECT * FROM ais.ticket_extras;


INSERT INTO ais.bookings ( id, price, employee, discount, customer, created)
VALUES (1, 500, 1, 0.0, 2, '2024-05-05 00:00:00');
INSERT INTO ais.bookings ( id, price, employee, discount, customer, created)
VALUES (2,239, 1, 0.0, 2, '2024-05-03 00:00:00');
INSERT INTO ais.bookings (id,  price, employee, discount, customer, created)
VALUES (3, 293, 1, 0.0, 2, '2024-05-01 00:00:00');


INSERT INTO ais.booking_passengers(booking, passenger)
VALUES ('1', '1');
INSERT INTO ais.booking_passengers(booking, passenger)
VALUES ('2', '2');
INSERT INTO ais.booking_passengers(booking, passenger)
VALUES ('3', '3');

INSERT INTO ais.tickets(seat, upgraded, passenger, booking, flight)
VALUES ('20C', 'false', '1', '1', '1');
INSERT INTO ais.tickets(seat, upgraded, passenger, booking, flight)
VALUES ('21C', 'false', '2', '2', '1');
INSERT INTO ais.tickets(seat, upgraded, passenger, booking, flight)
VALUES ('22C', 'false', '3', '3', '1');

insert into ais.extras (name, price)
values ('FOOD_VEGAN', '20');
insert into ais.extras (name, price)
values ('FOOD_VEGETARIAN', '20');
insert into ais.extras (name, price)
values ('FOOD_NORMAL', '20');
insert into ais.extras (name, price)
values ('LEGROOM', '20');
insert into ais.extras (name, price)
values ('LUGGAGE', '20');

insert into ais.ticket_extras (extra, ticket)
values ('FOOD_VEGAN', '1');
insert into ais.ticket_extras (extra, ticket)
values ('FOOD_VEGAN', '2');
insert into ais.ticket_extras (extra, ticket)
values ('FOOD_VEGAN', '3');

insert into ais.ticket_extras (extra, ticket)
values ('LEGROOM', '1');
insert into ais.ticket_extras (extra, ticket)
values ('LUGGAGE', '2');
insert into ais.ticket_extras (extra, ticket)
values ('FOOD_NORMAL', '3');
