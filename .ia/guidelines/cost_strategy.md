# ESTRATEGIA DE COSTOS (BOOTSTRAPPING)

Este es un proyecto personal con presupuesto $0. Todas las decisiones técnicas deben priorizar la ausencia de costos operativos y de infraestructura.

## 1. Regla de Oro: Costo Cero
- El agente de IA **DEBE** rechazar cualquier librería o servicio que requiera:
    - Registro de tarjeta de crédito para una capa gratuita (Free Tier) limitada.
    - Pagos por volumen de peticiones (ej. Google Maps API, Places API).
- Se prefieren soluciones Open Source (licencia MIT, Apache 2.0) o APIs públicas comunitarias sin cuotas restrictivas.

## 2. Estrategia de Mapas y Geolocalización
- **Mapas:** No se utilizarán SDKs propietarios (Google/Mapbox). Se utilizarán proveedores basados en **LibreMap**.
- **Geocoding & Autocomplete:** Se utilizará la API de `photon.komoot.io` para:
    - Forward Geocoding (Dirección -> Coordenadas).
    - Reverse Geocoding (Coordenadas -> Dirección).
    - Sugerencias de búsqueda (Search Predictions).

## 3. Desarrollo Nativo vs. Librerías KMP
- Si una librería KMP existente es de pago o limitada, se prefiere escribir código nativo propio para Android e iOS.
- El agente debe estar preparado para implementar soluciones mediante `AndroidView` (en Android) y `UIKitView` (en iOS) para integrar componentes visuales de mapas gratuitos.
