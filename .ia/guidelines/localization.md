## 🌍 Localización y Estándares

### Idiomas
- **Soporte:** Bilingüe (Inglés y Español).
- **Idioma por defecto:** Inglés.
- **Estrategia:** Uso de recursos nativos de KMP para strings, asegurando que todas las claves existan en ambos idiomas.

### Sistema de Medidas
- **Estándar de Almacenamiento:** Todas las magnitudes físicas (distancia, velocidad, peso, etc.) se deben procesar, registrar y almacenar obligatoriamente en el **Sistema Internacional de Unidades (SI)**.
- **Visualización (UI):** La aplicación permitirá al usuario seleccionar su unidad de preferencia (ej. mph vs km/h).
- **Conversión:** La conversión debe ocurrir únicamente en la capa de presentación (UI) o mediante un mapper de salida. La lógica de negocio y la base de datos siempre operarán bajo el Sistema Internacional.
- 
## 📐 Reglas de Magnitudes y Unidades

1. **Single Source of Truth (SI):** El dominio (`:core` / `:usecase`) solo entiende el Sistema Internacional.
    - Distancia: Metros (m).
    - Velocidad: Metros por segundo (m/s) o Kilómetros por hora (km/h) según se defina la base SI.
    - Masa: Kilogramos (kg).
2. **Capa de Presentación:** Los ViewModels son responsables de consultar la preferencia del usuario y aplicar la fórmula de conversión antes de mostrar el dato.
3. **Persistencia:** Está prohibido guardar unidades personalizadas en la base de datos o Firebase. Se debe normalizar al estándar antes de hacer el `commit`.