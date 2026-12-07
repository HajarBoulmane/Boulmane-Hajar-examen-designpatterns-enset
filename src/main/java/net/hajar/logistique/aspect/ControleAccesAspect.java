package net.hajar.logistique.aspect;

import net.hajar.logistique.securite.Role;
import net.hajar.logistique.securite.SecurityContext;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

/** Execute AVANT la methode : un refus ne change donc jamais l'etat. */
@Aspect
public class ControleAccesAspect {

    @Before("execution(* net.hajar.logistique.modele.Expedition.expedier(..))"
          + " || execution(* net.hajar.logistique.modele.Expedition.confirmerLivraison(..))")
    public void verifierRole(JoinPoint jp) {
        if (SecurityContext.getInstance().getRole() != Role.AGENT) {
            throw new SecurityException("Acces refuse : role AGENT requis pour " + jp.getSignature().getName());
        }
    }
}
