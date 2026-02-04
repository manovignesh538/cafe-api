# Cafe API

A simple Spring Boot REST API to manage and display a cafe’s menu items.

## Features
- Create, view, and delete menu items
- Input validation using DTOs
- Layered architecture (Controller, Service, Repository)
- Custom exception handling for item not found
- RESTful endpoints

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- Maven
- MySQL / H2 (configurable)

## API Endpoints

| Method | Endpoint           | Description                          |
|------|--------------------|--------------------------------------|
| POST | /api/menu          | Create a new menu item               |
| GET  | /api/menu          | Get all menu items                   |
| GET  | /api/menu/{id}     | Get menu item by ID                  |
| DELETE | /api/menu/{id}   | Delete menu item by ID               |

## Sample Request (POST /api/menu)
```json
{
  "name": "Coffee",
  "description": "Hot filter coffee",
  "price": 50,
  "availableServSize": ["Small", "Medium"],
  "drinkType": "HOT",
  "calories": 120
}
