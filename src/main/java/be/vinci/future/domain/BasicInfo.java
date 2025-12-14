package be.vinci.future.domain;

/**
 * Informations de base d'un utilisateur.
 */
public class BasicInfo {
    private final String name;
    private final String email;

    public BasicInfo(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return name + " (" + email + ")";
    }
}
