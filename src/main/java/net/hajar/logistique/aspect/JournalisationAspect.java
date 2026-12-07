package net.hajar.logistique.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.DeclarePrecedence;
import org.aspectj.lang.annotation.Pointcut;

/** Precedence : journalisation autour du controle d'acces, donc les refus sont journalises aussi. */
@Aspect
@DeclarePrecedence("net.hajar.logistique.aspect.JournalisationAspect, net.hajar.logistique.aspect.ControleAccesAspect")
public class JournalisationAspect {

    @Pointcut("execution(* net.hajar.logistique.modele..*.*(..)) && !execution(* *.get*(..)) && !execution(* *.equals(..)) && !execution(* *.hashCode(..)) && !execution(String *.toString())")
    public void methodesModele() { }

    @Around("methodesModele()")
    public Object journaliser(ProceedingJoinPoint pjp) throws Throwable {
        String nom = pjp.getSignature().getDeclaringType().getSimpleName()
                + "." + pjp.getSignature().getName();
        try {
            Object resultat = pjp.proceed();
            System.out.println("[LOG] " + nom + " -> SUCCES");
            return resultat;
        } catch (Throwable t) {
            System.out.println("[LOG] " + nom + " -> EXCEPTION " + t.getClass().getSimpleName() + " : " + t.getMessage());
            throw t;
        }
    }
}
