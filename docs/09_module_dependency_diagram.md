# Module Dependency Diagram

```text
       ┌───────────────┐
       │               │
       │    :core      │
       │ (Android Lib) │
       │               │
       └───────▲───────┘
               │
        ┌──────┴──────┐
        │             │
┌───────┴──────┐ ┌────┴─────────┐
│              │ │              │
│  :app-xml    │ │ :app-compose │
│ (Android App)│ │ (Android App)│
│              │ │              │
└──────────────┘ └──────────────┘
```

**Description**:
- `:core`: Contains the data models (`Movie`, `MovieResponse`), Retrofit `ApiService`, and `MovieRepository`. It has zero Android UI dependencies and is unaware of any specific application context.
- `:app-xml`: The legacy XML-based user interface. Depends directly on `:core` to fetch data and process game logic.
- `:app-compose`: The modern Jetpack Compose interface. Depends directly on `:core` to reuse the exact same data logic as the XML app.
