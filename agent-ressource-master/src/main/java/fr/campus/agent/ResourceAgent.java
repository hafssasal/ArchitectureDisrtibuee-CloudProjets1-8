package fr.campus.agent;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

/**
 * ResourceAgent : représente une ressource critique
 * Peut accepter ou refuser une réservation.
 */
public class ResourceAgent extends Agent {
    // État interne : disponible ou occupé
    private boolean available = true;

    @Override
    protected void setup() {
        System.out.println(getLocalName() + " lancé - ressource disponible");

        // Comportement cyclique : écouter les messages continuellement
        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = receive(); // recevoir message
                if (msg != null) {
                    String content = msg.getContent();
                    ACLMessage reply = msg.createReply();

                    if ("RESERVE".equalsIgnoreCase(content)) {
                        if (available) {
                            available = false;
                            reply.setContent("ACCEPTED");
                            System.out.println(getLocalName() + " → ACCEPTED");
                        } else {
                            reply.setContent("REFUSED");
                            System.out.println(getLocalName() + " → REFUSED");
                        }
                        send(reply); // envoyer la réponse
                    }
                } else {
                    block(); // attendre le prochain message
                }
            }
        });
    }
}
