FROM postgres:latest
COPY ./schema.sql /docker-entrypoint-initdb.d/0-schema.sql
COPY ./seed/*.sql /docker-entrypoint-initdb.d/
EXPOSE 5432
ENV POSTGRES_DB=postgres
ENV POSTGRES_USER=postgres
ENV POSTGRES_PASSWORD=postgres
CMD ["postgres"]