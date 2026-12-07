# LegoVault

See [WEEKLY.md](WEEKLY.md) for the weekly requirements and progress.

## Theme
- id - Integer (primary key)
- name - String
- ageRange - String
- description - String

## LegoSet
- id - UUID (generated automatically)
- name - String
- pieceCount - int
- price - double
- releaseDate - LocalDate
- difficulty - enum (EASY / MEDIUM / HARD / EXPERT)
- retired - boolean
- imageUrl - String (image URL)

## LegoPiece
- id - Integer (primary key)
- name - String
- color - String
- material - enum (PLASTIC / RUBBER / METAL)

## Relationships
- Theme → LegoSet: one-to-many
- LegoSet ↔ LegoPiece: many-to-many

## Database (jdbc profile)
H2 in-memory database `legodb`, created by `schema.sql` and filled by `data.sql`.

| Table | Primary key | Foreign key |
|---|---|---|
| `themes` | `id` INTEGER (auto-increment) | - |
| `lego_sets` | `id` UUID | `theme_id` → `themes.id` (nullable: a new set has no theme) |
| `lego_pieces` | `id` INTEGER (auto-increment) | - |
| `lego_set_pieces` (cross table) | (`lego_set_id`, `lego_piece_id`) | `lego_set_id` → `lego_sets.id`, `lego_piece_id` → `lego_pieces.id` |

Enums (`difficulty`, `material`) are stored as text, e.g. `'EXPERT'`.
The many-to-many LegoSet ↔ LegoPiece is stored in the cross table `lego_set_pieces` (one row per link).
Deleting a set or piece first deletes its rows in the cross table (in one transaction).

## Examples

### Theme example
- name: "Star Wars"
- ageRange: "9+"
- description: "Sets based on the Star Wars universe"

### LegoSet example
- name: "Millennium Falcon"
- pieceCount: 7541
- price: 849.99
- releaseDate: 2017-10-01
- difficulty: EXPERT
- retired: false
- imageUrl: "https://images.brickset.com/sets/images/75192-1.jpg"

### LegoPiece example
- name: "2x4 Brick"
- color: "Red"
- material: PLASTIC

### Relationship examples
- "2x4 Brick" (LegoPiece) is used in both "Police Station" and "Hogwarts Castle" (LegoSet), showing the many-to-many relationship.
- "Star Wars" (Theme) has "Millennium Falcon" as one of its sets (LegoSet), showing the one-to-many relationship.
