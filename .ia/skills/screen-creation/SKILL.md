---
name: Creación de Pantallas
description: Guía para crear pantallas estandarizadas en Compose con separación de lógica y diseño, utilizando Voyager para la navegación y empaquetado por característica.
---

# Skill de Creación de Pantallas

Usa esta skill cada vez que necesites crear una nueva pantalla en la aplicación. Todas las pantallas deben seguir una separación estricta entre la lógica (`Screen`) y el diseño (`Content`), y deben estar organizadas en paquetes por característica.

## 1. Ubicación de Archivos y Nomenclatura
- **Módulo**: `composeApp`
- **Ruta Base**: `src/commonMain/kotlin/com/apamatesoft/infrastructure/ui/screen/`
- **Estructura de Paquetes**: Cada pantalla debe tener su propio subpaquete con el nombre de la característica en minúsculas.
  - Ejemplo: `.../ui/screen/home/`
- **Archivos por Pantalla**:
  - `[Name]Screen.kt`: Contiene el objeto `Screen` de Voyager y el composable de `Content` (UI).
  - `[Name]ViewModel.kt`: Contiene el `ScreenModel` de Voyager.
- **Paquete**: `com.apamatesoft.infrastructure.ui.screen.[feature]`

## 2. Estructura de la Pantalla (Voyager + MVVM)
Cada pantalla se divide en tres componentes principales dentro de su paquete dedicado.

### 2.1. El ViewModel (`[Name]ViewModel`)
- **Responsabilidad**: Gestiona el estado y maneja las acciones del usuario.
- **Implementación**: Debe implementar la interfaz `ScreenModel` de Voyager.
- **Contrato**: Define un `State` (data class) y un `Action` (sealed interface).

### 2.2. El Composable de Screen (`[Name]Screen`)
- **Responsabilidad**: Inyectar el ViewModel usando `koinScreenModel<T>()`, recolectar el estado y gestionar efectos laterales.
- **Implementación**: Debe implementar la interfaz `Screen` de Voyager.
- **Firma Estándar**:
```kotlin
class HomeScreen : Screen {
    @Composable
    override fun Content() {
        val viewModel = koinScreenModel<HomeViewModel>()
        val state by viewModel.state.collectAsState()
        
        // Manejar Efectos (si existen)
        LaunchedEffect(Unit) {
            viewModel.effect.collect { effect ->
                // manejar efectos como navegación
            }
        }

        HomeContent(
            state = state,
            onAction = { action -> viewModel.onAction(action) }
        )
    }
}
```

### 2.3. El Composable de Content (`[Name]Content`)
- **Responsabilidad**: UI pura. Agnóstico de la lógica de negocio.
- **Ubicación**: En el mismo archivo que la `Screen`.
- **Condición**: Debe ser independiente y perfectamente previsualizable.

## 3. Registro (Koin)
- **Registro del ViewModel**: Debe añadirse a `com/apamatesoft/infrastructure/di/viewModelModule.kt` usando `factoryOf(::[Name]ViewModel)`.
```kotlin
val viewModelModule = module {
    factoryOf(::HomeViewModel)
}
```

## 4. Previews (ui-catalog)
- **Módulo**: `ui-catalog`
- **Paquete**: Debe coincidir con el de la pantalla original: `com.apamatesoft.infrastructure.ui.screen.[feature]`.
- **Nomenclatura**: `[Name]Preview.kt`.
- **Contenido**: Proporcionar datos de prueba al composable de `Content`.

## 5. Resumen de Principios
1. **Paquetes**: Siempre crea un paquete dedicado para cada pantalla principal.
2. **ViewModel**: Ubícalo junto a su pantalla correspondiente en el mismo paquete.
3. **Pureza**: El `Content` debe mantenerse puro (sin ViewModels) para ser previsualizable en `ui-catalog`.
4. **Inyección**: Usa `koinScreenModel<T>()` para respetar el ciclo de vida de Voyager.
