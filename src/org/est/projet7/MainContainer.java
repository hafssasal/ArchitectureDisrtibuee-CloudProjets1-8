package org.est.projet7;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.ContainerController;
import jade.wrapper.AgentController;


public class MainContainer {

    public static void main(String[] args) {
        // Récupérer l'instance du Runtime JADE
        Runtime rt = Runtime.instance();

        // Créer un profil pour configurer la plateforme
        Profile p = new ProfileImpl();
        p.setParameter(Profile.GUI, "true");  // Active l'interface graphique JADE

        // Créer le conteneur principal (UN SEUL conteneur pour tous les agents)
        ContainerController container = rt.createMainContainer(p);

        try {
            System.out.println("==================================================");
            System.out.println("  PROJET  - HEARTBEAT PING/PONG");
            System.out.println("==================================================");

            // CREATION DES AGENTS SYSTEME

            // Agent 1 : Coordinator (Leader qui gère l'allocation)
            container.createNewAgent("Coordinator",
                    "org.est.projet7.CoordinatorAgent", null).start();
            Thread.sleep(500);  // Délai pour que l'agent se lance correctement

            // Agent 2 : Monitor (Surveille la santé de Resource)
            container.createNewAgent("Monitor",
                    "org.est.projet7.MonitorAgent", null).start();
            Thread.sleep(500);

            // Agent 3 : Resource (Ressource principale)
            container.createNewAgent("Resource",
                    "org.est.projet7.ResourceAgent", null).start();
            Thread.sleep(500);

            // Agent 4 : Backup (Ressource de secours)
            container.createNewAgent("Backup",
                    "org.est.projet7.BackupAgent", null).start();
            Thread.sleep(500);

            // SCENARIO 1 : Resource fonctionne normalement

            System.out.println("\n==================================================");
            System.out.println("SCENARIO 1 : Resource fonctionne (PONG OK)");
            System.out.println("==================================================");

            // Créer Student1 qui va demander une ressource
            container.createNewAgent("Student1",
                    "org.est.projet7.StudentAgent", null).start();

            // Attendre 5 secondes pour que le scénario 1 se termine
            Thread.sleep(5000);

            // SCENARIO 2 : Resource tombe en panne

            System.out.println("\n==================================================");
            System.out.println("SCENARIO 2 : Resource tombe (PONG manque)");
            System.out.println("==================================================");

            // Attendre 3 secondes de plus (total = 8s, Resource meurt à 7s)
            Thread.sleep(3000);

            // Créer Student2 qui va demander une ressource après la panne
            container.createNewAgent("Student2",
                    "org.est.projet7.StudentAgent", null).start();

            // Attendre un peu pour voir les résultats
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}