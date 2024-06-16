DELETE FROM airports WHERE iata IS NULL;

ALTER TABLE airports ADD CONSTRAINT airports_pk PRIMARY KEY (iata);

DELETE FROM routes WHERE source NOT IN (SELECT iata FROM airports);

DELETE FROM routes WHERE destination NOT IN (SELECT iata FROM airports);

ALTER TABLE routes ADD CONSTRAINT routes_airports_iata_source_fk FOREIGN KEY (source) REFERENCES airports;

ALTER TABLE routes ADD CONSTRAINT routes_airports_iata_destination_fk FOREIGN KEY (destination) REFERENCES airports;

DELETE FROM airlines WHERE iata IS NULL;

DELETE FROM airlines WHERE iata IN (SELECT iata FROM airlines GROUP BY iata HAVING COUNT(*) > 1);

ALTER TABLE airlines ADD CONSTRAINT airlines_pk PRIMARY KEY (iata);

DELETE FROM routes WHERE airline NOT IN (SELECT iata FROM airlines);

ALTER TABLE routes ADD CONSTRAINT routes_airlines_iata_airline_fk FOREIGN KEY (airline) REFERENCES airlines;

ALTER TABLE routes ADD COLUMN equipments text[];

UPDATE routes SET equipments = STRING_TO_ARRAY(equipment, ' ');

ALTER TABLE routes DROP COLUMN equipment;

ALTER TABLE routes ADD CONSTRAINT routes_pk PRIMARY KEY (airline, source, destination);

DELETE FROM aircrafts WHERE iata IS NULL;

DELETE FROM aircrafts WHERE iata IN (SELECT iata FROM aircrafts GROUP BY iata HAVING COUNT(*) > 1);

ALTER TABLE aircrafts ADD CONSTRAINT aircrafts_pk PRIMARY KEY (iata);

DELETE FROM airlines WHERE iata NOT IN (SELECT airline FROM routes);

DELETE FROM airports WHERE iata NOT IN (SELECT source FROM routes UNION SELECT destination FROM routes);
