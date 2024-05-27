SELECT *
from ais.flight_prices;

INSERT INTO ais.flight_prices (price_per_km_e, b_class_percentage, employee)
VALUES (10.0, 20.0, 1);

SELECT  *  FROM ais.flight_prices ORDER BY created DESC