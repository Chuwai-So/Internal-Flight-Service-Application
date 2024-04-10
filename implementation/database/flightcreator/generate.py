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
    a = sin(distance_lat / 2)**2 + cos(lat1) * cos(lat2) * sin(distance_lon / 2)**2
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


connection = psycopg2.connect(host="127.0.0.1", port="5432", database="postgres", user="postgres", password="postgres")

cursor = connection.cursor()

cursor.execute("SELECT id, airline, source, destination FROM ais.routes")
routes = cursor.fetchall()

cursor.execute("SELECT iata, latitude, longitude FROM ais.airports")
airports = cursor.fetchall()


def airport_find(iata):
    for airport in airports:
        if airport[0] == iata:
            return airport



for route in routes:
    source = airport_find(route[2])
    destination = airport_find(route[3])
    distance = haversine(source[1], source[2], destination[1], destination[2])

    duration = distance / (speed_range_min + randrange(speed_range_max - speed_range_min)) * 60
    flights_per_day = flights_per_day_min + randrange(flights_per_day_max - flights_per_day_min)

    aircraft = "TODO"

    for day in range(range_day_start, range_day_end):
        for flight in range(int(flights_per_day)):
            minute = randrange(1440)

            date_start = datetime.datetime(range_year, range_month, day, minute // 60, minute % 60)
            date_end = date_start + datetime.timedelta(minutes=duration)

            cursor.execute("INSERT INTO ais.flights (route, \"start\", \"end\") VALUES (%s, %s, %s)", (route[0], date_start.isoformat(), date_end.isoformat()))

