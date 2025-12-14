package be.vinci.future.domain;

/**
 * Préférences d'un utilisateur.
 */
public class Preferences {
    private final String theme;
    private final String language;

    public Preferences(String theme, String language) {
        this.theme = theme;
        this.language = language;
    }

    public String getTheme() {
        return theme;
    }

    public String getLanguage() {
        return language;
    }

    @Override
    public String toString() {
        return "Thème=" + theme + ", Langue=" + language;
    }
}
