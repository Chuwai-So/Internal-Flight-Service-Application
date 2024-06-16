import psycopg2
from math import radians, sin, cos, sqrt, atan2
from random import randrange
import datetime


def haversine(lat1, lon1, lat2, lon2):
    # Convert latitude and longitude from degrees to radians
    lat1 = radians(lat1)
    lon1 = radians(lon1)
    lat2 = radians(lat2)
    lon2 = radians(lon2)

    # Haversine formula
    distance_lon = lon2 - lon1
    distance_lat = lat2 - lat1
    a = sin(distance_lat / 2) ** 2 + cos(lat1) * cos(lat2) * sin(distance_lon / 2) ** 2
    c = 2 * atan2(sqrt(a), sqrt(1 - a))
    distance = 6371 * c
    return distance


range_year = 2024
range_month = 6
range_day_start = 1
range_day_end = 30

speed_range_min = 800
speed_range_max = 926

flights_per_day_min = 2
flights_per_day_max = 8

flight_extra_time_delta = 35
flight_extra_distance_factor = 1.1

connection = psycopg2.connect(host="127.0.0.1", port="5432", database="postgres", user="postgres", password="postgres")

cursor = connection.cursor()

cursor.execute("SELECT iata FROM ais.aircrafts")
aircrafts = cursor.fetchall()

cursor.execute("SELECT id, airline, source, destination, equipments FROM ais.routes")
routes = cursor.fetchall()
routes_length = str(len(routes))
routes_last = routes[-1][0]

cursor.execute("SELECT iata, latitude, longitude FROM ais.airports")
airports = cursor.fetchall()


def airport_find(iata):
    for airport in airports:
        if airport[0] == iata:
            return airport


connection.close()

file = open("flights.sql", "w")
file.write("INSERT INTO ais.flights (route, \"start\", \"end\", aircraft)\nVALUES ")


# @exclude-aircraft-null
# def format_none(value):
#     if value is None:
#         return "null"
#     return "'" + value + "'"


index = 0
for route in routes:
    source = airport_find(route[2])
    destination = airport_find(route[3])
    distance = haversine(source[1], source[2], destination[1], destination[2])

    flight_aircrafts = []
    if route[4] is not None and len(route[4]) > 0:
        for equipment in route[4]:
            for aircraft in aircrafts:
                if equipment == aircraft[0]:
                    flight_aircrafts.append(aircraft[0])
                    break

    for day in range(range_day_start, range_day_end + 1):
        flights_per_day = flights_per_day_min + randrange(flights_per_day_max - flights_per_day_min + 1)

        for flight in range(1, flights_per_day + 1):
            minute = randrange(0, 1440)

            duration = (distance * flight_extra_distance_factor) / (speed_range_min + randrange(speed_range_max - speed_range_min + 1)) * 60
            date_start = datetime.datetime(year=range_year, month=range_month, day=day, hour=minute // 60,
                                           minute=minute % 60)
            date_end = date_start + datetime.timedelta(minutes=(int(duration) + flight_extra_time_delta))

            flight_aircraft = None

            # @exclude-aircraft-null
            # if len(flight_aircrafts) > 0:
            #     if len(flight_aircrafts) == 1:
            #         flight_aircraft = flight_aircrafts[0]
            #     else:
            #         flight_aircraft = flight_aircrafts[randrange(0, len(flight_aircrafts))]

            if flight_aircrafts is None or len(flight_aircrafts) == 0:
                continue

            if len(flight_aircrafts) == 1:
                flight_aircraft = flight_aircrafts[0]
            else:
                flight_aircraft = flight_aircrafts[randrange(0, len(flight_aircrafts))]

            file.write(f"({route[0]}, '{date_start.isoformat()}', '{date_end.isoformat()}', '{flight_aircraft}')")
            # @exclude-aircraft-null
            # file.write(f"({route[0]}, '{date_start.isoformat()}', '{date_end.isoformat()}', {format_none(flight_aircraft)})")

            if routes_last == route[0] and day == range_day_end and flight == flights_per_day:
                file.write(";\n")
            elif index > 0 and index % 10000 == 0:
                file.write(";\n\nINSERT INTO ais.flights (route, \"start\", \"end\", aircraft)\nVALUES ")
            else:
                file.write(",\n       ")

            index += 1

    print("Route ", str(route[0]) + " / " + routes_length + " generated")
