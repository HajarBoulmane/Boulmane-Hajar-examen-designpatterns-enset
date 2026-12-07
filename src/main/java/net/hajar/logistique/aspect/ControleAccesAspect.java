
package net.hajar.logistique.aspect;

import net.hajar.logistique.securite.Role;
import net.hajar.logistique.securite.SecurityContext;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

/**
 * Aspect de sécurité.
 * Vérifie que l'utilisateur possède le rôle AGENT
 * avant d'expédier ou de confirmer une livraison.
 */
@Aspect
public class ControleAccesAspect {

    @Before(
            "execution(* net.hajar.logistique.modele.Expedition.expedier(..))"
                    + " || execution(* net.hajar.logistique.modele.Expedition.confirmerLivraison(..))"
    )
    public void verifierRole(JoinPoint jp) {

        Role roleActuel =
                SecurityContext.getInstance().getRole();

        if (roleActuel != Role.AGENT) {

            throw new SecurityException(
                    "Acces refuse : role AGENT requis pour "
                            + jp.getSignature().getName()
            );
        }
    }
}
