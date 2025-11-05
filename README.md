# Family Tree - Android Application

A comprehensive, MyHeritage-inspired family tree management application built with Jetpack Compose and modern Android development practices.

## Features

### Interactive Family Tree
- **Drag, Pan, and Zoom**: Smooth gesture-based navigation through your family tree
- **Multiple Layouts**: Ancestor, Descendant, Fan Chart, and Hourglass views
- **Visual Connections**: Clear relationship lines connecting family members
- **Person Cards**: Rich person nodes with photos, names, and life spans

### Home Dashboard
- **Statistics**: Quick overview of total people, photos, and generations
- **Quick Actions**: Fast access to tree view, photos, search, and import
- **Recent Activity**: Latest additions and updates to your family tree

### Database & Architecture
- **Clean Architecture**: Separated Data, Domain, and Presentation layers
- **Room Database**: Local SQLite database with type-safe queries
- **MVVM Pattern**: ViewModel-based state management
- **Hilt DI**: Dependency injection for testability and maintainability

### Design System
- **Material 3**: Latest Material Design guidelines
- **Custom Theme**: Heritage-inspired color palette (teal, amber, cream)
- **Elegant Typography**: Serif headings, sans-serif body text
- **Card-based UI**: Clean, modern interface with subtle shadows

## Technology Stack

- **Language**: Kotlin 1.9+
- **UI**: Jetpack Compose with Material 3
- **Architecture**: MVVM + Clean Architecture
- **DI**: Hilt/Dagger
- **Database**: Room
- **Async**: Coroutines + Flow
- **Navigation**: Navigation Component
- **Image Loading**: Coil
- **Charts**: Vico

## Project Structure

See [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md) for detailed documentation.

```
app/
├── data/           # Room database, DAOs, repositories
├── domain/         # Business models and repository interfaces
├── presentation/   # UI screens, ViewModels, themes
└── di/            # Dependency injection modules
```

## Setup

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17+
- Android SDK API 34

### Installation
1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd repo
   ```

2. Open in Android Studio

3. Update Google Maps API key in `AndroidManifest.xml`:
   ```xml
   <meta-data
       android:name="com.google.android.geo.API_KEY"
       android:value="YOUR_API_KEY_HERE" />
   ```

4. Sync Gradle and run the app

## Configuration

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34

## Roadmap

### Phase 1 - Core Features (Current)
- ✅ Project setup with Clean Architecture
- ✅ Room database schema
- ✅ Material 3 theme
- ✅ Home dashboard
- ✅ Interactive tree canvas
- 🔄 Person profile screen
- 🔄 Add/Edit person functionality

### Phase 2 - Essential Features
- ⏳ Relationship management
- ⏳ Photo gallery
- ⏳ Search functionality
- ⏳ GEDCOM import/export

### Phase 3 - Advanced Features
- ⏳ Timeline view
- ⏳ Map view with locations
- ⏳ Photo tagging
- ⏳ PDF reports
- ⏳ Cloud sync

## Contributing

This is a Terragon Labs project. For contributions, please follow the standard Git workflow:
1. Create a feature branch
2. Make your changes
3. Submit a pull request

## License

Proprietary - Terragon Labs

## Support

For questions or issues, please contact Terragon Labs.

---

Built with ❤️ by Terragon Labs