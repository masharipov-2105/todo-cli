# Console Todo App

A CLI todo application built with Java 25 and Maven. Started as an in-memory prototype, now backed by PostgreSQL via Hibernate ORM.

## Demo

![Demo](images/demo.png)

## Tech Stack

- Java 25
- Maven 3.8.7
- Hibernate ORM 7.4.17
- PostgreSQL 15.19
- JUnit 5

## Architecture

Layered architecture:

```
controller  →  service  →  repository  →  database
```

- `controller` — CLI input parsing, command dispatching, exception handling
- `service` — business logic, validation, DTO ↔ entity mapping
- `repository` — data access (interface + implementations)
- `domain` — `Task` entity
- `dto` — data transfer objects between layers
- `exception` — domain exception hierarchy
- `util` — `HibernateUtil` (SessionFactory)

Repository and Service are split into interface and implementation, always accessed through the interface. Two repository implementations exist: `InMemoryTaskRepositoryImpl` (HashMap) and `HibernateTaskRepository` (PostgreSQL).

## Commands

![Commands](images/commands.png)

| Command | Description |
|---|---|
| `create` | Create a new task (interactive: title, description) |
| `list all` | List all tasks |
| `list done` | List completed tasks |
| `list undone` | List not completed tasks |
| `find id <n>` | Find task by ID |
| `find title <title>` | Find task by title |
| `status <id> done` | Mark task as done |
| `status <id> undone` | Mark task as undone |
| `update` | Update task title/description (interactive) |
| `delete <id>` | Delete task by ID |
| `help` | Show available commands |
| `exit` | Exit the application |

## Validation

![Validation](images/validation.png)

- Syntactic validation (required fields, types) — in the controller
- Logical validation (length limits, positivity) — in the service
- Uniqueness (title) — in the service via `findByTitle`

## Exceptions

`TodoException` is the base for all domain exceptions:

- `TaskNotFoundException`
- `DuplicateTaskException`
- `ValidationException`
- `CommandNotFoundException`
- `ServiceUnavailableException`

Repository translates technical exceptions into domain exceptions. Service throws business exceptions. Controller catches all domain exceptions and prints user-friendly messages.

## Database

PostgreSQL database `todo_db`, table `tasks` created automatically by Hibernate (`hibernate.hbm2ddl.auto=update`).

`src/main/resources/hibernate.properties`:

```properties
jakarta.persistence.jdbc.url=jdbc:postgresql://localhost:5432/todo_db
jakarta.persistence.jdbc.user=your_user
jakarta.persistence.jdbc.password=your_password

hibernate.hbm2ddl.auto=update
```

Replace `your_user` and `your_password` with your PostgreSQL credentials.

## Running

```bash
mvn compile
mvn exec:java
```

## Testing

```bash
mvn test
```

## Project Structure

```
src/main/java/com/masharipov2105/todo/
├── App.java
├── controller/
│   ├── TaskController.java
│   └── CommandHandler.java
├── service/
│   ├── TaskService.java
│   └── TaskServiceImpl.java
├── repository/
│   ├── TaskRepository.java
│   ├── InMemoryTaskRepositoryImpl.java
│   └── HibernateTaskRepository.java
├── domain/
│   └── Task.java
├── dto/
│   ├── CreateTaskRequest.java
│   ├── UpdateTaskRequest.java
│   └── TaskResponse.java
├── exception/
│   └── ...
└── util/
    └── HibernateUtil.java
```
