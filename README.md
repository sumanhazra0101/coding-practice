# coding-practice

## Set up
docker run -d -p 8080:8080 --rm sumanhazra24/spring-basic-application

## API's

get:

curl --location --request GET 'http://localhost:8080/suman' \
--header 'Content-Type: application/json' \
--data '
'

post:

curl --location 'http://localhost:8080/details' \
--header 'Content-Type: application/json' \
--data '{
    "name": "suman",
    "age" : 26
}
'