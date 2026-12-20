# 🔷 HexagonApp — Advanced Android Engineering & Multi-Module Architecture

> 🌐 **Language / Idioma:** [ 🇬🇧 English ] | [ 🇧🇷 [Português](#-hexagonapp--engenharia-android-avançada--arquitetura-multi-módulo) ]

> 🚀 **A showcase Android project demonstrating senior-level architecture, multi-module scalability, and modern native Android engineering.**

**HexagonApp** is a production-grade laboratory and technical showcase project built **100% in Kotlin**. It demonstrates modern **Android Software Engineering** practices: **Clean Architecture**, a **7-Module Gradle Subproject Setup**, **Koin Dependency Injection with Scope Management**, **Declarative UI with Jetpack Compose & Material 3**, **Jetpack Navigation 3**, and a custom **Hexagon MVI (Unidirectional Data Flow)** presentation pattern paired with a **Modular Section Architecture**.

---

## 📌 Project Status & Continuous Evolution

> 🛠️ **Under Active Development:** This repository reflects daily architectural refinements and high-standard engineering. Features, network resilience, local persistence, background receivers, and unit/instrumentation tests are continuously evolved.

---

## 🌟 Architectural & Engineering Highlights

- **100% Modern Native Stack**: Built entirely with **Jetpack Compose**, **Material 3 Design System**, **Navigation 3** (with `kotlinx.serialization` type-safe routes), and reactive flows powered by **Kotlin Coroutines & Flow**.
- **7-Module Multi-Module Architecture**: Strict separation of concerns across 7 Gradle subprojects (`:app`, `:appCore`, `:appCore:data`, `:appCore:domain`, `:appCore:di`, `:appCore:presentation`, `:appCore:platform`) maximizing build caching, isolation, and reusability.
- **Custom Hexagon MVI Architecture**: Dual-stream ViewModel state management separating **Business Data State** (`HexagonData`) from **Visual Render State** (`HexagonUIData`), orchestrated by immutable `HexagonAction` events.
- **Modular Section Componentization**: Screens decomposed into 4 decoupled roles: `HexagonSection`, `HexagonSectionView`, `HexagonSectionMapper`, and `HexagonSectionRender`.
- **Resilient Network & Data Layers**: Custom `HexagonRetrofit` HTTP client with `RemoteSource` response parsing, typed network exceptions (`NotFoundException`, `ServerException`, etc.), custom OkHttp interceptors, and **Room 2.8.5** SQLite persistence driven by **KSP 2.3.6**.
- **Hardware & OS Platform Integrations**: Native battery status monitoring via broadcast receivers, dynamic system notification channels, active network connectivity listeners, and Android 13+ runtime permissions (`POST_NOTIFICATIONS`).
- **Automated Quality Enforcers**: Enforced static code quality using **Detekt** and **Ktlint**, backed by **JUnit4 + MockK** unit testing and **Compose Test Rule** instrumentation tests.

---

## 🏗️ Multi-Module Project Architecture

The codebase is split into 7 decoupled Gradle modules:

```
HexagonApp/
 ├── 📱 app/                      # Application Entry Point & Feature Modules
 └── 🧩 appCore/                  # Shared Framework & Infrastructure Core
      ├── 🌐 data/               # Room DB, Retrofit Client, Interceptors, Network Monitors & Data Sources
      ├── 🎯 domain/             # Pure Domain Models, Repository Contracts & UseCases
      ├── 💉 di/                 # Dynamic Koin DI Scopes & Module Resolution
      ├── 🎨 presentation/       # Hexagon MVI ViewModel Base, Section Architecture, Theme & Navigation 3
      └── ⚡ platform/           # Android System Integrations (Battery Receiver, Notifications, Permissions)
```

### 🔍 Deep Dive into Subproject Responsibilities

#### `📱 :app` (Application & Feature Layer)
- **Features**:
  - `actives`: Reactive listing, filtering, and deletion of active profiles.
  - `inactives`: Management and restoration of inactive profiles.
  - `form`: Complete profile creation/editing form with photo picker, DatePicker, CPF formatting & validation, and confirmation dialogs.
  - `devProfile`: Remote GitHub REST API integration for searching developers and listing repositories with custom shimmers, error views, and bottom sheets.
  - `main`: Root container orchestrating global Dark Theme state, connection banners, battery indicators, and dynamic bottom bar navigation.
- **Entry Point**: [HexagonAppApplication.kt](app/src/main/java/br/com/leonardo/hexagonapp/HexagonAppApplication.kt) and [MainActivity.kt](app/src/main/java/br/com/leonardo/hexagonapp/ui/screens/main/presentation/MainActivity.kt).

#### `🎯 :appCore:domain` (Domain Layer)
- **Pure Entities**: `PersonalProfile`, `Settings`.
- **Contracts**: `PersonalProfileRepository`, `SettingsRepository`, `AndroidNotificationsPermissionChecker`.
- **Use Cases**: `GetActivesProfilesUseCase`, `InsertProfileUseCase`, `BatteryMonitorUseCase`, `NotificationUseCase`, `CheckNotificationPermissionUseCase`, `DeleteProfileUseCase`, `UpdateProfileUseCase`, `SearchSettingsUseCase`, `UpdateSettingsUseCase`.

#### `🌐 :appCore:data` (Data Layer)
- **Local Database (Room + KSP)**: `AppDatabase`, DAOs (`PersonalProfileDao`, `SettingsDAO`), Room entities (`PersonalProfileEntity`, `SettingsEntity`), `PersonalProfileLocalSource`, `SettingsLocalSource`, and Repository implementations.
- **Remote Networking**: `HexagonRetrofit`, `RemoteSource` wrapper, custom OkHttp interceptors (`LoggingInterceptor`, `ErrorInterceptor`, `NetworkStatusInterceptor`), and typed network exceptions.
- **Network Monitoring**: Real-time connectivity status tracking via `NetworkMonitor` and `ConnectivityManager`.

#### `💉 :appCore:di` (Dependency Injection Framework)
- Abstract Koin module contract (`HexagonLibrary`) and dynamic DI lifecycle functions (`loadLibrary`, `unloadLibrary`) for screen-level module loading.

#### `🎨 :appCore:presentation` (Presentation Infrastructure & UI Base)
- **Hexagon MVI Base**: `HexagonViewModel`, `HexagonData`, `HexagonState`, `HexagonUIData`, `HexagonUIState`, `HexagonAction`.
- **Section Architecture**: Framework components (`HexagonSection`, `HexagonSectionView`, `HexagonSectionMapper`, `HexagonSectionRender`) for modular screen construction.
- **Navigation 3 Engine**: `HexagonScreenInnerNavigator`, `ScreenNavigator`, `HexagonAppNavHost`, and serialized routes.
- **Theme & Scaffolds**: Material 3 theme (`HexagonAppTheme`), splash screen setup, base content layouts, and generic composable scaffolding.

#### `⚡ :appCore:platform` (Platform & OS Integration Layer)
- **Battery**: `BatteryStatusBroadcastReceiver`, `BatteryMonitorUseCaseImpl`.
- **Notifications**: `CreateNotificationChannel`, `NotificationUseCaseImpl`.
- **Permissions**: `AndroidNotificationsPermissionCheckerImpl`, `CheckNotificationPermissionUseCaseImpl`.

---

## 🏛️ Presentation Architecture (Hexagon MVI & Section Pattern)

The presentation layer enforces a strict **Unidirectional Data Flow (UDF)**:

```mermaid
graph TD
    UserAction[User Event / UI Action] -->|emits HexagonAction| VM[HexagonViewModel]
    VM -->|Business Processing| DataState[HexagonData / HexagonState]
    VM -->|Render State Logic| UIDataState[HexagonUIData / HexagonUIState]
    DataState -->|StateFlow / collectAsStateWithLifecycle| Screen[HexagonScreen]
    UIDataState -->|StateFlow / collectAsStateWithLifecycle| Screen
    Screen -->|SectionMapper| Render[Section Render DTO]
    Render -->|Passes to| View[HexagonSectionView]
```

### 🧩 The 4 Pillars of Section Architecture

Screens are subdivided into independent **Sections** to prevent monolithic Composable files:

1. **`HexagonSection`**: Structural orchestrator matching state and UI state.
2. **`HexagonSectionView`**: Pure UI Composable receiving immutable render DTOs and emitting actions.
3. **`HexagonSectionMapper`**: Pure mapping logic converting state models into display render objects.
4. **`HexagonSectionRender`**: Typed data transport object (DTO) containing rendered properties.

---

## 🛠️ Tech Stack & Version Catalog

All versions are managed centrally via [`appcoreLibs.versions.toml`](appCore/gradle/appcoreLibs.versions.toml):

| Category | Technology / Library | Version | Description |
| :--- | :--- | :--- | :--- |
| **Language** | `Kotlin` | `2.4.21` | Modern native Kotlin programming |
| **Build System** | `AGP` / `Gradle` | `9.4.1` | Android Gradle Plugin multi-module build |
| **UI Framework** | `Jetpack Compose BOM` | `2026.09.00` | Declarative UI toolkit |
| **Design System** | `Material Design 3` | `1.4.0` | Material 3 components & styling |
| **Adaptive UI** | `androidx.compose.material3.adaptive` | `1.3.0` | Support for foldables and multi-window |
| **Navigation** | `Jetpack Navigation 3` | `1.2.2` | Type-safe screen navigation (`kotlinx.serialization`) |
| **Dependency Injection** | `Koin` | `4.2.2` | Scoped dependency injection |
| **Local Database** | `Room` | `2.8.5` | SQLite object mapping with KSP |
| **Annotation Processing** | `KSP` | `2.3.6` | Kotlin Symbol Processing engine |
| **HTTP Client** | `Retrofit` / `OkHttp` | `3.0.0` / `5.5.1` | REST networking & interceptors |
| **Image Loading** | `Coil 3` | `3.6.3` | Async Compose image rendering |
| **Animations** | `Lottie Compose` | `6.7.1` | Vector animations |
| **Code Quality** | `KtLint` / `Detekt` | `15.0.1` / `2.0.0-alpha.6` | Static analysis & code formatting |
| **Testing** | `JUnit4` / `MockK` | `4.13.2` / `1.14.13` | Unit testing & mock framework |

---

## 🧪 Testing & Code Quality

- **Unit Tests (`app/src/test` & module tests)**: Tests covering Remote Sources, Data Mappers, Repositories, and ViewModels.
- **Instrumentation Tests (`app/src/androidTest`)**: UI integration tests covering forms and navigation ([FormScreenTest.kt](app/src/androidTest/java/br/com/leonardo/hexagonapp/ui/FormScreenTest.kt), [NavigationTest.kt](app/src/androidTest/java/br/com/leonardo/hexagonapp/ui/NavigationTest.kt)).
- **Static Analysis Rules**: Built-in Gradle task hooks running **Detekt** and **KtLint**.

---

## 🚀 Building & Running

### Prerequisites
- **Android Studio** Ladybug (2024.2.1) or higher.
- **JDK**: Java 17 or Java 21.
- **Android SDK**: `compileSdk = 37`, `minSdk = 28`, `targetSdk = 35`.

### Quick Start
1. Clone the repository:
   ```bash
   git clone https://github.com/seu-usuario/HexagonApp.git
   ```
2. Open the project in **Android Studio**.
3. Let **Gradle Sync** complete.
4. Select the `:app` configuration and run on an Android device or emulator (API 28+).

---

<br />

---

# 🇧🇷 HexagonApp — Engenharia Android Avançada & Arquitetura Multi-Módulo

> 🌐 **Language / Idioma:** [ 🇬🇧 [English](#-hexagonapp--advanced-android-engineering--multi-module-architecture) ] | [ 🇧🇷 Português ]

> 🚀 **Um projeto vitrine Android demonstrando arquitetura de nível sênior, escalabilidade multi-módulo e engenharia Android nativa moderna.**

O **HexagonApp** é um projeto laboratório e vitrine técnica de nível de produção desenvolvido **100% em Kotlin**. Ele exemplifica as melhores práticas de **Engenharia de Software Android**: **Clean Architecture**, uma **Estrutura de 7 Módulos Gradle**, **Injeção de Dependências com Koin e Gestão de Escopos**, **UI Declarativa com Jetpack Compose & Material 3**, **Jetpack Navigation 3** e o padrão proprietário **Hexagon MVI** (Unidirectional Data Flow) aliado à **Arquitetura de Seções Modulares**.

---

## 📌 Status do Projeto & Evolução Contínua

> 🛠️ **Em Desenvolvimento Ativo:** Este repositório reflete o aprimoramento arquitetural diário. Funcionalidades, resiliência de rede, persistência local, broadcast receivers de sistema e testes unitários/instrumentados são continuamente aprimorados.

---

## 🌟 Destaques de Arquitetura & Engenharia

- **Stack Nativa 100% Moderna**: Desenvolvido integralmente com **Jetpack Compose**, **Material 3 Design System**, **Navigation 3** (rotas fortemente tipadas com `kotlinx.serialization`) e gerenciamento de estado reativo com **Kotlin Coroutines & Flow**.
- **Arquitetura em 7 Módulos Gradle**: Separação rigorosa de responsabilidades entre 7 subprojetos (`:app`, `:appCore`, `:appCore:data`, `:appCore:domain`, `:appCore:di`, `:appCore:presentation`, `:appCore:platform`), otimizando tempo de compilação, isolamento e reuso de código.
- **Arquitetura Hexagon MVI Proprietária**: Gerenciamento de estado na ViewModel em duas vias reativas distintas: **Estado de Dados de Negócio** (`HexagonData`) e **Estado de Renderização Visual** (`HexagonUIData`), orquestrados por eventos imutáveis `HexagonAction`.
- **Componentização Modular por Seções (Section Pattern)**: Decomposição de telas em 4 papéis desacoplados: `HexagonSection`, `HexagonSectionView`, `HexagonSectionMapper` e `HexagonSectionRender`.
- **Camadas de Rede e Dados Resilientes**: Cliente HTTP `HexagonRetrofit` com invólucro `RemoteSource`, tratamento de exceções HTTP tipadas (`NotFoundException`, `ServerException`, etc.), interceptores customizados do OkHttp e persistência local com **Room 2.8.5** SQLite processado via **KSP 2.3.6**.
- **Integração com Hardware & Sistema Operacional**: Monitoramento nativo do status da bateria via broadcast receivers, canais dinâmicos de notificação do sistema, listeners de conectividade em tempo real e suporte a permissões em runtime no Android 13+ (`POST_NOTIFICATIONS`).
- **Garantia de Qualidade Automatizada**: Padronização e análise estática rigorosa com **Detekt** e **Ktlint**, suportada por suíte de testes unitários (**JUnit4 + MockK**) e testes de UI no Compose (**Compose Test Rule**).

---

## 🏗️ Arquitetura Multi-Módulo do Projeto

O código é dividido em 7 módulos Gradle desacoplados:

```
HexagonApp/
 ├── 📱 app/                      # Ponto de Entrada da Aplicação e Módulos de Feature
 └── 🧩 appCore/                  # Framework Compartilhado e Core de Infraestrutura
      ├── 🌐 data/               # Banco de Dados Room, Cliente Retrofit, Interceptores, Monitores de Rede e Fontes de Dados
      ├── 🎯 domain/             # Entidades Puras de Domínio, Contratos de Repositórios e UseCases
      ├── 💉 di/                 # Escopos do Koin e Resolução Dinâmica de Módulos de DI
      ├── 🎨 presentation/       # Base ViewModel Hexagon MVI, Arquitetura de Seções, Tema & Navigation 3
      └── ⚡ platform/           # Integrações de Sistema Android (Receiver de Bateria, Notificações, Permissões)
```

### 🔍 Análise Detalhada dos Módulos

#### `📱 :app` (Camada de Aplicação & Features)
- **Features**:
  - `actives`: Listagem reativa, filtragem e remoção de perfis ativos.
  - `inactives`: Gerenciamento e restauração de perfis inativos.
  - `form`: Formulário completo de criação/edição de perfil com foto de perfil, DatePicker, formatação/validação de CPF e diálogos de confirmação.
  - `devProfile`: Integração remota com a API REST do GitHub para busca de desenvolvedores e repositórios com shimmers customizados, telas de erro e bottom sheet de compartilhamento.
  - `main`: Container raiz que orquestra o estado global do Tema Escuro/Claro, banner de conectividade, indicador de bateria e navegação por barra inferior.
- **Ponto de Entrada**: [HexagonAppApplication.kt](app/src/main/java/br/com/leonardo/hexagonapp/HexagonAppApplication.kt) e [MainActivity.kt](app/src/main/java/br/com/leonardo/hexagonapp/ui/screens/main/presentation/MainActivity.kt).

#### `🎯 :appCore:domain` (Camada de Domínio)
- **Entidades Puras**: `PersonalProfile`, `Settings`.
- **Contratos**: `PersonalProfileRepository`, `SettingsRepository`, `AndroidNotificationsPermissionChecker`.
- **Casos de Uso**: `GetActivesProfilesUseCase`, `InsertProfileUseCase`, `BatteryMonitorUseCase`, `NotificationUseCase`, `CheckNotificationPermissionUseCase`, `DeleteProfileUseCase`, `UpdateProfileUseCase`, `SearchSettingsUseCase`, `UpdateSettingsUseCase`.

#### `🌐 :appCore:data` (Camada de Dados)
- **Banco de Dados Local (Room + KSP)**: `AppDatabase`, DAOs (`PersonalProfileDao`, `SettingsDAO`), entidades do Room (`PersonalProfileEntity`, `SettingsEntity`), `PersonalProfileLocalSource`, `SettingsLocalSource` e implementações dos Repositórios.
- **Comunicação Remota**: `HexagonRetrofit`, invólucro `RemoteSource`, interceptores do OkHttp (`LoggingInterceptor`, `ErrorInterceptor`, `NetworkStatusInterceptor`) e hierarquia de exceções de rede tipadas.
- **Monitor de Rede**: Acompanhamento do status de conectividade em tempo real via `NetworkMonitor` e `ConnectivityManager`.

#### `💉 :appCore:di` (Framework de Injeção de Dependência)
- Contrato abstrato de módulos Koin (`HexagonLibrary`) e funções utilitárias de ciclo de vida (`loadLibrary`, `unloadLibrary`) para carregamento de módulos por tela.

#### `🎨 :appCore:presentation` (Infraestrutura de Apresentação & UI Base)
- **Base Hexagon MVI**: `HexagonViewModel`, `HexagonData`, `HexagonState`, `HexagonUIData`, `HexagonUIState`, `HexagonAction`.
- **Arquitetura por Seções**: Componentes do framework (`HexagonSection`, `HexagonSectionView`, `HexagonSectionMapper`, `HexagonSectionRender`) para construção modular de telas.
- **Motor Navigation 3**: `HexagonScreenInnerNavigator`, `ScreenNavigator`, `HexagonAppNavHost` e rotas serializadas.
- **Tema & Scaffolds**: Tema Material 3 (`HexagonAppTheme`), configuração nativa de Splash Screen, layouts base e estrutura genérica de composables.

#### `⚡ :appCore:platform` (Camada de Plataforma & Sistema OS)
- **Bateria**: `BatteryStatusBroadcastReceiver`, `BatteryMonitorUseCaseImpl`.
- **Notificações**: `CreateNotificationChannel`, `NotificationUseCaseImpl`.
- **Permissões**: `AndroidNotificationsPermissionCheckerImpl`, `CheckNotificationPermissionUseCaseImpl`.

---

## 🏛️ Arquitetura de Apresentação (Hexagon MVI & Section Pattern)

A camada de apresentação segue estritamente o padrão de **Fluxo de Dados Unidirecional (UDF)**:

```mermaid
graph TD
    UserAction[Evento do Usuário / Ação de UI] -->|emite HexagonAction| VM[HexagonViewModel]
    VM -->|Processamento de Negócio| DataState[HexagonData / HexagonState]
    VM -->|Lógica de Renderização| UIDataState[HexagonUIData / HexagonUIState]
    DataState -->|StateFlow / collectAsStateWithLifecycle| Screen[HexagonScreen]
    UIDataState -->|StateFlow / collectAsStateWithLifecycle| Screen
    Screen -->|SectionMapper| Render[Objeto de Renderização Render]
    Render -->|Passa para| View[HexagonSectionView]
```

### 🧩 Os 4 Pilares da Arquitetura por Seções

As telas são subdivididas em **Seções** independentes para evitar arquivos Composables monolíticos:

1. **`HexagonSection`**: Orquestrador estrutural que conecta o estado de dados e o estado visual da UI.
2. **`HexagonSectionView`**: Componente Composable puro que recebe o DTO de renderização imutável e dispara ações.
3. **`HexagonSectionMapper`**: Lógica pura de mapeamento que converte modelos de estado em objetos visuais.
4. **`HexagonSectionRender`**: Objeto de transporte de dados (DTO) contendo as propriedades prontas para exibição.

---

## 🛠️ Stack Tecnológica & Versões

Todas as versões são gerenciadas centralmente no arquivo [`appcoreLibs.versions.toml`](appCore/gradle/appcoreLibs.versions.toml):

| Categoria | Tecnologia / Library | Versão | Descrição |
| :--- | :--- | :--- | :--- |
| **Linguagem** | `Kotlin` | `2.4.21` | Linguagem base do desenvolvimento nativo |
| **Build System** | `AGP` / `Gradle` | `9.4.1` | Plugin Gradle para compilação multi-módulo |
| **UI Framework** | `Jetpack Compose BOM` | `2026.09.00` | Toolkit declarativo de interface de usuário |
| **Design System** | `Material Design 3` | `1.4.0` | Componentes e estilos Material 3 |
| **UI Adaptativa** | `androidx.compose.material3.adaptive` | `1.3.0` | Suporte a dispositivos dobráveis e telas divididas |
| **Navegação** | `Jetpack Navigation 3` | `1.2.2` | Navegação fortemente tipada (`kotlinx.serialization`) |
| **Injeção de Dependência** | `Koin` | `4.2.2` | Injeção de dependências com gestão de escopo |
| **Banco de Dados Local** | `Room` | `2.8.5` | Mapeamento SQLite com KSP |
| **Processador de Anotação**| `KSP` | `2.3.6` | Motor de processamento Kotlin Symbol Processing |
| **Cliente HTTP** | `Retrofit` / `OkHttp` | `3.0.0` / `5.5.1` | Comunicação REST & interceptores |
| **Carregamento de Imagem** | `Coil 3` | `3.6.3` | Renderização assíncrona de imagem no Compose |
| **Animações** | `Lottie Compose` | `6.7.1` | Animações vetoriais |
| **Qualidade de Código** | `KtLint` / `Detekt` | `15.0.1` / `2.0.0-alpha.6` | Análise estática e formatação de código |
| **Testes** | `JUnit4` / `MockK` | `4.13.2` / `1.14.13` | Framework de testes unitários e mocks |

---

## 🧪 Testes & Análise Estática

- **Testes Unitários (`app/src/test` e nos módulos)**: Cobertura de Remote Sources, Mappers, Repositories e ViewModels.
- **Testes de Instrumentação (`app/src/androidTest`)**: Testes de UI integrados para formulários e fluxo de navegação ([FormScreenTest.kt](app/src/androidTest/java/br/com/leonardo/hexagonapp/ui/FormScreenTest.kt), [NavigationTest.kt](app/src/androidTest/java/br/com/leonardo/hexagonapp/ui/NavigationTest.kt)).
- **Regras de Análise Estática**: Configuração integrada em scripts Gradle executando **Detekt** e **KtLint**.

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
- **Android Studio** Ladybug (2024.2.1) ou superior.
- **JDK**: Java 17 ou Java 21.
- **SDK Android**: `compileSdk = 37`, `minSdk = 28`, `targetSdk = 35`.

### Passo a Passo
1. Clone o repositório:
   ```bash
   git clone https://github.com/seu-usuario/HexagonApp.git
   ```
2. Abra o projeto no **Android Studio**.
3. Aguarde o término do **Gradle Sync**.
4. Selecione a configuração `:app` e execute em um dispositivo ou emulador (API 28+).

---

## 📄 Licença e Considerações

Projeto desenvolvido com fins de estudo, aprimoramento técnico de nível sênior e demonstração de engenharia Android nativa.
