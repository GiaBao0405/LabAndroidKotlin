# Lab Android Kotlin

This is a comprehensive Android Kotlin project demonstrating modern Android development practices and architecture patterns.

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/labandroidkotlin/
│   │   ├── activities/          # Activity classes
│   │   ├── adapters/            # RecyclerView adapters
│   │   ├── constants/           # Application constants
│   │   ├── fragments/           # Fragment classes
│   │   ├── models/              # Data models
│   │   ├── network/             # API service interfaces
│   │   ├── repository/          # Data repositories
│   │   ├── utils/               # Utility classes
│   │   └── viewmodels/          # ViewModel classes
│   └── res/                     # Resources (layouts, values, etc.)
├── build.gradle                 # Module-level build configuration
└── proguard-rules.pro          # ProGuard rules
```

## Features

- **MVVM Architecture**: Clean separation of concerns using Model-View-ViewModel pattern
- **Repository Pattern**: Centralized data management
- **RecyclerView**: Efficient list display with custom adapters
- **Fragments**: Modular UI components
- **Navigation**: Activity and Fragment navigation
- **SharedPreferences**: Local data persistence
- **Utility Classes**: Helper functions for common tasks
- **Constants Management**: Centralized configuration

## Technologies Used

- **Language**: Kotlin
- **UI**: XML Layouts, ConstraintLayout
- **Architecture**: MVVM
- **Components**: 
  - Activities & Fragments
  - ViewModel & LiveData
  - RecyclerView
  - SharedPreferences

## Requirements

- Android Studio Arctic Fox or later
- Kotlin 1.9+
- Gradle 7.0+
- Android SDK 21+ (Lollipop)
- Target SDK 34

## Getting Started

1. Clone this repository:
   ```bash
   git clone https://github.com/GiaBao0405/LabAndroidKotlin.git
   ```

2. Open the project in Android Studio

3. Sync Gradle files

4. Run the app on an emulator or physical device

## Project Components

### Models
- **User**: Data class representing user information

### ViewModels
- **MainViewModel**: Manages UI-related data for MainActivity

### Adapters
- **UserAdapter**: RecyclerView adapter for displaying user lists

### Repositories
- **UserRepository**: Handles user data operations

### Utilities
- **StringUtils**: String manipulation helpers
- **PreferenceManager**: SharedPreferences wrapper

### Constants
- **AppConstants**: Application-wide constant values

## License

This project is for educational purposes.

## Author

GiaBao0405
