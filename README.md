# Babel Weather

Android weather app built for the Babel technical test.

## Tech

Kotlin, Jetpack Compose, MVVM, Hilt, Retrofit, Room, Coroutines/Flow and Open-Meteo for weather and
geocoding.

## Design choices

- Cities are stored in Room.
- Weather data is fetched when the app starts or when the user refreshes and is kept in memory.
- Weather for saved cities is fetched in parallel using coroutines.
- Geocoding is only used when searching for a city to add.
- Searching the saved city list is done locally.
- If weather loading fails for one city, the city stays in the list and the weather section shows "
  Weather unavailable".

## Build

No API key is required.

Open the project in Android Studio and run the `app` configuration.