package be.vinci.future;

import be.vinci.future.domain.CompleteUserProfile;
import be.vinci.future.service.UserBasicInfoService;
import be.vinci.future.service.UserPreferencesService;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * Exercice Agrégateur de Profils Utilisateur
 * <p>
 * Cette classe démontre l'agrégation de données asynchrones en utilisant CompletableFuture.
 * Vous devez implémenter les deux méthodes marquées avec TODO.
 */
public class UserProfileAggregator {

    private final UserBasicInfoService basicInfoService;
    private final UserPreferencesService preferencesService;

    public UserProfileAggregator(UserBasicInfoService basicInfoService, UserPreferencesService preferencesService) {
        this.basicInfoService = basicInfoService;
        this.preferencesService = preferencesService;
    }

    // ========== MÉTHODES À IMPLÉMENTER ==========

    /**
     * TODO: Implémenter cette méthode
     * <p>
     * Récupérer le profil utilisateur complet en appelant les deux services en parallèle.
     * Combiner les résultats dans un objet CompleteUserProfile.
     * <p>
     * Exigences :
     * - Tous les appels aux services doivent s'exécuter en parallèle
     * - Retourner CompletableFuture<CompleteUserProfile>
     * - Aucun appel bloquant (.get() ou .join())
     * <p>
     * Indices :
     * - Utiliser thenCombine() pour combiner les deux futures
     *
     * @param userId the user identifier
     * @return a CompletableFuture containing the complete user profile
     */
    public CompletableFuture<CompleteUserProfile> fetchCompleteProfile(String userId) {
        // TODO: Implémenter cette méthode
        throw new UnsupportedOperationException("Pas encore implémenté");
    }

    /**
     * TODO: Implémenter cette méthode
     * <p>
     * Récupérer les profils complets pour plusieurs utilisateurs de manière efficace.
     * <p>
     * Exigences :
     * - Traiter tous les utilisateurs en parallèle
     * - Retourner une List<CompleteUserProfile>
     * - Utiliser .join() pour attendre les résultats de toutes les futures avant de retourner la liste
     * <p>
     * Indices :
     * - Utiliser les streams pour créer des futures pour chaque userId
     * - Utiliser fetchCompleteProfile() pour chaque userId
     * - CompletableFuture.allOf() combine toutes les futures en une seule
     * - Utiliser .join() sur cette future combinée pour attendre que toutes se terminent
     * - Puis extraire les résultats de chaque future avec .join()
     *
     * @param userIds the list of user identifiers
     * @return a list of complete user profiles
     */
    public List<CompleteUserProfile> fetchMultipleProfiles(List<String> userIds) {
        // TODO: Implémenter cette méthode
        throw new UnsupportedOperationException("Pas encore implémenté");
    }

    // ========== MÉTHODE MAIN POUR LES TESTS ==========

    public static void main(String[] args) {

        UserProfileAggregator aggregator = new UserProfileAggregator(
                new UserBasicInfoService(),
                new UserPreferencesService()
        );

        System.out.println("=== Test 1: Récupération d'un Profil Unique ===");
        try {
            CompletableFuture<CompleteUserProfile> future = aggregator.fetchCompleteProfile("user123");
            CompleteUserProfile profile = future.get(2, TimeUnit.SECONDS);
            System.out.println(profile);
        } catch (Exception e) {
            System.out.println("Test 1 échoué");
            e.printStackTrace(System.out);
        }

        System.out.println("\n=== Test 2: Récupération de Plusieurs Profils ===");
        try {
            List<String> userIds = List.of("alice", "bob", "charlie");
            List<CompleteUserProfile> profiles = aggregator.fetchMultipleProfiles(userIds);
            System.out.println("Récupéré " + profiles.size() + " profils :");
            profiles.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("Test 2 échoué : " + e.getMessage());
            e.printStackTrace(System.out);
        }

        System.out.println("\n=== Tous les tests sont terminés ===");
    }
}
