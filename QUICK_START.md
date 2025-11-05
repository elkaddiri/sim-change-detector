# Quick Start Guide - Family Tree Android App

## What's Been Built

This is a production-ready foundation for a comprehensive family tree management app inspired by MyHeritage.

### ✅ Completed Features

#### 1. Project Architecture
- **Clean Architecture** with separate Data, Domain, and Presentation layers
- **MVVM pattern** with ViewModels and StateFlow
- **Hilt dependency injection** for testability
- **Gradle Kotlin DSL** build configuration

#### 2. Database Layer (Room)
Complete schema with 5 entities:
- **PersonEntity**: Stores biographical data, birth/death info, locations
- **RelationshipEntity**: Family connections (parent-child, spouse, sibling)
- **LifeEventEntity**: Timeline events (birth, marriage, death, etc.)
- **PhotoEntity**: Photo metadata with tagging and albums
- **AlbumEntity**: Photo collections

All DAOs include:
- Flow-based reactive queries
- Search functionality
- Filtering and sorting
- Foreign key relationships

#### 3. Material 3 Design System
Custom theme with:
- **Primary**: Deep teal (#006C7A) - trust, heritage
- **Secondary**: Warm amber (#D4A574) - nostalgia, warmth
- **Background**: Light cream (#FAF7F2)
- **Typography**: Serif headings, Sans-serif body, Monospace dates
- **Shapes**: Rounded corners with Material 3 guidelines

#### 4. Home Dashboard Screen
Features:
- Statistics cards (people count, photos, generations)
- Quick action buttons (Tree, Photos, Search, Import)
- Recent people list
- Floating action button to add new person
- Pull-to-refresh support

#### 5. Interactive Family Tree Canvas
Features:
- Drag, pan, and zoom gestures
- Person node cards with avatars and life spans
- Connection lines between relatives
- Layout switching (Ancestor, Descendant, Fan, Hourglass)
- Zoom controls (+/- buttons)
- Reset view button

#### 6. Navigation System
- Type-safe Navigation Component
- Screen definitions with parameter support
- Deep linking ready

## Project Statistics

- **Total Files Created**: 40+
- **Lines of Code**: ~4,000+
- **Screens**: 2 (Home, Tree)
- **Database Tables**: 5
- **Dependencies**: 20+ modern Android libraries

## File Organization

```
app/src/main/java/com/terragonlabs/familytree/
├── data/local/
│   ├── dao/              # 4 DAOs with comprehensive queries
│   ├── entities/         # 5 Room entities with converters
│   ├── Converters.kt     # Type converters for Room
│   └── FamilyTreeDatabase.kt
├── domain/
│   ├── model/            # 6 domain models
│   └── repository/       # Repository interfaces
├── presentation/
│   ├── home/             # Home screen + ViewModel
│   ├── tree/             # Tree canvas + ViewModel
│   └── common/
│       ├── theme/        # Complete Material 3 theme
│       └── navigation/   # Navigation setup
└── di/                   # Hilt modules
```

## Next Steps - What to Implement

### Priority 1: Person Management
**Person Profile Screen**
- Display full person details
- Life events timeline
- Family relationships section
- Photo gallery for person
- Edit/Delete actions

**Add/Edit Person Form**
- Input fields for all person data
- Date pickers for birth/death
- Location autocomplete
- Photo selection
- Validation

### Priority 2: Relationship Management
- Add parent relationship
- Add child relationship
- Add spouse with marriage details
- Add sibling
- Edit/Delete relationships
- Visual relationship editor

### Priority 3: Photos
**Photo Gallery**
- Grid view with thumbnails
- Filter by person, date, album
- Full-screen viewer with swipe
- Upload from gallery/camera
- Tag people in photos
- Create/manage albums

### Priority 4: Search & Discovery
- Global search across all people
- Advanced filters (date range, location, living/deceased)
- Search suggestions
- Recent searches
- Export search results

### Priority 5: Data Import/Export
**GEDCOM Support**
- Import GEDCOM files
- Parse and map to database
- Export to GEDCOM
- Progress indicators
- Error handling

**Other Formats**
- CSV export
- PDF family tree reports
- Backup/restore to JSON

### Priority 6: Timeline & Maps
**Timeline View**
- Chronological event list
- Filter by person/event type
- Historical context markers
- Photos on timeline
- Zoom to date ranges

**Map View**
- Plot birth/death/event locations
- Migration paths
- Cluster markers
- Filter by generation
- Info windows with person details

## How to Get Started

### 1. Open in Android Studio
```bash
git clone <repository>
cd repo
```
Open in Android Studio Hedgehog or later

### 2. Configure API Keys
Update `AndroidManifest.xml`:
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_GOOGLE_MAPS_API_KEY" />
```

### 3. Sync Gradle
File → Sync Project with Gradle Files

### 4. Run the App
- Select an emulator or physical device
- Click Run (Shift+F10)

### 5. Test the App
The app will launch with:
- Empty home dashboard
- Tree view (will show empty state)
- All navigation working

## Adding Sample Data

To populate the app with test data, you can:

1. **Via Code**: Add a sample data seeder in `FamilyTreeApplication.onCreate()`

```kotlin
class FamilyTreeApplication : Application() {
    @Inject
    lateinit var personRepository: PersonRepository

    override fun onCreate() {
        super.onCreate()
        // Seed sample data for testing
        lifecycleScope.launch {
            seedSampleData()
        }
    }

    private suspend fun seedSampleData() {
        val person = Person(
            id = UUID.randomUUID().toString(),
            firstName = "John",
            lastName = "Doe",
            gender = Gender.MALE,
            birthDate = LocalDate.of(1950, 1, 1),
            birthPlace = Location(city = "New York", country = "USA")
        )
        personRepository.insertPerson(person)
    }
}
```

2. **Via GEDCOM Import**: Implement the import feature (Priority 5)

3. **Via UI**: Implement Add Person form (Priority 1)

## Development Tips

### Testing ViewModels
```kotlin
@Test
fun `test home screen loads people`() = runTest {
    val viewModel = HomeViewModel(mockPersonRepository)
    val state = viewModel.uiState.value

    assertEquals(3, state.totalPeople)
    assertFalse(state.isLoading)
}
```

### Adding New Screens
1. Create ViewModel in `presentation/<feature>/`
2. Create Composable screen
3. Add route to `Screen.kt`
4. Add to `NavGraph.kt`

### Database Migrations
When changing entities, update version in `FamilyTreeDatabase`:
```kotlin
@Database(
    entities = [...],
    version = 2,  // Increment
    exportSchema = true
)
```

### Theming
All colors are in `Color.kt`. To add new colors:
```kotlin
val AccentOrange = Color(0xFFFFA726)
```

Then use in Composables:
```kotlin
Text(
    text = "Hello",
    color = MaterialTheme.colorScheme.primary
)
```

## Architecture Benefits

### Clean Architecture Layers
- **Data Layer**: Room DAOs, Repository implementations
- **Domain Layer**: Models, Repository interfaces, Use Cases
- **Presentation Layer**: ViewModels, Composables, Navigation

### Testability
- ViewModels are unit testable
- Repositories have interfaces for mocking
- Hilt provides test modules

### Scalability
- Easy to add new features without affecting existing code
- Clear dependency direction (Presentation → Domain ← Data)
- Modular design for potential multi-module setup

## Common Issues & Solutions

### Issue: Gradle sync fails
**Solution**: Ensure JDK 17 is configured in Android Studio
File → Project Structure → SDK Location

### Issue: Hilt errors
**Solution**: Clean and rebuild
Build → Clean Project → Rebuild Project

### Issue: Compose preview doesn't render
**Solution**: Invalidate caches
File → Invalidate Caches / Restart

### Issue: Database errors
**Solution**: Uninstall app from device to reset database
Or increment database version

## Resources

- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Room Database Guide](https://developer.android.com/training/data-storage/room)
- [Hilt Documentation](https://dagger.dev/hilt/)
- [Material 3 Guidelines](https://m3.material.io/)

## Support

For questions or issues specific to this codebase, refer to:
- `PROJECT_STRUCTURE.md` for architecture details
- Code comments for implementation details
- Kotlin docs for language features

---

**Happy Coding!** 🚀

Built by Terragon Labs
