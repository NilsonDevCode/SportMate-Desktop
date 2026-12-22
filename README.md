# SportMate Municipal — Desktop

**Municipal Sports Management Platform | SportMate 2.0**

Kotlin · Compose Multiplatform · Clean Architecture · MVVM

[English](#english) | [Español](#español)

---

## English

### Overview

SportMate Municipal is a native desktop application designed for municipal sports administrators to manage sporting events and coordinate citizen participation.

It is part of the SportMate 2.0 ecosystem, a multiplatform solution composed of a centralized Spring Boot backend, an Android application for citizens, and a desktop application for municipal administrators.

### Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Programming language |
| Compose Multiplatform | Native desktop UI |
| Material 3 | Design system |
| MVVM | Presentation architecture |
| Clean Architecture | Separation of responsibilities |
| Kotlin Coroutines & StateFlow | Asynchronous and reactive programming |
| Retrofit & OkHttp | REST API communication |
| Kotlin Serialization | JSON serialization |
| JNA & Windows DPAPI | Secure local credential storage |
| ZXing | MFA QR code generation |
| Gradle | Build and dependency management |
| JPackage & WiX | Native Windows distribution |
| JUnit & MockWebServer | Automated testing |

### Main Features

- Secure municipal administrator authentication.
- Mandatory TOTP multi-factor authentication.
- Initial password change and MFA enrollment.
- Automatic session restoration and token refresh.
- Secure local session persistence using Windows DPAPI.
- Municipal dashboard with upcoming sporting events.
- Creation, modification and cancellation of sporting events.
- Management of event capacity, location, sport and scheduling.
- Integration with citizen registration and attendance reconfirmation workflows.
- Municipal territorial access control.
- Administrator profile and password management.
- Persistent light and dark themes.
- Native Windows installer with application branding.

### Architecture

The application follows Clean Architecture and MVVM principles, separating presentation, business logic and data access.

**Presentation → Domain ← Data**

Architectural principles:

- Unidirectional data flow.
- Reactive UI state management.
- Stateless and reusable UI components.
- Separation of business logic from presentation.
- Repository abstractions.
- Centralized network communication.
- Secure session lifecycle management.
- Resource-based UI configuration.
- Maintainable and extensible component design.

### SportMate 2.0 Ecosystem

```mermaid
flowchart TD
    A["SportMate Android<br/>Citizens"]
    B["SportMate Municipal<br/>Desktop"]
    C["REST API<br/>Java / Spring Boot"]
    D["PostgreSQL<br/>Neon"]
    E["Google Cloud Run<br/>Docker"]

    A -->|HTTPS / JWT| C
    B -->|HTTPS / JWT + MFA| C
    C --> D
    E -.->|Hosts| C
```

Both client applications communicate with the same centralized backend, which manages authentication, authorization, event consistency, registrations and data persistence.

### Security

- JWT authentication with RS256 signatures.
- Access and refresh token lifecycle management.
- Refresh token rotation and revocation.
- Mandatory TOTP MFA for municipal administrators.
- Windows DPAPI-protected local session storage.
- Role-based access control.
- Municipal territorial isolation enforced by the backend.
- HTTPS communication with the production API.

### Build and Execution

Requirements:

- Windows.
- JDK 21 for the project toolchain.
- Internet connection to access the production backend.

Build:

```powershell
.\gradlew.bat build
```

Run:

```powershell
.\gradlew.bat :app:run
```

Generate the native Windows installer:

```powershell
.\gradlew.bat :app:packageMsi
```

Generated installer directory:

```text
app/build/compose/binaries/main/msi/
```

### Project Status

**Version 1.0.0 — Stable initial release**

- Desktop application completed.
- Production backend integration validated.
- Android and desktop event workflows validated.
- Authentication and MFA validated.
- Native Windows installation validated.

### Future Improvements

- Municipal event history.
- Event completion dates and lifecycle classification.
- Municipal statistics and analytics.
- Unified Google Maps URL validation.
- Digitally signed Windows installer.
- Automatic application updates.

---

## Español

### Descripción

SportMate Municipal es una aplicación nativa de escritorio diseñada para que los administradores municipales gestionen eventos deportivos y coordinen la participación ciudadana.

Forma parte del ecosistema SportMate 2.0, una solución multiplataforma compuesta por un backend centralizado en Spring Boot, una aplicación Android para ciudadanos y una aplicación de escritorio para administradores municipales.

### Tecnologías

| Tecnología | Finalidad |
|---|---|
| Kotlin | Lenguaje de programación |
| Compose Multiplatform | Interfaz nativa de escritorio |
| Material 3 | Sistema de diseño |
| MVVM | Arquitectura de presentación |
| Clean Architecture | Separación de responsabilidades |
| Kotlin Coroutines y StateFlow | Programación asíncrona y reactiva |
| Retrofit y OkHttp | Comunicación con la API REST |
| Kotlin Serialization | Serialización JSON |
| JNA y Windows DPAPI | Almacenamiento local seguro |
| ZXing | Generación de códigos QR para MFA |
| Gradle | Compilación y gestión de dependencias |
| JPackage y WiX | Distribución nativa para Windows |
| JUnit y MockWebServer | Pruebas automatizadas |

### Funcionalidades principales

- Autenticación segura de administradores municipales.
- Autenticación multifactor obligatoria mediante TOTP.
- Cambio inicial de contraseña y configuración de MFA.
- Restauración automática de sesión y renovación de tokens.
- Persistencia segura de sesiones mediante Windows DPAPI.
- Dashboard municipal con próximos eventos deportivos.
- Creación, modificación y cancelación de eventos.
- Gestión de plazas, ubicación, deporte y fechas.
- Integración con los flujos de inscripción y reconfirmación de asistencia de los ciudadanos.
- Control de acceso territorial municipal.
- Gestión del perfil y cambio de contraseña.
- Temas claro y oscuro persistentes.
- Instalador nativo para Windows con identidad visual propia.

### Arquitectura

La aplicación sigue los principios de Clean Architecture y MVVM, separando la presentación, la lógica de negocio y el acceso a datos.

**Presentation → Domain ← Data**

Principios arquitectónicos:

- Flujo unidireccional de datos.
- Gestión reactiva del estado de interfaz.
- Componentes reutilizables y stateless.
- Separación de responsabilidades.
- Abstracción mediante repositorios.
- Comunicación de red centralizada.
- Gestión segura del ciclo de vida de las sesiones.
- Configuración de interfaz mediante recursos.
- Diseño mantenible y extensible.

### Ecosistema SportMate 2.0

El producto está compuesto por tres aplicaciones independientes:

| Componente | Tecnología |
|---|---|
| Aplicación ciudadana | Kotlin y Jetpack Compose |
| Aplicación municipal | Kotlin y Compose Multiplatform |
| Backend centralizado | Java y Spring Boot |
| Persistencia | PostgreSQL |
| Infraestructura | Docker, Google Cloud Run y Neon |

Ambas aplicaciones cliente consumen la misma API REST, garantizando la consistencia de los datos y la centralización de las reglas de negocio.

### Seguridad

- Autenticación JWT con firma RS256.
- Gestión del ciclo de vida de access y refresh tokens.
- Rotación y revocación de refresh tokens.
- MFA obligatorio mediante TOTP para administradores municipales.
- Persistencia local protegida mediante Windows DPAPI.
- Control de acceso basado en roles.
- Aislamiento territorial municipal validado por el backend.
- Comunicación HTTPS con la API de producción.

### Compilación y ejecución

Requisitos:

- Windows.
- JDK 21 como toolchain del proyecto.
- Conexión a Internet para acceder al backend de producción.

Compilar:

```powershell
.\gradlew.bat build
```

Ejecutar:

```powershell
.\gradlew.bat :app:run
```

Generar instalador MSI:

```powershell
.\gradlew.bat :app:packageMsi
```

Directorio del instalador generado:

```text
app/build/compose/binaries/main/msi/
```

### Estado del proyecto

**Versión 1.0.0 — Primera versión estable**

- Aplicación Desktop completada.
- Integración con el backend de producción validada.
- Flujos de eventos entre Android y Desktop validados.
- Autenticación y MFA validados.
- Instalación nativa en Windows validada.

### Mejoras futuras

- Historial de eventos municipales.
- Fechas de finalización y clasificación del ciclo de vida de eventos.
- Estadísticas y analítica municipal.
- Unificación de la validación de enlaces de Google Maps.
- Firma digital del instalador Windows.
- Actualizaciones automáticas.

---

## Author / Autor

**Nilson Ochoa**

Software Developer | Android & Java Backend

Kotlin · Jetpack Compose · Compose Multiplatform · Spring Boot · Clean Architecture

SportMate 2.0 — Personal software engineering project.