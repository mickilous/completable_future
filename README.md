# Exercice : Agrégateur de Profils Utilisateur

## Contexte
Vous développez un service de profil utilisateur qui doit récupérer des données depuis plusieurs services backend et les combiner en un profil utilisateur complet. Chaque service a des temps de réponse différents.

Votre tâche est d'implémenter une solution asynchrone efficace en utilisant **CompletableFuture** pour :
1. Récupérer les données depuis plusieurs services en parallèle
2. Combiner les résultats en un profil unifié

## Architecture

### Modèle de Données

Le profil utilisateur complet est représenté par la classe **`CompleteUserProfile`** qui agrège:
- **`BasicInfo`** - informations de base (nom, email)
- **`Preferences`** - préférences (thème, langue)

Cette classe combine les données provenant de différents services pour créer une vue unifiée du profil utilisateur.

### Services Disponibles

Deux services simulés sont fournis (déjà implémentés dans des classes dédiées) :

1. **UserBasicInfoService** - Retourne les informations de base de l'utilisateur (nom, email)
   - Méthode: `fetchBasicInfo(String userId)` → `CompletableFuture<BasicInfo>`
   - Temps de réponse moyen : 200ms

2. **UserPreferencesService** - Retourne les préférences utilisateur (thème, langue)
   - Méthode: `fetchPreferences(String userId)` → `CompletableFuture<Preferences>`
   - Temps de réponse moyen : 150ms

💡 **L'enjeu**: Ces deux services s'exécutent en parallèle, ce qui permet d'obtenir le profil complet en ~200ms au lieu de ~350ms si on les appelait séquentiellement.

## Exigences

Implémentez les méthodes suivantes dans `UserProfileAggregator.java` :

### 1. `fetchCompleteProfile(String userId)`
Récupérer les données des deux services en parallèle et les combiner dans un objet `CompleteUserProfile`.

**Contraintes :**
- Tous les appels aux services doivent s'exécuter en parallèle (pas séquentiellement)
- La méthode doit retourner un `CompletableFuture<CompleteUserProfile>`
- Aucun appel bloquant autorisé (ne pas utiliser `.get()` ou `.join()` dans cette méthode)

### 2. `fetchMultipleProfiles(List<String> userIds)`
Récupérer les profils complets pour plusieurs utilisateurs de manière efficace.

**Contraintes :**
- Traiter tous les utilisateurs en parallèle
- Retourner une `List<CompleteUserProfile>`
- Utiliser `.join()` pour attendre les résultats de toutes les futures avant de retourner la liste

## Comportement Attendu

### Exemple de Sortie
```
=== Test 1: Récupération d'un Profil Unique ===

Profil Complet pour user123:
  Info de base : Utilisateur user123 (user123@example.com)
  Préférences : Thème=light, Langue=de

=== Test 2: Récupération de Plusieurs Profils ===
Récupéré 3 profils :

Profil Complet pour alice:
  Info de base : Utilisateur alice (alice@example.com)
  Préférences : Thème=auto, Langue=es

Profil Complet pour bob:
  Info de base : Utilisateur bob (bob@example.com)
  Préférences : Thème=dark, Langue=de

Profil Complet pour charlie:
  Info de base : Utilisateur charlie (charlie@example.com)
  Préférences : Thème=dark, Langue=en
```

## Validation

Exécuter le main de la classe `UserProfileAggregator` pour valider votre implémentation.

La méthode `main` inclut plusieurs scénarios de test pour vérifier votre implémentation.

## Estimation de Temps
40 minutes pour un étudiant compétent familier avec les bases de CompletableFuture.
