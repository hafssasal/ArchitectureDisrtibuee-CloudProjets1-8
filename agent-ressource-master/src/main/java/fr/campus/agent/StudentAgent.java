package fr.campus.agent;

import jade.core.Agent;
import jade.core.AID;
import jade.lang.acl.ACLMessage;
import jade.core.behaviours.OneShotBehaviour;

/**
 * StudentAgent : agent qui envoie une requête de réservation
 */
public class StudentAgent extends Agent {
    @Override
    protected void setup() {
        System.out.println(getLocalName() + " veut réserver");

        ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
        msg.addReceiver(new AID("r1", AID.ISLOCALNAME)); // cible ResourceAgent
        msg.setContent("RESERVE");
        send(msg);

        addBehaviour(new OneShotBehaviour() {
            @Override
            public void action() {
                ACLMessage reply = blockingReceive();
                System.out.println(getLocalName() + " reçu : " + reply.getContent());
            }
        });
    }
}
