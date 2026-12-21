# Project Hibernate
A web application demonstrating domain-driven persistence and business workflows (customer registration, new film
release, movie rental, and return) built on the modernized MySQL Sakila database with pure Hibernate 6, Liquibase,
and Apache Tomcat 10.

### Tech Stack:
* **Language:** Java 21
* **Application Server:** Apache Tomcat 10
* **Database:** MySQL 26
* **ORM & Migrations:** Hibernate 6, Liquibase
* **Build & Containerization:** Maven, Docker, Docker Compose
* **Mapping & Utilities:** MapStruct, Lombok, Log4j2

## Build and Run Options
### Option 1: Docker Compose (Recommended)
This is the primary method. It automatically builds the application image and starts both the database
and web application containers.

#### Prerequisites:
* **Docker Engine** `23.0+` (with `buildx`) or **Docker Desktop** `4.17+`
* **Docker Compose** `v2`
* Ports `8080` and `3306` available on your host machine

#### Steps to Run:
1. Clone the repository and navigate to the project root directory.
2. Build and start the containers:

   ```bash
   docker compose up -d --build
   ```
3. Once started, access the application in your browser at: `http://localhost:8080`

---

### Option 2: Local Run (Maven + Tomcat / IDE)
Suitable for local development and debugging when running the application locally alongside a standalone
database container.

#### Prerequisites:
* **JDK 21**
* **Docker**
* **Apache Maven**
* **Apache Tomcat 10** (installed locally or configured in your IDE)
* Ports `8080` and `3306` available on your host machine

#### Steps to Run:
1. **Start MySQL:** By default, the application connects to `localhost:3306` using database `movie`,
   username `root`, and password `root`. Run a container with matching parameters:

   ```bash
   docker run -d \
     --name project_hibernate_mysql \
     -p 3306:3306 \
     -v project_hibernate_data:/var/lib/mysql \
     -e MYSQL_DATABASE=movie \
     -e MYSQL_ROOT_PASSWORD=root \
     mysql:26
   ```
   *(Optional.)* If you use a different port or credentials, override the defaults via environment variables:
   `DB_URL`, `DB_USER`, and `DB_PASSWORD`.

2. **Build and Deploy:**
  * **Via IDE:** Configure a Run Configuration for your local Tomcat 10 instance (add the environment variables
    above if using custom DB settings) and start the project.
  * **Via Maven:** Package the `.war` archive with `mvn clean package`, copy it from `target/` to your local
    Tomcat's `webapps/` directory, and start the server.

3. Once deployed, access the application in your browser at: `http://localhost:8080`


## Database Schema Refactoring
To ensure clean, type-safe, and idiomatic mapping with **JPA / Hibernate 6** (avoiding custom `AttributeConverter`
workarounds, dialect-specific `columnDefinition` overrides, and `ddl-auto=validate` mismatches), the original MySQL
Sakila schema has been modernized with the following changes:

### 1. Standardized Numeric & Key Types
* **Primary & Foreign Keys (`*._id`) → `BIGINT` (signed):**

  Replaced mixed `TINYINT`, `SMALLINT`, `MEDIUMINT`, and `UNSIGNED` integer keys with a uniform `BIGINT` type.
  Since Java lacks unsigned primitives, this prevents potential overflow issues and maps all entity identifiers
  consistently to `java.lang.Long`.

* **Numeric Attributes (`release_year`, `rental_duration`, `length`) → `INT` (signed):**

  Replaced `UNSIGNED` integers and MySQL-specific `YEAR` with standard `INT` to map directly to `java.lang.Integer`
  without JDBC driver quirks (e.g., `yearIsDateType=false`).

### 2. Replacement of MySQL-Specific Data Types
* **`film.rating` (`ENUM` → `VARCHAR(10)`):**

  Replaced MySQL `ENUM` with `VARCHAR(10)` and normalized hyphenated values in the seed data (`PG-13` → `PG_13`,
  `NC-17` → `NC_17`) to simplify schema evolution and enable direct `@Enumerated(EnumType.STRING)` mapping without
  custom converters.

* **`film.special_features` (`SET` → `JSON`):**

  Replaced MySQL comma-separated `SET` with a native `JSON` array. Hibernate 6 supports JSON natively via
  `@JdbcTypeCode(SqlTypes.JSON)`, allowing direct mapping to `Set<String>` or `List<String>`.

* **`language.name` (`CHAR(20)` → `VARCHAR(20)`):**

  Converted fixed-length `CHAR` to `VARCHAR` to align with Hibernate's default string mapping expectations
  during schema validation.

### 3. Join Tables & Redundancy Cleanup
* **Removed `last_update` from `film_actor` and `film_category`:**

  Stripped the audit timestamp from pure join tables so they can be mapped cleanly as standard `@ManyToMany`
  associations without introducing boilerplate intermediate entities.

* **Removed `film_text` table:**

  Dropped the redundant `film_text` table and moved its `FULLTEXT` index (`idx_title_description`) directly
  onto `film (title, description)`. Modern MySQL `InnoDB` engines natively support full-text indexing, eliminating
  the need for duplicate data and sync triggers.

### 4. Circular Dependency Resolution
* **`staff.store_id` → Nullable (`BIGINT NULL`):**

  Relaxed the `NOT NULL` constraint on `staff.store_id` to break the strict circular dependency between `staff`
  and `store` (`staff.store_id` ↔ `store.manager_staff_id`). This allows Hibernate to persist a new store and
  its manager within a single transaction without constraint violations.
