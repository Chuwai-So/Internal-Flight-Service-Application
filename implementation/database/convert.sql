/* airlines */

DELETE FROM airlines WHERE active = 'N';

/* WHERE country = upper(country); */

UPDATE airlines SET callsign = null WHERE callsign = ' ';

UPDATE airlines SET callsign = upper(callsign);

DELETE FROM airlines WHERE callsign = '\N';

UPDATE airlines SET icao = null WHERE icao = '\N';

UPDATE airlines SET iata = null WHERE iata = '\N';

UPDATE airlines SET callsign = null WHERE callsign = ' S.A.';

UPDATE airlines SET callsign = null WHERE callsign = ' INC.';

UPDATE airlines SET callsign = trim(callsign);

UPDATE airlines SET callsign = null WHERE callsign = '';

UPDATE airlines SET country = null WHERE country = '';

UPDATE airlines SET name = replace(name, '\\', '');

UPDATE airlines SET iata = null WHERE iata ~ '^(?![a-zA-Z0-9]+$).*';

UPDATE airlines SET icao = null WHERE icao ~ '^(?![a-zA-Z0-9]+$).*';

UPDATE airlines SET callsign = regexp_replace(callsign, '[^a-zA-Z0-9 -]', ' ', 'g');

UPDATE airlines SET callsign = regexp_replace(callsign, ' {2,}', ' ', 'g');

UPDATE airlines SET callsign = trim(callsign);

UPDATE airlines SET name = replace(name, '( ', '(');

UPDATE airlines SET name = replace(name, ' )', ')');

/* SELECT DISTINCT country FROM airlines; */

/* SELECT DISTINCT callsign FROM airlines; */

/* SELECT DISTINCT name FROM airlines; */




/* airports */

UPDATE airports SET iata = null WHERE iata = '\N';

UPDATE airports SET icao = null WHERE icao = '\N';




/* aircrafts */ 

UPDATE aircrafts SET iata = null WHERE length(iata) != 3;

UPDATE aircrafts SET model = replace(model, ' ', ' ');




/* routes */

DELETE FROM routes WHERE stops != 0;

UPDATE routes SET codeshare = false where codeshare is null;