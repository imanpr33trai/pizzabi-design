# Pizzabi — Artisanal Pizza App Progress

## Design & Architecture Overview
Faithful Jetpack Compose + Material 3 implementation of the **Pizzabi** artisanal wood-fired pizza experience from the Stitch HTML designs in `design/`.

### Palette & Typography
- **Light Theme:** Warm Cream Background (`#F7F3EA`), Pure White Surface (`#FFFFFF`), Warm Sand Container (`#F0ECE2`), Subtle Border (`#E7E0D4`), Espresso Ink (`#30251F`), Deep Olive Brand (`#263A30`), Terracotta CTA (`#C65B3D`), Brass Accent (`#C6A15B`), Sage (`#84947B` / `#52734F`).
- **Dark Theme:** Forest Charcoal Background (`#141B17`), Deep Pine Surface (`#1D2721`), Elevated Pine (`#253128`), Border (`#38443A`), Warm Cream Text (`#F4F0E7`), Terracotta Dark (`#D47656`), Sage Dark (`#91B18A`), Brass Dark (`#D6B875`).
- **Typography:** Bundled `Plus Jakarta Sans` font family (`res/font/plus_jakarta_sans.ttf`).

---

## Screen & Feature Progress

| # | Screen / Module | Source Design | Status | Key Features |
|---|---|---|---|---|
| 1 | **Theme, Typography & Assets** | All HTML designs | Completed | Light/Dark artisanal color tokens, `Plus Jakarta Sans`, custom adaptive launcher icon, bundled food drawables + Coil hotlink loading |
| 2 | **Data Models, Local Persistence & State** | All HTML designs | Completed | Room database (Cart items, Favorites), DataStore (Theme preference, Promo state, Address, Delivery Note), shared `PizzabiViewModel` |
| 3 | **Home Screen** | `Pizzabi_-_Home_Screen__Artisanal_Redesign_.html` | Completed | Top header with logo/theme toggle/profile, delivery address bar + 25–35 min badge, search + voice/filter bar, Deep Olive 20% OFF hero banner (`PIZZABI20`), 7 horizontal category chips, Popular Artisanal pizza cards, Signature Sides horizontal split card, live toast feedback, 5-tab bottom navigation + tablet rail |
| 4 | **Pizza Customizer** | `Pizzabi_-_Pizza_Customizer__Artisanal_Redesign_.html` | Completed | Immersive pizza showcase with interactive 360° drag-to-rotate gesture, Chef's Choice & favorite toggle, prep/calorie pills, Size selector (`Personal 10"`, `Medium 12"`, `Large 14"`), Artisan Crust selector, Extra Toppings checkboxes, Special Cooking Instructions (120 char limit), sticky bottom stepper + live dynamic Add to Cart bar |
| 5 | **Shopping Cart** | `Pizzabi_-_Shopping_Cart__Artisanal_Redesign_.html` | Completed | Ownership header (`Alex's Artisan Feast • Active`) + Clear Cart, Free Delivery milestone progress bar, cart item rows with veg/non-veg indicator + quantity steppers + delete removal, Chef Recommends horizontal pairing strip, `PIZZABI20` promo code box, Order Summary breakdown, sticky Checkout CTA + payment confirmation sheet |
| 6 | **Live Order Tracking** | `Pizzabi_-_Live_Order_Tracking__Artisanal_Redesign_.html` | Completed | Live In Oven hero card (`#PZB-89241`, 850°F brick oven photo, segmented progress bar), 5-step interactive Order Timeline, Marco Valenti courier card with Call/Chat dialogs, Delivery Address tile with Add Note, expandable Order Items accordion, Help & Receipt dialogs, Crust Guarantee rules dialog |
| 7 | **Categories Screen** | Home Bottom Nav (`Categories`) | Completed | All 7 curated categories with item counts, quick add & tap-to-customize |
| 8 | **Orders History Screen** | Home Bottom Nav (`Orders`) | Completed | Active order live status banner linking to Live Order Tracking, past orders list with one-tap Reorder |
| 9 | **Profile Screen** | Home Bottom Nav (`Profile`) | Completed | Alex Rivera profile card, saved delivery addresses link, favorite pizzas, dark theme toggle, payment methods link, Crust Guarantee |
| 10 | **Cart Review** | `Pizzabi_-_Cart_Review.html` | Completed | Order review hub with delivery/pickup switch banner, 2-column order items + inline quantity/customize controls, Chef's Instructions editor, `PIZZABI20` & Curbside 10% savings breakdown, sticky payment CTA |
| 11 | **Delivery Details** | `Pizzabi_-_Delivery_Details.html` | Completed | Delivery zone map card (8 mi radius badge), saved addresses list with edit/delete/default & out-of-range detection, Drop-Off Preferences (`Leave at Door`, `Hand It to Me`, `Call on Arrival`), sticky confirm CTA |
| 12 | **Add Delivery Address** | `Pizzabi_-_Add_Delivery_Address.html` | Completed | Interactive delivery map pin card with GPS/Zone test, recipient & phone validation, street/apt/locality/city/postal fields, `Home`/`Work`/`Other` tags, default toggle, sticky save CTA |
| 13 | **Delivery Radius Alert** | `Pizzabi_-_Delivery_Radius_Alert.html` | Completed | Out-of-zone diagnostic radar card (`11.4 mi` vs `8.0 mi`), 15m held hearth slot countdown, Curbside Pickup switcher with 10% bonus discount, alternative saved address CTA |
| 14 | **Payment Method** | `Pizzabi_-_Payment_Method.html` | Completed | Deep olive Amount Due hero, Razorpay Verified Gateway banner, UPI 3-app mosaic + saved `alex@okaxis`, Vaulted Visa with CVV toggle & Add Card dialog, NetBanking grid + 50+ banks drawer, Contactless COD, outcome selector |
| 15 | **Payment Processing** | `Pizzabi_-_Payment_Processing.html` | Completed | Animated Compose Canvas progress ring, pulsating flame badge, anti-duplicate BackHandler guard, 3-step live gateway handshake timeline & countdown routing |
| 16 | **Payment Status** | `Pizzabi_-_Payment_Status.html` | Completed | Segmented `Payment Failed` & `Awaiting Bank` modes, 10m hearth hold countdown, quick retry method radio options, copyable `pay_...` trace dossier, live bank webhook check |
| 17 | **Payment Success** | `Pizzabi_-_Payment_Success.html` | Completed | Animated Canvas confetti burst & halo crest, Kitchen Live Status 4-stage card, Transaction Receipt Bento Box with copyable order ID & Tax Invoice dialog, Hearth Craft teaser |
| 18 | **Oven Slot Expired** | `Pizzabi_-_Oven_Slot_Expired.html` | Completed | Custom Canvas brick oven illustration with `TimerOff` badge, `Always Baked Fresh` sourdough banner, Live Deck quick-add pizza cards |
| 19 | **Favorites** | `Pizzabi_-_Favorites.html` | Completed | Saved artisanal pies & treats hero cards, heart remove with timed Undo snackbar, `Add all` to cart, per-card `Add to Cart` feedback, empty state + `Restore Saved Items` |
| 20 | **Search** | `Pizzabi_-_Search.html` | Completed | Dedicated search bar, removable Recent Searches chips + `Clear all`, Popular Right Now discovery tags, Quick Cravings `+ Add` / `Added` cards, filter tune button |
| 21 | **Search Results & Filters** | `Pizzabi_-_Search_Results___Filters.html` | Completed | Live search results cards with rating/dietary badges, sort selector, quantity steppers, and interactive `Filter Menu` sheet (dietary toggles, `$10–$30` price slider, rating filter, `7:45 PM Slot` switch) |
| 22 | **Category Products** | `Pizzabi_-_Category_Products.html` | Completed | Collection header badge & subtitle, quick filters (`All`, `Vegetarian`, `Spicy`, `Chef's Pick`), hero product cards with live `- qty +` steppers synced to cart |
| 23 | **Categories (2-Col Editorial Grid)** | `Pizzabi_-_Categories.html` | Completed | 6 curated food collections (`Wood-Fired Classics`, `Romana Crispy`, `Gourmet Calzones`, `Artisanal Sides`, `Fresh Salads`, `Dolci & Drinks`) in a 2-column / 3-column tablet grid with search + dual-design switcher (`2-Col Grid` / `Classic List`) |
| 24 | **Hideable Design Switcher** | Cross-screen utility | Completed | Right-edge floating `Designs` pill that hides into a subtle edge tab and opens a switcher sheet for duplicate screen variants (`Categories`, `Search & Filter`, `Favorites`) and quick screen jumping |
| 25 | **Build & Verification** | Project-wide | Completed | Compiled with `compile_applet` and verified with JVM unit tests (`gradle :app:testDebugUnitTest --tests "com.example.ExampleUnitTest"`) |
