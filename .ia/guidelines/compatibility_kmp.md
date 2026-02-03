# COMPATIBILIDAD KOTLIN MULTIPLATAFORMA (KMP)

Este documento establece las reglas para garantizar que el código compartido funcione perfectamente en Android e iOS.

## 1. Regla de Oro de Dependencias
- Solo se permiten librerías con soporte oficial para targets `iosArm64`, `iosX64` y `android`.
- **Prohibido:** El uso de paquetes `java.*` (como `java.io` o `java.util.Calendar`) en `commonMain`. Usar equivalentes de Kotlin (como `kotlinx-datetime` u `okio`).
- **Prohibido:** El uso de `android.content.Context` fuera del módulo de infraestructura o de los source sets de Android.

## 2. Verificación Preventiva
Antes de cualquier implementación, el agente debe preguntarse:
1. "¿Esta librería tiene soporte para iOS nativo?"
2. "¿Estoy usando alguna clase que solo existe en la JVM?"
3. "¿Mi cambio requiere una configuración manual en Xcode que deba documentar?"