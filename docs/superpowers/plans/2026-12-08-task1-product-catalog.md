# Product Catalog Task 1 Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** A Compose app with splash, product list and product detail screens on dummy data.

**Architecture:** One app module, MVVM. `ProductRepository` → ViewModel (`StateFlow`) → Composable screen. Navigation Compose with string routes; only the product id is passed.

**Tech Stack:** Kotlin 2.2.10, AGP 9.1.1 (built-in Kotlin), Gradle 9.3.1, Compose BOM 2025.12.00, Material 3, navigation-compose 2.9.6, lifecycle 2.10.0, activity-compose 1.12.0, core-ktx 1.17.0, JUnit 4.13.2.

**Spec:** `docs/superpowers/specs/2026-12-08-task1-design.md`

## Global Constraints

- Package and applicationId `com.treinetic.productcatalog`; app name "Product Catalog"
- compileSdk 36, targetSdk 36, minSdk 24, versionCode 1, versionName "1.0"
- Versions live in `gradle/libs.versions.toml`
- All UI strings in `res/values/strings.xml`; icons are local vector drawables
- Screens hold no data or business logic
- `.gitignore` covers `local.properties`, `build/`, `.gradle/`, `.idea/`, `*.jks`, `*.keystore`, `keystore.properties`
- Commit messages: `type: summary`, ending with the session's Co-Authored-By line
- Each feature branch is merged into `main` with `git merge --no-ff` and kept
- Source root below is `app/src/main/java/com/treinetic/productcatalog/`; tests are under `app/src/test/java/com/treinetic/productcatalog/`

## Review Focus

- Back on the list screen exits the app; it never returns to splash
- Tapping a card or the back arrow twice quickly opens one detail screen and never leaves a blank screen
- Rotating on detail keeps the same product
- Long titles and large font size do not clip price or rating
- An unknown product id shows "Product not found", not a crash

---

### Task 1: Project setup (`feature/project-setup`)

**Files:** `settings.gradle.kts`, `build.gradle.kts`, `gradle.properties`, `gradle/libs.versions.toml`, wrapper files, `app/build.gradle.kts`, `app/src/main/AndroidManifest.xml`, `res/values/{strings,themes}.xml`, launcher icon, `MainActivity.kt`, `ui/theme/{Color,Theme,Type}.kt`, `.gitignore`

**Interfaces produced:** `ProductCatalogTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit)`

- [ ] `git init -b main`; commit `.gitignore` and `docs/` as `docs: add task 1 design and plan`; create the branch
- [ ] Write the Gradle files; generate the wrapper with the cached Gradle 9.3.1; write `local.properties` (not committed)
- [ ] Add manifest, theme (light and dark color schemes) and `MainActivity` showing an empty themed `Surface` with edge-to-edge
- [ ] Run `./gradlew :app:assembleDebug` — expect `BUILD SUCCESSFUL`
- [ ] Commit `chore: set up Compose project with Material 3 theme`; merge into `main`

### Task 2: Splash and navigation (`feature/splash-screen`)

**Files:** `navigation/Screen.kt`, `navigation/AppNavHost.kt`, `ui/splash/SplashScreen.kt`, modify `MainActivity.kt`

**Interfaces produced:**
- `sealed class Screen(val route: String)`: `Splash("splash")`, `ProductList("products")`, `ProductDetail("products/{productId}")` with `createRoute(productId: Int): String`
- `AppNavHost()`; `SplashScreen(onFinished: () -> Unit)`

- [ ] Splash: logo and app name centered, calls `onFinished` after 1500 ms in a `LaunchedEffect`
- [ ] NavHost starts at splash, navigates to the list with `popUpTo(Screen.Splash.route) { inclusive = true }`; the list is a placeholder until Task 3
- [ ] Build — expect `BUILD SUCCESSFUL`; commit `feat: add splash screen and navigation host`; merge

### Task 3: Product list (`feature/product-list`)

**Files:** `data/model/Product.kt`, `data/repository/ProductRepository.kt`, `ui/productlist/{ProductListScreen,ProductListViewModel}.kt`, test `data/repository/ProductRepositoryTest.kt`, modify `AppNavHost.kt`

**Interfaces produced:**
- `data class Product(val id: Int, val title: String, val description: String, val category: String, val price: Double, val rating: Double)`
- `class ProductRepository { fun getProducts(): List<Product>; fun getProductById(id: Int): Product? }`
- `ProductListViewModel.products: StateFlow<List<Product>>`
- `ProductListScreen(onProductClick: (Int) -> Unit, viewModel: ProductListViewModel = viewModel())`

- [ ] Write failing tests, run `./gradlew :app:testDebugUnitTest` and see them fail:

```kotlin
private val repository = ProductRepository()

@Test fun products_haveUniqueIds() {
    val ids = repository.getProducts().map { it.id }
    assertTrue(ids.isNotEmpty())
    assertEquals(ids.size, ids.toSet().size)
}

@Test fun getProductById_returnsMatchingProduct() =
    assertEquals(1, repository.getProductById(1)?.id)

@Test fun getProductById_unknownId_returnsNull() =
    assertNull(repository.getProductById(-1))
```

- [ ] Add model and repository (10 dummy products, including one long title); tests pass
- [ ] Screen: `Scaffold` with top app bar, `LazyVerticalGrid(GridCells.Adaptive(300.dp))`, Material 3 `Card` per product, state read with `collectAsStateWithLifecycle()`
- [ ] Build and test; commit `feat: add product list screen with dummy data`; merge

### Task 4: Product detail (`feature/product-detail`)

**Files:** `ui/productdetail/{ProductDetailScreen,ProductDetailViewModel}.kt`, test `ui/productdetail/ProductDetailViewModelTest.kt`, modify `AppNavHost.kt`

**Interfaces produced:**
- `ProductDetailViewModel(savedStateHandle: SavedStateHandle, repository: ProductRepository = ProductRepository())` with `@JvmOverloads`; `product: StateFlow<Product?>`
- `ProductDetailScreen(onBackClick: () -> Unit, viewModel: ProductDetailViewModel = viewModel())`

- [ ] Write failing tests and see them fail:

```kotlin
@Test fun knownId_exposesProduct() =
    assertEquals(2, ProductDetailViewModel(SavedStateHandle(mapOf("productId" to 2))).product.value?.id)

@Test fun unknownId_exposesNull() =
    assertNull(ProductDetailViewModel(SavedStateHandle(mapOf("productId" to -1))).product.value)
```

- [ ] ViewModel; tests pass
- [ ] Screen: top bar with back arrow, scrollable content capped at 600 dp width and centered, "Product not found" when null
- [ ] NavHost: `productId` argument is `NavType.IntType`; card click and back use `dropUnlessResumed` or an equivalent resumed-state guard
- [ ] Build and test; commit `feat: add product detail screen`; merge

### Task 5: Verify on emulator and push

- [ ] `./gradlew :app:testDebugUnitTest :app:assembleDebug :app:lintDebug` — all succeed
- [ ] Install on the Pixel 6 emulator; screenshot splash, list and detail; check each Review Focus item, plus landscape and dark mode
- [ ] Check `git log --graph --all` shows the four feature branches
- [ ] Add the remote the developer provides and `git push -u origin --all`
