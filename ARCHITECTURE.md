# Architecture Documentation

## Clean Architecture Overview

This application follows Clean Architecture principles with clear separation of concerns across three main layers.

```
┌─────────────────────────────────────────────────────────────────┐
│                      PRESENTATION LAYER                          │
│                                                                   │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐          │
│  │   HomeScreen │  │  TreeScreen  │  │ PersonScreen │          │
│  │  (Compose)   │  │  (Compose)   │  │  (Compose)   │          │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘          │
│         │                  │                  │                   │
│  ┌──────▼───────┐  ┌──────▼───────┐  ┌──────▼───────┐          │
│  │HomeViewModel │  │TreeViewModel │  │PersonViewModel│          │
│  │ (StateFlow)  │  │ (StateFlow)  │  │ (StateFlow)  │          │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘          │
│         │                  │                  │                   │
└─────────┼──────────────────┼──────────────────┼──────────────────┘
          │                  │                  │
          │    ┌─────────────▼──────────────────▼───┐
          │    │                                     │
          │    │         Navigation Layer            │
          │    │    (NavController, NavGraph)        │
          │    │                                     │
          │    └─────────────────────────────────────┘
          │
┌─────────▼─────────────────────────────────────────────────────┐
│                        DOMAIN LAYER                            │
│                                                                 │
│  ┌──────────────────────────────────────────────────────┐    │
│  │                   Domain Models                       │    │
│  │  ┌─────────┐  ┌──────────────┐  ┌──────────────┐   │    │
│  │  │ Person  │  │Relationship  │  │  LifeEvent   │   │    │
│  │  └─────────┘  └──────────────┘  └──────────────┘   │    │
│  │  ┌─────────┐  ┌──────────────┐  ┌──────────────┐   │    │
│  │  │  Photo  │  │  TreeNode    │  │  Location    │   │    │
│  │  └─────────┘  └──────────────┘  └──────────────┘   │    │
│  └──────────────────────────────────────────────────────┘    │
│                                                                 │
│  ┌──────────────────────────────────────────────────────┐    │
│  │              Repository Interfaces                    │    │
│  │  ┌───────────────────┐  ┌──────────────────────┐   │    │
│  │  │PersonRepository   │  │RelationshipRepository│   │    │
│  │  └───────────────────┘  └──────────────────────┘   │    │
│  └──────────────────────────────────────────────────────┘    │
│                                                                 │
└─────────────────────────┬───────────────────────────────────────┘
                          │
┌─────────────────────────▼───────────────────────────────────────┐
│                         DATA LAYER                               │
│                                                                   │
│  ┌──────────────────────────────────────────────────────┐       │
│  │            Repository Implementations                 │       │
│  │  ┌───────────────────────┐                           │       │
│  │  │PersonRepositoryImpl   │                           │       │
│  │  │  - Maps entities to   │                           │       │
│  │  │    domain models       │                           │       │
│  │  └───────────┬───────────┘                           │       │
│  └──────────────┼───────────────────────────────────────┘       │
│                 │                                                 │
│  ┌──────────────▼──────────────────────────────────────┐       │
│  │               Room Database                          │       │
│  │  ┌──────────────────────────────────────────────┐  │       │
│  │  │         FamilyTreeDatabase                   │  │       │
│  │  └──────────────┬───────────────────────────────┘  │       │
│  │                 │                                    │       │
│  │  ┌──────────────▼────────────┐                     │       │
│  │  │         DAOs               │                     │       │
│  │  │  ┌──────────────────────┐ │                     │       │
│  │  │  │ PersonDao            │ │                     │       │
│  │  │  │ RelationshipDao      │ │                     │       │
│  │  │  │ LifeEventDao         │ │                     │       │
│  │  │  │ PhotoDao             │ │                     │       │
│  │  │  └──────────────────────┘ │                     │       │
│  │  └───────────────────────────┘                     │       │
│  │                                                      │       │
│  │  ┌──────────────────────────────────────────────┐  │       │
│  │  │           Room Entities                      │  │       │
│  │  │  ┌────────────────────────────────────────┐ │  │       │
│  │  │  │ PersonEntity                           │ │  │       │
│  │  │  │ RelationshipEntity                     │ │  │       │
│  │  │  │ LifeEventEntity                        │ │  │       │
│  │  │  │ PhotoEntity                            │ │  │       │
│  │  │  │ AlbumEntity                            │ │  │       │
│  │  │  └────────────────────────────────────────┘ │  │       │
│  │  └──────────────────────────────────────────────┘  │       │
│  └──────────────────────────────────────────────────────┘       │
│                                                                   │
└───────────────────────────────────────────────────────────────────┘

┌───────────────────────────────────────────────────────────────────┐
│                   DEPENDENCY INJECTION (Hilt)                     │
│                                                                     │
│  ┌─────────────────────┐      ┌──────────────────────┐           │
│  │  DatabaseModule     │      │  RepositoryModule    │           │
│  │  - Provides         │      │  - Binds             │           │
│  │    Database         │      │    Repository        │           │
│  │  - Provides DAOs    │      │    Implementations   │           │
│  └─────────────────────┘      └──────────────────────┘           │
│                                                                     │
└───────────────────────────────────────────────────────────────────┘
```

## Data Flow

### Reading Data (Bottom-Up)
```
1. UI requests data from ViewModel
   HomeScreen → HomeViewModel.uiState

2. ViewModel calls Repository
   HomeViewModel → PersonRepository.getAllPersons()

3. Repository queries DAO
   PersonRepositoryImpl → PersonDao.getAllPersons()

4. DAO executes SQL query
   PersonDao → Room Database → SQLite

5. Data flows back up with mapping
   Entity → Domain Model → UI State → UI
```

### Writing Data (Top-Down)
```
1. UI triggers action
   HomeScreen → FAB Click → Add Person

2. ViewModel processes action
   HomeViewModel → insertPerson()

3. Repository receives domain model
   PersonRepository.insertPerson(person)

4. Repository maps to entity
   Person (domain) → PersonEntity (data)

5. DAO inserts to database
   PersonDao.insertPerson(entity) → Room → SQLite
```

## Component Interactions

### Home Screen Data Flow
```
┌─────────────┐
│ HomeScreen  │
└──────┬──────┘
       │ collectAsState()
       │
       ▼
┌──────────────────┐
│  HomeViewModel   │
│                  │
│  - uiState:      │
│    StateFlow     │
└────────┬─────────┘
         │ combine()
         │
    ┌────▼─────────────────┐
    │                      │
    ▼                      ▼
┌────────────┐    ┌─────────────────┐
│PersonRepo  │    │Additional Data  │
│.getCount() │    │Sources          │
└────────────┘    └─────────────────┘
```

### Tree Canvas Interaction Flow
```
User Gesture (Pinch/Pan)
         │
         ▼
┌──────────────────────┐
│ TreeScreen           │
│ detectTransform      │
│ Gestures             │
└──────────┬───────────┘
           │
           ▼
┌──────────────────────┐
│  TreeViewModel       │
│  updateScale()       │
│  updateOffset()      │
└──────────┬───────────┘
           │
           ▼
┌──────────────────────┐
│  UI State Update     │
│  TreeUiState with    │
│  new scale/offset    │
└──────────┬───────────┘
           │
           ▼
     Recomposition
```

## Database Schema Relationships

```
┌──────────────────┐
│   PersonEntity   │
│                  │
│  PK: id          │
│  - firstName     │
│  - lastName      │
│  - birthDate     │
│  - deathDate     │
└────────┬─────────┘
         │
         │ 1:N
         │
    ┌────▼──────────────────────┐
    │                           │
    │                           │
┌───▼──────────────┐  ┌────────▼────────────┐
│RelationshipEntity│  │  LifeEventEntity    │
│                  │  │                     │
│  PK: id          │  │  PK: id             │
│  FK: person1Id   │  │  FK: personId       │
│  FK: person2Id   │  │  - type             │
│  - type          │  │  - date             │
│  - marriageDate  │  │  - place            │
└──────────────────┘  └─────────────────────┘

┌──────────────────┐
│   PhotoEntity    │
│                  │
│  PK: id          │
│  - uri           │
│  - taggedPeople  │──┐ JSON Array
│  - albumIds      │  │ of PersonIds
└──────────────────┘  │
         │             │
         │ N:M         │
         │             │
┌────────▼────────┐   │
│  AlbumEntity    │◄──┘
│                 │
│  PK: id         │
│  - name         │
└─────────────────┘
```

## Dependency Graph

```
┌─────────────────────────────────────────────────────────┐
│                    Application Layer                     │
│                                                          │
│              FamilyTreeApplication                       │
│                   @HiltAndroidApp                        │
└─────────────────────┬────────────────────────────────────┘
                      │
        ┌─────────────┴──────────────┐
        │                            │
        ▼                            ▼
┌────────────────┐          ┌──────────────────┐
│  MainActivity  │          │   Hilt Modules   │
└────────┬───────┘          └────────┬─────────┘
         │                           │
         │                  ┌────────┴────────┐
         │                  │                 │
         │           ┌──────▼──────┐   ┌─────▼────────┐
         │           │DatabaseModule│   │RepositoryModule│
         │           └──────┬──────┘   └─────┬────────┘
         │                  │                 │
         ▼                  ▼                 ▼
┌──────────────────────────────────────────────────────┐
│             Dependency Injection Container            │
│                                                       │
│  ┌──────────────┐  ┌───────────────┐  ┌──────────┐ │
│  │  Database    │  │  DAOs         │  │Repository│ │
│  └──────────────┘  └───────────────┘  └──────────┘ │
└───────────────────────────────────────────────────────┘
```

## State Management

### ViewModel State Pattern
```kotlin
// In ViewModel
private val _uiState = MutableStateFlow(InitialState)
val uiState: StateFlow<UiState> = _uiState.asStateFlow()

// In Composable
val uiState by viewModel.uiState.collectAsState()
```

### State Flow Diagram
```
┌──────────────────┐
│  Data Source     │
│  (Repository)    │
└────────┬─────────┘
         │ Flow<List<Person>>
         │
         ▼
┌─────────────────────┐
│  ViewModel          │
│  ┌───────────────┐  │
│  │combine/map    │  │
│  │transforms     │  │
│  └───────┬───────┘  │
│          │          │
│   ┌──────▼───────┐  │
│   │MutableState  │  │
│   │Flow          │  │
│   └──────┬───────┘  │
│          │          │
│   ┌──────▼───────┐  │
│   │StateFlow     │  │
│   │(read-only)   │  │
│   └──────────────┘  │
└──────────┬──────────┘
           │
           ▼
    ┌──────────────┐
    │  Composable  │
    │  UI          │
    └──────────────┘
```

## Threading Model

```
┌────────────────────────────────────────────────────┐
│                 Main Thread (UI)                    │
│                                                     │
│  Compose Recomposition                             │
│  User Interactions                                 │
│  StateFlow Collection                              │
└────────────────────┬───────────────────────────────┘
                     │
                     │ viewModelScope.launch
                     │
┌────────────────────▼───────────────────────────────┐
│              IO Dispatcher (Background)             │
│                                                     │
│  Database Queries                                  │
│  Repository Operations                             │
│  File I/O                                          │
│  Network Calls                                     │
└────────────────────┬───────────────────────────────┘
                     │
                     │ Flow/StateFlow emissions
                     │
┌────────────────────▼───────────────────────────────┐
│            Main Thread (UI Update)                  │
│                                                     │
│  StateFlow value update triggers recomposition     │
└────────────────────────────────────────────────────┘
```

## Navigation Architecture

```
┌─────────────────────────────────────────────────────┐
│                  MainActivity                        │
│                                                      │
│  setContent {                                       │
│    FamilyTreeTheme {                                │
│      val navController = rememberNavController()    │
│      NavGraph(navController)                        │
│    }                                                │
│  }                                                   │
└─────────────────────┬────────────────────────────────┘
                      │
         ┌────────────▼─────────────┐
         │                          │
         ▼                          ▼
┌──────────────┐          ┌───────────────┐
│   Screen     │          │   NavGraph    │
│   (sealed    │◄─────────│  (NavHost)    │
│    class)    │          └───────────────┘
└──────┬───────┘
       │
       │ Routes:
       │ - home
       │ - tree/{personId}
       │ - person/{personId}
       │ - photos
       │ - search
       │ - timeline
       │ - map
       │
       ▼
┌─────────────────────────────┐
│   Destination Screens       │
│                             │
│  - HomeScreen               │
│  - TreeScreen               │
│  - PersonScreen             │
│  - PhotoGalleryScreen       │
│  - SearchScreen             │
└─────────────────────────────┘
```

## Testing Strategy

```
┌─────────────────────────────────────────────────────┐
│                  Unit Tests                          │
│                                                      │
│  ┌──────────────────┐    ┌──────────────────┐     │
│  │  ViewModel Tests │    │  UseCase Tests   │     │
│  │  - Mock Repo     │    │  - Mock Repo     │     │
│  │  - State changes │    │  - Logic verify  │     │
│  └──────────────────┘    └──────────────────┘     │
└───────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────┐
│              Integration Tests                       │
│                                                      │
│  ┌──────────────────┐    ┌──────────────────┐     │
│  │ Repository Tests │    │  Database Tests  │     │
│  │ - Real DAO       │    │  - In-memory DB  │     │
│  │ - Mapping verify │    │  - Query verify  │     │
│  └──────────────────┘    └──────────────────┘     │
└───────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────┐
│                   UI Tests                           │
│                                                      │
│  ┌──────────────────┐    ┌──────────────────┐     │
│  │  Compose Tests   │    │  Navigation Tests│     │
│  │  - User actions  │    │  - Route verify  │     │
│  │  - State verify  │    │  - Deep link test│     │
│  └──────────────────┘    └──────────────────┘     │
└───────────────────────────────────────────────────────┘
```

## Key Architectural Decisions

### 1. Clean Architecture
**Why**: Separation of concerns, testability, maintainability
- UI doesn't know about data layer implementation
- Business logic is independent
- Easy to swap implementations

### 2. Repository Pattern
**Why**: Abstract data sources from ViewModels
- Single source of truth
- Easy to add caching, remote data sources
- Mockable for testing

### 3. StateFlow for State Management
**Why**: Reactive, lifecycle-aware, Compose-optimized
- No memory leaks
- Automatic UI updates
- Type-safe state

### 4. Hilt for Dependency Injection
**Why**: Compile-time safety, Android-optimized
- Reduces boilerplate
- Lifecycle-aware
- Better than manual DI

### 5. Room for Local Database
**Why**: Type-safe SQL, LiveData/Flow support
- Compile-time verification
- Easy migrations
- Efficient queries

---

**This architecture ensures:**
- ✅ Separation of Concerns
- ✅ Testability
- ✅ Scalability
- ✅ Maintainability
- ✅ Type Safety
- ✅ Performance

*Last Updated: 2025-11-05*
