### Requirements

- Docker
- Java 11 or higher
- Maven

### Usage

- Clone the repository

<br>

- Build the docker image with the Dockerfile in `/implementation/database`
- Run docker image with port `5432` exposed

<br>

- Install maven dependencies
- Run the Assembler module with vm option `--add-exports javafx.base/com.sun.javafx.event=org.controlsfx.controls`

### Credentials

| Roles   | Employee ID | Password |
|---------|-------------|----------|
| Agent   | `1`         | `emp1`   |
| Sales   | `2`         | `emp2`   |
| Manager | `3`         | `emp3`   |
| Admin   | `4`         | `emp4`   |
| All     | `5`         | `emp5`   |
