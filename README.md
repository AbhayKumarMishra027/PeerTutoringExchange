# Peer Tutoring Exchange

Spring Boot Lab 02 provides a directory of tutors and their offers. It uses Java 21, Spring Boot 4.1.2, Spring Web MVC, Spring Data JPA, Bean Validation and PostgreSQL.

## Run locally

Install JDK 21, Maven and PostgreSQL. With a PostgreSQL role that can create databases, run `createdb peer_tutoring`. The application role must own the database or have permission to create tables. Hibernate updates the schema on startup.

Set `DB_USER` and `DB_PASSWORD` in your environment. Set `DB_URL` if the default `jdbc:postgresql://localhost:5432/peer_tutoring` differs. Tests use the same database and roll back their inserts.

```sh
mvn clean package
java -jar target/peer-tutoring-exchange-1.0.0.jar
```

If a minimal PostgreSQL installation rejects named time zones, set `JAVA_TOOL_OPTIONS` to `-Duser.timezone=GMT+00:00` before building and running.

## API

| Method | Profiles | Listings |
|---|---|---|
| POST | /api/profiles | /api/listings |
| GET | /api/profiles | /api/listings |
| GET | /api/profiles/{id} | /api/listings/{id} |
| PUT | /api/profiles/{id} | /api/listings/{id} |
| PATCH | /api/profiles/{id} | /api/listings/{id} |
| GET | /api/profiles/search?tag=java | /api/listings/search?tag=collections |
| GET | | /api/listings/by-owner/{ownerId} |

POST or PUT a profile with JSON

```json
{"name":"Asha Rao","email":"asha@example.test","bio":"Teaches Java to beginners","tags":["java"]}
```

Use the returned profile ID in the listing body in place of 1.

```json
{"title":"Java collections practice","description":"Beginner exercises on lists and maps","tags":["collections"],"ownerId":1}
```

Each resource has separate create, replace, patch and response DTOs. Only responses contain generated IDs. Listings expose the owner ID. POST and PUT require all editable fields. PUT preserves the ID. PATCH accepts a subset, rejects explicit null for every field and preserves omitted values. For example, `{"bio":"Java mentor"}` changes only the bio and `{"tags":[]}` clears tags.

Email addresses are stored in lowercase and must be unique. Searches match whole tags case-insensitively and return each record once. Lists with no matches return 200 and `[]`. Creation returns 201 and reads and updates return 200. Invalid input returns 400, missing records or owners return 404 and email conflicts return 409.

## Verification

On Java 21, Maven 3.10.0 and PostgreSQL 16.2, `mvn clean package` passed with one integration test. A separate HTTP run passed 51 checks across all 13 endpoints, including empty lists, exact mixed-case tag searches, duplicate tags, email conflicts, missing owners, invalid inputs and updates. Patching only the bio or title preserved every other response field. After restarting the JAR, the sample profile, listing and owner lookup matched their original responses.

Import `postman/Lab02.postman_collection.json` and run in order against a fresh database. The collection captures generated IDs and checks HTTP statuses. Its default base URL is `http://localhost:8080`.
