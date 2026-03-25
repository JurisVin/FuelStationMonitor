# FuelStationMonitor

FuelStationMonitor (FSM) is an Android application that displays nearby fuel stations and their fuel prices.

The project is designed as a **clean portfolio-ready Android architecture example** built with modern Android development tools.

---

# Screenshots

### Station List – Fuel Type Selection
![Fuel Types](screenshots/station_list_fuel_types.png)

### Station List – Price Display
![Station List](screenshots/station_list_prices.png)

### Station Detail
![Station Detail](screenshots/station_detail_screen.png)

### Settings
![Settings](screenshots/settings_screen.png)

### About
![About](screenshots/about_screen.png)

---

# Features

- List of nearby fuel stations
- Display of multiple fuel types
- Fuel price comparison
- Station detail screen
- Refresh station list
- Settings screen
- Fuel type selector
- Loading state
- Error handling
- Empty state handling

---

# Tech Stack

- Kotlin
- Jetpack Compose
- MVVM Architecture
- Repository Pattern
- Coroutine-based async loading
- Material3 UI

---

# Architecture

The project follows a layered architecture.

## Architecture Diagram

```text
┌──────────────────────────────┐
│ UI Layer                     │
│------------------------------│
│ - StationListScreen          │
│ - StationDetailScreen        │
│ - SettingsScreen             │
│ - AboutScreen                │
│ - Reusable UI Components     │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│ ViewModel Layer              │
│------------------------------│
│ - StationListViewModel       │
│ - SettingsViewModel          │
│ - StationListEvent           │
│ - StationListReducer         │
│ - StationListUiState         │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│ Repository Layer             │
│------------------------------│
│ Active flow:                 │
│ - FuelRepository             │
│                              │
│ Prepared architecture:       │
│ - StationRepository          │
│ - MockStationRepository      │
│ - RealStationRepository      │
│ - RepositoryModule           │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│ Data Source Layer            │
│------------------------------│
│ - FuelRemoteDataSource       │
│ - FuelResponseMapper         │
│ - Mock Fuel Data             │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│ Domain / Model Layer         │
│------------------------------│
│ - FuelStation                │
│ - FuelPrice                  │
│ - FuelType                   │
│ - StationWithPrices          │
│ - Station                    │
└──────────────────────────────┘

---

# Project Purpose

This project was built as part of an Android development portfolio to demonstrate:

- modern Android architecture
- clean separation of layers
- repository pattern
- state management with ViewModels
- Jetpack Compose UI

---

# Author

Yurii