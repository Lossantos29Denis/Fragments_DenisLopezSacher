# Proyecto Fragments - Denis López Sacher

## Descripción del Proyecto

Este proyecto Android demuestra el uso de **FragmentManager**, **Transacciones de Fragments**, **replace()** y **commit()** con animaciones de deslizamiento.

## Características Implementadas

### 1. FragmentManager
- Uso de `supportFragmentManager` para gestionar los fragments
- Gestión del ciclo de vida de los fragments

### 2. Transacciones con FragmentManager
- **beginTransaction()**: Inicia una nueva transacción de fragment
- **replace()**: Reemplaza el fragment actual en el contenedor
- **commit()**: Confirma y ejecuta la transacción
- **addToBackStack()**: Permite navegar hacia atrás

### 3. Animaciones de Deslizamiento
Las animaciones se definen en `res/anim/`:
- `slide_in_left.xml`: Desliza desde la izquierda
- `slide_in_right.xml`: Desliza desde la derecha
- `slide_out_left.xml`: Sale hacia la izquierda
- `slide_out_right.xml`: Sale hacia la derecha

### 4. Layout Principal
- **2 Botones superiores**: "Fragment 1" y "Fragment 2"
- **FragmentContainerView**: Contenedor que muestra los fragments con animaciones

## Estructura del Código

### MainActivity.kt
```kotlin
// Ejemplo de transacción con animación
supportFragmentManager
    .beginTransaction()
    .setCustomAnimations(
        R.anim.slide_in_right,  // enter
        R.anim.slide_out_left,  // exit
        R.anim.slide_in_left,   // popEnter
        R.anim.slide_out_right  // popExit
    )
    .replace(R.id.fragment_container_view, SecondFragment(), "FRAGMENT2")
    .addToBackStack(null)
    .commit()
```

### Fragments
- **ExampleFragment**: Fragment 1 con fondo azul claro
- **SecondFragment**: Fragment 2 con fondo verde claro

## Dependencias Agregadas

En `gradle/libs.versions.toml`:
```toml
fragment = "1.6.1"
constraintlayout = "2.1.4"
```

En `app/build.gradle.kts`:
```kotlin
implementation(libs.androidx.fragment.ktx)
implementation(libs.androidx.constraintlayout)
```

## Cómo Funciona

1. Al iniciar la app, se carga **Fragment 1** por defecto
2. Al presionar "Fragment 1": 
   - Se muestra ExampleFragment con animación de deslizamiento desde la izquierda
3. Al presionar "Fragment 2":
   - Se muestra SecondFragment con animación de deslizamiento desde la derecha
4. El botón de retroceso permite volver al fragment anterior

## Conceptos Clave Demostrados

### FragmentManager
Gestor central para todas las operaciones de fragments en una Activity.

### FragmentTransaction
- **beginTransaction()**: Inicia una transacción
- **replace(containerId, fragment, tag)**: Reemplaza el fragment
- **setCustomAnimations()**: Define animaciones personalizadas
- **addToBackStack()**: Agrega a la pila de navegación
- **commit()**: Ejecuta la transacción de forma asíncrona

## Compilación

```bash
.\gradlew.bat :app:assembleDebug
```

