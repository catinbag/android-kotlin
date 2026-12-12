# AndroidKotlin

One movie catalog, rewritten from Java to Kotlin. The project continues lectures 6-7: the same 20 movies, the same fragments and the `movieId` argument. Lecture 8 shows how Kotlin simplifies data, actions and UI code, and ends with a mandatory Compose demo. The menu opens five screens: Kotlin basics, Kotlin features, Compose components, the catalog and favorites.

## Modules

| Module | What it shows |
|---|---|
| `core` | Kotlin model (`Movie`, `Genre`), local data of 23 movies, an in-memory repository. Local copies of the old Java `Movie` and `Genre` in their original package for comparison |
| `kotlin-basics` | `val` and `var`, type inference, functions, string templates, `data class` with nullable and required descriptions, `?.` and `?:`, lambdas, `filter`, `map`. Each file keeps a thin `main()` |
| `kotlin-features` | The `Movie.label()` extension, `MovieCardState.copy()`, `by lazy` with a reset, reading a Java object from Kotlin |
| `compose-demo` | Short Compose components (`MovieSummary`, `FavoriteButton`, `MovieCard`), an isolated `FavoriteDemo`, catalog, favorites and details screens, a shared `MoviesViewModel` |
| `app` | The only launcher. A Views host, the demo menu, two results screens for the Kotlin examples, the XML navigation graph |

Dependencies: `kotlin-basics` → `core`, `kotlin-features` → `core`, `compose-demo` → `core`, `kotlin-basics`, `kotlin-features`, `app` → all four. The JVM modules do not import Android or Compose.

## Find a demo

A menu button opens one destination of the graph `app/src/main/res/navigation/main_nav.xml`. Compose screens live in fragments of `compose-demo` through `ComposeView`; the `app` subclasses perform the transitions.

| Menu entry | Fragment | Screen code |
|---|---|---|
| Основы Kotlin | `KotlinBasicsFragment` (`app`) | results of `kotlin-basics` functions, threshold 2018/2020, list 1/2 |
| Возможности Kotlin | `KotlinFeaturesFragment` (`app`) | `label()`, `copy()`, the `by lazy` journal, Java object |
| Компоненты Compose | `FavoriteDemoFragment` (`compose-demo`) | `FavoriteDemoScreen`: one local flag, two presses |
| Фильмы | `CatalogListFragment` (`app`, extends `MovieListFragment`) | `MovieListScreen`, threshold Все/2018+/2020+ |
| Избранное | `CatalogFavoritesFragment` (`app`, extends `FavoritesFragment`) | `FavoritesScreen` with an empty state |
| (details) | `MovieDetailsFragment` (`compose-demo`) | `MovieDetailsScreen` by the required `movieId` argument |

## What each module demonstrates

- **`core`**: a Kotlin `data class Movie` compares all constructor properties; the Java copy compares only `id`. Lookup, selection, favorites and list keys use `id`. `Movies` keeps ids 1-20 from lectures 6-7 and teaching movies 21-23.
- **`kotlin-basics`**: `declarationsDemo`, `formatMovie`, two `BasicMovie` types (nullable and required, separate packages), `displayDescription`, `recentMovies` and `movieLabels` over two ready inputs.
- **`kotlin-features`**: an extension builds the same label as `formatMovie`; `copy(isFavorite = true)` creates a new state and keeps the original; `LazyDemoOwner` creates its movie once per owner and a reset makes a new owner; `movie.title` and `movie.getTitle()` read the Java copy.
- **`compose-demo`**: `MovieSummary` shows `Card`, `Column`, `Text`, named arguments, `Modifier` and the content lambda; `FavoriteButton` separates the action `onClick` from the button content; `FavoriteDemo` keys one local flag to `movie.id` with `rememberSaveable`; `MovieListScreen` uses a `LazyColumn` with stable `movie.id` keys and a visible favorite marker; `MoviesViewModel` keeps favorites and the threshold for the whole Activity and publishes a new observable `Set` on every change.
- **`app`**: the menu, results screens with ready controls, the navigation graph with the required `movieId: long` argument and the fallback screens «Фильм не найден» and «В избранном пока нет фильмов».

## Run

Open the project in Android Studio, select Gradle JDK 17 and run the `app` configuration. Or from the command line:

```
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
./gradlew :app:installDebug
```

The app installs and opens the menu. The lecture shows a prepared installation without a rebuild.

## Test

```
./gradlew test
```

22 JUnit tests in `core`, `kotlin-basics` and `kotlin-features` cover equality, selection, labels, `copy()` and `lazy` (plus one template test in `app`). The screens have no UI tests.

## Requirements

- JDK 17
- Android SDK 34 (`minSdk` 26)
- The Gradle wrapper in this repository (8.1). Plugin and library versions are in `gradle/libs.versions.toml`.

Versions are classroom candidates: AGP 8.1.1, Kotlin 1.9.22, Compose Compiler 1.5.10, Compose libraries 1.5.4, Material 3 1.1.2. The KGP full-support table for this Kotlin range ends at AGP 8.1.0; the classroom requires AGP 8.1.1, and the build check is the author's.

## Notes

- Favorites and the year threshold live in the Activity-scoped `MoviesViewModel`. They survive navigation and rotation within the process and reset after the process terminates.
- `rememberSaveable` in `FavoriteDemo` saves one simple flag of the screen. It is saved instance state, not a database.
- The `FavoriteDemo` flag is separate from the catalog favorites; the same `MovieCard` component is used in both places.
- Movies 21-23 are teaching movies («Радиомаяк», «Ночной архив», «Пустой зал» with a `null` description). Their genre and rating are placeholders.
- Not covered: network, database, images from the network, DI, coroutines, `Flow`, Navigation Compose, Safe Args, deep links.
