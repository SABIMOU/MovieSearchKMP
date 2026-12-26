# Movie Search KMP

Application de recherche de films en **Kotlin Multiplatform** et **Compose Multiplatform**, pour Android et iOS. Elle interroge l'API [OMDb](https://www.omdbapi.com/), affiche les résultats et le détail de chaque film.

Projet réalisé pour un test technique, avec une contrainte : aucune librairie externe pour le HTTP et le JSON.

## Architecture

```
composeApp/src/
├── commonMain/          # interface, logique et données partagées
│   ├── data/            # OmdbApi, analyseur JSON, encodage d'URL, repository
│   ├── domain/          # modèles et cas d'usage
│   ├── presentation/    # écrans et ViewModels (StateFlow)
│   └── di/              # injection de dépendances manuelle
├── androidMain/         # HttpURLConnection, images avec Coil
├── iosMain/             # NSURLSession, images décodées avec Skia
└── commonTest/          # tests
androidApp/              # application Android
iosApp/                  # application iOS (SwiftUI)
```

Les dépendances vont dans un seul sens : présentation, domaine, données. Le réseau et l'affichage des images sont les seules parties propres à chaque plateforme (`expect` / `actual`).

## Clé OMDb

La clé n'est pas dans le dépôt. [Demandez-en une gratuite](https://www.omdbapi.com/apikey.aspx), puis ajoutez-la dans `local.properties` à la racine :

```properties
omdb.api.key=votre_cle
```

La variable d'environnement `OMDB_API_KEY` fonctionne aussi. Sans clé, l'application se lance et affiche un message d'erreur à la recherche.

## Lancer

**Android** (JDK 17 ou plus récent) :

```bash
./gradlew :androidApp:installDebug
```

**iOS** (macOS, Xcode et [XcodeGen](https://github.com/yonaskolb/XcodeGen)) :

```bash
cd iosApp
xcodegen generate
open iosApp.xcodeproj   # renseigner OMDB_API_KEY dans les Build Settings
```

## Tests

```bash
./gradlew :composeApp:testDebugUnitTest
```

Ils couvrent l'analyseur JSON, l'appel à l'API (encodage, erreurs, clé absente), les cas d'usage et les ViewModels.

## Pistes d'évolution

- Pagination des résultats
- Cache local
- Favoris
