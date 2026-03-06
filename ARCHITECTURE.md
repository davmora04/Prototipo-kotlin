# Arquitectura del Proyecto Restaurandes

## 📁 Estructura de Carpetas

```
Prototipo-kotlin/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/uniandes/restaurandes/
│   │       │   │
│   │       │   ├── 📂 data/                    # Capa de Datos
│   │       │   │   ├── Models.kt              # Modelos: Restaurant, Review
│   │       │   │   └── SampleData.kt          # Datos de ejemplo/mock
│   │       │   │
│   │       │   ├── 📂 ui/
│   │       │   │   │
│   │       │   │   ├── 📂 components/          # Componentes Reutilizables
│   │       │   │   │   └── RestaurantCard.kt  # Tarjeta de restaurante
│   │       │   │   │
│   │       │   │   ├── 📂 screens/             # Pantallas de la App
│   │       │   │   │   ├── LoginScreen.kt
│   │       │   │   │   ├── RegisterScreen.kt
│   │       │   │   │   ├── HomeScreen.kt
│   │       │   │   │   ├── RestaurantDetailScreen.kt
│   │       │   │   │   ├── RestaurantReviewsScreen.kt
│   │       │   │   │   ├── SearchScreen.kt
│   │       │   │   │   ├── FavoritesScreen.kt
│   │       │   │   │   ├── ProfileScreen.kt
│   │       │   │   │   ├── MapScreen.kt
│   │       │   │   │   └── ComparisonScreen.kt
│   │       │   │   │
│   │       │   │   └── 📂 theme/               # Sistema de Diseño
│   │       │   │       ├── Color.kt           # Paleta de colores
│   │       │   │       ├── Type.kt            # Tipografía
│   │       │   │       └── Theme.kt           # Tema Material 3
│   │       │   │
│   │       │   ├── MainActivity.kt             # Activity Principal
│   │       │   ├── Navigation.kt               # Definición de rutas
│   │       │   └── NavGraph.kt                 # Grafo de navegación
│   │       │
│   │       ├── res/
│   │       │   └── values/
│   │       │       ├── strings.xml
│   │       │       └── themes.xml
│   │       │
│   │       └── AndroidManifest.xml
│   │
│   ├── build.gradle.kts                        # Configuración del módulo
│   └── proguard-rules.pro
│
├── build.gradle.kts                            # Configuración del proyecto
├── settings.gradle.kts                         # Settings de Gradle
├── gradle.properties                           # Propiedades de Gradle
├── .gitignore
├── README.md                                   # Documentación principal
└── SETUP.md                                    # Guía de configuración

```

## 🎯 Flujo de Navegación

```
┌─────────────┐
│   Login     │ ──────────┐
└─────────────┘           │
       │                  │
       │ Login/Register   │
       ▼                  │
┌─────────────┐           │
│   Register  │ ──────────┤
└─────────────┘           │
                          ▼
                   ┌─────────────┐
            ┌──────┤    Home     │◄─────┐
            │      └─────────────┘      │
            │             │              │
            │      Click Restaurant     │
            │             ▼              │
            │      ┌─────────────┐      │
            │      │   Detail    │      │
            │      └─────────────┘      │
            │             │              │
            │      Click Reviews        │
            │             ▼              │
            │      ┌─────────────┐      │
            │      │   Reviews   │      │
            │      └─────────────┘      │
            │                           │
            ├──────► Search ────────────┤
            │                           │
            ├──────► Favorites ─────────┤
            │                           │
            ├──────► Profile ───────────┤
            │                           │
            └──────► Map ───────────────┘
                    
```

## 🎨 Sistema de Diseño (Design System)

### Colores Principales
```kotlin
Primary   = #D35400  // Naranja cálido - botones, acentos
Secondary = #F4B183  // Durazno - elementos secundarios
Accent    = #C0392B  // Rojo - favoritos, alertas
```

### Colores de Fondo
```kotlin
Background = #FFF8F2  // Crema - fondo general
Surface    = #FFFFFF  // Blanco - tarjetas
```

### Colores de Texto
```kotlin
TextPrimary   = #2D2A26  // Gris oscuro - texto principal
TextSecondary = #6B6762  // Gris medio - texto secundario
```

### Colores de Estado
```kotlin
StatusOpen   = #2E8B57  // Verde - restaurante abierto
StatusClosed = #C0392B  // Rojo - restaurante cerrado
BorderLight  = #E8E0D8  // Gris claro - bordes
```

## 🧩 Componentes Principales

### RestaurantCard
Tarjeta reutilizable que muestra:
- Imagen placeholder del restaurante
- Nombre y categoría
- Rating con estrellas
- Nivel de precio ($, $$, $$$)
- Estado (Abierto/Cerrado)

### BottomNavigationBar
Barra de navegación inferior con 4 tabs:
- Home (Inicio)
- Map (Mapa)
- Search (Búsqueda)
- Favorites (Favoritos)

## 📱 Pantallas y sus Responsabilidades

| Pantalla | Responsabilidad | Navegación |
|----------|----------------|------------|
| **LoginScreen** | Autenticación de usuario | → Home / Register |
| **RegisterScreen** | Registro de nuevos usuarios | → Home / Login |
| **HomeScreen** | Lista principal de restaurantes con filtros | → Detail / Search / Profile |
| **RestaurantDetailScreen** | Información completa del restaurante | ← Back |
| **RestaurantReviewsScreen** | Lista de reseñas del restaurante | ← Back |
| **SearchScreen** | Búsqueda en tiempo real | → Detail |
| **FavoritesScreen** | Restaurantes guardados como favoritos | → Detail |
| **ProfileScreen** | Perfil y estadísticas del usuario | → Login (logout) |
| **MapScreen** | Vista de mapa (placeholder) | ← Back |
| **ComparisonScreen** | Comparación lado a lado de 2 restaurantes | → Detail |

## 🔄 Flujo de Datos

```
┌──────────────┐
│ SampleData   │  ← Datos mock estáticos
└──────────────┘
       │
       │ Proporciona
       ▼
┌──────────────┐
│   Screens    │  ← Pantallas consumen datos
└──────────────┘
       │
       │ Usan
       ▼
┌──────────────┐
│ Components   │  ← Componentes reutilizables
└──────────────┘
```

## 🎭 Patrones de Diseño Utilizados

1. **Composición**: UI declarativa con Jetpack Compose
2. **Navigation Component**: Navegación tipo-segura entre pantallas
3. **Material Design 3**: Sistema de diseño moderno
4. **Single Activity**: Una sola Activity, múltiples Composables

## 🚀 Tecnologías y Librerías

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| Kotlin | 1.9.20 | Lenguaje de programación |
| Jetpack Compose | 2024.02.00 | Framework UI declarativo |
| Material 3 | Latest | Sistema de diseño |
| Navigation Compose | 2.7.7 | Navegación entre pantallas |
| Coil | 2.5.0 | Carga de imágenes |
| AndroidX Core | 1.12.0 | Librerías Android core |

## 📊 Modelos de Datos

### Restaurant
```kotlin
data class Restaurant(
    id: Int,
    name: String,
    category: String,
    rating: Double,
    priceLevel: String,     // $, $$, $$$
    isOpen: Boolean,
    description: String,
    location: String,
    hours: String,
    phone: String,
    imageUrl: String,
    reviewCount: Int
)
```

### Review
```kotlin
data class Review(
    id: Int,
    restaurantId: Int,
    userName: String,
    rating: Double,
    comment: String,
    daysAgo: String,
    userInitials: String
)
```

## 🎯 Características Clave

✅ **Material Design 3** - Diseño moderno y consistente
✅ **Navegación Completa** - 12 pantallas interconectadas
✅ **Filtros Dinámicos** - Búsqueda y filtrado en tiempo real
✅ **Componentes Reutilizables** - DRY principle
✅ **Theme Personalizado** - Colores y tipografía de marca
✅ **Estados de UI** - Empty states, loading, success
✅ **Responsive Design** - Adaptable a diferentes tamaños

## 🔮 Próximos Pasos Sugeridos

1. **Backend Integration**
   - API REST para restaurantes
   - Autenticación con Firebase/JWT
   - Base de datos real

2. **Características Avanzadas**
   - Google Maps integration
   - Imágenes reales con Coil
   - Persistencia con Room
   - Favoritos persistentes

3. **Mejoras UX**
   - Animaciones de transición
   - Pull-to-refresh
   - Modo oscuro
   - Filtros avanzados

4. **Testing**
   - Unit tests
   - UI tests con Compose Testing
   - Integration tests

---

📝 **Nota**: Este es un prototipo funcional diseñado para demostración de capacidades UI/UX con Kotlin y Jetpack Compose.
