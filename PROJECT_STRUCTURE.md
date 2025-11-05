# Family Tree Android App - Project Structure

## Overview
A comprehensive family tree management application for Android, inspired by MyHeritage, built with Jetpack Compose, Clean Architecture, and modern Android development practices.

## Technology Stack

### Core
- **Language**: Kotlin 1.9+
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Build System**: Gradle with Kotlin DSL

### Architecture
- **Pattern**: MVVM + Clean Architecture (Data, Domain, Presentation layers)
- **DI**: Hilt/Dagger
- **Async**: Kotlin Coroutines + Flow
- **Navigation**: Jetpack Navigation Component

### UI
- **Framework**: Jetpack Compose
- **Material**: Material Design 3
- **Charts**: Vico
- **Image Loading**: Coil

### Database
- **Local**: Room Database
- **Preferences**: DataStore

### Import/Export
- **GEDCOM**: gedcom4j library
- **CSV**: OpenCSV
- **PDF**: iText7

## Project Structure

```
app/src/main/java/com/terragonlabs/familytree/
├── data/
│   ├── local/
│   │   ├── dao/                    # Room DAOs
│   │   │   ├── PersonDao.kt
│   │   │   ├── RelationshipDao.kt
│   │   │   ├── LifeEventDao.kt
│   │   │   └── PhotoDao.kt
│   │   ├── entities/               # Room entities
│   │   │   ├── PersonEntity.kt
│   │   │   ├── RelationshipEntity.kt
│   │   │   ├── LifeEventEntity.kt
│   │   │   └── PhotoEntity.kt
│   │   ├── Converters.kt           # Type converters
│   │   └── FamilyTreeDatabase.kt   # Database definition
│   └── repository/                 # Repository implementations
│       └── PersonRepositoryImpl.kt
│
├── domain/
│   ├── model/                      # Domain models
│   │   ├── Person.kt
│   │   ├── Relationship.kt
│   │   ├── LifeEvent.kt
│   │   ├── Photo.kt
│   │   └── TreeNode.kt
│   ├── repository/                 # Repository interfaces
│   │   └── PersonRepository.kt
│   └── usecase/                    # Business logic use cases
│
├── presentation/
│   ├── home/                       # Home dashboard screen
│   │   ├── HomeScreen.kt
│   │   └── HomeViewModel.kt
│   ├── tree/                       # Family tree canvas screen
│   │   ├── TreeScreen.kt
│   │   └── TreeViewModel.kt
│   ├── person/                     # Person profile screen
│   ├── photos/                     # Photo gallery
│   ├── search/                     # Search functionality
│   ├── timeline/                   # Timeline view
│   ├── map/                        # Map view
│   └── common/
│       ├── components/             # Reusable UI components
│       ├── theme/                  # Material 3 theme
│       │   ├── Color.kt
│       │   ├── Type.kt
│       │   ├── Shape.kt
│       │   └── Theme.kt
│       └── navigation/             # Navigation setup
│           ├── Screen.kt
│           └── NavGraph.kt
│
├── di/                             # Dependency injection modules
│   ├── DatabaseModule.kt
│   └── RepositoryModule.kt
│
├── util/                           # Utility classes
│
├── FamilyTreeApplication.kt        # Application class
└── MainActivity.kt                 # Main activity
```

## Key Features Implemented

### 1. Home Dashboard
- Statistics cards (total people, photos, generations)
- Quick actions (View Tree, Photos, Search, Import)
- Recent people list
- Material 3 design with custom color palette

### 2. Interactive Family Tree Canvas
- Drag, pan, and zoom gestures
- Multiple layout options (Ancestor, Descendant, Fan Chart, Hourglass)
- Person node cards with photos and life spans
- Connection lines showing relationships
- Zoom controls and reset view

### 3. Database Architecture
- Room database with 5 entities:
  - Person (biographical data, birth/death info)
  - Relationship (family connections, marriages)
  - LifeEvent (timeline events)
  - Photo (photo metadata, tagging)
  - Album (photo collections)
- Type-safe DAOs with Flow-based queries
- Entity-to-Domain model converters

### 4. Design System
**Color Palette:**
- Primary: Deep teal/blue (#006C7A) - trust, heritage
- Secondary: Warm amber/gold (#D4A574) - nostalgia, warmth
- Background: Light cream/off-white (#FAF7F2)
- Surface: White (#FFFFFF)
- Text: Dark charcoal (#2C2C2C)
- Accents: Soft green, coral

**Typography:**
- Headings: Serif font (classic, elegant)
- Body: Sans-serif (readable, modern)
- Dates: Monospace (clarity)

**Imagery:**
- Rounded corners on photos (8dp)
- Card-based layouts
- Subtle shadows and elevations

### 5. Clean Architecture Benefits
- **Separation of Concerns**: Data, Domain, and Presentation layers
- **Testability**: Business logic isolated in domain layer
- **Maintainability**: Clear dependencies and responsibilities
- **Scalability**: Easy to add new features

## Data Models

### Person
```kotlin
- id: String
- firstName, middleName, lastName
- gender: Gender
- birthDate, birthPlace: Location
- deathDate, deathPlace: Location
- biography, profilePhotoUri
```

### Relationship
```kotlin
- id: String
- person1Id, person2Id
- type: RelationshipType (SPOUSE, PARENT_CHILD, SIBLING)
- marriageDate, marriagePlace
- divorceDate, notes
```

### LifeEvent
```kotlin
- id: String
- personId
- type: EventType (BIRTH, DEATH, MARRIAGE, etc.)
- date, place: Location
- description, sources, photoUris
```

### Photo
```kotlin
- id: String
- uri, title, description
- dateTaken, location
- taggedPeople: List<String>
- albumIds: List<String>
```

## Features to Implement

### Priority 1 - Core Features
- [ ] Person Profile Screen with life events timeline
- [ ] Add/Edit Person functionality
- [ ] Relationship management (add parents, children, spouses)
- [ ] Photo Gallery with grid view and filters
- [ ] Search functionality with filters

### Priority 2 - Advanced Features
- [ ] GEDCOM import/export
- [ ] Timeline view (chronological events)
- [ ] Map view with location markers
- [ ] Photo tagging and albums
- [ ] Reports generation (PDF)

### Priority 3 - Enhanced Features
- [ ] Historical records search
- [ ] Smart matching suggestions
- [ ] Photo enhancement features
- [ ] Data synchronization
- [ ] Backup and restore

## Setup Instructions

### Prerequisites
1. Android Studio Hedgehog (2023.1.1) or later
2. JDK 17 or later
3. Android SDK with API 34

### Getting Started
1. Clone the repository
2. Open the project in Android Studio
3. Sync Gradle files
4. Update Google Maps API key in `AndroidManifest.xml`
5. Run the app on an emulator or physical device

### Configuration
- Min SDK: 24 (covers 95%+ of Android devices)
- Target SDK: 34 (latest Android features)
- Compile SDK: 34

## Testing Strategy
- Unit tests for ViewModels and UseCases
- Integration tests for Repository implementations
- UI tests with Compose testing framework
- Database tests with Room testing utilities

## Performance Considerations
- Flow-based reactive streams for efficient data updates
- Pagination for large lists
- Image loading optimization with Coil
- Database indexing on frequently queried fields
- Lazy composition for UI elements

## Accessibility
- High contrast mode support
- Large text support
- TalkBack compatibility
- Color-blind friendly palette
- Clear, descriptive content descriptions

## License
Proprietary - Terragon Labs
