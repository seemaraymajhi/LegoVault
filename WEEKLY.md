# LegoVault Weekly Progress

This document contains the weekly project requirements and progress.

See [DATA.md](DATA.md) for the domain model and sample data.

## Week 1 — Domain Model and Console Application

### Domain Classes

- Create the `Theme` class.
- Create the `LegoSet` class.
- Create the `LegoPiece` class.
- Add getters for all attributes.
- Add methods for managing the entity relationships.
- Implement a useful `toString()` method for every entity.

### DataFactory

- Create the `DataFactory` class.
- Add a public static list of `LegoSet` objects.
- Add a public static list of `LegoPiece` objects.
- Implement the static `seed()` method.
- Add at least five realistic LEGO sets.
- Add at least five realistic LEGO pieces.
- Establish the many-to-many relationships between sets and pieces.

### Console Application

- Add an option to close the application.
- Add an option to display all LEGO sets.
- Filter LEGO sets using one mandatory criterion.
- Add an option to display all LEGO pieces.
- Filter LEGO pieces using two optional criteria.
- Use filters covering three different data types.
- Include filtering that is not limited to exact equality.
- Display results using the entities' `toString()` methods.
- Prefer streams and fluent method chains over loops.

## Week 2 — Layered Architecture and Spring Boot

### Presentation Layer

- Move the console view code into the presentation layer.
- Separate the view from the view logic.
- Implement the MVP pattern where possible.
- Let the presenter communicate with the business layer.

### Business Layer

- Create separate `domain` and `service` packages.
- Keep `Theme`, `LegoSet`, and `LegoPiece` in `domain`.
- Create `LegoSetService`.
- Create `LegoPieceService`.
- Move filtering and business operations into the services.

### Data-Access Layer

- Create the data-access layer.
- Create repositories for `LegoSet` and `LegoPiece`.
- Use streams where appropriate.

### Loose Coupling

- Add interfaces between the application layers.
- Depend on interfaces instead of concrete implementations.
- Use constructor-based dependency injection.
- Avoid creating dependencies inside the classes that use them.

### Spring Boot

- Convert the application into a Spring Boot project.
- Use component scanning.
- Add `@Component`, `@Service`, and `@Repository` where appropriate.
- Use autowiring to connect the components.
- Configure the Spring application context.
- Start the console application using `CommandLineRunner`.

### Sprint 1 Submission

- Push the completed application to the private GitLab repository.
- Merge `dev` into `main` (only `main` is graded).
- Create the annotated `sprint1` tag on `main`.
- Push the tag to GitLab.
- Submit the tag as a comment on the assignment before the deadline.

## Week 3 - Web Front End

### Web Application

- Add a web front end while keeping the console application available.
- Provide the existing console functionality through the web interface.
- Create pages for LEGO sets, LEGO pieces, adding a LEGO set, and adding a LEGO piece.
- Add navigation to all four pages.

### LEGO Sets

- Display all LEGO sets in a table.
- Show all attributes except relationship attributes.
- Add one mandatory filter criterion.
- Add a form for creating a LEGO set.
- Allow a related LEGO piece to be selected when creating a LEGO set.
- Save the submitted LEGO set through the repository layer.

### LEGO Pieces

- Display all LEGO pieces in a table.
- Show all attributes except relationship attributes.
- Add two optional filter criteria.
- Add a form for creating a LEGO piece.
- Save the submitted LEGO piece through the repository layer.

### Filtering and Logging

- Filter across three different data types.
- Include filtering that is not limited to exact equality.
- Add a logger to every class.
- Log debug messages in complex methods, excluding getters and setters.
- Enable debug logging through `application.properties`.

## Week 4 - Thymeleaf

### Reusable Views

- Use a Thymeleaf fragment for the shared navigation.
- Include the navigation fragment on every page.
- Add a custom CSS file under `src/main/resources/static`.
- Load the CSS file using Thymeleaf URL syntax.

### Internationalization

- Add support for a second language.
- Move all static text into message property files.
- Provide a message property file for each language.
- Verify that the displayed language follows the browser preference.

### Additional Thymeleaf Functionality

- Use the Thymeleaf `#lists` utility.
- Display the number of items underneath each table.

### Sprint 2 Submission

- Complete the Week 3 and Week 4 requirements.
- Push the completed application to GitLab.
- Merge `dev` into `main` for the Sprint 2 release.
- Create the `sprint2` tag on `main`.
- Push the tag to GitLab.
- Submit the tag as a comment on the assignment.


## Week 5 - Bootstrap

### Bootstrap Setup

- Include Bootstrap using WebJars.

### Layout and Navigation

- Add a Bootstrap navbar using a Thymeleaf fragment.
- Add a footer using a Thymeleaf fragment.
- Add an element that is only visible on large displays (`d-none`).

### LEGO Set Cards

- Show the LEGO sets as Bootstrap cards with a name, an attribute and an image.
- Display the cards in 1, 2 and 4 columns depending on the screen width.
- Open a details page with all information when a card is clicked.

### Forms

- Style the add pages with Bootstrap form components.
- Make required fields mandatory with client-side validation.

### Styling

- Combine Thymeleaf and Bootstrap with `th:class` (conditional styling).
- Add a personal touch using Bootstrap components, utilities or icons.
- Prefer Bootstrap styling over custom CSS.
- Avoid inline CSS and inline JavaScript.

### Internationalization

- Make sure all new text comes from the message property files (EN and NL).
- Translate enum values (difficulty, material) through message keys.

## Week 6 - Spring MVC Controllers

### ViewModels

- Create a ViewModel for each of the two forms (`LegoSetViewModel`, `LegoPieceViewModel`).
- Use wrapper types (`Integer`, `Double`) instead of primitives for form fields.

### Converter

- Write at least one custom `Converter` for a ViewModel field.
- Register the converter in a `@Configuration` class that implements `WebMvcConfigurer`.

### Server-Side Validation

- Add the `spring-boot-starter-validation` dependency.
- Add Bean Validation annotations to the ViewModel fields.
- Add a message to every annotation (from the EN/NL message property files).
- Validate with `@Valid` and `BindingResult` in the controllers.
- Show the validation messages in the form when the user enters invalid data.

### Session History

- Add a session history page.
- Show which pages the current user visited and at what time.
- Implement it with session scope (`@SessionScope`).
- Users in a different browser see a different history.

### Sprint 3 Submission

- Complete the Week 5 and Week 6 requirements.
- Merge `dev` into `main` for the Sprint 3 release.
- Create the annotated `sprint3` tag on `main`.
- Push the tag to GitLab.
- Submit the tag as a comment on the assignment.

## Week 7 - JDBC, H2 and Profiles

### Database Setup

- Add `spring-boot-starter-jdbc` and the H2 driver to Gradle.
- Configure an H2 in-memory datasource (`jdbc:h2:mem:legodb`) in `application.properties`.
- Add `spring-boot-h2console` (needed in Spring Boot 4) to look inside the database at `/h2-console`.

### Schema and Data

- Create the tables in `schema.sql`: `themes`, `lego_sets` (with foreign key `theme_id`) and `lego_pieces`.
- Load the same 10 themes, 10 sets and 10 pieces in `data.sql`.
- Give `Theme` and `LegoPiece` an `Integer id` as primary key.

### JDBC Repositories

- Add a repository for the third entity: `ThemeRepository`.
- Implement `JdbcThemeRepository`, `JdbcLegoPieceRepository` and `JdbcLegoSetRepository` with `JdbcClient`.
- Map each database row to a domain object with a private `mapRow` method (RowMapper).
- Load each LEGO set together with its theme (`LEFT JOIN`).
- Use a `KeyHolder` to get the generated id of a new LEGO piece.

### Profiles

- `collections` (default): the in-memory repositories and `DataFactory`.
- `jdbc`: the JDBC repositories; `schema.sql` and `data.sql` only run in this profile.
- Switch with `spring.profiles.active` or IntelliJ's Active profiles.

## Week 8 - Relations and Delete

### Relations in the Database

- Add the cross table `lego_set_pieces` for the many-to-many LegoSet ↔ LegoPiece (composite primary key, 2 foreign keys).
- Insert the same set-piece links as `DataFactory` in `data.sql` (0, 1 and many related records).

### Repositories

- Add `findById` to all repositories (in-memory and JDBC).
- Find the pieces of a set and the sets of a piece through the cross table (`JOIN lego_set_pieces`).
- Find the sets of a theme (`findByThemeId`).
- Save the set-piece links when a set is added (`@Transactional`).
- The services connect an entity with its related entities.

### Details Pages

- LEGO set details: its theme and its pieces, all clickable.
- LEGO piece details: the sets it is used in, clickable.
- Themes list and theme details with a table of its LEGO sets (the third entity), clickable.
- Add a LEGO set with one or more pieces (checkboxes).

### Delete

- Delete a LEGO piece with the delete icon at the end of each table row.
- Delete a LEGO set on its details page.
- Delete with a POST request; the cross-table links are deleted first, in one transaction.

### Sprint 4 Submission

- Complete the Week 7 and Week 8 requirements.
- Merge `dev` into `main` for the Sprint 4 release.
- Create the annotated `sprint4` tag on `main`.
- Push the tag to GitLab.
- Submit the tag as a comment on the assignment.
