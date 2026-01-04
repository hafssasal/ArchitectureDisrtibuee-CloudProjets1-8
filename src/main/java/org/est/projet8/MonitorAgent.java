package org.est.projet8;

import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

/**
 * Agent Monitor (Surveillant).
 * Responsabilités :
 * 1. Vérifier la santé de Resource via PING/PONG
 * 2. Notifier Coordinator si Resource est OK ou DOWN
 * 3. Activer Backup en cas de panne détectée
 */
public class MonitorAgent extends Agent {

    protected void setup() {
        System.out.println("\n[Monitor] Agent de surveillance demarre");

        // Ajouter un behaviour cyclique pour écouter les demandes de vérification
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                // Recevoir un message
                ACLMessage msg = receive();

                if (msg != null) {
                    String content = msg.getContent();

                    // ============================================
                    // Coordinator demande : "Resource est OK ?"
                    // ============================================
                    if ("CHECK_RESOURCE".equals(content)) {
                        System.out.println("\n[Monitor] Verification demandee");
                        System.out.println("[Monitor] Envoi PING vers Resource...");

                        // Créer un message PING
                        ACLMessage ping = new ACLMessage(ACLMessage.REQUEST);
                        ping.addReceiver(new AID("Resource", AID.ISLOCALNAME));
                        ping.setContent("PING");
                        ping.setConversationId("heartbeat");
                        ping.setReplyWith("ping-" + System.currentTimeMillis());

                        // Envoyer le PING
                        send(ping);

                        // Attendre une réponse PONG pendant 1 seconde maximum
                        ACLMessage pong = blockingReceive(1000);

                        // ============================================
                        // CAS 1 : PONG reçu -> Resource est vivante
                        // ============================================
                        if (pong != null && "PONG".equals(pong.getContent())) {
                            System.out.println("[Monitor] PONG recu - Resource est OK");

                            // Informer Coordinator que Resource est disponible
                            ACLMessage response = new ACLMessage(ACLMessage.INFORM);
                            response.addReceiver(new AID("Coordinator", AID.ISLOCALNAME));
                            response.setContent("RESOURCE_OK");
                            send(response);

                            System.out.println("[Monitor] -> Coordinator : RESOURCE_OK");
                        }

                        // ============================================
                        // CAS 2 : Pas de PONG -> Resource est morte
                        // ============================================
                        else {
                            System.out.println("[Monitor] TIMEOUT - Pas de PONG recu");
                            System.out.println("[Monitor] PANNE DETECTEE sur Resource");

                            // 1. Informer Coordinator de la panne
                            System.out.println("[Monitor] -> Coordinator : RESOURCE_DOWN");
                            ACLMessage down = new ACLMessage(ACLMessage.INFORM);
                            down.addReceiver(new AID("Coordinator", AID.ISLOCALNAME));
                            down.setContent("RESOURCE_DOWN");
                            send(down);

                            // 2. Activer le Backup
                            System.out.println("[Monitor] -> Backup : ACTIVATE");
                            ACLMessage activate = new ACLMessage(ACLMessage.REQUEST);
                            activate.addReceiver(new AID("Backup", AID.ISLOCALNAME));
                            activate.setContent("ACTIVATE");
                            send(activate);
                        }
                    }

                } else {
                    // Pas de message, attendre
                    block();
                }
            }
        });
    }
}