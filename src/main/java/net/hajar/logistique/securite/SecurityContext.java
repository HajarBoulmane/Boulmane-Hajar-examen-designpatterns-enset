
package net.hajar.logistique.securite;

/**
 * Pattern Singleton :
 * conserve le rôle de l'utilisateur courant.
 */
public class SecurityContext {

    private static final SecurityContext INSTANCE =
            new SecurityContext();

    // Par défaut, l'utilisateur est CLIENT
    private Role role = Role.CLIENT;

    private SecurityContext() {
    }

    public static SecurityContext getInstance() {
        return INSTANCE;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        if (role == null) {
            throw new IllegalArgumentException(
                    "Le rôle ne peut pas être null"
            );
        }

        this.role = role;
    }
}
