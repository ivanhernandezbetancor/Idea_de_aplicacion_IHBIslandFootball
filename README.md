<div align="center">

# 👕 IHB Island Football

**Aplicación Android para coleccionar camisetas de fútbol**

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)
![Room](https://img.shields.io/badge/Room-003B57?style=for-the-badge&logo=sqlite&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android%20Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)

**Módulo:** Programación Multimedia y Dispositivos Móviles  
**Unidad de Trabajo Nº2:** Compose, MVVM y Room (MVP)

2º DAM · CIFP Villa de Agüimes

</div>

---

## 🎯 Idea de la aplicación

Las aplicaciones de fútbol más conocidas se centran en los resultados en directo. **IHB Island Football** cubre otro nicho: el coleccionismo de camisetas. Cada camiseta se guarda con su equipo, su temporada, su talla y su estado de conservación, y se puede marcar como favorita.

Los mockups del diseño inicial (UT1) están en Figma: https://www.figma.com/design/hQ5kBiKiC1zahqJVUygVoK

## 📦 Alcance del MVP respecto a los mockups de la UT1

| Pantalla del mockup UT1 | Estado en este MVP |
|---|---|
| **Inicio** | ✅ Implementada y adaptada: muestra el perfil del usuario (avatar circular y nombre) en lugar de las estadísticas y novedades del mockup |
| **Colección** | ✅ Implementada y adaptada: lista de camisetas con `LazyColumn` y `Card` (en el mockup es una rejilla), con un balón ⚽ de favorita |
| **Detalle** | ✅ Implementada y adaptada: equipo, temporada, talla, estado y favorita, leídos de Room con el `id` de la ruta, botón de eliminar y una imagen fija de una camiseta (`camiseta_barcelona`) a la derecha |
| **Añadir** | ✅ Formulario para dar de alta camisetas (equipo, temporada, talla, estado y favorita) |
| **Navegación** | ✅ Menú lateral (hamburguesa) y barra inferior con Inicio, Colección y Añadir |
| **Escáner y Lista de deseos** | ⏳ Pospuestas: son pantallas secundarias que no forman parte de los contenidos de esta unidad |

## ✅ Requisitos de la actividad

| Requisito | Cómo se cumple |
|---|---|
| **Configuración** | `minSdk = 26` (Android 8.0 o superior) y `targetSdk = 37`. Dependencias de Compose, Navigation, ViewModel y Room (con KSP) |
| **Entidad + DAO + Database** | `CamisetaEntity`, `CamisetaDao` (insertar, consultar con `Flow`, actualizar, eliminar) y `AppDatabase` (Singleton) |
| **Repositorio** | `CamisetaRepository` recibe el DAO |
| **ViewModel con estado** | `CamisetaViewModel` (`StateFlow` con `stateIn`) y `DetalleCamisetaViewModel` (`DetalleUiState`: `Cargando`, `Exito`, `Error`), siempre con `viewModelScope` y `Dispatchers.IO` |
| **Factory personalizada** | `CamisetaViewModelFactory` y `DetalleCamisetaViewModelFactory` reciben el repositorio. Sin Hilt, Dagger ni Koin |
| **Rutas con `sealed class`** | `Ruta`: rutas simples (`inicio`, `listado`, `alta`) y ruta con argumento (`detalle/{camisetaId}`) |
| **Navegación global** | **Menú hamburguesa** (`ModalNavigationDrawer`) con el botón ☰ en la `TopAppBar`, y **barra inferior** (`NavigationBar`) |
| **Navegación con parámetros** | Al pulsar una `Card` del listado se navega a `detalle/{camisetaId}` pasando su `id` |
| **UI en Compose** | `LazyColumn` + `Card`, `OutlinedTextField`, `Checkbox`, `Text` y botones |
| **Adaptabilidad** | Textos en `strings.xml` y pantallas con scroll o tamaños calculados, para que no se rompan al rotar |
| **MVVM estricto** | Ningún `@Composable` usa el DAO ni la base de datos: todo pasa por el ViewModel |

## 🏗️ Arquitectura

```
┌──────────────────────────────────────────────┐
│  UI / Jetpack Compose (pantallas)            │
└──────────────────────┬───────────────────────┘
                       │ Observa StateFlow
                       ▼
┌──────────────────────────────────────────────┐
│  ViewModel (creado con su Factory)           │
└──────────────────────┬───────────────────────┘
                       │ Funciones suspend / Flow
                       ▼
┌──────────────────────────────────────────────┐
│  CamisetaRepository                          │
└──────────────────────┬───────────────────────┘
                       │
                       ▼
┌──────────────────────────────────────────────┐
│  Room: CamisetaDao + AppDatabase (Singleton) │
└──────────────────────────────────────────────┘
```

`IHBApplication` crea la base de datos y el repositorio una sola vez. `MainActivity` y el `NavHost` se los pasan a las Factory.

## 🗂️ Estructura

```
app/src/main
├── java/com/example/ihbislandfootball
│   ├── MainActivity.kt                  # Crea CamisetaViewModel con su Factory
│   ├── IHBApplication.kt                # Base de datos y repositorio (by lazy)
│   ├── Pantallas.kt                     # PantallaInicio (perfil) y PantallaDetalleScreen
│   ├── Ruta.kt                          # sealed class Ruta (+ Detalle con crearRuta)
│   ├── model
│   │   ├── CamisetaRepository.kt
│   │   └── local
│   │       ├── CamisetaEntity.kt        # @Entity
│   │       ├── CamisetaDao.kt           # @Dao: insertar, Flow, obtenerPorId, actualizar, eliminar
│   │       └── AppDatabase.kt           # RoomDatabase (Singleton)
│   ├── viewmodel
│   │   ├── CamisetaViewModel.kt
│   │   ├── CamisetaViewModelFactory.kt
│   │   ├── DetalleUIState.kt            # Cargando, Exito y Error
│   │   ├── DetalleCamisetaViewModel.kt  # Carga asíncrona con Dispatchers.IO
│   │   └── DetalleCamisetaViewModelFactory.kt
│   ├── view
│   │   ├── MenuLateral.kt               # Contenido del menú hamburguesa
│   │   ├── BarraSuperior.kt             # TopAppBar con el botón ☰
│   │   └── BarraInferior.kt             # NavigationBar
│   ├── navigation
│   │   └── NavegacionApp.kt             # NavHost con las rutas
│   └── ui
│       ├── screens
│       │   ├── AppIHBMainScreen.kt      # Drawer + Scaffold (pantalla principal)
│       │   ├── ListaCamisetasScreen.kt  # Tarjetas con onClick hacia el detalle
│       │   └── FormularioScreen.kt
│       └── theme
└── res/values
    ├── strings.xml                      # Todos los textos de la interfaz
    └── colors.xml                       # Colores de la aplicación (ihb_gold, ihb_navy...)
```

## 🧭 Navegación

| Destino | Ruta | Pantalla |
|---|---|---|
| **Inicio** | `inicio` | `PantallaInicio` (en `Pantallas.kt`) |
| **Colección** | `listado` | `ListaCamisetasScreen` |
| **Añadir** | `alta` | `FormularioScreen` |
| **Detalle** | `detalle/{camisetaId}` | `PantallaDetalleScreen` (en `Pantallas.kt`) |

El botón de hamburguesa (☰) de la barra superior abre el menú lateral. También se abre deslizando desde el borde izquierdo. Las tres primeras rutas están en el menú lateral y en la barra inferior. El destino de detalle no aparece en ninguno: solo se llega a él pulsando una tarjeta de la colección.

## 🎨 Colores (colors.xml)

Los colores de la aplicación están en `app/src/main/res/values/colors.xml`. Los colores `ihb_*` son los propios de IHB Island Football y se usan con `colorResource()`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
    <color name="ihb_navy">#1F3A5F</color>
    <color name="ihb_background">#F8FAFC</color>
    <color name="ihb_gold">#F5B301</color>
</resources>
```

| Color | Valor | Dónde se usa |
|---|---|---|
| `ihb_gold` | `#F5B301` | Borde del avatar en `PantallaInicio` y fondo de la barra superior (`TopAppBar`) |
| `ihb_navy` | `#1F3A5F` | Color corporativo de la marca (definido para el diseño) |
| `ihb_background` | `#F8FAFC` | Fondo claro de la marca (definido para el diseño) |

## 🧪 Cómo probar la persistencia

1. Al abrir la app por primera vez, "Colección" está vacía.
2. Entra en "Añadir" (☰ o barra inferior): el botón "Guardar camiseta" está deshabilitado hasta rellenar los cuatro campos.
3. Guarda una camiseta: la app pasa a "Colección" y la muestra.
4. Pulsa el balón ⚽: se enciende (actualización en Room) y se apaga al volver a pulsarlo.
5. Pulsa la tarjeta: se abre el detalle con el `id` recibido por la ruta (se ve un segundo el indicador de carga).
6. Desde el detalle puedes eliminar la camiseta (borrado en Room).
7. **Cierra la app del todo** y vuelve a abrirla: las camisetas y sus favoritos siguen ahí.

## 📱 Comparativa Mockup UT1 vs. App en ejecución

Mockups de la UT1 (Figma): https://www.figma.com/design/0ui8Y73hg1XcXGkimhoWLa/IHB-Island-Football--Mockups-PGL--Community-

> **Nota sobre el emulador:** en la UT1 se planificó probar un Pixel de gama baja con la API 26 (versión mínima). Android Studio no permite crear ese emulador, porque la imagen de la API 26 está obsoleta. Por eso se usa el **Pixel 4 con la API 29 (Android 10)**, que cumple el `minSdk = 26` y sirve igualmente como prueba de un dispositivo antiguo.

### Pantalla de inicio

| Mockup UT1 | Pixel 4 · API 29 | Pixel 7 · API 34 |
|:---:|:---:|:---:|
| <img src="https://github.com/user-attachments/assets/3b59276d-1ab4-49a0-aa28-cbaa9f37f060" width="220" alt="Mockup de la pantalla de inicio"> | <img src="https://github.com/user-attachments/assets/bbfa79fa-20ca-4a72-80a5-4ec0175d2be6" width="220" alt="Inicio en el Pixel 4 con API 29"> | <img src="https://github.com/user-attachments/assets/56882c8e-f81b-4acb-9c4d-39d26a7fe687" width="220" alt="Inicio en el Pixel 7 con API 34"> |

**Diferencias:** el mockup tiene barra superior con logo, estadísticas de la vitrina y novedades, y una barra inferior de cinco pestañas. El MVP muestra el perfil del usuario, una barra superior con el botón de hamburguesa (☰) que abre el menú lateral, y una barra inferior de tres pestañas (Inicio, Colección y Añadir). El resultado es el mismo en los dos emuladores: la interfaz se adapta al tamaño de pantalla y los colores (dorado y negro) respetan el diseño.

## 🤖 Uso de IA (AI Log)

Durante el desarrollo de IHB Island Football he utilizado Gemini y Claude como herramientas de apoyo:

| Herramienta | Uso realizado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
|---|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Gemini** | Lo utilicé para crear una primera versión de un `README.md` de alto nivel, utilizando la información de mi idea de proyecto y la fotografía que proporcioné como referencia.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| **Claude (Anthropic)** | Lo utilicé como apoyo para trabajar el diseño de las pantallas, especialmente la combinación de colores llamativos de la aplicación, que aporta personalidad a la interfaz. Le indiqué que en mi caso iba a usar la arquitectura MVVM y le pedí que se fijara en que las carpetas y subcarpetas estuvieran bien organizadas (`model`, `viewmodel`, `view`, `navigation` y `ui`). También lo utilicé para comprobar que estuvieran incluidos los elementos necesarios y verificar que la estructura y el contenido respondieran a los requisitos solicitados. También le pedí que cambiara el botón de favorita: Le dije quiero tener un Balon como puedo pasar de un corazón a un balón de fútbol , que se enciende al pulsarlo (sigue guardando el cambio en Room igual que antes). |

### Prompts utilizados

**Gemini** (estilo de imagen)
> Te acabo de pasar una imagen de Pinterest quiero que uses el mismo estilo de imagen que encaje con una aplicación de coleccionismo de camisetas de fútbol y aplícalo a mi foto para la idea de proyecto de «IHB Island Football».

**Claude** (diseño, arquitectura y revisión)
> 1. Ayúdame a trabajar el diseño de las pantallas, especialmente la combinación de colores llamativos que dé personalidad a la interfaz.
> 2. Voy a usar la arquitectura MVVM: fíjate en que las carpetas y subcarpetas estén bien organizadas (model, viewmodel, view, navigation y ui).
> 3. Comprueba que estén incluidos los elementos necesarios y que la estructura y el contenido respondan a los requisitos de la actividad.
> 4. Quiero cambiar el corazón de favorita por un balón de fútbol que se encienda al pulsarlo, guardando el cambio en Room como antes.

Las herramientas de IA se utilizaron como apoyo durante el desarrollo. He revisado las propuestas y el resultado del proyecto, y soy responsable de comprobar y entender el código y los elementos que entrego.

## 🚀 Cómo ejecutarlo

1. Clona el repositorio:
```bash
git clone https://github.com/ivanhernandezbetancor/Idea_de_aplicacion_IHBIslandFootball.git
```
2. Ábrelo con **Android Studio**.
3. Espera a que termine la sincronización de Gradle.
4. Ejecuta la app en un emulador o dispositivo con Android 8.0 (API 26) o superior.

## 🛠️ Tecnologías

Kotlin · Jetpack Compose · Material 3 · Navigation Compose · Room (KSP) · Corrutinas · ViewModel y `StateFlow`
