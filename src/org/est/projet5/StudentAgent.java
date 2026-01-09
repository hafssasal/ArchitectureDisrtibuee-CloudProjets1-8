package org.est.projet5;

import jade.core.Agent;
import jade.lang.acl.ACLMessage;
import jade.core.AID;

public class StudentAgent extends Agent {

    private int clock = 0;

    @Override
    protected void setup() {

        // Événement local → incrément horloge
        clock++;

        ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
        msg.addReceiver(new AID("Coordinator", AID.ISLOCALNAME));
        msg.setContent(String.valueOf(clock));

        send(msg);
        System.out.println(getLocalName()
                + " demande ressource (clock=" + clock + ")");

        // Attente autorisation
        ACLMessage reply = blockingReceive();
        clock = Math.max(clock,
                Integer.parseInt(reply.getContent())) + 1;

        System.out.println(getLocalName() + " accès autorisé");

        // Section critique
        doWait(2000);

        // Libération
        clock++;
        ACLMessage release = new ACLMessage(ACLMessage.INFORM);
        release.addReceiver(new AID("Coordinator", AID.ISLOCALNAME));
        release.setContent(String.valueOf(clock));
        send(release);

        System.out.println(getLocalName() + " libère la ressource");
    }
}
