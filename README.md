markdown# 🎬 Movie Search KMP

Application de recherche de films développée en **Kotlin Multiplatform (KMP)** avec **Compose Multiplatform**, permettant de rechercher des films via l'API OMDb et d'afficher leurs détails complets.

> 📱 **Compatible iOS & Android** | ✨ **100% Kotlin Multiplatform** | 🏗️ **Clean Architecture MVVM**

---

## 📋 Description

Cette application permet de :
- 🔍 Rechercher des films via l'API OMDb
- 📋 Afficher une liste de résultats avec poster, titre et année
- 📖 Consulter les détails complets d'un film (titre, image, description, réalisateur, rating IMDb)
- 🎨 Navigation fluide entre les écrans

---

## 🏗️ Architecture

Le projet suit une **Clean Architecture** avec le pattern **MVVM** :
```
📦 MovieSearchKMP
├── 📂 data/                    # Couche Data
│   ├── remote/
│   │   ├── dto/               # Data Transfer Objects
│   │   ├── api/               # API Client
│   │   ├── NetworkClient.kt   # HTTP Client manuel (HttpURLConnection)
│   │   └── JsonParser.kt      # Parser JSON manuel (Regex)
│   └── repository/            # Implémentation des repositories
│       ├── MovieRepository.kt
│       └── MovieRepositoryImpl.kt
├── 📂 domain/                  # Couche Domain (Business Logic)
│   ├── model/                 # Entités métier
│   │   ├── Movie.kt
│   │   └── MovieDetail.kt
│   └── usecase/               # Cas d'usage
│       ├── SearchMoviesUseCase.kt
│       └── GetMovieDetailUseCase.kt
├── 📂 presentation/            # Couche Presentation (MVVM)
│   ├── search/                # Écran de recherche
│   │   ├── SearchViewModel.kt
│   │   ├── SearchState.kt
│   │   └── SearchScreen.kt
│   └── detail/                # Écran de détail
│       ├── DetailViewModel.kt
│       ├── DetailState.kt
│       └── DetailScreen.kt
└── 📂 di/                      # Injection de dépendances manuelle
    └── AppModule.kt            # Service Locator
```

---

## 🎯 Principes Appliqués

### ✅ Clean Architecture
- **Séparation des responsabilités** : Data / Domain / Presentation
- **Dépendances unidirectionnelles** : Presentation → Domain → Data
- **Indépendance du framework** : La logique métier est totalement isolée

### ✅ MVVM (Model-View-ViewModel)
- **State management** avec Kotlin StateFlow
- **Unidirectional Data Flow** (flux de données unidirectionnel)
- **ViewModels** testables et sans référence à l'UI

### ✅ Single Responsibility Principle (SRP)
- Chaque classe a **une seule responsabilité**
- Use Cases dédiés pour chaque action métier
- Repository pattern pour l'abstraction des données

### ✅ Dependency Injection
- **DI manuelle** via AppModule (Service Locator pattern)
- Pas de librairie externe (respect de la contrainte)
- Facilite les tests avec injection de mocks

---

## 🧪 Tests Unitaires

Le projet inclut une **couverture de tests** pour garantir la qualité du code :

- ✅ **Use Cases** : Tests de la logique métier avec validation des règles
- ✅ **ViewModels** : Tests des états et actions
- ✅ **Repository** : Tests avec FakeRepository (mocks)

### Lancer les tests
```bash
./gradlew allTests
```

**Exemples de tests :**
- Validation de la recherche (minimum 3 caractères)
- Gestion des erreurs réseau
- Mapping DTO → Domain Model

---

## 🛠️ Technologies Utilisées

| Technologie | Usage |
|------------|-------|
| **Kotlin Multiplatform** | Code partagé 100% (commonMain) |
| **Compose Multiplatform** | UI déclarative cross-platform |
| **Coroutines** | Programmation asynchrone |
| **StateFlow** | Gestion d'état réactive |
| **kotlin.test** | Framework de tests unitaires |
| **Coil** | Chargement d'images (Android uniquement) |

### ⚠️ Contraintes Respectées

- ✅ **Aucune librairie externe pour HTTP/JSON** (NetworkClient et JsonParser manuels)
- ✅ **Compatibilité iOS 12+**
- ✅ **KMP 100%** (code partagé dans commonMain)
- ✅ **Architecture modulaire et évolutive**
- ✅ **Tests unitaires inclus**

---

## 🚀 Installation et Lancement

### Prérequis

- **JDK 17+**
- **Android Studio** (dernière version)
- **Xcode** (pour iOS, sur macOS uniquement)
- **Gradle 8.4+**

### Build du Projet
```bash
# Cloner le repository
git clone https://github.com/VOTRE_USERNAME/MovieSearchKMP.git
cd MovieSearchKMP

# Build complet
./gradlew build

# Lancer les tests
./gradlew allTests
```

### Lancer sur Android

**Option 1 : Via Android Studio**
1. Ouvrir le projet dans Android Studio
2. Sélectionner `androidApp` dans la configuration
3. Cliquer sur Run ▶️

**Option 2 : Via ligne de commande**
```bash
./gradlew :androidApp:installDebug
```

### Lancer sur iOS (macOS uniquement)
```bash
cd iosApp
open iosApp.xcodeproj
# Puis Run dans Xcode (Cmd + R)
```

---

## 📝 API Utilisée

**OMDb API** : [http://www.omdbapi.com/](http://www.omdbapi.com/)

### Endpoints

| Endpoint | Description | Exemple |
|----------|-------------|---------|
| **Recherche** | `/?s={title}&apikey={key}` | `/?s=Batman&apikey=fc07f088` |
| **Détail** | `/?i={imdbID}&apikey={key}` | `/?i=tt0944947&apikey=fc07f088` |

**API Key** : `fc07f088` (configurée dans `OmdbApi.kt`)

---

## 📂 Historique Git

Le projet suit une **convention de commits sémantiques** :
```
✨ feat: initial project setup with KMP and Compose configuration
✨ feat: add domain models and DTOs for movie data
✨ feat: add manual HTTP client and JSON parser without external libraries
✨ feat: add API client and repository layer with data mapping
✨ feat: add use cases for search and movie detail
✨ feat: add manual dependency injection container
✨ feat: add MVVM presentation layer with ViewModels and States
🧪 feat: add comprehensive unit tests for use cases and viewmodels
🎨 feat: add search and detail screens with Compose UI
🔀 feat: add navigation, main app entry point and iOS integration
🤖 feat: add Android support with fully functional application
🖼️ feat: add image loading with Coil for Android
📝 docs: add comprehensive README with architecture documentation
```

---

## 🎨 Fonctionnalités

### 📱 Écran de Recherche
- ✅ Champ de saisie avec validation (minimum 3 caractères)
- ✅ Liste des résultats avec poster, titre et année
- ✅ États : Loading, Error, Empty, Success
- ✅ Navigation vers le détail au clic
- ✅ Design Material 3

### 📖 Écran de Détail
- ✅ Affichage complet des informations du film
- ✅ Poster en haute résolution
- ✅ Titre, année, réalisateur
- ✅ Rating IMDb
- ✅ Description complète du film
- ✅ Bouton retour fonctionnel
- ✅ Gestion des erreurs

---

## 🔮 Évolutions Possibles

- 🌐 Support Web avec Compose for Web
- 💾 Cache local avec SQLDelight
- 🔍 Filtres avancés (genre, année, acteurs)
- ⭐ Système de favoris persistant
- 🎨 Thème sombre/clair
- 🌍 Internationalisation (i18n)
- 📊 Pagination des résultats
- 🔔 Notifications pour nouveaux films

---

## 👨‍💻 Bonnes Pratiques Implémentées

- ✅ **Code documenté** (KDoc sur toutes les classes publiques)
- ✅ **Nommage explicite** et cohérent
- ✅ **Immutabilité des states** (data classes)
- ✅ **Gestion des erreurs robuste** (Result type)
- ✅ **Architecture testable** (interfaces et DI)
- ✅ **Séparation des préoccupations** (SoC)
- ✅ **Code review ready** (commits atomiques)

---

## 📊 Statistiques du Projet

- 📝 **30+ fichiers** Kotlin
- 🏗️ **3 couches** architecturales (Data/Domain/Presentation)
- 🧪 **Tests** unitaires inclus
- 💉 **0 librairie externe** pour HTTP/JSON
- 🎯 **100% KMP** (code partagé)
- ✨ **2 plateformes** supportées (iOS + Android)

---

## 📄 Licence

Projet réalisé dans le cadre du **test technique Skyted**.

---

## 🙏 Remerciements

Merci pour l'opportunité de réaliser ce test technique. J'ai pris beaucoup de plaisir à développer cette application en respectant les bonnes pratiques du développement mobile moderne.

---

**Développé avec ❤️ en Kotlin Multiplatform**

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.20-blue.svg)](https://kotlinlang.org)
[![Compose](https://img.shields.io/badge/Compose-1.5.10-green.svg)](https://www.jetbrains.com/lp/compose-multiplatform/)
[![License](https://img.shields.io/badge/License-Test_Technique-orange.svg)](LICENSE)
