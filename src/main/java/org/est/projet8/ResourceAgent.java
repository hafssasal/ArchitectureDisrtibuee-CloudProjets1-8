package org.est.projet8;


import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.WakerBehaviour;
import jade.lang.acl.ACLMessage;

/**
 * Agent Resource (Ressource principale).
 * Responsabilités :
 * 1. Répondre aux PING avec des PONG (heartbeat)
 * 2. Allouer les ressources quand demandé
 * 3. Simuler une panne après 7 secondes
 */
public class ResourceAgent extends Agent {

    // Variable pour indiquer si l'agent est vivant
    private boolean alive = true;

    protected void setup() {
        System.out.println("\n[Resource] Ressource principale demarre");

        // ============================================
        // BEHAVIOUR 1 : Répondre aux messages
        // ============================================
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                // Recevoir un message
                ACLMessage msg = receive();

                if (msg != null) {
                    String content = msg.getContent();

                    // ============================================
                    // CAS 1 : Répondre au PING avec PONG
                    // ============================================
                    if ("PING".equals(content) && alive) {
                        System.out.println("[Resource] PING recu -> Envoi PONG");

                        // Créer une réponse PONG
                        ACLMessage pong = msg.createReply();
                        pong.setPerformative(ACLMessage.INFORM);
                        pong.setContent("PONG");

                        // Envoyer PONG
                        send(pong);
                    }

                    // ============================================
                    // CAS 2 : Allouer la ressource
                    // ============================================
                    else if ("ALLOCATE".equals(content) && alive) {
                        System.out.println("[Resource] Allocation de la ressource");
                        System.out.println("[Resource] SUCCESS - Allocation terminee\n");
                    }

                } else {
                    // Pas de message, attendre
                    block();
                }
            }
        });

        // ============================================
        // BEHAVIOUR 2 : Simuler une panne après 7s
        // ============================================
        addBehaviour(new WakerBehaviour(this, 7000) {
            protected void onWake() {
                // Après 7 secondes, simuler une panne
                System.out.println("\n[Resource] SIMULATION DE PANNE (7 secondes ecoulees)");
                alive = false;

                // Se supprimer (équivalent de mourir)
                doDelete();
            }
        });
    }

    // Méthode appelée quand l'agent est supprimé
    protected void takeDown() {
        System.out.println("[Resource] Agent arrete\n");
    }
}