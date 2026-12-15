# Hotel Reservation Application

[![CI](https://github.com/vTypes/HotelResApp/actions/workflows/ci.yml/badge.svg)](https://github.com/vTypes/HotelResApp/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)
![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)

A command-line hotel booking system written in plain Java. Guests can create an account,
search for rooms by date, book them, and review their reservations. Administrators can manage
rooms, view every customer and reservation, and load sample data.

> Project 1 of the **Cognizant Java Full Stack Developer Nanodegree** (Udacity).
> See [Credentials](#credentials).

---

## Table of contents

- [Features](#features)
- [Java concepts demonstrated](#java-concepts-demonstrated)
- [Architecture](#architecture)
- [Getting started](#getting-started)
- [Usage](#usage)
- [Project structure](#project-structure)
- [Credentials](#credentials)
- [License](#license)

## Features

**Guests**

- Create an account (email format is validated with a regular expression)
- Find available rooms for a check-in and check-out date
- When nothing is free, search again a chosen number of days later
- Book paid or free rooms and see all of their reservations

**Administrators**

- View all customers, rooms and reservations
- Add single or double rooms, priced or free
- Populate the system with test data for a quick demo

## Java concepts demonstrated

| Concept | Where |
|---|---|
| Interfaces and polymorphism | `IRoom` implemented by `Room`; `FreeRoom` extends `Room` |
| Inheritance and method overriding | `FreeRoom` overrides `toString()` |
| Enums | `RoomType` (`SINGLE`, `DOUBLE`) |
| Encapsulation and immutability | `final` fields with getters in `Customer`, `Room`, `Reservation` |
| Singleton pattern | `CustomerService` and `ReservationService` |
| Collections | `HashMap` lookups for customers and rooms, `HashSet` for reservations |
| Exception handling and validation | `IllegalArgumentException` for bad emails, `ParseException` for bad dates |
| Date handling | `SimpleDateFormat` and `Calendar` for date ranges and the "search later" option |

## Architecture

```mermaid
flowchart TD
    cli["hotelRes.MainApp<br/>console menus"] --> svc
    subgraph svc [service layer]
        cs[CustomerService<br/>singleton]
        rs[ReservationService<br/>singleton]
    end
    cs --> models
    rs --> models
    subgraph models [model layer]
        Customer
        IRoom --> Room --> FreeRoom
        Reservation
        RoomType
    end
```

`MainApp` is the entry point. It runs the main and admin menus and calls the service layer.
The services keep all data in memory, so nothing is saved after the program exits.
The `UI/` and `Resources/` packages hold a menu and resource-layer version of the same flows,
which separates console input from business logic.

## Getting started

### Prerequisites

- JDK 17 or newer
- Maven 3.6+ (optional: you can also compile with `javac` or open the folder in IntelliJ IDEA)

### Build and run with Maven

```bash
git clone https://github.com/vTypes/HotelResApp.git
cd HotelResApp
mvn clean package
java -jar target/hotel-reservation-app.jar
```

### Or compile with the JDK only

```bash
javac -d out $(find src -name "*.java")
java -cp out hotelRes.MainApp
```

## Usage

```
Welcome to the Hotel Reservation Application
--------------------------------------------------
1. Find and reserve a room
2. See my reservations
3. Create an Account
4. Admin
5. Exit
--------------------------------------------------
```

A quick demo:

1. Choose **4. Admin**, then **5. Populate with Test Data**, then **6** to go back.
2. Choose **3. Create an Account** and enter a name and an email such as `jane@example.com`.
3. Choose **1. Find and reserve a room** and enter dates in `MM/dd/yyyy` format.
4. Choose **2. See my reservations** to confirm the booking.

## Project structure

```
src/
├── hotelRes/       # MainApp (entry point) and Driver (manual checks for Customer validation)
├── model/          # Customer, IRoom, Room, FreeRoom, RoomType, Reservation
├── service/        # CustomerService, ReservationService (singletons, in-memory storage)
├── Resources/      # HotelResResource, AdminResource: API layer between menus and services
└── UI/             # MainMenu, AdminMenu
```

## Credentials

Built as part of the **Cognizant Java Full Stack Developer Nanodegree** from Udacity,
completed October 2024.
[Verify the certificate](https://www.udacity.com/certificate/e/cf77540a-69f0-11ef-aded-970daf20341a).

Related projects from the same program:

- [WebCrawler](https://github.com/vTypes/WebCrawler): concurrency, ForkJoinPool, reflection and dynamic proxies
- [VehiclesAPI](https://github.com/vTypes/VehiclesAPI): Spring Boot microservices with Eureka

## License

[MIT](LICENSE)
