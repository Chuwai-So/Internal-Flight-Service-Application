alter table ais.clients add birthdate DATE;
alter table ais.clients add passportnum VARCHAR(50) unique;
alter table ais.clients add cardnum VARCHAR(50);
insert into ais.clients (firstname, lastname,birthdate, passportnum) values ('Osama', 'Bin Laden', '1957-03-10', '123ABC456');
insert into ais.clients (firstname, lastname, birthdate, cardnum) values ('Mohamed', 'Atta', '1968-09-1', '5555 5555 5555 4444');
insert into ais.clients (firstname, lastname,birthdate, passportnum, cardnum) values ('Marwan', 'al-Shehhi', '1978-05-09', '124ABC456', '4343 3434 4343 3434');
