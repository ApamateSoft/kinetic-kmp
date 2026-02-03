# ESTRATEGIA DE MODULARIZACIÓN

Este proyecto utiliza una división de módulos híbrida para balancear el aislamiento de la lógica de negocio y la agilidad en la capa de infraestructura.

## 1. Módulos de Lógica (Pure Kotlin / KMP)
Estos módulos son agnósticos a la plataforma y no contienen lógica de vista ni dependencias de frameworks.

- **:core**
    - **Responsabilidad:** Entidades de negocio y excepciones base.
    - **Restricciones:** 0 dependencias externas. Solo Kotlin puro.
- **:contract**
    - **Responsabilidad:** Interfaces de repositorios, data sources y bridges.
    - **Dependencias:** Depende de `:core`.
    - **Restricciones:** Solo interfaces y contratos.
- **:usecase**
    - **Responsabilidad:** Orquestadores de lógica de negocio (Interactors).
    - **Dependencias:** Depende de `:core` y `:contract`.
    - **Restricciones:** No debe conocer implementaciones de infraestructura.

## 2. El Módulo Principal (:composeApp)
Este es el módulo central que integra todo y contiene la capa de **Infrastructure**.

- **Package `infrastructure`:**
    - Contiene las implementaciones reales de los contratos (`*Imp.kt`).
    - Gestión de Base de Datos (SQLDelight), Red (Ktor) e Inyección de Dependencias (Koin).
    - Contiene los ViewModels y la navegación.
- **UI:** Pantallas y componentes finales de la aplicación.

## 3. Módulo de Diseño (:ui-catalog)
Módulo especializado para el desarrollo y visualización de componentes aislados.

- **Nombre del Módulo:** `:ui-catalog`
- **Responsabilidad:** Contener Previews de Compose, Mock Data para diseño y Storyboards de componentes.
- **Dependencia:** Depende de `:composeApp` (o de un futuro módulo `:ui-components`).
- **Uso:** No se incluye en el binario final de producción (en la medida de lo posible).

---

## REGLAS DE COMPILACIÓN PARA LA IA
1. **Inyección de Dependencias:** Aunque la lógica reside en `:usecase`, la configuración de los módulos de Koin debe vivir en el package `infrastructure` del módulo `:composeApp`.
2. **Nuevas Funcionalidades:** Al crear una funcionalidad, el agente debe distribuir los archivos en los módulos correspondientes siguiendo esta jerarquía.
3. **Prohibición de Frameworks:** Si el agente detecta un intento de importar librerías como `Ktor` o `SQLDelight` dentro de `:core`, `:contract` o `:usecase`, debe detenerse y sugerir mover la implementación a `infrastructure`.

## 🚫 Restricciones de Dependencias (Layer Purity)- **Módulos Core/Contract/UseCase:**
- Solo se permite el uso de la Standard Library de Kotlin (`kotlin.*`).
- No usar `kotlinx.coroutines.*` directamente; usar `TimeBridge` o `DispatcherBridge`.
- No usar `java.*` (asegurar compatibilidad con iOS/KMP).
- **Módulos Infrastructure/Data/UI:**
    - Aquí se permiten implementaciones concretas de terceros (Ktor, SQLDelight, Coroutines).
