# 🍽️ Sabor Local

![Platform](https://img.shields.io/badge/Plataforma-Android-3DDC84?style=flat&logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Lenguaje-Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white)
![Compile SDK](https://img.shields.io/badge/Compile%20SDK-36-blue?style=flat)
![Design](https://img.shields.io/badge/UI-Material%203-orange?style=flat)
![Auth](https://img.shields.io/badge/Cuentas-Firebase%20Auth-FFCA28?style=flat&logo=firebase&logoColor=black)
![Status](https://img.shields.io/badge/Evaluación-ES2%20App%20funcional-success?style=flat)

Aplicación móvil nativa para Android de reseñas de restaurantes, desarrollada para la asignatura **Aplicaciones Móviles para IoT (`TI3V42`)** en **INACAP Sede Puente Alto**.

- **Evaluación Sumativa N°1 (ES1: Interfaz de la app):** diseño de las 6 pantallas, recursos, tema, modo oscuro e ícono propio.
- **Evaluación Sumativa N°2 (ES2: App funcional con cuentas):** navegación entre pantallas, validaciones, lista dinámica con `RecyclerView` y cuentas reales con Firebase Authentication.

> **Nota de privacidad y alcance:** Los datos de las reseñas son de ejemplo y ficticios. El repositorio no contiene correos personales ni claves de usuarios: las cuentas se guardan en Firebase, no en el código. Se incluye `google-services.json` porque el proyecto lo necesita para compilar y conectarse a Firebase.

---


---

## 📋 Descripción General

**Sabor Local** permite registrar y consultar visitas a locales gastronómicos, incorporando además una pantalla dedicada a sugerencias y recomendaciones personalizadas. Cada persona crea su cuenta, ingresa, y la app recuerda la sesión hasta que la cierra.

---

## ✅ Funcionalidades (ES2)

**Cuentas y sesión (Firebase Authentication)**
- **Registro:** valida nombre, correo, clave de mínimo 6 caracteres, claves iguales y términos aceptados; solo después crea la cuenta con `createUserWithEmailAndPassword`. Si el correo ya existe, lo indica en el campo correo.
- **Login:** valida correo vacío, formato de correo y clave corta antes de consultar a Firebase. Con una clave incorrecta muestra un mensaje y se queda en el Login; con la correcta abre la Lista.
- **Sesión recordada:** si hay una sesión abierta (`currentUser`), la app entra directo a la Lista.
- **Cerrar sesión:** la **X** de la Lista ejecuta `signOut()` y vuelve al Login.

**Lista dinámica (`RecyclerView`)**
- Modelo `Visita` (`data class`) con restaurante, tipo de comida, comentario y número de visitas (`var`).
- 5 restaurantes de ejemplo, con fila propia (`item_visita.xml`) y adaptador (`VisitaAdapter`).
- El botón **+1** de cada fila suma una visita solo a ese restaurante.
- Tocar una fila abre el **Detalle** de ese restaurante, con sus datos enviados mediante `putExtra`.

**Otras pantallas**
- **Agregar:** valida que el nombre no esté vacío y muestra un mensaje con el nombre y el tipo de comida elegido.
- **Recomendaciones IA:** valida que haya texto y escribe una respuesta de ejemplo (la conexión con un modelo de IA queda para una etapa posterior).

**Alcance actual:** los datos de la lista están escritos en el código y los contadores no se guardan al cerrar la app. Agregar, Editar, Eliminar y Favorito aún no almacenan información.

---

## 🧭 Navegación

```text
LoginActivity ──► RegistroActivity ──(crear cuenta)──► vuelve al Login
      │
      └─(ingreso correcto o sesión abierta)──► ListaActivity
                                                  ├─► DetalleActivity   (tocar una fila)
                                                  ├─► AgregarActivity   (botón +)
                                                  ├─► IaActivity        (botón estrella)
                                                  └─► Login             (X: cierra sesión)
```

---

## 📱 Pantallas Implementadas

La arquitectura de interfaz contempla **6 Activities y sus respectivos Layouts XML** diseñados bajo estándares de accesibilidad y Material Design 3:

| Pantalla | Activity | Layout XML | Funcionalidad Principal |
| :--- | :--- | :--- | :--- |
| **Inicio de Sesión** | `LoginActivity` | `activity_login.xml` | Identidad visual con logotipo y nombre de la app, campos de correo y contraseña con validación, ingreso verificado en Firebase y enlace al registro. |
| **Registro** | `RegistroActivity` | `activity_registro.xml` | Alta de usuario con validaciones, confirmación de clave, selector de preferencia gastronómica (`RadioGroup`), aceptación de términos y creación de cuenta en Firebase. |
| **Listado** | `ListaActivity` | `activity_lista.xml`, `item_visita.xml` | Encabezado con acciones rápidas (IA, agregar, cerrar sesión) y `RecyclerView` con las visitas a restaurantes, botón +1 por fila y acceso al detalle. |
| **Nueva Reseña** | `AgregarActivity` | `activity_agregar.xml` | Formulario desplazable (`ScrollView`) con nombre, tipo de comida (`Spinner`), comuna, puntaje del 1 al 5 y comentario, con áreas táctiles ≥ `48dp`, `autofillHints` y contraste optimizado. |
| **Detalle** | `DetalleActivity` | `activity_detalle.xml` | Ficha del restaurante tocado en la lista, con tipo de comida, comentario, puntaje y visitas, interruptor de favorito (`MaterialSwitch`) y acciones de editar y eliminar. |
| **Recomendaciones IA** | `IaActivity` | `activity_ia.xml` | Campo de entrada para preferencias o antojos, botón de solicitud y panel desplazable con la respuesta de ejemplo. |

---

## 🎨 Recursos, Tema e Identidad Visual

El diseño sigue una estructura modular de recursos para garantizar mantenibilidad, accesibilidad y soporte nativo de temas:

- **Textos y Accesibilidad (`res/values/strings.xml`):** Centralización de las cadenas de texto de los layouts, textos guía (`hint`), descripciones de contenido (`contentDescription`) para lectores de pantalla e identidad de la aplicación (`Sabor Local`).
- **Paleta Semántica y Modo Oscuro (`res/values/colors.xml`, `res/values-night/colors.xml`, `res/values/themes.xml`):** Definición de colores por función (`primario`, `fondo_pantalla`, `fondo_tarjeta`, `texto_principal`, `texto_secundario`) con adaptación automática entre **Modo Claro** (`#B3382C` sobre `#FFFFFF`) y **Modo Oscuro** (`#FFB4A8` sobre `#1C1B1F`) bajo `Theme.Material3.DayNight.NoActionBar`.
- **Estilos Reutilizables:** Definición e implementación de estilos propios (`Estilo.Titulo` y `Estilo.Boton.Principal`) para mantener consistencia tipográfica y cromática en todas las vistas.
- **Ícono Adaptativo Propio:** Generado mediante *Android Studio Image Asset Studio* a partir de `logo_sabor_local.webp`, configurado con fondo `#FBF3E4` y distribuido en los directorios `res/mipmap-*` junto a `res/values/ic_launcher_background.xml`.

---

## 🛠️ Requisitos del Entorno

- **IDE:** Android Studio (versión institucional instalada)
- **SDK de Compilación (`compileSdk`):** API 36
- **SDK Mínimo (`minSdk`):** API 24 (Android 7.0)
- **Lenguaje:** Kotlin (JVM Target 11)
- **Cuentas:** Firebase Authentication (correo y contraseña), con `firebase-bom`
- **Conexión:** internet, para crear cuentas e ingresar

### Cómo ejecutar el proyecto
1. Clonar el repositorio y abrirlo en Android Studio.
2. Esperar el **Sync** de Gradle (`app/google-services.json` ya está incluido).
3. Ejecutar (**Run**) en un emulador o teléfono con internet. La app abre en el Login.
4. Para probarla, crear una cuenta desde **Regístrate** e ingresar con ella.

---

## 📂 Estructura de Recursos Clave

```text
app/
├── google-services.json
└── src/main/
    ├── java/com/example/saborlocal/
    │   ├── LoginActivity.kt
    │   ├── RegistroActivity.kt
    │   ├── ListaActivity.kt
    │   ├── AgregarActivity.kt
    │   ├── DetalleActivity.kt
    │   ├── IaActivity.kt
    │   ├── Visita.kt            # data class del modelo
    │   └── VisitaAdapter.kt     # adaptador del RecyclerView
    └── res/
        ├── drawable/          # Logotipo e íconos vectoriales
        ├── layout/            # 6 pantallas + item_visita.xml
        ├── mipmap-*/          # Ícono adaptativo de la aplicación
        ├── values/            # strings.xml, colors.xml, arrays.xml, themes.xml
        └── values-night/      # colors.xml y themes.xml (Modo Oscuro)
```

## 📸 Capturas de Pantalla

| Pantalla | Modo Claro | Modo Oscuro |
| :--- | :---: | :---: |
| **Splash / Carga** | ![Splash Claro](screenshots/splash_claro.png) | ![Splash Oscuro](screenshots/splash_oscuro.png) |
| **Inicio de Sesión** | ![Login Claro](screenshots/login_claro.png) | ![Login Oscuro](screenshots/login_oscuro.png) |
| **Registro** | ![Registro Claro](screenshots/registro_claro.png) | ![Registro Oscuro](screenshots/registro_oscuro.png) |
| **Listado** | ![Lista Claro](screenshots/lista_claro.png) | ![Lista Oscuro](screenshots/lista_oscuro.png) |
| **Nueva Reseña** | ![Agregar Claro](screenshots/agregar_claro.png) | ![Agregar Oscuro](screenshots/agregar_oscuro.png) |
| **Detalle** | ![Detalle Claro](screenshots/detalle_claro.png) | ![Detalle Oscuro](screenshots/detalle_oscuro.png) |
| **Recomendaciones IA** | ![IA Claro](screenshots/ia_claro.png) | ![IA Oscuro](screenshots/ia_oscuro.png) |

> Las capturas corresponden a la entrega de la ES1; la Lista actual muestra las visitas desde un `RecyclerView`.
