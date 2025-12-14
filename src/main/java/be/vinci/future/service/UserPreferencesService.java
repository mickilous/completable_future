package be.vinci.future.service;

import be.vinci.future.domain.Preferences;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

import static be.vinci.future.service.SimulationUtil.simulateDelay;

/**
 * Service simulé pour récupérer les préférences d'un utilisateur.
 * Temps de réponse : ~150ms
 */
public class UserPreferencesService {
    private final Random random = new Random();

    /**
     * Récupère les préférences de l'utilisateur de manière asynchrone.
     *
     * @param userId l'identifiant de l'utilisateur
     * @return un CompletableFuture contenant les préférences
     */
    public CompletableFuture<Preferences> fetchPreferences(String userId) {
        return CompletableFuture.supplyAsync(() -> {
            simulateDelay(150);
            String[] themes = {"light", "dark", "auto"};
            String[] languages = {"fr", "en", "de", "es"};
            return new Preferences(
                themes[random.nextInt(themes.length)],
                languages[random.nextInt(languages.length)]
            );
        });
    }
}
