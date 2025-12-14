package be.vinci.future.domain;

/**
 * Profil utilisateur complet regroupant toutes les informations.
 */
public class CompleteUserProfile {
    private final String userId;
    private final BasicInfo basicInfo;
    private final Preferences preferences;

    public CompleteUserProfile(String userId, BasicInfo basicInfo, Preferences preferences) {
        this.userId = userId;
        this.basicInfo = basicInfo;
        this.preferences = preferences;
    }

    public String getUserId() {
        return userId;
    }

    public BasicInfo getBasicInfo() {
        return basicInfo;
    }

    public Preferences getPreferences() {
        return preferences;
    }

    @Override
    public String toString() {
        return "\nProfil Complet pour " + userId + ":\n" +
               "  Info de base : " + basicInfo + "\n" +
               "  Préférences : " + preferences;
    }
}
