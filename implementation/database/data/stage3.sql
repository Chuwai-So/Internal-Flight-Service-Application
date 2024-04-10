DELETE FROM ais.routes WHERE NOT EXISTS (SELECT FROM ais.flights_data_3 WHERE source = from_airport_code AND destination = dest_airport_code);

DELETE FROM ais.airports WHERE NOT EXISTS (SELECT FROM ais.flights_data_3 WHERE from_airport_code = iata OR dest_airport_code = iata);

DELETE FROM ais.routes WHERE NOT EXISTS (SELECT FROM ais.flights_data_3 WHERE source = from_airport_code AND destination = dest_airport_code AND routes.airline = airline_number);

DELETE FROM ais.airlines WHERE iata NOT IN (SELECT airline_number FROM ais.flights_data_3);

###

DELETE FROM ais.airlines WHERE iata NOT IN (SELECT airline_number FROM ais.flights_data_3);

INSERT INTO ais.flights (route, "start", "end")
SELECT (SELECT id FROM ais.routes WHERE source = from_airport_code AND destination = dest_airport_code AND airline_number = airline), to_timestamp(departure_time, 'YYYY-MM-DD HH24:MI:SS'), to_timestamp(arrival_time, 'YYYY-MM-DD HH24:MI:SS')
FROM ais.flights_data_3 WHERE stops = 0;