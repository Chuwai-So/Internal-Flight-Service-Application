alter table ais.clients add birthdate DATE;
alter table ais.clients add passport_num VARCHAR(50);
alter table ais.clients add card_num VARCHAR(50);
insert into ais.clients (firstname, lastname,birthdate, passport_num) values ('Osama', 'Bin Laden', '1957-03-10', '123ABC456');
