# BuildMitra - Building Materials Estimator

An Android application for estimating building materials requirements and costs.

## Project Structure

```
BuildMitra/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/buildmitra/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── BuildMitraApplication.kt
│   │   │   │   ├── di/
│   │   │   │   │   ├── DatabaseModule.kt
│   │   │   │   │   └── RepositoryModule.kt
│   │   │   │   ├── data/
│   │   │   │   │   ├── dao/
│   │   │   │   │   ├── database/
│   │   │   │   │   ├── models/
│   │   │   │   │   └── repository/
│   │   │   │   ├── ui/
│   │   │   │   │   └── theme/
│   │   │   │   └── viewmodel/
│   │   │   └── AndroidManifest.xml
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
└── README.md
```

## Features

- ✅ Material database management
- ✅ Project creation and tracking
- ✅ Cost estimation for materials
- ✅ Local data persistence
- ✅ Modern Material Design 3 UI
- ✅ MVVM architecture

## Tech Stack

- **Language**: Kotlin
- **Architecture**: MVVM
- **UI Framework**: Jetpack Compose + Material Design 3
- **Database**: Room
- **Network**: Retrofit + OkHttp (optional)
- **Dependency Injection**: Dagger Hilt
- **Async**: Coroutines & Flow

## Prerequisites

- Android Studio (latest version)
- Java 11+
- Android SDK 26+
- Gradle 8.1+

## Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/buildmitraur/BuildMitra.git
cd BuildMitra
```

### 2. Open in Android Studio
- Launch Android Studio
- Select "Open an existing Android Studio project"
- Navigate to the BuildMitra directory

### 3. Sync Gradle
- Android Studio will automatically prompt you to sync
- Click "Sync Now" if it doesn't appear automatically

### 4. Build & Run
- Connect an Android device or start an emulator (API 26+)
- Press `Shift + F10` or click Run → Run 'app'

## Architecture Overview

### Data Layer
- **Models**: Material, Project, Estimate (Room entities)
- **DAOs**: MaterialDao, ProjectDao, EstimateDao
- **Database**: AppDatabase (Room database)
- **Repository**: MaterialRepository, ProjectRepository, EstimateRepository

### UI Layer
- **Jetpack Compose** for modern UI
- **Material Design 3** components
- **Theme**: Light/Dark mode support

### ViewModel Layer
- **MaterialViewModel**: Manages material data
- **ProjectViewModel**: Manages project data
- **EstimateViewModel**: Manages estimate data

### Dependency Injection
- **DatabaseModule**: Provides Room database instances
- **RepositoryModule**: Provides repository instances
- **Hilt**: Manages dependency injection

## Development Workflow

1. **Create UI Screens** - Build Compose screens for Projects, Materials, and Estimates
2. **Connect ViewModels** - Link UI screens to ViewModels
3. **Implement Features** - Add business logic in repositories
4. **Test** - Write unit and UI tests
5. **Deploy** - Build APK and publish

## API Integration (Optional)

To integrate with a backend API:

1. Create Retrofit service interfaces in `data/remote/`
2. Update repositories to use API calls
3. Implement offline caching with Room

## Testing

```bash
# Run unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest
```

## Build APK

```bash
# Debug APK
./gradlew assembleDebug

# Release APK
./gradlew assembleRelease
```

## Contributing

1. Create a feature branch
2. Commit your changes
3. Push to the branch
4. Open a Pull Request

## License

MIT License

## Support

For issues and feature requests, please open an issue on GitHub.
