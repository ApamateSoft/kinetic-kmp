# REGLAS DE ARQUITECTURA

Este proyecto implementará una clean architecture bastante robusta más parecida a la arquitectura
hexagonal en ciertos aspectos y que se sale un poco de la recomendación de Android.

## CORE
Esta es la capa más interna, en esta capa definimos nuestra estructura de datos, como por ejemplo
nuestras entidades (Entity) y excepciones propias.

### Criterios a cumplir:
- Debe tener código puro en Kotlin.
- Esta capa no debe de depender o implementar dependencias o librerías externas.
- Esta capa no conoce a ninguna otra.

### Estructura:
```
core
├── 📁 entity
├── 📁 enum
└── 📁 exception
    └── 🗎 NetworkException.kt
```

---

## CONTRACT
Esta capa es algo similar a lo que se conoce como puertos en la arquitectura Hexagonal, aquí solo
se define interfaces, principalmente relacionadas con el acceso y manipulación de las entidades
(Entity), esto se logra mediante el uso de interfaces para definir las distintas fuentes de datos
que se pueda tener para una entidad, tanto local como remota, luego estas se unifican mediante una
clase repositorio que inyecta en su constructor las instancias de las fuentes de datos y solo expone
todos los métodos de las fuentes de datos.

### Criterios a cumplir:
- Debe tener código puro en kotlin.
- Esta capa no debe de depender o implementar dependencias o librerías externas.
- Esta capa no tiene lógica alguna, solo se encarga de exponer los métodos de las interfaces.
- Esta capa solo debe conocer a la capa core.
- todos los métodos para la manipulación de la entity en local deben ser suspend.
- Los métodos de una fuente remota de datos (RemoteSource) deben ser creados bajo el principio de **Success or Exception**, por lo cual se asume que esta función se cumple exitosamente y en el caso de retornar datos este no debe ser nulo, en caso de algún error se debe arrojar una excepción correspondiente.
- Los métodos de una fuente remota de datos (RemoteSource) deben ser marcados con `@Throws(NetworkException::class)`.
- La propagación de excepciones debe ser llevada hasta el `ViewModel`.

### Estructura:
```
contract
├── 📁 repository
│   ├── 🗎 Listener.kt                 <-- Interfaz que debe implementar toda fuente local de datos en caso de que se quiera agregar observabilidad a los cambios de estados locales de la entity, expone los métodos `add`, `remove` y `removeAll` 
│   ├── 🗎 LocalSource.kt              <-- Interfaz que toda fuente local de datos debe implementar, expone los métodos `save`, `load` y `clear`
│   └── 📁 myEntity
│       ├── 🗎 MyEntityLocalSource.kt
│       ├── 🗎 MyEntityRemoteSource.kt 
│       └── 🗎 MyEntityRepository.kt
├── 📁 emitter                        <-- Todos las fuentes periodicas de datos deben implementar esta interfaz
│   ├── 🗎 Emitter.kt                  <-- Interfaz ue debe implementar todos los emitters, incluye
│   └── 🗎 MyEntityEmitter.kt
└── 📁 bridge
    └── 🗎 ValidateBridge.kt
```

### Ejemplos

#### `Listener.kt`:
```kotlin
interface Listener<T> {
    fun add(listener: (T?) -> Unit)
    fun remove(listener: (T?) -> Unit)
    fun removeAll()
}
```

#### `LocalSource.kt`:

```kotlin
interface LocalSource<T> {
    suspend fun save(data: T)
    suspend fun load(): T?
    suspend fun clear()
}
```

#### `MyEntityRemoteSource.kt`:

```kotlin
import com.apamatesoft.kinetic.core.exception.NetworkException
import com.apamatesoft.kinetic.core.entity.MyEntity

interface MyEntityRemoteSource {
    @Throws(NetworkException::class)
    suspend fun fetchMyEntity(): MyEntity
}
```

#### `MyEntityLocalSource.kt`:

```kotlin
import com.apamatesoft.kinetic.core.entity.MyEntity

interface MyEntityLocalSource : LocalSource<MyEntity>
```

#### `MyEntityRepository.kt`:

```kotlin
class MyEntityRepository(
    remote: MyEntityRemoteSource,
    local: MyEntityLocalSource
) : MyEntityRemoteSource by remote, MyEntityLocalSource by local
```

---

## USECASE
Esta capa agrega la lógica de negocio valiéndose de las capas anteriores.

### Criterios a cumplir:
- Debe tener código puro en kotlin.
- El nombre debe ser coherente con la acción que se va a realizar.
- El nombre de la clase debe de tener siempre el sufijo `UseCase`.
- Esta capa no puede tener dependencias externas.
- No especificar dispatcher.
- Si el caso de uso tiene una solo método este debe ser declarado de la siguiente forma `suspend operator fun invoke`.
- Se debe de agregar la mayor cantidad de lógica de negocio posible (Validaciones, acceso remoto de datos, guardar los datos en las fuentes locales, etc.).
- Debe cumplir con el principio de **Success or Exception** en el caso de usar alguna fuente remota de datos. No se debe capturar excepciones en esta capa; deben propagarse hasta el `ViewModel`.
- Si realiza alguna llamada a una fuente remota de datos, entonces debe ser marcado con `@Throws(NetworkException::class)`.

### Estructura:
```
usecase
└── 🗎 FetchMyEntityUseCase.kt
    
```

### Ejemplo

#### `FetchMyEntityUseCase.kt`
```kotlin
import com.apamatesoft.kinetic.core.exception.NetworkException
import com.apamatesoft.kinetic.core.entity.MyEntity
import com.apamatesoft.kinetic.contract.repository.myEntity.MyEntityRepository

class FetchMyEntityUseCase(
  private val myEntityRepository: MyEntityRepository
) {
    @Throws(NetworkException::class)
    suspend operator fun invoke(): MyEntity {
        val myEntity = myEntityRepository.fetchMyEntity()
        myEntityRepository.save(myEntity)
        return myEntity
    }
}
```

---

## INFRASTRUCTURE
Esta es la capa mas externa, y en la cual se realizara las implementaciones de las interfaces
definidas en la capa de `contract`.

### Responsabilidades:
- Implementar las fuentes de datos y bridges definidos en la capa `Contract`.
- Gestionar Inyección de dependencias (IoC) utilizando **Koin**.
- Gestionar el almacenamiento local.
- Realizar llamadas a APIs externas.
- Alojar la UI y manejar el estado mediante `ViewModels` (donde se realizará el manejo de excepciones con `try-catch`).
- Manejar código de terceros (librerías, SDKs, etc.).
- Definir los Mappers para convertir objetos de terceros a nuestras entidades.

### Estructura:
```
infrastructure
├── 📁 di                                        <-- Módulos de Koin
├── 📁 httpClient
├── 📁 localStorage                              <-- ROOM
├── 📁 mapper                                    <-- Carpeta donde se definen los mappers para convertir objetos de terceros a nuestras entidades
├── 📁 ui
│   ├── 📁 component                             <-- Carpeta donde se definen los componentes globales de la UI
│   ├── 📁 screen
│   │   └── 📁 home
│   │       ├── 📁 component                     <-- Carpeta donde se definen los componentes de la pantalla Home
│   │       ├── 🗎 HomeScreen.kt            
│   │       └── 🗎 HomeViewModel.kt               <-- Aquí se capturan las excepciones
│   └── 📁 navigation
├── 📁 utils
└── 📁 imp                                       <-- Carpeta donde se definen las implementaciones de las interfaces definidas en la capa `Contract`
    ├── 📁 bridge
    ├── 📁 emitter                               
    └── 📁 repository
        └── 📁 myEntity
            ├── 🗎 MyEntityLocalSourceImp.kt      <-- Implementación la interfaz `MyEntityLocalSource`
            ├── 🗎 MyEntityLocalSourceMockImp.kt  <-- Implementación con logica mockeada de la interfaz `MyEntityLocalSource`
            ├── 🗎 MyEntityRemoteSourceImp.kt     <-- Implementación de la interfaz `MyEntityRemoteSource`
            └── 🗎 MyEntityRemoteSourceMockImp.kt <-- Implementación con logica mockeada de la interfaz `MyEntityRemoteSource`
```

--- 

## REGLA DE ORQUESTACIÓN:
- El Repository es un mediador pasivo. Provee acceso a LocalSource y RemoteSource pero no contiene lógica de decisión.
- El UseCase es el único responsable de la orquestación. Si un dato debe guardarse en local después de ser consultado en remoto, esa lógica debe escribirse explícitamente en el UseCase.
- Se prefiere el uso de delegación de interfaces en el Repository para evitar implementaciones manuales repetitivas.
- Cada una de estas capas debe estar en un módulo, esto ayuda a mantener una separación entre capas más robusta y previene también errores de programmatic ya que no se podría importar por error código de capas superiores.
