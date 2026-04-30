# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run Commands

```bash
# Assemble debug APK
./gradlew assembleDebug

# Install on connected device/emulator
./gradlew installDebug

# Run unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest

# Run a single unit test class
./gradlew test --tests "com.example.gsb_visites.ExampleUnitTest"

# Clean build
./gradlew clean assembleDebug
```

## Architecture

Single-module Android app (Java, minSdk 28) using MVVM + Repository pattern with Hilt dependency injection.

**Layer flow:** Fragment → ViewModel → Repository → (GsbApi via Retrofit | TokenManager via SharedPreferences)

### Dependency Injection

Hilt is the DI framework. Entry points:
- `App.java` — `@HiltAndroidApp`
- Fragments — `@AndroidEntryPoint`
- ViewModels — `@HiltViewModel` with `@Inject` constructor

`NetworkModule` provides `Retrofit` and `GsbApi` as singletons via `RetrofitClientInstance`. Classes with `@Inject` constructors (`TokenManager`, `VisiteurRepository`, `PraticienRepository`) are automatically provided by Hilt without a `@Provides` method.

### Network

- **Base URL:** `RetrofitClientInstance.java` — update `BASE_URL` when the backend changes
- **Auth:** `TokenManager` persists the JWT in `SharedPreferences` (`gsb_prefs`). Authenticated endpoints receive `"Bearer <token>"` via `@Header("Authorization")` parameter on each API method in `GsbApi`
- **Logging:** OkHttp `HttpLoggingInterceptor` at `BODY` level (logs full request/response in Logcat)

### Callback pattern

Repository methods are **void** and take a callback interface defined as an inner interface (e.g. `VisiteurRepository.LoginCallback`, `PraticienRepository.PraticienCallback`). The ViewModel holds persistent `MutableLiveData` fields and posts values from the callback. Fragments observe those LiveData fields — they do **not** observe a LiveData returned directly by the ViewModel method.

### Navigation

Single-Activity (`MainActivity`) with a `NavHostFragment`. Graph defined in `res/navigation/nav_graph.xml`. Uses Safe Args — always use generated `Directions` classes for navigation actions.

### API endpoints (GsbApi.java)

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| POST | `connexion` | No | Login — body: `LoginRequest`, response: `Visiteur` (with token) |
| GET | `praticiens` | Bearer | List all praticiens |

### Key model notes

- `LoginRequest` — sent in login body (email + mdp only, no token field)
- `Visiteur` — login response (email, mdp, token); also stored in `VisiteurRepository.visiteurLiveData`
- `Praticien` — fields: id, nom, prenom, adresse, cp, ville, tel — all `@SerializedName` annotated; adjust if the API uses different field names
