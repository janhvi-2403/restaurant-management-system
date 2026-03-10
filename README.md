# Restaurant App (Android)

## Overview

An Android application built with Java that helps restaurant owners manage their operations on the go. The app provides features for menu management, order processing, and table reservations directly from an Android device.


## Features

- **Menu Management** – Add, edit, and organize dishes.
- **Order System** – View and update orders in real time.
- **Table Reservations** – Manage bookings with a built‑in calendar.
- **User Roles** – Separate interfaces for admin, staff, and customers.
- **Offline Support** – Works without network connectivity and syncs when online.



## Prerequisites

- **Java Development Kit (JDK) 11+**
- **Android Studio Arctic Fox (2020.3.1) or newer**
- **Gradle 7.0+** (handled by Android Studio)
- An Android device or emulator running API level 21 or higher.

## Getting Started

### 1. Clone the repository
```bash
git clone <repository-url>
cd restaurantapp
```

### 2. Open the project in Android Studio
- Launch Android Studio.
- Choose **Open an existing project** and select the `restaurantapp` folder.

### 3. Build the project
- Android Studio will sync Gradle automatically.
- Click **Run** ▶️ or use **Shift+F10** to build and install the app on a connected device or emulator.

### 4. Run the app
- The app will launch on the selected device.
- Sign in with the default credentials (admin / admin123) or create a new account.



## Project Structure
```
restaurantapp/
├─ app/                     # Android app module
│   ├─ src/main/java/       # Java source code
│   │   └─ com/example/    # Package structure
│   ├─ src/main/res/        # Resources (layouts, drawables, values)
│   └─ src/main/AndroidManifest.xml
├─ build.gradle            # Project‑level Gradle file
└─ settings.gradle         # Includes the app module
```

## Testing

- **Unit Tests** – Located in `app/src/test/java/`. Run with `./gradlew test`.
- **Instrumentation Tests** – Located in `app/src/androidTest/java/`. Run with `./gradlew connectedAndroidTest`.

## Contributing

1. Fork the repository.
2. Create a feature branch (`git checkout -b feature/YourFeature`).
3. Commit your changes with clear messages.
4. Open a Pull Request targeting the `main` branch.

Please follow the existing code style and include unit tests for new functionality.

## License

This project is licensed under the MIT License.

##output
![alt text](image-1.png)
![alt text](image.png)
![alt text](image-2.png)
![alt text](image-3.png)
![alt text](image-4.png)
![alt text](image-5.png)
![alt text](image-6.png)
![alt text](image-7.png)
![alt text](image-8.png)
![alt text](image-9.png)
![alt text](image-10.png)