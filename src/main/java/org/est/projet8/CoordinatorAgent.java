package org.est.projet8;

import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

/**
 * Agent Coordinator (Leader).
 * Responsabilités :
 * 1. Recevoir les demandes des étudiants
 * 2. Demander au Monitor si Resource est disponible
 * 3. Allouer avec Resource si OK, sinon avec Backup
 */
public class CoordinatorAgent extends Agent {

    // Variable pour savoir si on utilise Backup au lieu de Resource
    private boolean usingBackup = false;

    protected void setup() {
        System.out.println("\n[Coordinator] Agent Leader demarre");

        // Ajouter un behaviour cyclique (boucle infinie qui écoute les messages)
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                // Essayer de recevoir un message
                ACLMessage msg = receive();

                if (msg != null) {
                    // On a reçu un message, extraire son contenu
                    String content = msg.getContent();
                    String sender = msg.getSender().getLocalName();

                    // ============================================
                    // CAS 1 : Un Student demande une ressource
                    // ============================================
                    if ("REQUEST_RESOURCE".equals(content)) {
                        System.out.println("\n[Coordinator] Demande recue de : " + sender);
                        System.out.println("[Coordinator] Verification de la sante de Resource...");

                        // Demander au Monitor de vérifier si Resource est OK
                        ACLMessage checkRequest = new ACLMessage(ACLMessage.REQUEST);
                        checkRequest.addReceiver(new AID("Monitor", AID.ISLOCALNAME));
                        checkRequest.setContent("CHECK_RESOURCE");
                        checkRequest.setConversationId("health-check");
                        send(checkRequest);
                    }

                    // ============================================
                    // CAS 2 : Monitor répond que Resource est OK
                    // ============================================
                    else if ("RESOURCE_OK".equals(content)) {
                        System.out.println("[Coordinator] Resource est disponible (PONG recu)");
                        System.out.println("[Coordinator] Allocation via Resource");

                        // Envoyer ordre d'allocation à Resource
                        ACLMessage allocate = new ACLMessage(ACLMessage.REQUEST);
                        allocate.addReceiver(new AID("Resource", AID.ISLOCALNAME));
                        allocate.setContent("ALLOCATE");
                        send(allocate);
                    }

                    // ============================================
                    // CAS 3 : Monitor répond que Resource est DOWN
                    // ============================================
                    else if ("RESOURCE_DOWN".equals(content)) {
                        System.out.println("[Coordinator] Resource est en panne (PONG manque)");
                        System.out.println("[Coordinator] Basculement vers Backup");
                        usingBackup = true;

                        // Envoyer ordre d'allocation à Backup
                        ACLMessage allocate = new ACLMessage(ACLMessage.REQUEST);
                        allocate.addReceiver(new AID("Backup", AID.ISLOCALNAME));
                        allocate.setContent("ALLOCATE");
                        send(allocate);
                    }

                } else {
                    // Pas de message, bloquer jusqu'au prochain message
                    block();
                }
            }
        });
    }
}