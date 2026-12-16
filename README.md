# FinalExam

A simple Android mobile shopping application built with Java and SQLite (`com.mobappdev.finalexamapplication`). It allows customers to register and log in, browse and filter products by name, category, and price range, and save items to a personal wishlist.

## Target User
* **Customer**

## Features
* **Customer Authentication:** Register new accounts and log in using email and password stored in a local SQLite database.
* **Product Search & Custom Filtering:** Browse all available items or filter results by product name, product type (e.g., `gadget`, `stationery`), and price range (minimum and maximum price).
* **Personal Wishlist:** Tap any product in the search results to save it to the logged-in customer's wishlist, and view saved items filtered per user.

## Project Structure
* **Database:** `DatabaseHelper.java` (`SQLiteOpenHelper` managing `customers`, `products`, and `wishlists` tables)
* **Models:** `ProductModel.java`, `WishlistModel.java`
* **Adapters:** `ProductAdapter.java`, `WishlistAdapter.java`
* **Activities & Layouts:**
  * `MainActivity.java` / `activity_main.xml` — Customer login and registration
  * `SearchActivity.java` / `activity_search.xml` — Product search, custom filters, and adding items to wishlist
  * `WishlistActivity.java` / `activity_wishlist.xml` — User-specific wishlist view
  * `product_item.xml` — Row layout for product and wishlist `ListView` items

## Setup & Usage
1. Open the project in Android Studio (Java, Minimum SDK API 24).
2. Run the app on an emulator or physical Android device (no external database setup required; SQLite initializes and populates sample products automatically on first launch).
3. Register a new customer account on the home screen, then log in to search products and manage your wishlist.
