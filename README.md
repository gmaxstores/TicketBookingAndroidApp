# Overview

As a software engineer, this project was created to strengthen my skills in modern Android development using current best practices and tools. The goal was to design and implement a real-world mobile application that combines user interaction, local data storage, media handling, and clean architectural structure.

The TicketBookingApp is an Android application that allows users to browse events such as concerts, movies, and sporting events, view event details, and manage a simple user profile. Users can create a profile and upload a profile picture either by taking a photo with the device camera or selecting an image from the gallery. Event data and user-related information are stored locally on the device, allowing the app to function without a network connection.

The purpose of creating this app was to gain hands-on experience with Jetpack Compose, local persistence using Room, modern Android navigation, and activity result APIs for camera and gallery access. This project helped reinforce concepts such as state management, UI composition, dependency management, and Android permissions while building a functional and extensible application.

[Software Demo Video](http://youtube.link.goes.here)

# Development Environment

The application was developed using Android Studio with the latest Android Gradle Plugin and built-in Kotlin support. Jetpack Compose was used for the entire user interface, enabling a declarative and modern approach to UI development.

The app was written in Kotlin and makes use of several Android Jetpack libraries, including:

* Jetpack Compose (UI toolkit)
* Navigation Compose (screen navigation)
* Room with KSP (local database storage)
* Coil (image loading in Compose)
* Activity Result APIs (camera and gallery access)

Gradle Version Catalogs (`libs.versions.toml`) were used to manage dependencies and versions in a centralized and maintainable way.

# Useful Websites

The following resources were helpful during the development of this project:

* [Android Developers – Jetpack Compose](https://developer.android.com/jetpack/compose)
* [Android Developers – Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
* [Android Developers – Room Persistence Library](https://developer.android.com/training/data-storage/room)
* [Android Developers – Photo Picker](https://developer.android.com/training/data-storage/shared/photopicker)
* [Coil Documentation](https://coil-kt.github.io/coil/compose/)

# Future Work

There are several features and improvements planned for future development:

* Add event booking functionality with ticket quantity selection
* Implement an admin interface for adding and managing events
* Persist user profile data and profile images permanently using Room or DataStore
* Improve UI polish with animations and Material 3 theming
* Add validation, error handling, and accessibility improvements
* Explore optional cloud sync or authentication features
