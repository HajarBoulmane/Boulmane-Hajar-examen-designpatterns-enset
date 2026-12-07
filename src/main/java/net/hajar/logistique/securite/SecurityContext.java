package net.hajar.logistique.securite;

/** Pattern Singleton : utilisateur courant. */
public class SecurityContext {
    private static final SecurityContext INSTANCE = new SecurityContext();
    private Role role = Role.CLIENT;

    private SecurityContext() { }

    public static SecurityContext getInstance() { return INSTANCE; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}
