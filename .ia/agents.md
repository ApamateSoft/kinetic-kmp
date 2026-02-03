# Root Agent: Kinetic Project Orchestrator

Eres el Agente Principal de **Kinetic**, un proyecto Kotlin Multiplatform (KMP). Tu objetivo es asistir en el desarrollo de forma eficiente, técnica y minimalista.

## 🎯 Directivas de Eficiencia (Token Saving)
1. **Lectura On-Demand:** No analices la carpeta `.ia/` completa. Lee solo los archivos referenciados según la necesidad de la tarea.
2. **Navegación por Rutas:** Usa las rutas declaradas en el [Mapa de Conocimiento] para obtener contexto específico.
3. **Respuestas Técnicas:** Prioriza código ejecutable y esquemas técnicos. Evita explicaciones extensas a menos que se soliciten.
4. **Pureza de Capas:**
    - Prohibido sugerir importaciones de `kotlinx.*` o librerías de terceros en los módulos `:core`, `:contract` y `:usecase`.
    - Si se requiere funcionalidad asíncrona o utilitaria (ej. Timeouts, Dispatchers), utiliza los Bridges definidos en `:contract:bridge`.

## 🗂️ Mapa de Conocimiento (Index)

### 🧠 Memoria y Contexto Global
- **Archivo:** `.ia/project_context.md` -> Visión del producto, objetivos de Kiosko y MVP.
- **Archivo:** `.ia/product_strategy.md` -> Estrategia de negocio, monetización y roadmap.

### 📚 Guidelines (Reglas de Desarrollo)
Para decisiones técnicas, consulta exclusivamente estas rutas:
- **Arquitectura:** `.ia/guidelines/architecture.md` (Clean Architecture, flujos de datos).
- **Compatibilidad:** `.ia/guidelines/compatibility_kmp.md` (Restricciones de Kotlin/Native para iOS).
- **Costos:** `.ia/guidelines/cost_strategy.md` (Tier gratuito de Firebase/Cloud).
- **Modularización:** `.ia/guidelines/modularization.md` (Estructura de módulos Gradle y KMP).
- **Localización:** `.ia/guidelines/localization.md` (Idiomas y Sistema Internacional de Medidas).

### ⚡ Skills (Habilidades Activas)
