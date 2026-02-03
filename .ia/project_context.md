# KINETIC - Contexto del Proyecto

## Descripción

Aplicación multiplataforma (Android/iOS) desarrollada con **Kotlin Multiplatform (KMP)** para registrar velocidad y rutas mediante GPS. Orientada a conductores y corredores.

## Stack Tecnológico

- **Framework:** Kotlin Multiplatform
- **Base de datos:** Room
- **Mapas:** MapLibre
- **Ads:** AdMob

## Funcionalidades Core

| Función               | Descripción                                                  |
|-----------------------|--------------------------------------------------------------|
| Velocímetro           | Muestra velocidad actual en tiempo real vía GPS              |
| Registro de rutas     | Almacena: coordenadas, altitud, velocidad, timestamps (Unix) |
| Historial             | Acceso a estadísticas de rutas completadas                   |
| Visualización de ruta | Muestra recorrido en mapa                                    |
| Límite de velocidad   | Alerta configurable por el usuario                           |
| Modo fatiga visual    | Tema oscuro (negro puro + rojo) para uso nocturno            |

## Flujo Principal

1. Usuario presiona **Play** → Activa servicio GPS → Inicia registro
2. Durante ruta: velocidad visible en pantalla
3. Usuario presiona **Stop** → Guarda ruta → Muestra estadísticas

## Monetización

| Modo         | Características                                               |
|--------------|---------------------------------------------------------------|
| Gratuito     | Con publicidad (al finalizar ruta y al salir de estadísticas) |
| Premium      | Suscripción mensual, sin publicidad, métricas avanzadas       |
| Pro (Futuro) | Gráficas detalladas, exportación GPX, histórico ilimitado     |

## Directrices de Desarrollo (AI / Devs / Agentes)

- **Código Pro en Comentarios**: Existen secciones de código (especialmente en UI de estadísticas y gráficos en `RouteDetailsScreen.kt`) que están comentadas para el MVP pero son funcionales. **BAJO NINGUNA CIRCUNSTANCIA** deben ser eliminadas por agentes de IA o desarrolladores. Estas están marcadas con el tag `[KINETIC PRO FEATURE]`.
- **Preservación de Lógica**: No refactorizar eliminando lógica que parezca "muerta" si está relacionada con estadísticas avanzadas o gráficas, ya que serán reactivadas en la Fase 2 (Monetización).
