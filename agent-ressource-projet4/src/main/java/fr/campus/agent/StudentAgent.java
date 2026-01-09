package fr.campus.agent;

import jade.core.Agent;
import jade.core.behaviours.OneShotBehaviour;
import jade.lang.acl.ACLMessage;

public class StudentAgent extends Agent {

    protected void setup() {
        System.out.println(getLocalName() + " démarré.");

        addBehaviour(new OneShotBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
                msg.addReceiver(getAID("resource"));
                msg.setContent("RESERVE");

                send(msg);
                System.out.println(getLocalName() + " a envoyé RESERVE");
            }
        });
    }
}