package org.est.projet8;


import jade.core.Agent;
import jade.core.AID;
import jade.lang.acl.ACLMessage;

/**
 * Agent étudiant (client) qui demande l'accès à une ressource.
 * Il envoie une requête au Coordinator et ne sait pas si c'est
 * Resource ou Backup qui va répondre (transparence de la panne).
 */
public class StudentAgent extends Agent {

    protected void setup() {
        // Afficher le nom de l'agent qui démarre
        System.out.println("\n[" + getLocalName() + "] Agent etudiant demarre");

        // Attendre 2 secondes avant d'envoyer la demande
        // (pour laisser le temps aux autres agents de s'initialiser)
        doWait(2000);

        // Créer un message de type REQUEST (demande)
        ACLMessage request = new ACLMessage(ACLMessage.REQUEST);

        // Destinataire : le Coordinator
        request.addReceiver(new AID("Coordinator", AID.ISLOCALNAME));

        // Contenu du message : on demande une ressource
        request.setContent("REQUEST_RESOURCE");

        // ID de conversation (pour tracer les messages liés)
        request.setConversationId("resource-request");

        // Envoyer le message
        send(request);

        // Log pour tracer l'envoi
        System.out.println("[" + getLocalName() + "] -> Coordinator : REQUEST_RESOURCE");
    }
}