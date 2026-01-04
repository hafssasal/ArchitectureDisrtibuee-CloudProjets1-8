package org.est.projet8;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

/**
 * Agent Backup (Ressource de secours).
 * Responsabilités :
 * 1. Rester en veille jusqu'à activation
 * 2. S'activer quand Monitor le demande
 * 3. Allouer les ressources après activation
 */
public class BackupAgent extends Agent {

    // Variable pour savoir si Backup est actif
    private boolean active = false;

    protected void setup() {
        System.out.println("\n[Backup] Ressource de secours en veille");

        // Ajouter un behaviour cyclique pour écouter les messages
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                // Recevoir un message
                ACLMessage msg = receive();

                if (msg != null) {
                    String content = msg.getContent();

                    // ============================================
                    // CAS 1 : Monitor demande l'activation
                    // ============================================
                    if ("ACTIVATE".equals(content)) {
                        active = true;
                        System.out.println("[Backup] ACTIVATION - Prise de relais");
                    }

                    // ============================================
                    // CAS 2 : Coordinator demande l'allocation
                    // ============================================
                    else if ("ALLOCATE".equals(content) && active) {
                        System.out.println("[Backup] Allocation de la ressource");
                        System.out.println("[Backup] SUCCESS - Tolerance aux pannes reussie\n");
                    }

                } else {
                    // Pas de message, attendre
                    block();
                }
            }
        });
    }}
