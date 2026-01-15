

## Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

## How to Run

1. Create a PostgreSQL database with name `abhijit` and no password `jdbc:postgresql://localhost:5432/gamedb` (or change the datasource in the application-local.yml file)
2. Execute the provided SQL schema file to create tables and insert sample data to test APIs.
3. Start the Spring Boot application by running the jar file using command `java -jar target/games-0.0.1-SNAPSHOT.jar`
4. Test APIs using Postman or curl (API documentation mentioned below after 'Database Schema Design' section.

---

## Database Schema Design

### ENUM Types

```sql
platform = ANDROID | iOS | WINDOWS
level    = BEGINNER | EXPERT | LEGEND
```

---

## Tables

### 1. `user_entity`

Stores user/player information.

| Column   | Type              | Description                |
|----------|-------------------|----------------------------|
| user_id  | BIGSERIAL (PK)    | Unique user identifier     |
| username | VARCHAR(100)      | Player username            |
| country  | VARCHAR(100)      | Country of the user        |

---

### 2 `game_entity`

Stores game metadata.

| Column   | Type            | Description                      |
|----------|-----------------|----------------------------------|
| game_id  | BIGSERIAL (PK)  | Unique game identifier           |
| name     | VARCHAR(150)    | Game name                        |
| platform | ENUM(platform)  | Platform on which game runs      |

---

### 3. `device_entity`

Tracks devices registered to users.

| Column            | Description                    |
|-------------------|--------------------------------|
| device_id         | Primary key                    |
| user_id           | FK → user_entity               |
| unique_device_id  | Unique device identifier       |
| platform          | Device platform                |

**Constraints**
- One device belongs to one user
- `unique_device_id` is globally unique

---

### 4. `game_registration_entity`

Stores user-to-game registrations.

| Column           | Description                     |
|------------------|---------------------------------|
| registration_id  | Primary key                     |
| user_id          | FK → user_entity                |
| game_id          | FK → game_entity                |
| device_id        | FK → device_entity              |
| registered_at    | Registration timestamp          |

**Constraints**
- A user can register only once per game
- Device must belong to the user
- Device platform must match the game platform

---

### 5. `game_progression_entity`

Tracks player progression and leaderboard data.

| Column         | Description                         |
|----------------|-------------------------------------|
| progression_id | Primary key                         |
| user_id        | FK → user_entity                    |
| game_id        | FK → game_entity                    |
| score          | Player score                        |
| level          | ENUM(level)                         |
| updated_on     | Last update timestamp               |

**Constraints**
- One progression row per `(user, game)`

---

### 6. `rewards_entity`

Stores available rewards.

| Column    | Description     |
|-----------|-----------------|
| reward_id | Primary key     |
| name      | Reward name     |

---

### 7. `rewards_earned_entity`

Tracks rewards earned by players.

| Column            | Description                   |
|-------------------|-------------------------------|
| rewards_earned_id | Primary key                   |
| user_id           | FK → user_entity              |
| game_id           | FK → game_entity              |
| rewards_id        | FK → rewards_entity           |

---

## API Documentation

### 1. Register User to Game

**POST** `/api/v1/games/registration`

Registers a user to a game using a valid device.

#### Request Body

```json
{
  "userId": 2,
  "gameId": 3,
  "uniqueDeviceId": "ANDROID-ALICE"
}
```

---

### Validation Rules & Errors

| Scenario | HTTP Status | Message |
|--------|-------------|---------|
| User does not exist | 404 | User does not exist |
| Device does not exist | 404 | Device with this ID does not exist |
| Game does not exist | 404 | Game does not exist |
| User already registered | 409 | User already registered for the game |
| Device not owned by user | 409 | Device Does Not belong to the User ID provided |
| Platform mismatch | 409 | This Device is not compatible for the game |

---

### Success Response

**201 Created**

---

## Error Response Format

```json
{
  "time": "2026-01-15T10:30:45.123Z",
  "status": 409,
  "error": "Conflict",
  "message": "User already registered for the game",
  "path": "/api/v1/games/registration"
}
```

---
### 2. Save Player Progression Data

**POST** `/api/v1/games/progression`

Saves progression data for a user for a particular game. If an entry (userId, gameId) already exists, it updates the entry with the new score.
#### Request Body

```json
{
  "userId": 2,
  "gameId": 3,
  "score": 500,
  "rewardId": 1
}
```

---

### Validation Rules & Errors

| Scenario                 | HTTP Status | Message                                        |
|--------------------------|-------------|------------------------------------------------|
| User does not exist      | 404 | User does not exist                            |
| Game does not exist      | 404 | Game does not exist                            |
| User not registered      | 409 | User not registered for the game               |

---

### Success Response

**201 Created**

```

---

## Error Response Format

```json
{
  "time": "2026-01-15T10:30:45.123Z",
  "status": 409,
  "error": "Conflict",
  "message": "User not registered for the game",
  "path": "/api/v1/games/progression"
}
```

---

### 3. Leaderboard

### Leaderboard Logic

- Leaderboards are generated from `game_progression_entity`
- Rankings are based on `score`
- Can be computed:
    - Globally Per game
    - Per country Per game
- Ties are handled using **DENSE_RANK()**
    - Same scores share the same rank
    - Ties count as one rank
  
a) **GET** `/api/v1/games/leaderboard/global/{count}`

Get the list of top `count` no. of players across all the games globally

### Success Response

**200**



```
[
    {
        "gameName": "Space Invaders",
        "leaders": [
            {
                "username": "frank",
                "country": "India",
                "score": 3200
            },
            {
                "username": "alice",
                "country": "India",
                "score": 2800
            }
        ]
    },
    {
        "gameName": "Mystic Quest",
        "leaders": [
            {
                "username": "eve",
                "country": "USA",
                "score": 3000
            },
            {
                "username": "bob",
                "country": "USA",
                "score": 2700
            }
        ]
    }
]
```

b) **GET** `/api/v1/games/leaderboard/country/{count}`
Get the list of top `count` no. of players across all the games globally under each country

### Success Response

**200**

```
[
    {
        "countryName": "Germany",
        "leaders": {
            "Battle Arena": [
                {
                    "username": "grace",
                    "country": "Germany",
                    "score": 3500
                }
            ]
        }
    },
    {
        "countryName": "India",
        "leaders": {
            "Space Invaders": [
                {
                    "username": "frank",
                    "country": "India",
                    "score": 3200
                }
            ],
            "Mystic Quest": [
                {
                    "username": "alice",
                    "country": "India",
                    "score": 2400
                }
            ]
        }
    }
]
```
