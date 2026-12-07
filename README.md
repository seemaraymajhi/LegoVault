# LegoVault

A Spring Boot web application for browsing and adding LEGO sets and the pieces they use.
The original console menu is still available.

**Author:** Seema Raymajhi

## Domain

| Entity | Fields |
|---|---|
| **Theme** | name, ageRange, description |
| **LegoSet** | name, pieceCount, price, releaseDate, difficulty (`EASY` / `MEDIUM` / `HARD` / `EXPERT`), retired, imageUrl |
| **LegoPiece** | name, color, material (`PLASTIC` / `RUBBER` / `METAL`) |

Relationships:
- **Theme → LegoSet**: one-to-many (a theme has many sets, each set belongs to one theme)
- **LegoSet ↔ LegoPiece**: many-to-many (a set contains many pieces, a piece can appear in many sets)

See [DATA.md](DATA.md) for example data.

## Features

### Web application
| Page | URL | What it does |
|---|---|---|
| LEGO Sets | `/legosets` | Sets as responsive Bootstrap cards (1/2/4 columns); filter on minimum number of pieces |
| LEGO Set details | `/legosets/{id}` | All details of one set, its theme (link) and its pieces (links); delete button |
| LEGO Pieces | `/legopieces` | Table of pieces (names link to details); optional filters on name and material; delete icon per row |
| LEGO Piece details | `/legopieces/{id}` | Details of one piece and the sets it is used in (links) |
| Themes | `/themes` | Table of all themes |
| Theme details | `/themes/{id}` | Details of one theme and a table of its LEGO sets (links) |
| Add LEGO Set | `/legosets/add` | Form to add a set, linked to one or more existing pieces (checkboxes) |
| Add LEGO Piece | `/legopieces/add` | Form to add a piece |
| History | `/history` | Pages visited in this browser session |

- Navbar and footer are Thymeleaf fragments
- Styling with Bootstrap and Bootstrap Icons (loaded via WebJars)
- English and Dutch (follows the browser language)

### Console menu
1. Show all LEGO sets
2. Show LEGO sets with at least X pieces
3. Show all LEGO pieces
4. Show LEGO pieces by name and/or material (both filters optional)

## Requirements
- Java 25 (Gradle's toolchain setting selects it)
- No database installation needed: the `jdbc` profile uses an in-memory H2 database

## Profiles
| Profile | Repositories | Data |
|---|---|---|
| `collections` (default) | `InMemory...Repository` (Java lists) | seeded at startup by `DataFactory` |
| `jdbc` | `Jdbc...Repository` (Spring `JdbcClient`) | H2 in-memory database `legodb`, created from `schema.sql` and filled from `data.sql` |

The active profile is set in `application.properties` (`spring.profiles.active=collections`).
In-memory means that data added in the app is lost when the app stops.

## How to run

**Web application:**

```
./gradlew bootRun
```

Then open http://localhost:8080/legosets

**With the console menu:**

```
./gradlew bootRun --args='--console'
```

The web application also runs in this mode.

**With the database (jdbc profile):**

```
./gradlew bootRun --args='--spring.profiles.active=jdbc'
```

In IntelliJ: Run → Edit Configurations → ConsoleApp → Active profiles: `jdbc`.

**Look inside the database:** http://localhost:8080/h2-console
(JDBC URL `jdbc:h2:mem:legodb`, user `sa`, empty password)

**Dutch version:** set your browser's preferred language to Dutch and refresh the page.
