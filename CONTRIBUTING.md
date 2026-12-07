# Contributing to OpenSwimLab

Thank you for your interest in contributing to OpenSwimLab. Contributions of all kinds are welcome, including bug reports, feature suggestions, documentation improvements, testing, and code contributions.
Please take a moment to review these guidelines before submitting a contribution. They help keep the project consistent, maintainable, and easy to collaborate on.

## Project Status

OpenSwimLab is currently in an early alpha stage. The application is under active development and is not yet ready for general use.
Features, internal structures, and development practices may change as the project evolves. Before starting work on a significant contribution, consider opening an issue to discuss your proposal and ensure it aligns with the project's direction.


## Commit Convention

OpenSwimLab follows a lightweight version of [Conventional Commits](https://www.conventionalcommits.org/), with a small set of additional project-specific commit types.

All commit messages must be written in English.

### Commit Message Format

Use the following format:

`type(scope): description`

Where:

- **type** identifies the category of change.
- **scope** is an optional identifier for the affected area of the project.
- **description** briefly summarizes the change.

For example:

`feat(workouts): add workout renaming`

Use a scope when it helps clarify the purpose of a commit. Keep scope names short, descriptive, and consistent with the terminology used throughout the project.

### Commit Types

| Type | Description |
|---|---|
| `feat` | Introduces a new feature or capability. |
| `fix` | Fixes a bug or incorrect behavior. |
| `refactor` | Restructures existing code without changing its intended behavior. |
| `ui` | Changes the user interface, layout, or visual presentation. |
| `style` | Applies code formatting or stylistic changes without affecting behavior. |
| `test` | Adds, updates, or fixes tests. |
| `docs` | Adds or updates documentation. |
| `build` | Changes build configuration, build scripts, or dependencies. |
| `ci` | Changes continuous integration or delivery workflows. |
| `perf` | Improves performance or resource efficiency. |
| `data` | Changes data models, database schemas, or migrations. |
| `chore` | Performs maintenance tasks that do not fit another category. |

Use the most appropriate type for the primary purpose of the change. Do not introduce new types unnecessarily; if an existing type accurately describes the change, use it.

### Commit Message Guidelines

Please follow these conventions when writing commit messages:

1. **Use English throughout.** Commit subjects, scopes, bodies, and footers must be written in English.
2. **Use lowercase.** Keep the type, scope, and description in lowercase, except where proper nouns or technical conventions require otherwise.
3. **Use the imperative mood.** Describe what the commit does using verbs such as `add`, `fix`, `update`, `remove`, or `support`.
4. **Keep descriptions concise.** Aim for approximately 50–72 characters for the subject line when practical, without sacrificing clarity.
5. **Do not end the subject with a period.**
6. **Be specific.** Avoid vague messages such as `update`, `changes`, `misc`, or `fix stuff`.
7. **Keep commits focused.** Each commit should represent one logical change, rather than combining unrelated modifications.
8. **Use additional context when necessary.** For complex changes, provide a commit body explaining the motivation, relevant implementation details, or consequences.

# Project Structure

## Flow Diagram

```mermaid
---
title: Flow 1 - Importing a .fit file (once per file)
---
flowchart TD
A["User picks a .fit file<br/>(file picker or share sheet)"] --> B["Import ViewModel"]
B --> C["WorkoutImporter<br/>reads bytes, computes SHA-256"]
C -->|"hash already in database"| X["Reject: file already imported"]
C -->|"new file"| D["FitParser<br/>Garmin SDK: Decode + MesgBroadcaster"]
D -->|"RawFitWorkout<br/>(Garmin Mesg objects)"| E["FitMapper<br/>Garmin objects to domain model"]
E -->|"Workout"| F["WorkoutRepository"]
F --> G["WorkoutEntityMapper<br/>domain to Room entities"]
G --> H["DAO<br/>one transaction: insert the whole tree"]
H --> I[("Room / SQLite")]
C -.->|"copy of the original file"| J[("App private storage<br/>filesDir/fit")]
I -.->|"table changed: Flow emits again"| K["UI updates by itself"]
```

```mermaid
---
title: Flow 2 - Opening the app (no import involved)
---
sequenceDiagram
participant UI as Screen (Compose)
participant VM as ViewModel
participant Repo as WorkoutRepository
participant DAO as DAO
participant DB as Room / SQLite

    UI->>VM: screen opens
    VM->>Repo: observeWorkouts()
    Repo->>DAO: observeAll()
    DAO->>DB: SELECT ...
    DB-->>DAO: rows
    DAO-->>Repo: Flow of entities
    Note over Repo: WorkoutEntityMapper converts entities to domain objects
    Repo-->>VM: Flow of domain objects
    VM-->>UI: UI state (collectAsState)
    Note over DB,UI: when a table changes, the Flow emits again and the UI redraws
```

## Database

```mermaid
---
title: OpenSwimLab Database Model
---
erDiagram
    DEVICE ||--o{ WORKOUT_DEVICE : registers
    DEVICE {
        text id PK
        integer manufacturer
        integer product
        integer serialNumber
        text detectedName
        text customName
    }

    WORKOUT_DEVICE {
        text workoutId PK, FK
        text deviceId PK, FK
    }

    WORKOUT ||--o{ WORKOUT_DEVICE : uses
    WORKOUT ||--|| ACTIVITY : contains
    WORKOUT {
        text id PK
        text sourceHash UK
        text rawFilePath
        text name
        integer importedAt
    }

    ACTIVITY ||--o{ SESSION : contains
    ACTIVITY {
        text workoutId PK, FK
        integer timestamp
        real totalTimerTime
        integer localTimestamp
        integer numSessions
    }

    SESSION ||--o{ LAP : contains
    SESSION ||--o{ LENGTH : contains
    SESSION ||--o{ RECORD : contains
    SESSION {
        integer id PK
        text activityId FK
        integer startTime
        real elapsedTime
        real totalTimerTime
        real activeTime

        real distance
        real poolLength

        text swimStroke
        integer totalStrokes

        integer calories

        integer minHeartRate
        integer avgHeartRate
        integer maxHeartRate

        real avgSpeed
        real maxSpeed

        integer avgCadence
        integer maxCadence

        real avgTemperature
        real maxTemperature
    }

    RECORD {
        integer id PK
        integer sessionId FK
        integer timestamp
        integer heartRate
        real speed
        real enhancedSpeed
        integer cadence
        real temperature
    }

    LENGTH }o..o{ LAP : byIndex
    LENGTH {
        integer id PK
        integer sessionId FK

        integer messageIndex

        integer startTime
        integer timestamp
        real elapsedTime
        real totalTimerTime

        text lengthType

        integer avgCadence

        text swimStroke
        integer totalStrokes
    }

    LAP {
        integer id PK
        integer sessionId FK

        integer messageIndex
        integer firstLengthIndex

        integer startTime
        integer timestamp
        real elapsedTime
        real totalTimerTime
        real activeTime

        real distance

        integer totalCalories

        text lapType

        integer minHeartRate
        integer avgHeartRate
        integer maxHeartRate

        text swimStroke
        integer totalStrokes
        real avgStrokeDistance

        integer avgSwolf

        integer avgCadence
        integer maxCadence

        real avgSpeed
        real maxSpeed

        integer numLengths
        integer numActiveLengths
    }
```


# Final Notes

These guidelines are intended to support collaboration, not create unnecessary barriers. As OpenSwimLab develops, the contribution process and conventions may evolve.

Thank you for helping improve OpenSwimLab! 🏊
