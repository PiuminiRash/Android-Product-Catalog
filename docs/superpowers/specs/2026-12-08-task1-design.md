# Product Catalog: Task 1 design

## Intent
Task 1 of the December 2026 intern KPI: a native Android "Product Catalog" app. It is graded, and
the code has to be explained in the Task 5 demo, so it stays simple and readable.

## Goals
- Splash, product list (dummy data) and product detail screens in Jetpack Compose
- Navigation Compose, Material 3, works on different screen sizes
- MVVM structure from the start
- Builds and runs with no errors or crashes
- Git with clear commit messages and one branch per feature

## Not in this task
Retrofit and loading/error states (Task 2), Room and favorites (Task 3), Hilt, search and filter
(Task 4), tests required by the KPI, README and release build (Task 5).

## Approaches
- **One app module with MVVM packages (chosen).** Clear layers with little setup.
- One app module, screens reading dummy data directly. Less code now, but MVVM was asked for.
- Separate Gradle modules per layer. Too much setup for three screens.

## Structure
Package `com.treinetic.productcatalog`:

```
MainActivity.kt
data/
  model/Product.kt
  repository/ProductRepository.kt     dummy data lives here
navigation/
  AppNavHost.kt
  Screen.kt                           route definitions
ui/
  splash/SplashScreen.kt
  productlist/ProductListScreen.kt
  productlist/ProductListViewModel.kt
  productdetail/ProductDetailScreen.kt
  productdetail/ProductDetailViewModel.kt
  theme/
```

Data flows one way: Repository → ViewModel (`StateFlow`) → Screen. Screens hold no data or
business logic. Splash has no ViewModel because it has no data.

## Screens
- **Splash:** logo and app name, then the list. Back does not return to it.
- **List:** cards with placeholder image, title, category, price and rating. One column on phones,
  more on wider screens.
- **Detail:** larger image, title, category, price, rating, description and a back button. Only the
  product id is passed through navigation.

`Product` uses the dummyjson.com field names. Theme supports light and dark mode.

## Git
`main` plus `feature/project-setup`, `feature/splash-screen`, `feature/product-list` and
`feature/product-detail`. Each is merged into `main` and kept. The remote is an empty repository
whose URL the developer provides.

## Left to the builder
Library versions, minimum SDK, colors, spacing and the dummy product content.
