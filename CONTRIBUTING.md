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
		text workoutId PK
		text deviceId PK
	}
	
	WORKOUT ||--|{ WORKOUT_DEVICE : uses
	WORKOUT ||--|| ACTIVITY : contains
	WORKOUT {
		text id PK
		text sourceHash 
		text rawFilePath
		datetime importedAt	
	}
	
	ACTIVITY ||--o{ SESSION : contains
	ACTIVITY {
		text id PK
		text workoutId FK
		integer timestamp
		real totalTimerTime
		integer localSecondOffset
		integer numSessions
	}
	
	SESSION ||--o{ LAP : contains
	SESSION ||--o{ LENGTH : contains
	SESSION ||--o{ RECORD : contains
	SESSION {
		text id PK
		text sessionId FK
		integer startTime
		real elapsedTime
		real timerTime
		real activeTime
		
		real distance
		real poolLength
		
		string swimStroke
		integer totalStrokes
		
		integer calories
		
		integer minHearthRate
		integer avgHearthRate
		integer maxHearthRate
		
		real avgSpeed
		real maxSpeed
		
		integer avgCadence
		integer maxCadence
		
		real avgTemperature
		real maxTemperature
	}
	
	RECORD {
		text id PK
		text sessionId FK
		integer timestamp
		integer hearthRate
		real speed
		real enhancedSpeed
		integer cadence
		real temperature
	}
	
	LENGTH }o..o{ LAP : byIndex
	LENGTH {
		text id PK
		text sessionId FK
		
		integer messageIndex
		
		integer startTime
		integer timestamp
		real elapsedTime
		real totalTimerTime
		
		string lengthType
		
		integer avgCadence
		
		string swimStroke
		integer totalNumStrokes
	}
	
	LAP {
		text id PK
		text sessionId FK
		
		integer messageIndex
		
		integer startTime
		integer timestamp
		real elapsedTime
		real timerTime
		real activeTime
		
		real distance
		
		integer totalCalories
		
		string lapType
		
		integer minHearthRate
		integer avgHearthRate
		integer maxHearthRate
		
		string SwimStroke
		integer totalStrokes
		real avgStrokeDistance
		
		integer avgSwolf
		
		real avgSpeed
		real maxSpeed
		
		integer numLengths
		integer numActiveLengths
	}
```


# Final Notes

These guidelines are intended to support collaboration, not create unnecessary barriers. As OpenSwimLab develops, the contribution process and conventions may evolve.

Thank you for helping improve OpenSwimLab! 🏊
