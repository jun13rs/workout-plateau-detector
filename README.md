# Workout Plateau Detector

Log your lifts and find out when you've stopped getting stronger.
A Java Spring Boot backend stores workouts in a SQL database, tracks your
estimated one-rep max over time, and flags lifts that have plateaued.
A Python AI coach will suggest what to change when you get stuck.

## Progress
- [x] Spring Boot project set up (Java 21, Maven)
- [ ] Workout table in SQL + log workouts through a REST API
- [ ] Plateau detection (estimated 1RM trend per exercise)
- [ ] Simple web page to log workouts and see progress
- [ ] AI coach in Python

## Run it
```
.\mvnw spring-boot:run
```
Runs at http://localhost:8080

## Tech
Java · Spring Boot · SQL (H2) · Python