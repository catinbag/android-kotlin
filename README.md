# AndroidKotlin

Demo project for lecture 8: the movie catalog from lectures 6-7 rewritten in Kotlin,
with a mandatory Compose components demo. Students know Java; the lecturer shows the code.

## Modules

| Module | Type | Content |
|---|---|---|
| `core` | Kotlin/JVM + Java | Kotlin `Movie`/`Genre`, local data (23 movies), in-memory repository; local copies of the old Java `Movie`/`Genre` in `org.demo.fragments.core.model` |
| `kotlin-basics` | Kotlin/JVM | Declarations, functions, string templates, `BasicMovie` (nullable and required), `displayDescription`, `filter`/`map` |
| `kotlin-features` | Kotlin/JVM | `Movie.label()` extension, `MovieCardState.copy()`, `by lazy`, reading a Java object |
| `compose-demo` | Android library | `MovieSummary`, `FavoriteButton`, `MovieCard`, `FavoriteDemo`, catalog/favorites/details screens, shared `MoviesViewModel` |
| `app` | Android application | Views host, demo menu, results screens for the Kotlin examples, XML navigation graph |

Dependencies: `kotlin-basics` → `core`; `kotlin-features` → `core`;
`compose-demo` → `core`, `kotlin-basics`, `kotlin-features`; `app` → all four.
No cycles. The JVM modules do not import Android or Compose.

## Versions (classroom candidates)

| Tool | Version |
|---|---|
| AGP | 8.1.1 |
| Gradle (wrapper) | 8.1 |
| JDK | 17 (Java and Kotlin JVM target 17 in every module) |
| SDK | minSdk 26, compileSdk 34, targetSdk 34 |
| Kotlin Gradle plugin | 1.9.22 |
| Compose Compiler | 1.5.10 (via `composeOptions.kotlinCompilerExtensionVersion`) |
| Compose UI/runtime/foundation/tooling | 1.5.4 |
| Compose Material 3 | 1.1.2 |
| AppCompat / Core KTX | 1.6.1 / 1.12.0 |
| Material Components | 1.10.0 (not in the lecture version table; keeps the wizard Material3 theme) |
| Fragment KTX / Navigation Fragment KTX | 1.6.2 / 2.7.7 |
| Lifecycle ViewModel | 2.6.2 |
| JUnit | 4.13.2 |

Compatibility note: the KGP full-support table for Kotlin 1.9.20-1.9.25 ends at
AGP 8.1.0, and the classroom requires AGP 8.1.1. The whole version set is a candidate:
the author has verified the build, but the KGP/AGP boundary above the table stays visible.

## Build and run

```
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
./gradlew :app:assembleDebug
./gradlew test          # JVM tests of core, kotlin-basics, kotlin-features
./gradlew :app:installDebug   # with a device or emulator connected
```

In Android Studio select Gradle JDK 17 and sync before the first build.

## State limits

- Favorites and the year threshold live in the Activity-scoped `MoviesViewModel`.
  They survive navigation and rotation within the process.
- After the process terminates, favorites reset. This demo keeps everything in memory.
- `rememberSaveable` in `FavoriteDemo` saves one simple flag for the screen.
  It is a saved-instance-state mechanism, not a database.

## Teaching data

- Movies 1-20 preserve the ids and field values of `android-navigation/core`.
- Movies 21-23 are teaching movies: "Радиомаяк" (2024), "Ночной архив" (2018),
  "Пустой зал" (2021, description `null`). Their genre and rating are placeholders.
- Movie identity is the `id`: lookup, selection, favorites and list keys use it.
  The Kotlin data class compares all constructor properties; the Java copy compares only `id`.
