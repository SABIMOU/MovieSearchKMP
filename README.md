# 🎬 Movie Search KMP

Application de recherche de films développée en Kotlin Multiplatform (KMP) avec Compose Multiplatform pour iOS.

## 📋 Description

Cette application permet de :
- Rechercher des films via l'API OMDb
- Afficher une liste de résultats avec poster, titre et année
- Consulter les détails d'un film (titre, image, description, réalisateur, rating)

## 🏗️ Architecture

Le projet suit une **Clean Architecture** avec le pattern **MVVM** :

\\\
📦 MovieSearchKMP
├── 📂 data/                    # Couche Data
│   ├── remote/
│   │   ├── dto/               # Data Transfer Objects
│   │   ├── api/               # API Client
│   │   ├── NetworkClient.kt   # HTTP Client manuel
│   │   └── JsonParser.kt      # Parser JSON manuel
│   └── repository/            # Implémentation des repositories
├── 📂 domain/                  # Couche Domain (Business Logic)
│   ├── model/                 # Entités métier
│   └── usecase/               # Cas d'usage
├── 📂 presentation/            # Couche Presentation (MVVM)
│   ├── search/                # Écran de recherche
│   │   ├── SearchViewModel
│   │   ├── SearchState
│   │   └── SearchScreen
│   └── detail/                # Écran de détail
│       ├── DetailViewModel
│       ├── DetailState
│       └── DetailScreen
└── 📂 di/                      # Injection de dépendances manuelle
\\\

## 🎯 Principes appliqués

### ✅ Clean Architecture
- **Séparation des responsabilités** : Data / Domain / Presentation
- **Dépendances unidirectionnelles** : Presentation → Domain → Data
- **Indépendance du framework** : La logique métier est isolée

### ✅ MVVM (Model-View-ViewModel)
- **State management** avec StateFlow
- **Unidirectional Data Flow**
- **ViewModels** testables et sans référence à l'UI

### ✅ Single Responsibility Principle
- Chaque classe a **une seule responsabilité**
- Use Cases dédiés pour chaque action métier
- Repository pattern pour l'abstraction des données

### ✅ Dependency Injection
- **DI manuelle** via AppModule (Service Locator pattern)
- Pas de librairie externe
- Facilite les tests avec injection de mocks

## 🧪 Tests Unitaires

Le projet inclut une **couverture de tests** complète :

- ✅ **Use Cases** : Tests de la logique métier
- ✅ **ViewModels** : Tests des états et actions
- ✅ **Repository** : Tests avec FakeRepository

### Lancer les tests

\\\powershell
.\gradlew.bat allTests
\\\

## 🛠️ Technologies utilisées

- **Kotlin Multiplatform** : Code partagé 100%
- **Compose Multiplatform** : UI déclarative
- **Coroutines** : Programmation asynchrone
- **StateFlow** : Gestion d'état réactive
- **kotlin.test** : Framework de tests

### ⚠️ Contraintes respectées

✅ **Aucune librairie externe** (NetworkClient et JsonParser manuels)  
✅ **Compatibilité iOS 12+**  
✅ **KMP 100%**  
✅ **Architecture modulaire et évolutive**

## 🚀 Installation et lancement

### Prérequis

- JDK 17+
- Xcode (pour iOS)
- Kotlin 1.9.20+

### Build du projet

\\\powershell
# Clone du repository
git clone <repository-url>
cd MovieSearchKMP

# Build
.\gradlew.bat build

# Lancer les tests
.\gradlew.bat allTests
\\\

### Lancer sur iOS

\\\ash
cd iosApp
open iosApp.xcodeproj
# Puis Run dans Xcode
\\\

## 📝 API Utilisée

**OMDb API** : http://www.omdbapi.com/

### Endpoints

- **Recherche** : \https://www.omdbapi.com/?s={title}&apikey={apikey}\
- **Détail** : \https://www.omdbapi.com/?i={imdbID}&apikey={apikey}\

### API Key

\c07f088\ (configurée dans \OmdbApi.kt\)

## 📂 Structure des commits

Le projet suit une **convention de commits sémantiques** :

\\\
feat: initial project setup with KMP and Compose configuration
feat: add domain models and DTOs for movie data
feat: add manual HTTP client and JSON parser without external libraries
feat: add API client and repository layer with data mapping
feat: add use cases for search and movie detail
feat: add manual dependency injection container
feat: add MVVM presentation layer with ViewModels and States
feat: add comprehensive unit tests for use cases and viewmodels
feat: add search and detail screens with Compose UI
feat: add navigation, main app entry point and iOS integration
docs: add comprehensive README with architecture documentation
\\\

## 🎨 Fonctionnalités

### Écran de recherche
- Champ de saisie avec validation
- Liste des résultats (poster, titre, année)
- États : Loading, Error, Empty, Success
- Navigation vers le détail au clic

### Écran de détail
- Affichage complet des informations
- Bouton retour
- Gestion des erreurs

## 🔮 Évolutions possibles

- 🖼️ Chargement réel des images (AsyncImage)
- 💾 Cache local des résultats
- 🔍 Filtres avancés (genre, année)
- ⭐ Favoris
- 🌐 Support Android
- 🎨 Thème sombre/clair

## 👨‍💻 Développement

### Bonnes pratiques implémentées

- ✅ Code documenté (KDoc)
- ✅ Nommage explicite
- ✅ Immutabilité des states
- ✅ Gestion des erreurs robuste
- ✅ Architecture testable
- ✅ Séparation des préoccupations

## 📄 Licence

Projet réalisé dans le cadre du test technique Skyted.

---

**Développé avec ❤️ en Kotlin Multiplatform**
