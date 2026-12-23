# SportMate Municipal — Desktop

<p align="center">
  <strong>Municipal Sports Management Platform</strong><br>
  Kotlin · Compose Multiplatform · Clean Architecture · MVVM
</p>

<p align="center">
  <a href="#english">🇬🇧 English</a> |
  <a href="#español">🇪🇸 Español</a>
</p>

<br>

![Version](https://img.shields.io/badge/Version-1.1.0-315800)
![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)
![Compose Multiplatform](https://img.shields.io/badge/Compose_Multiplatform-1.13.0-4285F4?logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Design-Material%203-6750A4)
![Windows](https://img.shields.io/badge/Platform-Windows-0078D4?logo=windows&logoColor=white)
![JVM](https://img.shields.io/badge/JVM-21-ED8B00?logo=openjdk&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-Clean%20%2B%20MVVM-101820)
![Coroutines](https://img.shields.io/badge/Kotlin-Coroutines-7F52FF)
![StateFlow](https://img.shields.io/badge/State-StateFlow-7F52FF)
![Retrofit](https://img.shields.io/badge/Networking-Retrofit-48B983)
![Security](https://img.shields.io/badge/Security-JWT%20%7C%20MFA%20%7C%20RBAC-darkgreen)
![DPAPI](https://img.shields.io/badge/Secure_Storage-Windows%20DPAPI-0078D4)
![REST API](https://img.shields.io/badge/REST_API-blue)
![Tests](https://img.shields.io/badge/Tests-brightgreen)
![Backend](https://img.shields.io/badge/Backend-Spring%20Boot-6DB33F?logo=springboot&logoColor=white)
![Google Cloud](https://img.shields.io/badge/Google_Cloud-Run-4285F4?logo=googlecloud&logoColor=white)
![Installer](https://img.shields.io/badge/Distribution-Windows%20MSI-0078D4)
![Status](https://img.shields.io/badge/MVP-Completed-success)

---

## English

### Overview

**SportMate Municipal** is a native desktop application designed for municipal sports administrators to organize sporting events, manage citizen participation and coordinate local sports activities through a centralized cloud platform.

This repository contains the municipal administration client, developed in Kotlin with Compose Multiplatform and Material 3, following Clean Architecture and MVVM principles.

The application is integrated with a dedicated Java/Spring Boot backend deployed on Google Cloud Run, using PostgreSQL hosted by Neon as the centralized persistence layer.

Municipal administrators can create, modify and cancel sporting events, manage participants, consult registrations, monitor event capacity and maintain historical records within their authorized territorial scope.

The platform uses a shared infrastructure with logical multi-tenancy, allowing different municipalities to operate independently without requiring separate backend deployments.

SportMate follows an architecture compatible with a vertical Software as a Service (SaaS) model focused on municipal sports management.

The desktop application is distributed through a native Windows MSI installer and includes mandatory multi-factor authentication, secure session persistence and an independent municipal administration interface.

SportMate is a completed functional personal MVP developed as a professional software engineering portfolio project.

**Developer:** [Nilson Ochoa](https://github.com/NilsonDevCode)

---

### Application Demo

Discover SportMate Municipal in action, including municipal event management, citizen participation and integration with the centralized cloud backend.

[![SportMate Municipal Desktop Demo](https://img.youtube.com/vi/CsrjAI0nIUk/maxresdefault.jpg)](https://youtu.be/CsrjAI0nIUk)

▶ **Click on the image to watch the full demonstration.**

---

<details>
<summary><strong>Table of Contents</strong></summary>

- [Overview](#overview)
- [Application Demo](#application-demo)
- [SportMate Ecosystem](#sportmate-ecosystem)
- [Technical Metrics](#technical-metrics)
  - [Desktop Application](#desktop-application)
  - [Shared Platform](#shared-platform)
- [Platform Architecture](#platform-architecture)
- [Multi-Tenant Architecture](#multi-tenant-architecture)
- [Core Features](#core-features)
  - [Authentication and Municipal Access](#authentication-and-municipal-access)
  - [Municipal Dashboard](#municipal-dashboard)
  - [Event Creation and Management](#event-creation-and-management)
  - [Registrations and Participants](#registrations-and-participants)
  - [Event Lifecycle and History](#event-lifecycle-and-history)
  - [Profile and Preferences](#profile-and-preferences)
- [Application Architecture](#application-architecture)
  - [Presentation Layer](#presentation-layer)
  - [Domain Layer](#domain-layer)
  - [Data Layer](#data-layer)
- [Reactive State Management](#reactive-state-management)
- [Authentication and MFA](#authentication-and-mfa)
- [Secure Session Management](#secure-session-management)
- [Event Lifecycle](#event-lifecycle)
- [Participant Management](#participant-management)
- [Security and Data Integrity](#security-and-data-integrity)
- [Design System](#design-system)
- [Technology Stack](#technology-stack)
- [Testing and Software Quality](#testing-and-software-quality)
- [End-to-End Integration](#end-to-end-integration)
- [Native Windows Distribution](#native-windows-distribution)
- [Installation and Execution](#installation-and-execution)
  - [Requirements](#requirements)
  - [Clone the Repository](#clone-the-repository)
  - [Build the Application](#build-the-application)
  - [Run the Application](#run-the-application)
  - [Generate the Windows Installer](#generate-the-windows-installer)
- [Development Standards](#development-standards)
- [Project Scope and Status](#project-scope-and-status)
- [Future Improvements](#future-improvements)
- [Engineering Learnings](#engineering-learnings)
- [Related Projects](#related-projects)
- [Author](#author)

</details>

---

### SportMate Ecosystem

| Component | Technology | Responsibility | Status |
|---|---|---|---|
| SportMate Desktop | Kotlin · Compose Multiplatform | Municipal administration | Completed |
| SportMate Android | Kotlin · Jetpack Compose | Citizen application | Completed |
| SportMate Backend | Java · Spring Boot | Central REST API and business logic | Operational |
| Operator CLI | Java | Privileged platform administration | Completed |
| Cloud Infrastructure | Google Cloud · Neon | Deployment and persistence | Operational |

SportMate Municipal is one of two independent client applications integrated with the same centralized backend.

The Android application is intended for citizens, while the desktop application is dedicated to authorized municipal administrators.

The private operator CLI provides global platform administration, including municipality registration, administrator provisioning, account management and security operations.

The backend concentrates business rules, authentication, authorization, territorial isolation, event management, registrations and persistent notifications.

---

### Technical Metrics

#### Desktop Application

| Indicator | Result |
|---|---:|
| Application version | **v1.1.0** |
| Kotlin version | **2.5.0** |
| Compose Multiplatform | **1.13.0** |
| Gradle | **9.9.3** |
| JVM toolchain | **21** |
| Distribution format | **MSI** |
| Generated installer size | **68.5 MB** |
| Installer upgrade | **v1.0.0 → v1.1.0** |
| Production API integration | **Validated** |
| Native Windows installation | **Validated** |
| Municipal MFA | **Mandatory** |

#### Shared Platform

| Indicator | Result |
|---|---:|
| Backend automated tests | **302** |
| Backend test failures | **0** |
| Backend test errors | **0** |
| Backend skipped tests | **0** |
| REST API operations | **48** |
| Flyway migrations | **20** |
| Database schema version | **V20** |
| Sports | **69** |
| Sports categories | **13** |
| Spanish municipalities | **8,132** |
| Localities | **72,126** |
| Independent client applications | **2** |
| Software components | **4** |

The backend automated test suite belongs to the independent SportMate Backend project.

Desktop validation includes automated tests, functional production integration, authentication, MFA, event management and native Windows installation and upgrade checks.

---

### Platform Architecture

```mermaid
flowchart TB

    A["SportMate Android<br/>Citizens<br/>Kotlin · Jetpack Compose"]

    D["SportMate Municipal<br/>Desktop<br/>Kotlin · Compose Multiplatform"]

    O["Private Operator CLI<br/>Platform administration<br/>Java"]

    subgraph CLOUD["SportMate Cloud Platform"]

        R["Spring Boot REST API"]

        S["Authentication and Authorization<br/>JWT · MFA · RBAC"]

        B["Business Modules<br/>Events · Registrations · Notifications"]

        P[("Neon PostgreSQL 17")]

        M["Independent Maintenance Job"]

        R --> S
        S --> B
        B --> P
        M --> P

    end

    A -->|HTTPS / REST / JWT| R

    D -->|HTTPS / REST / JWT| R

    O -->|Authorized database access| P

    classDef android fill:#315800,color:#fff,stroke:#C4F044
    classDef desktop fill:#1e40af,color:#fff,stroke:#60a5fa
    classDef backend fill:#166534,color:#fff,stroke:#4ade80
    classDef database fill:#4338ca,color:#fff,stroke:#818cf8
    classDef operator fill:#92400e,color:#fff,stroke:#fbbf24

    class A android
    class D desktop
    class R,S,B,M backend
    class P database
    class O operator
```

Both client applications communicate with the same centralized REST API.

The desktop application does not connect directly to PostgreSQL and does not contain production database credentials.

Authentication, authorization, territorial isolation, event consistency and transactional registration management are enforced by the backend.

The desktop client is responsible for municipal administration workflows, presentation, secure local sessions and user interaction.

---

### Multi-Tenant Architecture

SportMate allows multiple municipalities to use the same cloud infrastructure while maintaining independent administrative scopes.

```mermaid
flowchart TB

    O["Authorized Platform Operator"]

    B["Shared SportMate Backend"]

    P[("Shared PostgreSQL Database")]

    O -->|Provision municipalities and administrators| P

    B --> P

    A["Municipality A<br/>Desktop administrators"]

    C["Municipality B<br/>Desktop administrators"]

    D["Municipality C<br/>Desktop administrators"]

    A -->|Authorized territorial scope| B

    C -->|Authorized territorial scope| B

    D -->|Authorized territorial scope| B

    U["Android Citizens"]

    U -->|Discover and join events| B

    classDef platform fill:#166534,color:#fff
    classDef tenant fill:#1e40af,color:#fff
    classDef database fill:#4338ca,color:#fff
    classDef operator fill:#92400e,color:#fff
    classDef citizen fill:#315800,color:#fff

    class B platform
    class A,C,D tenant
    class P database
    class O operator
    class U citizen
```

Each municipal administrator operates within an authorized municipality or locality.

The backend verifies both the administrator's role and territorial permissions before allowing access to protected municipal resources.

Municipalities share the platform infrastructure without sharing unrestricted administrative access.

Citizens may discover and participate in events across different municipalities according to the platform's business rules.

---

### Core Features

#### Authentication and Municipal Access

- Secure municipal administrator authentication.
- Municipal accounts provisioned by the authorized platform operator.
- Mandatory first-access password change.
- Mandatory TOTP multi-factor authentication.
- MFA enrollment using QR codes.
- Verification of temporary six-digit authentication codes.
- Automatic session restoration.
- Access token renewal.
- Refresh token rotation.
- Secure local session persistence.
- Session revocation management.
- Secure logout.
- Municipal role and territorial authorization.

Normal authenticated access is available only after completing the required credential and MFA verification steps.

#### Municipal Dashboard

- Centralized municipal administration interface.
- Consultation of upcoming sporting events.
- Access to events within the authorized territorial scope.
- Event capacity and availability information.
- Event lifecycle information.
- Access to event creation and management.
- Consultation of registered participants.
- Reactive loading, content and error states.

The dashboard provides a centralized entry point for municipal sports administration.

#### Event Creation and Management

- Creation of official municipal sporting events.
- Selection of sport and sports category.
- Geographical location management.
- Event title and description.
- Event capacity configuration.
- Start and end date management.
- Event location and Google Maps links.
- Form validation.
- Modification of eligible events.
- Event cancellation.
- Attendance reconfirmation following relevant modifications.
- Server-side validation of municipal permissions.

The sports catalogue contains 69 sports distributed across 13 categories.

Event management is restricted to the administrator's authorized territorial scope.

#### Registrations and Participants

- Consultation of citizen registrations.
- Participant identification.
- Participant name and geographical origin.
- Consultation of registration status.
- Event capacity management.
- Participant expulsion.
- Backend-enforced re-registration restrictions.
- Automatic release of available places when applicable.
- Integration with citizen attendance reconfirmation.
- Notifications associated with relevant registration changes.
- Server-side ownership and territorial validation.

Participant management is performed through the centralized REST API.

The desktop application does not directly modify database records or independently determine registration permissions.

#### Event Lifecycle and History

- Consultation of scheduled events.
- Consultation of events in progress.
- Consultation of completed events.
- Consultation of cancelled events.
- Historical event management.
- Filtering and pagination.
- Individual deletion of eligible historical events.
- Bulk deletion of historical events.
- History clearing with explicit confirmation.
- Server-side territorial authorization.
- Management of available actions according to event state.

Event lifecycle states are determined by the backend.

Historical deletion operations remain subject to business rules and administrative permissions.

#### Profile and Preferences

- Municipal administrator profile consultation.
- Password management.
- Light theme.
- Dark theme.
- Persistent appearance preferences.
- Secure session management.
- Logout.

The desktop application maintains a consistent visual experience across administrative workflows.

---

### Application Architecture

SportMate Municipal follows **Clean Architecture and MVVM**, separating presentation, domain logic and data access.

The architecture prioritizes maintainability, dependency inversion, predictable state management and independent functional responsibilities.

```mermaid
flowchart TB

    subgraph PRESENTATION["Presentation Layer"]

        UI["Compose Multiplatform Screens"]

        VM["ViewModels"]

        STATE["UiState / StateFlow"]

        UI -->|User actions| VM

        VM --> STATE

        STATE -->|Observable state| UI

    end

    subgraph DOMAIN["Domain Layer"]

        UC["Use Cases"]

        BO["Business Models"]

        RI["Repository Interfaces"]

        UC --> BO
        UC --> RI

    end

    subgraph DATA["Data Layer"]

        REPO["Repository Implementations"]

        MAP["DTO / Domain Mappers"]

        REMOTE["Remote Data Access"]

        LOCAL["Local Session and Preferences"]

        REPO --> MAP
        REPO --> REMOTE
        REPO --> LOCAL

    end

    API["Retrofit / OkHttp"]

    DPAPI["Windows DPAPI<br/>JNA"]

    SERVER["Spring Boot REST API"]

    VM --> UC

    RI -.->|Implemented by| REPO

    REMOTE --> API

    LOCAL --> DPAPI

    API -->|HTTPS| SERVER

    classDef presentation fill:#1e40af,color:#fff
    classDef domain fill:#166534,color:#fff
    classDef data fill:#4338ca,color:#fff
    classDef infrastructure fill:#92400e,color:#fff

    class UI,VM,STATE presentation
    class UC,BO,RI domain
    class REPO,MAP,REMOTE,LOCAL data
    class API,DPAPI,SERVER infrastructure
```

The diagram represents the conceptual separation of application responsibilities.

The central dependency direction follows:

**Presentation → Domain ← Data**

#### Presentation Layer

- Compose Multiplatform.
- Material 3.
- MVVM.
- Reactive UI state.
- ViewModels.
- State hoisting.
- Reusable stateless components.
- Resource-based UI configuration.
- Form validation.
- Loading, content and error states.
- Independent functional responsibilities.

The presentation layer renders application state and communicates administrator actions to the corresponding logic.

#### Domain Layer

- Business models.
- Repository contracts.
- Use cases.
- Business-oriented data structures.
- Dependency inversion.
- Separation from network DTOs.
- Independence from presentation components.

The domain layer defines the contracts consumed by presentation and implemented by data.

#### Data Layer

- Retrofit API services.
- OkHttp networking.
- Kotlin Serialization.
- Network DTOs.
- Domain mappers.
- Repository implementations.
- Secure session persistence.
- Centralized network communication.
- Local preferences.
- Network error handling.

The data layer encapsulates communication with the backend and local persistence mechanisms.

---

### Reactive State Management

SportMate Municipal uses Kotlin Coroutines and StateFlow to maintain reactive and predictable application state.

```mermaid
flowchart LR

    U["Administrator Action"]

    V["ViewModel"]

    C["Domain Use Case"]

    R["Repository"]

    API["REST API / Local Data"]

    S["UiState / StateFlow"]

    UI["Compose Desktop UI"]

    U --> V

    V --> C

    C --> R

    R --> API

    API -->|Result| R

    R -->|Domain result| C

    C -->|Result| V

    V --> S

    S -->|Observable state| UI

    UI -->|User interaction| U

    classDef ui fill:#1e40af,color:#fff
    classDef logic fill:#166534,color:#fff
    classDef data fill:#4338ca,color:#fff

    class U,UI ui
    class V,C,S logic
    class R,API data
```

Reactive state management includes:

- Unidirectional data flow.
- Observable UI state.
- StateFlow.
- Kotlin Coroutines.
- State hoisting.
- Stateless reusable UI components.
- Separation of state production and rendering.
- Controlled asynchronous operations.
- Loading, content and error representations.
- Centralized communication with the backend.

This approach supports consistent administrative workflows without coupling the user interface directly to network communication.

---

### Authentication and MFA

Municipal authentication requires additional security controls compared with the citizen application.

Administrators must complete any required first-access password change and mandatory multi-factor authentication before obtaining normal access to protected municipal operations.

```mermaid
flowchart TB

    L["Municipal Login"]

    C{"Credentials valid?"}

    P{"Password change required?"}

    CP["Change initial password"]

    M{"MFA configured?"}

    QR["Generate enrollment QR code"]

    EN["Configure authenticator application"]

    T["Enter TOTP code"]

    V{"TOTP verification successful?"}

    S["Authenticated municipal session"]

    D["Municipal Dashboard"]

    E["Authentication error"]

    L --> C

    C -->|No| E

    C -->|Yes| P

    P -->|Yes| CP

    CP --> M

    P -->|No| M

    M -->|No| QR

    QR --> EN

    EN --> T

    M -->|Yes| T

    T --> V

    V -->|No| T

    V -->|Yes| S

    S --> D

    E --> L

    classDef security fill:#92400e,color:#fff
    classDef success fill:#166534,color:#fff
    classDef interface fill:#1e40af,color:#fff

    class L,CP,QR,EN,T,E interface
    class C,P,M,V security
    class S,D success
```

The MFA enrollment interface uses ZXing to generate QR codes compatible with TOTP authenticator applications.

The backend validates the authentication factor and controls the issuance of normal access and refresh tokens.

MFA is mandatory for municipal administrators.

The diagram represents the conceptual authentication flow.

---

### Secure Session Management

SportMate Municipal integrates with the centralized authentication and session infrastructure.

Local session data is protected through Windows Data Protection API (DPAPI), accessed using JNA.

```mermaid
sequenceDiagram

    actor U as Municipal Administrator

    participant D as SportMate Desktop
    participant API as Spring Boot API
    participant DB as PostgreSQL
    participant W as Windows DPAPI

    U->>D: Enter credentials

    D->>API: Authentication request

    API->>DB: Validate credentials

    DB-->>API: Authentication data

    API-->>D: MFA verification required

    U->>D: Enter TOTP code

    D->>API: Verify MFA

    API-->>D: Access and refresh tokens

    D->>W: Protect local session data

    D->>API: Authenticated REST request

    API-->>D: Authorized municipal resource

    Note over D,API: Access token requires renewal

    D->>W: Retrieve protected session

    D->>API: Refresh token request

    API->>DB: Validate and rotate session

    DB-->>API: Updated session

    API-->>D: New access and refresh tokens

    D->>W: Update protected session
```

Session management includes:

- JWT RS256 access tokens.
- Opaque refresh tokens.
- Automatic session restoration.
- Access token renewal.
- Refresh token rotation.
- Backend-controlled session revocation.
- Windows DPAPI-protected local persistence.
- Secure logout.

Windows DPAPI protects local session data using operating-system cryptographic facilities.

The application does not require access to backend private signing keys or database credentials.

---

### Event Lifecycle

SportMate Municipal displays and manages the event lifecycle determined by the backend.

```mermaid
stateDiagram-v2

    [*] --> PUBLISHED: Event creation

    PUBLISHED --> IN_PROGRESS: Start time reached

    IN_PROGRESS --> COMPLETED: End time reached

    PUBLISHED --> COMPLETED: End reached before synchronization

    PUBLISHED --> CANCELLED: Authorized cancellation

    IN_PROGRESS --> CANCELLED: Cancellation where permitted

    COMPLETED --> [*]: Authorized history removal

    CANCELLED --> [*]: Authorized history removal
```

The desktop client adapts available administrative actions according to event state, ownership and territorial permissions.

Lifecycle management includes:

- Scheduled events.
- Events in progress.
- Completed events.
- Cancelled events.
- Historical filtering.
- Paginated history consultation.
- Individual history deletion.
- Bulk history deletion.
- Confirmed history clearing.

The diagram is conceptual. Exact permitted transitions and operations are defined by the backend business rules.

---

### Participant Management

Authorized municipal administrators can consult and manage participants registered for their sporting events.

```mermaid
sequenceDiagram

    actor M as Municipal Administrator

    participant D as SportMate Desktop
    participant API as Spring Boot API
    participant DB as PostgreSQL
    participant A as SportMate Android

    M->>D: Consult event participants

    D->>API: Request participant list

    API->>DB: Validate scope and retrieve registrations

    DB-->>API: Participant information

    API-->>D: Authorized participant list

    M->>D: Expel participant

    D->>API: Submit expulsion request

    API->>DB: Validate permissions and update registration

    DB-->>API: Transaction committed

    API-->>D: Participant removed

    Note over API,DB: Capacity and re-registration restrictions updated

    A->>API: Request updated events and notifications

    API-->>A: Updated registration state and notification
```

The backend validates whether the administrator is authorized to manage the event and participant.

Participant expulsion updates the registration state without deleting the citizen's account.

Available places and re-registration restrictions are managed by the backend.

Relevant changes are reflected in the citizen application through the shared REST API.

---

### Security and Data Integrity

| Mechanism | Implementation |
|---|---|
| Authentication | JWT RS256 |
| Access token lifetime | 15 minutes |
| Refresh tokens | Opaque tokens |
| Refresh session lifetime | 30 days |
| Token renewal | Automatic session renewal |
| Refresh token lifecycle | Rotation and revocation |
| Municipal MFA | Mandatory TOTP |
| MFA code | Six-digit temporary code |
| MFA enrollment | QR code generated using ZXing |
| Initial password | Mandatory change when required |
| Secure local persistence | Windows DPAPI |
| Native security integration | JNA |
| API communication | HTTPS |
| Authorization | Role-Based Access Control |
| Territorial isolation | Backend-enforced municipal authorization |
| Resource protection | Server-side ownership and permission validation |
| Event capacity | Transactional backend validation |
| Participant management | Server-side registration rules |
| Auditability | Centralized backend audit records |

Municipal authentication is distinct from privileged global platform administration.

The desktop application does not expose super-administration functionality.

Global operations are restricted to the private operator CLI and authorized infrastructure.

Client-side restrictions improve the user experience, but the backend remains the security boundary for all protected operations.

Private credentials, access tokens, refresh tokens and MFA enrollment secrets must never be published in source control, screenshots or application logs.

---

### Design System

SportMate Municipal uses Compose Multiplatform and Material 3 to provide a consistent desktop administration experience.

| Element | Implementation |
|---|---|
| UI framework | Compose Multiplatform |
| Design framework | Material 3 |
| Appearance | Light and dark themes |
| Components | Reusable and stateless |
| State management | Reactive UI state |
| Configuration | Centralized resources |
| Visual identity | SportMate branding |
| Distribution branding | Native Windows installer and application identity |

The design system prioritizes consistency, maintainability and clear presentation of administrative information.

UI components are separated from business operations and network communication.

Appearance preferences remain persistent across application sessions.

---

### Technology Stack

| Area | Technologies |
|---|---|
| Language | Kotlin 2.5.0 |
| UI framework | Compose Multiplatform 1.13.0 |
| Design framework | Material 3 |
| Architecture | Clean Architecture, MVVM |
| State management | StateFlow |
| Concurrency | Kotlin Coroutines |
| Networking | Retrofit, OkHttp |
| Serialization | Kotlin Serialization |
| Secure local storage | Windows DPAPI |
| Native integration | JNA |
| MFA QR generation | ZXing |
| JVM toolchain | JDK 21 |
| Build system | Gradle 9.9.3, Kotlin DSL |
| Unit testing | JUnit |
| Network testing | MockWebServer |
| Native packaging | JPackage |
| Windows installer | WiX, MSI |
| Development environment | IntelliJ IDEA |
| Backend integration | Java 25, Spring Boot 4.2.0, REST, OpenAPI |
| Backend security | Spring Security, JWT, MFA, RBAC |
| Backend persistence | PostgreSQL, Flyway |
| Cloud infrastructure | Docker, Google Cloud Run, Neon |
| Version control | Git, GitHub |

Dependency versions correspond to the project's recorded configuration rather than a claim about the latest available releases.

---

### Testing and Software Quality

SportMate Municipal has been validated through automated testing, functional integration with the production backend and native Windows distribution checks.

#### Validation Results

| Check | Result |
|---|---|
| Desktop application version | v1.1.0 |
| Production REST API integration | Validated |
| Municipal authentication | Validated |
| Initial password change | Validated |
| TOTP MFA enrollment and verification | Validated |
| Session persistence | Validated |
| Event management | Validated |
| Participant expulsion | Validated |
| Re-registration restrictions | Validated |
| Historical event deletion | Validated |
| History clearing | Validated |
| Android and Desktop integration | Validated |
| Native Windows installation | Successful |
| MSI generation | Successful |
| Upgrade from v1.0.0 to v1.1.0 | Successful |

#### Automated Testing

The desktop project uses JUnit and MockWebServer to support automated validation of application logic and REST API communication.

The centralized backend has its own independent automated test suite.

| Backend Test Result | Count |
|---|---:|
| Tests executed | **302** |
| Tests passed | **302** |
| Failures | **0** |
| Errors | **0** |
| Skipped | **0** |

```text
Tests run: 302
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

These figures correspond exclusively to the SportMate Backend project.

#### Functional Integration

Production validation includes interactions between municipal administrators, citizen accounts and the shared backend.

The implemented workflows cover:

- Municipal event creation.
- Citizen event discovery.
- Citizen registration.
- Updated event availability.
- Participant consultation.
- Participant expulsion.
- Re-registration restrictions.
- Event modification and cancellation.
- Attendance reconfirmation.
- Historical event management.

#### Native Distribution Validation

The Windows distribution workflow was validated through:

- Native MSI generation.
- Application installation.
- Application execution.
- Version upgrade from v1.0.0 to v1.1.0.
- Application branding.
- Production backend communication from the installed application.

These validations demonstrate functional integration and distribution readiness within the tested environment.

They do not constitute exhaustive code coverage, an independent security audit or formal performance certification.

---

### End-to-End Integration

SportMate Municipal and SportMate Android consume the same centralized REST API deployed on Google Cloud Run.

```mermaid
sequenceDiagram

    actor M as Municipal Administrator
    actor U as Citizen

    participant D as SportMate Desktop
    participant API as Spring Boot API
    participant DB as Neon PostgreSQL
    participant A as SportMate Android

    M->>D: Create municipal event

    D->>API: Submit event

    API->>DB: Validate scope and persist event

    DB-->>API: Event created

    API-->>D: Creation confirmed

    U->>A: Discover sporting events

    A->>API: Request available events

    API->>DB: Retrieve events

    DB-->>API: Event information

    API-->>A: Municipal event available

    U->>A: Register for event

    A->>API: Registration request

    API->>DB: Validate capacity and register

    DB-->>API: Registration committed

    API-->>A: Registration confirmed

    M->>D: Consult participants

    D->>API: Request participant list

    API->>DB: Retrieve registrations

    DB-->>API: Updated participant information

    API-->>D: Participant list

    M->>D: Modify municipal event

    D->>API: Submit event changes

    API->>DB: Update event and affected registrations

    API-->>D: Event updated

    A->>API: Request updated data and notifications

    API-->>A: Updated event and reconfirmation information
```

Both applications share the same authoritative business information without communicating directly with each other.

Changes become available through the corresponding REST API retrieval and refresh mechanisms.

The backend guarantees the centralized application of authorization, territorial scope and transactional business rules.

---

### Native Windows Distribution

SportMate Municipal is packaged as a native Windows desktop application using JPackage and WiX.

The generated MSI installer provides a Windows distribution mechanism independent of the development environment.

```mermaid
flowchart LR

    S["Kotlin Source Code"]

    G["Gradle Build"]

    C["Compose Multiplatform Application"]

    J["JPackage"]

    W["WiX"]

    M["Native MSI Installer"]

    I["Installed Windows Application"]

    S --> G

    G --> C

    C --> J

    W --> J

    J --> M

    M --> I

    classDef source fill:#7F52FF,color:#fff
    classDef build fill:#166534,color:#fff
    classDef distribution fill:#0078D4,color:#fff

    class S source
    class G,C,J,W build
    class M,I distribution
```

#### Installer Information

| Indicator | Result |
|---|---|
| Application name | SportMate Municipal |
| Application version | 1.1.0 |
| Installer format | MSI |
| Installer filename | `SportMate Municipal-1.1.0.msi` |
| Installer size | 68,510,496 bytes |
| Approximate size | 68.5 MB |
| Target platform | Windows |
| Packaging | JPackage and WiX |
| Version upgrade | Validated |

The installer is generated locally from the source code.

Generated MSI binaries are not committed to the Git repository.

Prebuilt installers are not distributed through this repository.

The installed application does not require IntelliJ IDEA or Gradle to be running.

Digital signing of the installer remains a possible future distribution improvement.

---

### Installation and Execution

#### Requirements

- Windows.
- JDK 21 for the project toolchain.
- Internet connection.
- Compatible running SportMate backend.
- Gradle Wrapper included in the repository.
- WiX for native MSI generation.

#### Clone the Repository

```bash
git clone https://github.com/NilsonDevCode/SportMate-Desktop.git
cd SportMate-Desktop
```

Open the project in IntelliJ IDEA and synchronize the Gradle dependencies.

#### Build the Application

From the repository root on Windows:

```powershell
.\gradlew.bat build
```

#### Run the Application

```powershell
.\gradlew.bat :app:run
```

Municipal authentication requires an administrator account previously provisioned by the authorized platform operator.

#### Generate the Windows Installer

```powershell
.\gradlew.bat :app:packageMsi
```

The generated installer is located under:

```text
app/build/compose/binaries/main/msi/
```

Expected installer filename:

```text
SportMate Municipal-1.1.0.msi
```

The MSI installer is generated from the project source code and is not included in the repository.

Use authorized test accounts and avoid destructive operations against shared production data.

---

### Development Standards

SportMate Municipal follows pragmatic software engineering principles and SDOS Kotlin Code Style conventions.

Development principles include:

- SOLID.
- Single Responsibility Principle.
- KISS.
- Dependency inversion.
- Separation of concerns.
- Clean Architecture.
- MVVM.
- Unidirectional data flow.
- State hoisting.
- Stateless reusable components.
- Reactive state management.
- Centralized resources.
- Explicit constants.
- Descriptive naming.
- Maintainability.
- Testability.
- Avoidance of unnecessary abstractions.

#### Development Workflow

```mermaid
flowchart LR

    R["Requirements"]

    I["Implementation"]

    T["Automated Tests"]

    B["Build Validation"]

    F["Functional Integration"]

    P["Native Packaging"]

    V["Installation Validation"]

    C["Versioned Delivery"]

    R --> I --> T --> B --> F --> P --> V --> C

    T -->|Validation failure| I

    B -->|Build failure| I

    F -->|Functional issue| I

    V -->|Installation issue| P
```

Development is organized into coherent functional blocks, automated validation, functional integration and versioned delivery.

Architecture and dependencies are selected according to maintainability, reliability and functional requirements rather than minimizing code or dependencies at the expense of correctness.

---

### Project Scope and Status

SportMate Municipal has been completed as the municipal administration client of the functional end-to-end SportMate MVP.

**Version 1.1.0 — Event lifecycle and participant management**

| Component | Status |
|---|---|
| Desktop municipal application | Completed |
| Clean Architecture and MVVM | Implemented |
| Material 3 design system | Implemented |
| Municipal authentication | Implemented |
| Mandatory password change | Implemented |
| TOTP MFA | Implemented |
| Secure local session storage | Implemented |
| Territorial authorization | Validated |
| Municipal dashboard | Implemented |
| Event creation | Implemented |
| Event modification | Implemented |
| Event cancellation | Implemented |
| Event lifecycle | Implemented |
| Participant management | Implemented |
| Participant expulsion | Implemented |
| Re-registration restrictions | Validated |
| Historical event management | Implemented |
| Bulk history operations | Implemented |
| Administrator profile | Implemented |
| Persistent appearance preferences | Implemented |
| Production backend integration | Operational |
| Android integration | Functional |
| Windows MSI generation | Successful |
| Native Windows installation | Validated |
| Version upgrade | Validated |

The implemented MVP deliberately excludes sports facility reservations, payments and commercial transactions.

The application's responsibility is municipal sports event administration and citizen participation management.

---

### Future Improvements

Potential future improvements focus on operational maturity and additional administrative capabilities rather than incomplete core functionality.

- Municipal statistics and analytics.
- Unified Google Maps URL validation.
- Digitally signed Windows installer.
- Automatic application updates.
- Additional automated regression tests.
- Extended accessibility validation.
- Formal performance and load measurement.
- Additional operational monitoring.

The current MVP is completed and functional within its defined scope.

---

### Engineering Learnings

SportMate Municipal demonstrates practical desktop software engineering within the Java and Kotlin ecosystems.

The project brings together:

- Native desktop application development.
- Declarative UI with Compose Multiplatform.
- Clean Architecture and MVVM.
- Reactive state management.
- Kotlin Coroutines.
- REST API integration.
- Mandatory multi-factor authentication.
- Operating-system-level secure session storage.
- Role-based access control.
- Municipal multi-tenancy.
- Transactional business rules.
- End-to-end multiplatform integration.
- Native Windows packaging.
- MSI installation and upgrade management.
- Incremental development and version control.
- Product-oriented architectural decisions.

The central engineering objective is to maintain clear responsibilities, secure administrative workflows and controlled evolution across a complete functional software ecosystem.

---

### Related Projects

| Repository | Description |
|---|---|
| [SportMate Backend](https://github.com/NilsonDevCode/sportmate-backend#readme) | Central Java backend and private operator CLI |
| [SportMate](https://github.com/NilsonDevCode/SportMate#readme) | Native Android citizen application |
| [SportMate Desktop](https://github.com/NilsonDevCode/SportMate-Desktop#readme) | Municipal desktop administration application |

---

### Author

**Nilson Ochoa**

Software Developer | Android & Java Backend

Independent personal software engineering project.

GitHub: [NilsonDevCode](https://github.com/NilsonDevCode)

---

## Español

### Presentación

**SportMate Municipal** es una aplicación nativa de escritorio diseñada para que los administradores deportivos municipales puedan organizar eventos deportivos, gestionar la participación ciudadana y coordinar actividades deportivas locales mediante una plataforma cloud centralizada.

Este repositorio contiene el cliente de administración municipal, desarrollado en Kotlin con Compose Multiplatform y Material 3, siguiendo los principios de Clean Architecture y MVVM.

La aplicación está integrada con un backend propio en Java/Spring Boot desplegado en Google Cloud Run, utilizando PostgreSQL gestionado por Neon como sistema centralizado de persistencia.

Los administradores municipales pueden crear, modificar y cancelar eventos deportivos, gestionar participantes, consultar inscripciones, controlar plazas disponibles y administrar el historial de eventos dentro de su ámbito territorial autorizado.

La plataforma utiliza una infraestructura compartida con aislamiento lógico multitenant, permitiendo que diferentes ayuntamientos operen de manera independiente sin necesitar despliegues separados del backend.

SportMate sigue una arquitectura compatible con un modelo SaaS vertical especializado en gestión deportiva municipal.

La aplicación Desktop se distribuye mediante un instalador nativo MSI para Windows e incorpora autenticación multifactor obligatoria, persistencia segura de sesiones y una interfaz independiente de administración municipal.

SportMate es un MVP personal completo y funcional, desarrollado como proyecto profesional de portfolio de ingeniería de software.

**Desarrollador:** [Nilson Ochoa](https://github.com/NilsonDevCode)

---

### Demostración de la Aplicación

Descubre SportMate Municipal en funcionamiento, sus funcionalidades de administración deportiva, la gestión de participantes y su integración con el backend centralizado desplegado en la nube.

[![Demostración SportMate Municipal Desktop](https://img.youtube.com/vi/CsrjAI0nIUk/maxresdefault.jpg)](https://youtu.be/CsrjAI0nIUk)

▶ **Pulsa sobre la imagen para visualizar la demostración completa.**

---

<details>
<summary><strong>Índice de Contenidos</strong></summary>

- [Presentación](#presentación)
- [Demostración de la Aplicación](#demostración-de-la-aplicación)
- [Ecosistema SportMate](#ecosistema-sportmate)
- [Indicadores Técnicos](#indicadores-técnicos)
  - [Aplicación Desktop](#aplicación-desktop)
  - [Plataforma Compartida](#plataforma-compartida)
- [Arquitectura de la Plataforma](#arquitectura-de-la-plataforma)
- [Arquitectura Multitenant](#arquitectura-multitenant)
- [Funcionalidades Principales](#funcionalidades-principales)
  - [Autenticación y Acceso Municipal](#autenticación-y-acceso-municipal)
  - [Dashboard Municipal](#dashboard-municipal)
  - [Creación y Gestión de Eventos](#creación-y-gestión-de-eventos)
  - [Inscripciones y Participantes](#inscripciones-y-participantes)
  - [Ciclo de Vida e Historial de Eventos](#ciclo-de-vida-e-historial-de-eventos)
  - [Perfil y Preferencias](#perfil-y-preferencias)
- [Arquitectura de la Aplicación](#arquitectura-de-la-aplicación)
  - [Capa de Presentación](#capa-de-presentación)
  - [Capa de Dominio](#capa-de-dominio)
  - [Capa de Datos](#capa-de-datos)
- [Gestión Reactiva del Estado](#gestión-reactiva-del-estado)
- [Autenticación y MFA](#autenticación-y-mfa)
- [Gestión Segura de Sesiones](#gestión-segura-de-sesiones)
- [Ciclo de Vida de los Eventos](#ciclo-de-vida-de-los-eventos)
- [Gestión de Participantes](#gestión-de-participantes)
- [Seguridad e Integridad de Datos](#seguridad-e-integridad-de-datos)
- [Sistema de Diseño](#sistema-de-diseño)
- [Stack Tecnológico](#stack-tecnológico)
- [Pruebas y Calidad del Software](#pruebas-y-calidad-del-software)
- [Integración End-to-End](#integración-end-to-end)
- [Distribución Nativa para Windows](#distribución-nativa-para-windows)
- [Instalación y Ejecución](#instalación-y-ejecución)
  - [Requisitos](#requisitos)
  - [Clonar el Repositorio](#clonar-el-repositorio)
  - [Compilar la Aplicación](#compilar-la-aplicación)
  - [Ejecutar la Aplicación](#ejecutar-la-aplicación)
  - [Generar el Instalador Windows](#generar-el-instalador-windows)
- [Estándares de Desarrollo](#estándares-de-desarrollo)
- [Alcance y Estado del Proyecto](#alcance-y-estado-del-proyecto)
- [Mejoras Futuras](#mejoras-futuras)
- [Aprendizajes de Ingeniería](#aprendizajes-de-ingeniería)
- [Proyectos Relacionados](#proyectos-relacionados)
- [Autor](#autor)

</details>

---

### Ecosistema SportMate

| Componente | Tecnología | Responsabilidad | Estado |
|---|---|---|---|
| SportMate Desktop | Kotlin · Compose Multiplatform | Administración municipal | Finalizado |
| SportMate Android | Kotlin · Jetpack Compose | Aplicación ciudadana | Finalizado |
| SportMate Backend | Java · Spring Boot | API REST y lógica de negocio | Operativo |
| Consola privada | Java | Administración global privilegiada | Finalizado |
| Infraestructura cloud | Google Cloud · Neon | Despliegue y persistencia | Operativa |

SportMate Municipal es una de las dos aplicaciones cliente independientes integradas con el mismo backend centralizado.

La aplicación Android está destinada a ciudadanos, mientras que la aplicación Desktop está dedicada a administradores municipales autorizados.

La consola privada permite realizar operaciones de administración global, incluyendo registro de ayuntamientos, alta de administradores, gestión de cuentas y operaciones de seguridad.

El backend concentra las reglas de negocio, autenticación, autorización, aislamiento territorial, gestión de eventos, inscripciones y notificaciones persistentes.

---

### Indicadores Técnicos

#### Aplicación Desktop

| Indicador | Resultado |
|---|---:|
| Versión de la aplicación | **v1.1.0** |
| Versión de Kotlin | **2.5.0** |
| Compose Multiplatform | **1.13.0** |
| Gradle | **9.9.3** |
| JVM toolchain | **21** |
| Formato de distribución | **MSI** |
| Tamaño del instalador generado | **68,5 MB** |
| Actualización del instalador | **v1.0.0 → v1.1.0** |
| Integración con API de producción | **Validada** |
| Instalación nativa Windows | **Validada** |
| MFA municipal | **Obligatorio** |

#### Plataforma Compartida

| Indicador | Resultado |
|---|---:|
| Pruebas automatizadas del backend | **302** |
| Fallos del backend | **0** |
| Errores del backend | **0** |
| Pruebas omitidas del backend | **0** |
| Operaciones REST | **48** |
| Migraciones Flyway | **20** |
| Versión del esquema de base de datos | **V20** |
| Deportes | **69** |
| Categorías deportivas | **13** |
| Municipios españoles | **8.132** |
| Localidades | **72.126** |
| Aplicaciones cliente independientes | **2** |
| Componentes de software | **4** |

La suite automatizada del backend pertenece al proyecto independiente SportMate Backend.

La validación de Desktop incluye pruebas automatizadas, integración funcional contra producción, autenticación, MFA, gestión de eventos y comprobaciones de instalación y actualización nativa en Windows.

---

### Arquitectura de la Plataforma

```mermaid
flowchart TB

    A["SportMate Android<br/>Ciudadanos<br/>Kotlin · Jetpack Compose"]

    D["SportMate Municipal<br/>Desktop<br/>Kotlin · Compose Multiplatform"]

    O["Consola privada<br/>Administración global<br/>Java"]

    subgraph CLOUD["Plataforma Cloud SportMate"]

        R["API REST Spring Boot"]

        S["Autenticación y autorización<br/>JWT · MFA · RBAC"]

        B["Módulos de negocio<br/>Eventos · Inscripciones · Notificaciones"]

        P[("Neon PostgreSQL 17")]

        M["Proceso de mantenimiento independiente"]

        R --> S
        S --> B
        B --> P
        M --> P

    end

    A -->|HTTPS / REST / JWT| R

    D -->|HTTPS / REST / JWT| R

    O -->|Acceso autorizado a datos| P

    classDef android fill:#315800,color:#fff,stroke:#C4F044
    classDef desktop fill:#1e40af,color:#fff,stroke:#60a5fa
    classDef backend fill:#166534,color:#fff,stroke:#4ade80
    classDef database fill:#4338ca,color:#fff,stroke:#818cf8
    classDef operator fill:#92400e,color:#fff,stroke:#fbbf24

    class A android
    class D desktop
    class R,S,B,M backend
    class P database
    class O operator
```

Ambas aplicaciones cliente se comunican con la misma API REST centralizada.

Desktop no se conecta directamente a PostgreSQL ni contiene credenciales de acceso a la base de datos de producción.

La autenticación, autorización, separación territorial, consistencia de eventos y gestión transaccional de inscripciones se validan en el backend.

El cliente Desktop es responsable de los flujos de administración municipal, presentación, sesiones locales seguras e interacción con el usuario.

---

### Arquitectura Multitenant

SportMate permite que diferentes ayuntamientos utilicen la misma infraestructura cloud manteniendo ámbitos administrativos independientes.

```mermaid
flowchart TB

    O["Operador autorizado"]

    B["Backend centralizado SportMate"]

    P[("PostgreSQL compartido")]

    O -->|Alta de ayuntamientos y administradores| P

    B --> P

    A["Ayuntamiento A<br/>Administradores Desktop"]

    C["Ayuntamiento B<br/>Administradores Desktop"]

    D["Ayuntamiento C<br/>Administradores Desktop"]

    A -->|Ámbito territorial autorizado| B

    C -->|Ámbito territorial autorizado| B

    D -->|Ámbito territorial autorizado| B

    U["Ciudadanos Android"]

    U -->|Descubrir y participar en eventos| B

    classDef platform fill:#166534,color:#fff
    classDef tenant fill:#1e40af,color:#fff
    classDef database fill:#4338ca,color:#fff
    classDef operator fill:#92400e,color:#fff
    classDef citizen fill:#315800,color:#fff

    class B platform
    class A,C,D tenant
    class P database
    class O operator
    class U citizen
```

Cada administrador municipal opera dentro de un municipio o localidad autorizada.

El backend comprueba tanto el rol del administrador como sus permisos territoriales antes de permitir el acceso a recursos municipales protegidos.

Los ayuntamientos comparten infraestructura sin compartir acceso administrativo indiscriminado.

Los ciudadanos pueden descubrir y participar en eventos de diferentes municipios conforme a las reglas de negocio.

---

### Funcionalidades Principales

#### Autenticación y Acceso Municipal

- Autenticación segura de administradores municipales.
- Cuentas municipales provisionadas por el operador autorizado.
- Cambio obligatorio de contraseña en el primer acceso.
- Autenticación multifactor obligatoria mediante TOTP.
- Configuración de MFA mediante códigos QR.
- Verificación de códigos temporales de seis dígitos.
- Restauración automática de sesión.
- Renovación de access tokens.
- Rotación de refresh tokens.
- Persistencia segura de sesiones.
- Gestión de revocación de sesiones.
- Cierre seguro de sesión.
- Validación de rol y autorización territorial municipal.

El acceso autenticado normal únicamente está disponible después de completar las comprobaciones de credenciales y MFA requeridas.

#### Dashboard Municipal

- Interfaz centralizada de administración municipal.
- Consulta de próximos eventos deportivos.
- Acceso a eventos dentro del ámbito territorial autorizado.
- Información de capacidad y plazas disponibles.
- Información del ciclo de vida de eventos.
- Acceso a creación y gestión de eventos.
- Consulta de participantes inscritos.
- Estados reactivos de carga, contenido y error.

El dashboard constituye el punto central de acceso a las operaciones de administración deportiva municipal.

#### Creación y Gestión de Eventos

- Creación de eventos deportivos oficiales municipales.
- Selección de deporte y categoría deportiva.
- Gestión de ubicación geográfica.
- Título y descripción del evento.
- Configuración de capacidad.
- Gestión de fechas de inicio y finalización.
- Ubicación y enlaces de Google Maps.
- Validación de formularios.
- Modificación de eventos cuando proceda.
- Cancelación de eventos.
- Reconfirmación de asistencia ante modificaciones relevantes.
- Validación de permisos municipales en el servidor.

El catálogo deportivo contiene 69 deportes distribuidos en 13 categorías.

La gestión de eventos queda restringida al ámbito territorial autorizado del administrador.

#### Inscripciones y Participantes

- Consulta de inscripciones ciudadanas.
- Identificación de participantes.
- Visualización del nombre y procedencia geográfica.
- Consulta del estado de inscripción.
- Gestión de capacidad de eventos.
- Expulsión de participantes.
- Bloqueo de reinscripción validado por el backend.
- Liberación automática de plazas cuando corresponda.
- Integración con la reconfirmación de asistencia ciudadana.
- Notificaciones asociadas a cambios relevantes de inscripción.
- Validación de propiedad y ámbito territorial en el servidor.

La gestión de participantes se realiza mediante la API REST centralizada.

Desktop no modifica directamente registros de base de datos ni determina de manera independiente los permisos de inscripción.

#### Ciclo de Vida e Historial de Eventos

- Consulta de eventos pendientes.
- Consulta de eventos en curso.
- Consulta de eventos finalizados.
- Consulta de eventos cancelados.
- Gestión del historial municipal.
- Filtros y paginación.
- Eliminación individual de eventos históricos cuando proceda.
- Eliminación múltiple de eventos históricos.
- Vaciado del historial con confirmación explícita.
- Autorización territorial en el servidor.
- Gestión de acciones disponibles según el estado del evento.

Los estados del ciclo de vida se determinan en el backend.

Las operaciones de eliminación histórica están sujetas a las reglas de negocio y permisos administrativos.

#### Perfil y Preferencias

- Consulta del perfil del administrador municipal.
- Gestión de contraseña.
- Tema claro.
- Tema oscuro.
- Persistencia de preferencias visuales.
- Gestión segura de sesiones.
- Cierre de sesión.

La aplicación Desktop mantiene una experiencia visual consistente a lo largo de los distintos flujos administrativos.

---

### Arquitectura de la Aplicación

SportMate Municipal sigue **Clean Architecture y MVVM**, separando la presentación, lógica de dominio y acceso a datos.

La arquitectura prioriza la mantenibilidad, inversión de dependencias, gestión predecible del estado y responsabilidades funcionales independientes.

```mermaid
flowchart TB

    subgraph PRESENTATION["Capa de Presentación"]

        UI["Pantallas Compose Multiplatform"]

        VM["ViewModels"]

        STATE["UiState / StateFlow"]

        UI -->|Acciones del usuario| VM

        VM --> STATE

        STATE -->|Estado observable| UI

    end

    subgraph DOMAIN["Capa de Dominio"]

        UC["Casos de uso"]

        BO["Modelos de negocio"]

        RI["Interfaces de repositorio"]

        UC --> BO
        UC --> RI

    end

    subgraph DATA["Capa de Datos"]

        REPO["Implementaciones de repositorio"]

        MAP["Mappers DTO / Dominio"]

        REMOTE["Acceso remoto a datos"]

        LOCAL["Sesiones y preferencias locales"]

        REPO --> MAP
        REPO --> REMOTE
        REPO --> LOCAL

    end

    API["Retrofit / OkHttp"]

    DPAPI["Windows DPAPI<br/>JNA"]

    SERVER["API REST Spring Boot"]

    VM --> UC

    RI -.->|Implementadas por| REPO

    REMOTE --> API

    LOCAL --> DPAPI

    API -->|HTTPS| SERVER

    classDef presentation fill:#1e40af,color:#fff
    classDef domain fill:#166534,color:#fff
    classDef data fill:#4338ca,color:#fff
    classDef infrastructure fill:#92400e,color:#fff

    class UI,VM,STATE presentation
    class UC,BO,RI domain
    class REPO,MAP,REMOTE,LOCAL data
    class API,DPAPI,SERVER infrastructure
```

El diagrama representa la separación conceptual de responsabilidades de la aplicación.

La dirección central de dependencias sigue:

**Presentation → Domain ← Data**

#### Capa de Presentación

- Compose Multiplatform.
- Material 3.
- MVVM.
- Estado reactivo de interfaz.
- ViewModels.
- State hoisting.
- Componentes reutilizables y stateless.
- Configuración de interfaz mediante recursos.
- Validación de formularios.
- Estados de carga, contenido y error.
- Responsabilidades funcionales independientes.

La capa de presentación representa el estado de la aplicación y comunica las acciones del administrador a la lógica correspondiente.

#### Capa de Dominio

- Modelos de negocio.
- Contratos de repositorio.
- Casos de uso.
- Estructuras de datos orientadas al negocio.
- Inversión de dependencias.
- Separación respecto a los DTO de red.
- Independencia de los componentes de presentación.

La capa de dominio define los contratos consumidos por presentación e implementados por datos.

#### Capa de Datos

- Servicios API mediante Retrofit.
- Comunicaciones mediante OkHttp.
- Kotlin Serialization.
- DTO de red.
- Mappers de dominio.
- Implementaciones de repositorios.
- Persistencia segura de sesiones.
- Comunicación centralizada de red.
- Preferencias locales.
- Tratamiento de errores de red.

La capa de datos encapsula la comunicación con el backend y los mecanismos de persistencia local.

---

### Gestión Reactiva del Estado

SportMate Municipal utiliza Kotlin Coroutines y StateFlow para mantener un estado reactivo y predecible.

```mermaid
flowchart LR

    U["Acción del administrador"]

    V["ViewModel"]

    C["Caso de uso"]

    R["Repositorio"]

    API["API REST / Datos locales"]

    S["UiState / StateFlow"]

    UI["Interfaz Compose Desktop"]

    U --> V

    V --> C

    C --> R

    R --> API

    API -->|Resultado| R

    R -->|Resultado de dominio| C

    C -->|Resultado| V

    V --> S

    S -->|Estado observable| UI

    UI -->|Interacción del usuario| U

    classDef ui fill:#1e40af,color:#fff
    classDef logic fill:#166534,color:#fff
    classDef data fill:#4338ca,color:#fff

    class U,UI ui
    class V,C,S logic
    class R,API data
```

La gestión reactiva del estado incluye:

- Flujo unidireccional de datos.
- Estado observable de interfaz.
- StateFlow.
- Kotlin Coroutines.
- State hoisting.
- Componentes reutilizables y stateless.
- Separación entre producción y representación del estado.
- Ejecución controlada de operaciones asíncronas.
- Representación de carga, contenido y errores.
- Comunicación centralizada con el backend.

Este enfoque permite mantener flujos administrativos consistentes sin acoplar la interfaz directamente a la comunicación de red.

---

### Autenticación y MFA

La autenticación municipal requiere controles de seguridad adicionales respecto a la aplicación ciudadana.

Los administradores deben completar cualquier cambio obligatorio de contraseña inicial y la autenticación multifactor requerida antes de obtener acceso normal a operaciones municipales protegidas.

```mermaid
flowchart TB

    L["Inicio de sesión municipal"]

    C{"Credenciales válidas?"}

    P{"Cambio de contraseña obligatorio?"}

    CP["Cambiar contraseña inicial"]

    M{"MFA configurado?"}

    QR["Generar código QR de registro"]

    EN["Configurar aplicación autenticadora"]

    T["Introducir código TOTP"]

    V{"Verificación TOTP correcta?"}

    S["Sesión municipal autenticada"]

    D["Dashboard municipal"]

    E["Error de autenticación"]

    L --> C

    C -->|No| E

    C -->|Sí| P

    P -->|Sí| CP

    CP --> M

    P -->|No| M

    M -->|No| QR

    QR --> EN

    EN --> T

    M -->|Sí| T

    T --> V

    V -->|No| T

    V -->|Sí| S

    S --> D

    E --> L

    classDef security fill:#92400e,color:#fff
    classDef success fill:#166534,color:#fff
    classDef interface fill:#1e40af,color:#fff

    class L,CP,QR,EN,T,E interface
    class C,P,M,V security
    class S,D success
```

La interfaz de configuración MFA utiliza ZXing para generar códigos QR compatibles con aplicaciones autenticadoras TOTP.

El backend valida el factor de autenticación y controla la emisión de access tokens y refresh tokens normales.

MFA es obligatorio para los administradores municipales.

El diagrama representa el flujo conceptual de autenticación.

---

### Gestión Segura de Sesiones

SportMate Municipal se integra con la infraestructura centralizada de autenticación y sesiones.

Los datos locales de sesión se protegen mediante Windows Data Protection API (DPAPI), utilizando JNA para la integración con las funciones nativas del sistema operativo.

```mermaid
sequenceDiagram

    actor U as Administrador municipal

    participant D as SportMate Desktop
    participant API as API Spring Boot
    participant DB as PostgreSQL
    participant W as Windows DPAPI

    U->>D: Introducir credenciales

    D->>API: Solicitud de autenticación

    API->>DB: Validar credenciales

    DB-->>API: Datos de autenticación

    API-->>D: Verificación MFA obligatoria

    U->>D: Introducir código TOTP

    D->>API: Verificar MFA

    API-->>D: Access token y refresh token

    D->>W: Proteger datos locales de sesión

    D->>API: Petición REST autenticada

    API-->>D: Recurso municipal autorizado

    Note over D,API: El access token requiere renovación

    D->>W: Recuperar sesión protegida

    D->>API: Solicitar renovación

    API->>DB: Validar y rotar sesión

    DB-->>API: Sesión actualizada

    API-->>D: Nuevos tokens

    D->>W: Actualizar sesión protegida
```

La gestión de sesiones incluye:

- Access tokens JWT RS256.
- Refresh tokens opacos.
- Restauración automática de sesión.
- Renovación de access tokens.
- Rotación de refresh tokens.
- Revocación controlada por el backend.
- Persistencia local protegida mediante Windows DPAPI.
- Cierre seguro de sesión.

Windows DPAPI protege los datos de sesión mediante mecanismos criptográficos proporcionados por el sistema operativo.

La aplicación no necesita acceso a claves privadas de firma del backend ni credenciales de base de datos.

---

### Ciclo de Vida de los Eventos

SportMate Municipal representa y gestiona el ciclo de vida de los eventos determinado por el backend.

```mermaid
stateDiagram-v2

    state "Publicado" as PUBLISHED

    state "En curso" as IN_PROGRESS

    state "Finalizado" as COMPLETED

    state "Cancelado" as CANCELLED

    [*] --> PUBLISHED: Creación

    PUBLISHED --> IN_PROGRESS: Inicio alcanzado

    IN_PROGRESS --> COMPLETED: Fin alcanzado

    PUBLISHED --> COMPLETED: Fin previo a la sincronización

    PUBLISHED --> CANCELLED: Cancelación autorizada

    IN_PROGRESS --> CANCELLED: Cancelación si está permitida

    COMPLETED --> [*]: Eliminación autorizada del historial

    CANCELLED --> [*]: Eliminación autorizada del historial
```

El cliente Desktop adapta las acciones administrativas disponibles según el estado del evento, su propiedad y los permisos territoriales.

La gestión del ciclo de vida incluye:

- Eventos pendientes.
- Eventos en curso.
- Eventos finalizados.
- Eventos cancelados.
- Filtros históricos.
- Consulta paginada del historial.
- Eliminación individual.
- Eliminación múltiple.
- Vaciado del historial con confirmación.

El diagrama es conceptual. Las transiciones y operaciones permitidas se concretan en las reglas de negocio implementadas en el backend.

---

### Gestión de Participantes

Los administradores municipales autorizados pueden consultar y gestionar los participantes inscritos en sus eventos deportivos.

```mermaid
sequenceDiagram

    actor M as Administrador municipal

    participant D as SportMate Desktop
    participant API as API Spring Boot
    participant DB as PostgreSQL
    participant A as SportMate Android

    M->>D: Consultar participantes

    D->>API: Solicitar listado

    API->>DB: Validar ámbito y recuperar inscripciones

    DB-->>API: Información de participantes

    API-->>D: Listado autorizado

    M->>D: Expulsar participante

    D->>API: Solicitar expulsión

    API->>DB: Validar permisos y actualizar inscripción

    DB-->>API: Transacción confirmada

    API-->>D: Participante eliminado

    Note over API,DB: Plazas y restricciones de reinscripción actualizadas

    A->>API: Consultar eventos y notificaciones

    API-->>A: Estado actualizado y notificación
```

El backend comprueba que el administrador está autorizado para gestionar el evento y el participante.

La expulsión actualiza el estado de inscripción sin eliminar la cuenta del ciudadano.

Las plazas disponibles y restricciones de reinscripción se gestionan desde el backend.

Los cambios relevantes se reflejan en la aplicación ciudadana mediante la API REST compartida.

---

### Seguridad e Integridad de Datos

| Mecanismo | Implementación |
|---|---|
| Autenticación | JWT RS256 |
| Duración de access token | 15 minutos |
| Refresh tokens | Tokens opacos |
| Duración de sesión renovable | 30 días |
| Renovación de tokens | Renovación automática de sesión |
| Ciclo de vida de refresh tokens | Rotación y revocación |
| MFA municipal | TOTP obligatorio |
| Código MFA | Código temporal de seis dígitos |
| Configuración MFA | Código QR generado mediante ZXing |
| Contraseña inicial | Cambio obligatorio cuando corresponda |
| Persistencia local segura | Windows DPAPI |
| Integración de seguridad nativa | JNA |
| Comunicación API | HTTPS |
| Autorización | Control de acceso basado en roles |
| Aislamiento territorial | Autorización municipal en backend |
| Protección de recursos | Validación de propiedad y permisos en servidor |
| Capacidad de eventos | Validación transaccional en backend |
| Gestión de participantes | Reglas de inscripción en servidor |
| Auditoría | Registros centralizados en backend |

La autenticación municipal es independiente de la administración global privilegiada de la plataforma.

La aplicación Desktop no expone funcionalidades de superadministración.

Las operaciones globales se restringen a la consola privada y a la infraestructura autorizada.

Las restricciones del cliente mejoran la experiencia de usuario, pero el backend constituye la frontera de seguridad de las operaciones protegidas.

Las credenciales privadas, access tokens, refresh tokens y secretos de configuración MFA nunca deben publicarse en repositorios, capturas de pantalla ni registros de aplicación.

---

### Sistema de Diseño

SportMate Municipal utiliza Compose Multiplatform y Material 3 para proporcionar una experiencia consistente de administración de escritorio.

| Elemento | Implementación |
|---|---|
| Framework de interfaz | Compose Multiplatform |
| Framework de diseño | Material 3 |
| Apariencia | Temas claro y oscuro |
| Componentes | Reutilizables y stateless |
| Gestión del estado | Estado reactivo de interfaz |
| Configuración | Recursos centralizados |
| Identidad visual | Branding SportMate |
| Identidad de distribución | Instalador Windows e identidad de aplicación |

El sistema de diseño prioriza la consistencia, mantenibilidad y presentación clara de la información administrativa.

Los componentes de interfaz se mantienen separados de las operaciones de negocio y comunicación de red.

Las preferencias visuales permanecen persistentes entre sesiones de la aplicación.

---

### Stack Tecnológico

| Área | Tecnologías |
|---|---|
| Lenguaje | Kotlin 2.5.0 |
| Framework de interfaz | Compose Multiplatform 1.13.0 |
| Framework de diseño | Material 3 |
| Arquitectura | Clean Architecture, MVVM |
| Gestión del estado | StateFlow |
| Concurrencia | Kotlin Coroutines |
| Comunicaciones | Retrofit, OkHttp |
| Serialización | Kotlin Serialization |
| Almacenamiento local seguro | Windows DPAPI |
| Integración nativa | JNA |
| Generación QR para MFA | ZXing |
| JVM toolchain | JDK 21 |
| Sistema de compilación | Gradle 9.9.3, Kotlin DSL |
| Pruebas unitarias | JUnit |
| Pruebas de red | MockWebServer |
| Empaquetado nativo | JPackage |
| Instalador Windows | WiX, MSI |
| Entorno de desarrollo | IntelliJ IDEA |
| Integración backend | Java 25, Spring Boot 4.2.0, REST, OpenAPI |
| Seguridad backend | Spring Security, JWT, MFA, RBAC |
| Persistencia backend | PostgreSQL, Flyway |
| Infraestructura cloud | Docker, Google Cloud Run, Neon |
| Control de versiones | Git, GitHub |

Las versiones de dependencias corresponden a la configuración registrada del proyecto, no necesariamente a las últimas versiones disponibles.

---

### Pruebas y Calidad del Software

SportMate Municipal se ha validado mediante pruebas automatizadas, integración funcional con el backend de producción y comprobaciones de distribución nativa para Windows.

#### Resultados de Validación

| Comprobación | Resultado |
|---|---|
| Versión de la aplicación Desktop | v1.1.0 |
| Integración con API REST de producción | Validada |
| Autenticación municipal | Validada |
| Cambio inicial de contraseña | Validado |
| Configuración y verificación MFA TOTP | Validadas |
| Persistencia de sesiones | Validada |
| Gestión de eventos | Validada |
| Expulsión de participantes | Validada |
| Restricciones de reinscripción | Validadas |
| Eliminación de eventos históricos | Validada |
| Vaciado del historial | Validado |
| Integración Android y Desktop | Validada |
| Instalación nativa Windows | Correcta |
| Generación MSI | Correcta |
| Actualización desde v1.0.0 a v1.1.0 | Correcta |

#### Pruebas Automatizadas

El proyecto Desktop utiliza JUnit y MockWebServer para facilitar la validación automatizada de la lógica de aplicación y la comunicación con la API REST.

El backend centralizado dispone de su propia suite independiente de pruebas automatizadas.

| Resultado de Pruebas Backend | Cantidad |
|---|---:|
| Pruebas ejecutadas | **302** |
| Pruebas superadas | **302** |
| Fallos | **0** |
| Errores | **0** |
| Omitidas | **0** |

```text
Tests run: 302
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

Estas cifras corresponden exclusivamente al proyecto SportMate Backend.

#### Integración Funcional

La validación contra producción incluye interacciones entre administradores municipales, cuentas ciudadanas y el backend compartido.

Los flujos implementados abarcan:

- Creación de eventos municipales.
- Descubrimiento de eventos por ciudadanos.
- Inscripciones ciudadanas.
- Actualización de plazas disponibles.
- Consulta de participantes.
- Expulsión de participantes.
- Restricciones de reinscripción.
- Modificación y cancelación de eventos.
- Reconfirmación de asistencia.
- Gestión de eventos históricos.

#### Validación de Distribución Nativa

El flujo de distribución para Windows se validó mediante:

- Generación del instalador MSI nativo.
- Instalación de la aplicación.
- Ejecución de la aplicación.
- Actualización desde v1.0.0 a v1.1.0.
- Identidad visual de la aplicación.
- Comunicación con el backend de producción desde la aplicación instalada.

Estas comprobaciones demuestran la integración funcional y capacidad de distribución dentro del entorno validado.

No constituyen cobertura exhaustiva de código, una auditoría independiente de seguridad ni una certificación formal de rendimiento.

---

### Integración End-to-End

SportMate Municipal y SportMate Android consumen la misma API REST centralizada desplegada en Google Cloud Run.

```mermaid
sequenceDiagram

    actor M as Administrador municipal
    actor U as Ciudadano

    participant D as SportMate Desktop
    participant API as API Spring Boot
    participant DB as Neon PostgreSQL
    participant A as SportMate Android

    M->>D: Crear evento municipal

    D->>API: Enviar evento

    API->>DB: Validar ámbito y persistir evento

    DB-->>API: Evento creado

    API-->>D: Creación confirmada

    U->>A: Descubrir eventos deportivos

    A->>API: Consultar eventos disponibles

    API->>DB: Recuperar eventos

    DB-->>API: Información de eventos

    API-->>A: Evento municipal disponible

    U->>A: Inscribirse en evento

    A->>API: Solicitar inscripción

    API->>DB: Validar plazas y registrar

    DB-->>API: Inscripción confirmada

    API-->>A: Confirmación de inscripción

    M->>D: Consultar participantes

    D->>API: Solicitar listado

    API->>DB: Recuperar inscripciones

    DB-->>API: Información actualizada

    API-->>D: Listado de participantes

    M->>D: Modificar evento municipal

    D->>API: Enviar modificaciones

    API->>DB: Actualizar evento e inscripciones afectadas

    API-->>D: Evento actualizado

    A->>API: Consultar datos y notificaciones

    API-->>A: Evento actualizado e información de reconfirmación
```

Ambas aplicaciones comparten la misma información de negocio sin comunicarse directamente entre sí.

Los cambios quedan disponibles mediante los mecanismos correspondientes de consulta y actualización de la API REST.

El backend garantiza la aplicación centralizada de la autorización, ámbito territorial y reglas transaccionales de negocio.

---

### Distribución Nativa para Windows

SportMate Municipal se empaqueta como una aplicación nativa de escritorio para Windows utilizando JPackage y WiX.

El instalador MSI generado proporciona un mecanismo de distribución independiente del entorno de desarrollo.

```mermaid
flowchart LR

    S["Código fuente Kotlin"]

    G["Compilación Gradle"]

    C["Aplicación Compose Multiplatform"]

    J["JPackage"]

    W["WiX"]

    M["Instalador MSI nativo"]

    I["Aplicación instalada en Windows"]

    S --> G

    G --> C

    C --> J

    W --> J

    J --> M

    M --> I

    classDef source fill:#7F52FF,color:#fff
    classDef build fill:#166534,color:#fff
    classDef distribution fill:#0078D4,color:#fff

    class S source
    class G,C,J,W build
    class M,I distribution
```

#### Información del Instalador

| Indicador | Resultado |
|---|---|
| Nombre de la aplicación | SportMate Municipal |
| Versión | 1.1.0 |
| Formato del instalador | MSI |
| Nombre del instalador | `SportMate Municipal-1.1.0.msi` |
| Tamaño del instalador | 68.510.496 bytes |
| Tamaño aproximado | 68,5 MB |
| Plataforma objetivo | Windows |
| Empaquetado | JPackage y WiX |
| Actualización de versión | Validada |

El instalador se genera localmente a partir del código fuente.

Los binarios MSI generados no se incluyen en el repositorio Git.

Este repositorio no distribuye instaladores precompilados.

La aplicación instalada no requiere que IntelliJ IDEA o Gradle estén en ejecución.

La firma digital del instalador permanece como posible mejora futura de distribución.

---

### Instalación y Ejecución

#### Requisitos

- Windows.
- JDK 21 como toolchain del proyecto.
- Conexión a Internet.
- Backend SportMate compatible en funcionamiento.
- Gradle Wrapper incluido en el repositorio.
- WiX para generar el instalador MSI nativo.

#### Clonar el Repositorio

```bash
git clone https://github.com/NilsonDevCode/SportMate-Desktop.git
cd SportMate-Desktop
```

Abre el proyecto en IntelliJ IDEA y sincroniza las dependencias de Gradle.

#### Compilar la Aplicación

Desde la raíz del repositorio en Windows:

```powershell
.\gradlew.bat build
```

#### Ejecutar la Aplicación

```powershell
.\gradlew.bat :app:run
```

La autenticación municipal requiere una cuenta de administrador previamente provisionada por el operador autorizado de la plataforma.

#### Generar el Instalador Windows

```powershell
.\gradlew.bat :app:packageMsi
```

El instalador generado se encuentra en:

```text
app/build/compose/binaries/main/msi/
```

Nombre del instalador esperado:

```text
SportMate Municipal-1.1.0.msi
```

El instalador MSI se genera a partir del código fuente y no está incluido en el repositorio.

Utiliza cuentas de prueba autorizadas y evita operaciones destructivas sobre datos compartidos de producción.

---

### Estándares de Desarrollo

SportMate Municipal sigue principios pragmáticos de ingeniería de software y las convenciones SDOS Kotlin Code Style.

Principios aplicados:

- SOLID.
- Single Responsibility Principle.
- KISS.
- Inversión de dependencias.
- Separación de responsabilidades.
- Clean Architecture.
- MVVM.
- Flujo unidireccional de datos.
- State hoisting.
- Componentes reutilizables y stateless.
- Gestión reactiva del estado.
- Recursos centralizados.
- Constantes explícitas.
- Nombres descriptivos.
- Mantenibilidad.
- Testabilidad.
- Ausencia de abstracciones innecesarias.

#### Flujo de Desarrollo

```mermaid
flowchart LR

    R["Requisitos"]

    I["Implementación"]

    T["Pruebas automatizadas"]

    B["Validación de compilación"]

    F["Integración funcional"]

    P["Empaquetado nativo"]

    V["Validación de instalación"]

    C["Entrega versionada"]

    R --> I --> T --> B --> F --> P --> V --> C

    T -->|Error de validación| I

    B -->|Error de compilación| I

    F -->|Incidencia funcional| I

    V -->|Incidencia de instalación| P
```

El desarrollo se organiza mediante bloques funcionales coherentes, validaciones automatizadas, integración funcional y entregas versionadas.

La arquitectura y las dependencias se seleccionan según criterios de mantenibilidad, fiabilidad y requisitos funcionales, en lugar de minimizar código o dependencias a costa de la corrección.

---

### Alcance y Estado del Proyecto

SportMate Municipal está finalizado como cliente de administración municipal del MVP funcional end-to-end de SportMate.

**Versión 1.1.0 — Ciclo de vida de eventos y gestión de participantes**

| Componente | Estado |
|---|---|
| Aplicación Desktop municipal | Finalizada |
| Clean Architecture y MVVM | Implementado |
| Sistema de diseño Material 3 | Implementado |
| Autenticación municipal | Implementada |
| Cambio obligatorio de contraseña | Implementado |
| MFA TOTP | Implementado |
| Almacenamiento local seguro de sesiones | Implementado |
| Autorización territorial | Validada |
| Dashboard municipal | Implementado |
| Creación de eventos | Implementada |
| Modificación de eventos | Implementada |
| Cancelación de eventos | Implementada |
| Ciclo de vida de eventos | Implementado |
| Gestión de participantes | Implementada |
| Expulsión de participantes | Implementada |
| Restricciones de reinscripción | Validadas |
| Gestión de eventos históricos | Implementada |
| Operaciones múltiples sobre historial | Implementadas |
| Perfil del administrador | Implementado |
| Preferencias visuales persistentes | Implementadas |
| Integración backend de producción | Operativa |
| Integración con Android | Funcional |
| Generación MSI para Windows | Correcta |
| Instalación nativa Windows | Validada |
| Actualización de versión | Validada |

El MVP implementado excluye deliberadamente las reservas de instalaciones deportivas, los pagos y las transacciones comerciales.

La responsabilidad de la aplicación es facilitar la administración deportiva municipal y la gestión de la participación ciudadana.

---

### Mejoras Futuras

Las posibles mejoras se centran en aumentar la madurez operativa y añadir capacidades administrativas adicionales, no en completar funcionalidades esenciales pendientes.

- Estadísticas y analítica municipal.
- Unificación de la validación de enlaces de Google Maps.
- Firma digital del instalador Windows.
- Actualizaciones automáticas.
- Ampliación de pruebas automatizadas de regresión.
- Validaciones adicionales de accesibilidad.
- Mediciones formales de rendimiento y carga.
- Monitorización operativa adicional.

El MVP actual está finalizado y es funcional dentro de su alcance definido.

---

### Aprendizajes de Ingeniería

SportMate Municipal demuestra ingeniería de software aplicada al desarrollo de escritorio dentro del ecosistema Java y Kotlin.

El proyecto reúne:

- Desarrollo nativo de aplicaciones de escritorio.
- Interfaces declarativas mediante Compose Multiplatform.
- Clean Architecture y MVVM.
- Gestión reactiva del estado.
- Kotlin Coroutines.
- Integración mediante API REST.
- Autenticación multifactor obligatoria.
- Almacenamiento seguro de sesiones mediante el sistema operativo.
- Control de acceso basado en roles.
- Arquitectura multitenant municipal.
- Reglas de negocio transaccionales.
- Integración multiplataforma end-to-end.
- Empaquetado nativo para Windows.
- Gestión de instalación y actualización MSI.
- Desarrollo incremental y control de versiones.
- Decisiones arquitectónicas orientadas al producto.

El objetivo principal de ingeniería es mantener responsabilidades claras, flujos administrativos seguros y evolución controlada dentro de un ecosistema de software completo y funcional.

---

### Proyectos Relacionados

| Repositorio | Descripción |
|---|---|
| [SportMate Backend](https://github.com/NilsonDevCode/sportmate-backend#readme) | Backend centralizado Java y consola privada |
| [SportMate](https://github.com/NilsonDevCode/SportMate#readme) | Aplicación Android nativa para ciudadanos |
| [SportMate Desktop](https://github.com/NilsonDevCode/SportMate-Desktop#readme) | Aplicación de escritorio para administración municipal |

---

### Autor

**Nilson Ochoa**

Software Developer | Android & Java Backend

Proyecto personal e independiente de ingeniería de software.

GitHub: [NilsonDevCode](https://github.com/NilsonDevCode)

---

<p align="center">
  <strong>SportMate — End-to-End Software Engineering Portfolio Project</strong>
</p>

<p align="center">
  Kotlin · Compose Multiplatform · Clean Architecture · MVVM · Desktop
</p>

<p align="center">
  Multi-Tenancy · JWT · MFA · RBAC · Windows DPAPI · Cloud Integration
</p>

<p align="center">
  Native Windows Distribution · JPackage · MSI
</p>

<p align="center">
  Sport together. Connect locally.
</p>

<p align="center">
  Developed by <a href="https://github.com/NilsonDevCode">Nilson Ochoa</a>
</p>
