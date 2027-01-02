# DIYForge – DIY Project & Makerspace Management Platform

**Java Full-Stack** application built with **Spring Boot 3 + Thymeleaf**.

## Features

- Session-based login (admin / maker roles)
- Dashboard with live stats
- Projects CRUD (create, edit, delete, search, filter)
- Tools library with checkout / return / maintenance
- Materials inventory with restock
- Workshops listing with filters
- Members directory
- Reports summary
- Clean, stable UI (no blinking / layout thrashing)
- Fully working navigation and form buttons (server-side)

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Web + Thymeleaf
- In-memory data service (no DB required for demo)
- Plain CSS (no heavy animation that causes blink)

## How to Run

### Prerequisites
- JDK 17+
- Maven 3.8+

### Steps

```bash
cd DIYForge-Java
mvn spring-boot:run
```

Then open: **http://localhost:8080**

### Login

| User  | Password  | Role  |
|-------|-----------|-------|
| admin | admin123  | Admin |
| maker | maker123  | Maker |

## Project Structure

```
src/main/java/com/diyforge/
  DiyForgeApplication.java
  controller/PageController.java
  model/          (Project, Tool, Material, Workshop, Member)
  service/DataService.java   (in-memory seed + CRUD)
src/main/resources/
  templates/      (Thymeleaf HTML pages)
  static/css/     (stable CSS)
  application.properties
```

## Notes

- Data is in-memory and resets on restart.
- All buttons and navigation are form posts / GET links — no broken JS routing.
- CSS avoids continuous transitions on layout elements to prevent blinking.

## DIYForge Feature Module 23 - Add project carbon estimation

- **Module:** `feature-modules/diyforge30b/ProjectCarbonEstimator.java`
- **Purpose:** Store estimated carbon impact associated with project materials and activities.
- **Required fields:** projectId, materialCategory, estimatedEmission, unit, calculationDate
- **Language:** Java
- **Exports:** `createRecord`, `validateRecord`, `calculatePercentage`, and feature metadata accessors.

This standalone module is prepared for integration with the relevant DIYForge workflow.
