package be.vinci.future.service;

import be.vinci.future.domain.BasicInfo;

import java.util.concurrent.CompletableFuture;

import static be.vinci.future.service.SimulationUtil.simulateDelay;

/**
 * Service simulé pour récupérer les informations de base d'un utilisateur.
 * Temps de réponse : ~200ms
 */
public class UserBasicInfoService {

    /**
     * Récupère les informations de base de l'utilisateur de manière asynchrone.
     *
     * @param userId l'identifiant de l'utilisateur
     * @return un CompletableFuture contenant les informations de base
     */
    public CompletableFuture<BasicInfo> fetchBasicInfo(String userId) {
        return CompletableFuture.supplyAsync(() -> {
            simulateDelay(200);
            return new BasicInfo("Utilisateur " + userId, userId + "@example.com");
        });
    }
}
