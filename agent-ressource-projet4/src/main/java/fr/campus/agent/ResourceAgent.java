package fr.campus.agent;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

import java.util.LinkedList;
import java.util.Queue;

/**
 * ResourceAgent : représente une ressource critique
 * Peut accepter ou refuser une réservation.
 */
public class ResourceAgent extends Agent {
    // Etat de la ressource
    private boolean resourceLibre = true;

    // File d’attente des demandes
    private Queue<ACLMessage> fileAttente = new LinkedList<>();

    protected void setup() {
        System.out.println(getLocalName() + " démarré.");

        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = receive();

                if (msg != null) {
                    if (msg.getContent().equals("RESERVE")) {
                        System.out.println("Demande reçue de : " + msg.getSender().getLocalName());
                        fileAttente.add(msg);
                        traiterFile();
                    }
                } else {
                    block();
                }
            }
        });
    }

    // Traitement FIFO
    private void traiterFile() {
        if (resourceLibre && !fileAttente.isEmpty()) {
            resourceLibre = false;

            ACLMessage demande = fileAttente.poll();

            ACLMessage reply = demande.createReply();
            reply.setContent("ACCEPTED");
            send(reply);

            System.out.println("Ressource attribuée à : " + demande.getSender().getLocalName());

            // Simulation d’utilisation de la ressource
            doWait(3000);

            resourceLibre = true;
            System.out.println("Ressource libérée");

            // Traiter le prochain
            traiterFile();
        }
    }


}