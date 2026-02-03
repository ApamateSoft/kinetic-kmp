# 🎯 Estrategia de Producto y Roadmap: Kinetic

## 1. Visión y Propósito

**KINETIC** nace tras una experiencia en la cual se daño el velocimetro de mi vehículo, por el cual me cree una aplicación que me pudiera indicar la velocidad de desplazamiento, ahora esta idea evoluciona y pretende ser una herramienta mas utils no solo para vehículos sino tambien para corredores que quieran guardar sus rutas y estadisticas asociadas a ella.

---

## 2. Fase de Monetización y Modelos de Negocio

El objetivo es transitar de una app gratuita a un modelo **Freemium** (Versión Básica vs. Pro), utilizando la publicidad como incentivo para la conversión y las funciones avanzadas como el valor real.

### 💰 Estrategia de Monetización Directa

1. **Publicidad (AdMob)**: Implementación de anuncios intersticiales al salir de la pantalla de estadísticas de una ruta.
2. **Suscripción Pro ($1/mes)**: Un modelo de servicio recurrente de bajo costo para desbloquear todas las funcionalidades avanzadas y eliminar publicidad.

### 📊 Comparativa Versión Base vs. Pro

| Característica | Base (Gratis) | Pro (Suscripción) |
| :--- | :--- | :--- |
| **Métricas Core** | Velocidad actual, Distancia, Tiempo, Promedio. | Todas + Calorías, Elevación, Vel. Máxima. |
| **Visualización** | Mapa interactivo, Gráficas básicas. | Mapas de Calor (Heatmaps), Gráficas avanzadas. |
| **Historial** | Últimas 10 rutas + Nombres editables. | Historial ilimitado, Búsqueda avanzada. |
| **Exportación** | No disponible. | Exportación a formatos GPX/Strava. |
| **Personalización** | Tema base (Modo claro/oscuro). | **Skins/Temas** y Modo Fatiga Visual. |
| **Live Tracking** | Tracking básico. | Live Activities (iOS) / Widgets (Android). |
| **Publicidad** | Banners e Intersticiales. | **Sin publicidad (Ad-Free).** |

---

## 3. Roadmap de Implementación (Priorizado)

Este roadmap se divide por orden de importancia y valor para el usuario final.

### P1: Estabilidad y Core Experience (Alta Prioridad)

- **Background Tracking (Servicio en 2do Plano)**: Migrar el `CheckPointerEmitter` a un servicio persistente para asegurar la recolección de datos incluso con la app cerrada.
- **Nombramiento de Rutas**: Permitir al usuario editar el nombre de la ruta (por defecto la fecha).
- **Reverse Geocoding**: Integrar `photon.komot.io` para convertir coordenadas en direcciones legibles en el historial.

### P2: Optimización y Engagement (Media Prioridad)

- **Perfiles de Medición (Coche/Bici/Pie)**: Configuraciones de `LocationConfig` específicas por perfil para optimizar batería y precisión.
- **Compartir Estadísticas**: Funcionalidad para compartir logros y rutas en redes sociales o exportar a Strava.
- **Monetización Inicial**: Integración de AdMob y sistema de suscripción.

### P3: Funciones Avanzadas y Premium (Valor Pro)

- **Control de Velocidad (Coche)**: Establecer límites de velocidad con visualización de histórico de infracciones en gráficas.
- **Live Activities / Widgets**: Visualización de velocidad en tiempo real fuera de la aplicación (iOS Dynamic Island / Android Capsule).
- **Modo Fatiga Visual**: Tema de alto contraste (Negro puro y Rojo) para conducción nocturna.
- **Skins y Temas**: Personalización estética avanzada de la interfaz.

---

## 4. Ideas de Valor Agregado (A Evaluar)

### 🔊 Feedback por Voz

Alertas periódicas configurables que informan sobre la velocidad actual, distancia recorrida o récords superados sin necesidad de mirar la pantalla.

### ⏸️ Auto-Pausa Inteligente

Detección automática de paradas para pausar el registro de tiempo y reanudarlo al detectar movimiento, mejorando la precisión de los promedios.

### 🚗 Alertas de Mantenimiento

Para el perfil de automóvil, recordatorios basados en la distancia acumulada (cambio de aceite, rotación de neumáticos).

### 🏆 Gamificación y Logros

Sistema de insignias por hitos (ej. "Primeros 100km", "Velocista del mes") para incentivar el uso recurrente.

---

## 5. Estrategias de UI para Conversión

1. **El Candado Visual**: En `RouteDetailsScreen`, mostrar las secciones de gráficas o métricas avanzadas con un icono de candado. Al hacer clic, mostrar el modal de beneficios Pro.
2. **Upselling Contextual**: Si el usuario bate un récord, sugerir el análisis detallado Pro.
3. **Banners no invasivos**: Widget en el Home indicando las ventajas de pasarse a Pro.
