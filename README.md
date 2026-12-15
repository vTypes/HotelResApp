# Hotel Reservation Application: Core Java CLI Booking System

[![CI](https://github.com/vTypes/HotelResApp/actions/workflows/ci.yml/badge.svg)](https://github.com/vTypes/HotelResApp/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)
![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)

A command-line hotel booking system written in plain Java with no frameworks. **Guests** can
create an account, search for rooms by date, book them and review their reservations.
**Administrators** can manage rooms, view every customer and reservation, and load sample data.

> Project 1 of the **Cognizant Java Full Stack Developer Nanodegree** (Udacity).
> See [Credentials](#credentials).

---

## Table of contents

- [Architecture](#architecture)
- [Tech stack](#tech-stack)
- [Features](#features)
- [Getting started](#getting-started)
- [Usage](#usage)
- [Testing](#testing)
- [Project structure](#project-structure)
- [What I built](#what-i-built)
- [Credentials](#credentials)
- [License](#license)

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

| Layer | Package | Responsibility |
|---|---|---|
| Entry point | `hotelRes` | `MainApp` runs the main and admin menus and reads console input |
| Services | `service` | `CustomerService` and `ReservationService` hold all data in memory and apply booking rules |
| Models | `model` | `Customer`, `IRoom`, `Room`, `FreeRoom`, `RoomType`, `Reservation` |
| Resources and menus | `Resources`, `UI` | A menu and resource-layer version of the same flows that separates console input from business logic |

All data lives in memory, so nothing is saved after the program exits. A booking is refused
when its dates overlap an existing reservation for the same room.

## Tech stack

- **Language:** Java 17 (standard library only)
- **Collections:** `HashMap`, `HashSet`, `ArrayList`
- **Dates:** `SimpleDateFormat`, `Calendar`
- **Validation:** `java.util.regex` email check
- **Build and CI:** Maven, GitHub Actions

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

### Java concepts demonstrated

| Concept | Where |
|---|---|
| Interfaces and polymorphism | `IRoom` implemented by `Room`; `FreeRoom` extends `Room` |
| Inheritance and method overriding | `FreeRoom` overrides `toString()` |
| Enums | `RoomType` (`SINGLE`, `DOUBLE`) |
| Encapsulation and immutability | `final` fields with getters in `Customer`, `Room`, `Reservation` |
| Singleton pattern | `CustomerService` and `ReservationService` |
| Collections | `HashMap` lookups for customers and rooms, `HashSet` for reservations |
| Exception handling and validation | `IllegalArgumentException` for bad emails, `ParseException` for bad dates |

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

### Demo walkthrough

1. Choose **4. Admin**, then **5. Populate with Test Data**, then **6** to go back.
2. Choose **3. Create an Account** and enter a name and an email such as `jane@example.com`.
3. Choose **1. Find and reserve a room**, enter dates in `MM/dd/yyyy` format, answer `y`,
   enter your email and pick room `101`.
4. Choose **2. See my reservations** to confirm the booking:

```
Reservation:
Customer: Jane Doe
Room: 101 - SINGLE
Price: $100.0 per night
Check-in Date: Sun Jan 10 15:00:00 UTC 2027
Check-out Date: Tue Jan 12 11:00:00 UTC 2027
```

## Testing

| Check | How |
|---|---|
| Build | `mvn clean verify` compiles and packages the app. CI runs it on JDK 17 for every push and pull request in [GitHub Actions](.github/workflows/ci.yml) |
| Customer validation | `hotelRes.Driver` creates a valid customer and an invalid one and prints the results: `java -cp out hotelRes.Driver` |
| End to end | The demo walkthrough above |

## Project structure

```
HotelResApp/
├── pom.xml          # Maven build; packages a runnable JAR (main class hotelRes.MainApp)
└── src/
    ├── hotelRes/    # MainApp (entry point) and Driver (manual checks for Customer validation)
    ├── model/       # Customer, IRoom, Room, FreeRoom, RoomType, Reservation
    ├── service/     # CustomerService, ReservationService (singletons, in-memory storage)
    ├── Resources/   # HotelResResource, AdminResource: API layer between menus and services
    └── UI/          # MainMenu, AdminMenu
```

## What I built

Udacity provided the requirements. I designed and wrote the application:

- Modelled customers, rooms and reservations with an `IRoom` interface, a `FreeRoom` subclass and a `RoomType` enum
- Built singleton services that store data in collections and block overlapping bookings
- Wrote the guest and admin console menus, including the "search again later" option when nothing is free
- Added input validation for emails and dates
- Refactored the flows into separate `UI` and `Resources` layers

## Credentials

Built as part of the **Cognizant Java Full Stack Developer Nanodegree** from Udacity,
completed October 2024.
[Verify the certificate](https://www.udacity.com/certificate/e/cf77540a-69f0-11ef-aded-970daf20341a).

Related projects from the same program:

- [WebCrawler](https://github.com/vTypes/WebCrawler): concurrency, ForkJoinPool, reflection and dynamic proxies
- [VehiclesAPI](https://github.com/vTypes/VehiclesAPI): Spring Boot microservices with Eureka

## License

[MIT](LICENSE)
