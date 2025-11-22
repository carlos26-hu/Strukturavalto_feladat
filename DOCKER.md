Network:

- docker network create remeknetwork

Adatbázis:

- docker run --name remekdb --network remeknetwork -e MYSQL_ROOT_PASSWORD=1234 -e MYSQL_DATABASE=remek -d -p 3307:3306 mysql:latest

Alkalmazás:

- mvn clean package

- docker build -t remekapp .

- docker run --name remekapp --network remeknetwork -p 8080:8080 -d remekapp



