import psycopg2

connection = psycopg2.connect(host="127.0.0.1", port="5432", database="postgres", user="postgres", password="postgres")

cursor = connection.cursor()

cursor.execute("SELECT id, route, \"start\", \"end\", aircraft FROM ais.flights")

flights = cursor.fetchall()

file = open("flights.sql", "w")
file.write("INSERT INTO ais.flights (route, \"start\", \"end\", aircraft)\nVALUES ")


def format_none(value):
    if value is None:
        return "null"
    return "'" + value + "'"


index = 0
for flight in flights:
    if index == len(flights) - 1:
        file.write(f"({flight[1]}, '{flight[2]}', '{flight[3]}', {format_none(flight[4])});")
    elif index > 0 and index % 10000 == 0:
        file.write(f"({flight[1]}, '{flight[2]}', '{flight[3]}', {format_none(flight[4])});\n\nINSERT INTO ais.flights (route, \"start\", \"end\", aircraft)\nVALUES ")
    else:
        file.write(f"({flight[1]}, '{flight[2]}', '{flight[3]}', {format_none(flight[4])}),\n       ")

    index += 1
