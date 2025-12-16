package be.vinci.future;

import be.vinci.future.domain.BasicInfo;
import be.vinci.future.domain.CompleteUserProfile;
import be.vinci.future.domain.Preferences;
import be.vinci.future.service.UserBasicInfoService;
import be.vinci.future.service.UserPreferencesService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
        CompletableFuture<BasicInfo> info = basicInfoService.fetchBasicInfo(userId);
        CompletableFuture<Preferences> preferences = preferencesService.fetchPreferences(userId);
        return info.thenCombine(preferences, (basicInfo, prefs) ->
                new CompleteUserProfile(userId, basicInfo, prefs)
        );
    }

    /**
     * TODO: Implémenter cette méthode
     * <p>
     * Récupérer les profils complets pour plusieurs utilisateurs en parallèle.
     * <p>
     * Exigences :
     * - Traiter tous les utilisateurs de manière concurrente
     * - Retourner une List<CompleteUserProfile>
     * <p>
     * Indices :
     * - Utiliser les streams pour créer des futures pour chaque userId
     * - Utiliser fetchCompleteProfile() pour chaque userId
     * - CompletableFuture.allOf() attend que tous les futures se terminent
     * - Utiliser .join() pour attendre les résultats et retourner la liste finale
     *
     * @param userIds the list of user identifiers
     * @return a list of complete user profiles
     */
    public List<CompleteUserProfile> fetchMultipleProfiles(List<String> userIds) {
        // TODO: Implémenter cette méthode
        // 1) Solution courte (++)
//        return userIds.stream()
//                .map(this::fetchCompleteProfile)
//                .map(CompletableFuture::join)
//                .toList();

        // 2) Solution avec CompletableFuture.allOf(f2) (--)
        // Plus complexe que la solution courte mais
        // On utilise CompletableFuture.allOf()
//        var f1 = userIds.stream().map(this::fetchCompleteProfile);
//        CompletableFuture<CompleteUserProfile>[] f2 = f1.toArray(CompletableFuture[]::new);
//        CompletableFuture.allOf(f2).join();
//        return Stream.of(f2).map(CompletableFuture::join).toList();

        // 3) Solution sans Streams (+)
        // Plus long mais hyper comprehensible
//        CompletableFuture<CompleteUserProfile>[] f1 = new CompletableFuture[userIds.size()];
//        for (int i = 0; i < userIds.size(); i++) {
//            f1[i] = fetchCompleteProfile(userIds.get(i));
//        }
//        CompletableFuture.allOf(f1).join();
//
//        List<CompleteUserProfile> profiles = new ArrayList<>();
//        for (CompletableFuture<CompleteUserProfile> future : f1) {
//            profiles.add(future.join());
//        }
//        return profiles;

        // Créer une future pour chaque utilisateur
        List<CompletableFuture<CompleteUserProfile>> futures = userIds.stream()
                .map(this::fetchCompleteProfile)
                .collect(Collectors.toList());

        // Attendre que toutes les futures se terminent
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        // Collecter les résultats
        return futures.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList());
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
            System.out.println("Test 1 échoué : " + e.getMessage());
        }

        System.out.println("\n=== Test 2: Récupération de Plusieurs Profils ===");
        try {
            List<String> userIds = List.of("alice", "bob", "charlie");
            List<CompleteUserProfile> profiles = aggregator.fetchMultipleProfiles(userIds);
            System.out.println("Récupéré " + profiles.size() + " profils :");
            profiles.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("Test 2 échoué : " + e.getMessage());
        }

        System.out.println("\n=== Tous les tests sont terminés ===");
    }
}
