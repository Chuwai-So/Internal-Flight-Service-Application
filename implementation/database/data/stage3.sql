CREATE INDEX ON ais.flights (route);
CREATE INDEX ON ais.routes (id);
DELETE FROM ais.routes WHERE NOT EXISTS (SELECT 1 FROM ais.flights WHERE route = ais.routes.id);

DELETE FROM ais.airports WHERE NOT EXISTS (SELECT 1 FROM ais.routes WHERE source = ais.airports.iata OR destination = ais.airports.iata);

DELETE FROM ais.airlines WHERE NOT EXISTS (SELECT 1 FROM ais.routes WHERE airline = ais.airlines.iata);

CREATE INDEX ON ais.flights (aircraft);
DELETE FROM ais.aircrafts WHERE NOT EXISTS (SELECT 1 FROM ais.flights WHERE aircraft = ais.aircrafts.iata);

/* regenerate flights with new ids and remove equipments */