package org.est.projet5;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

import java.util.PriorityQueue;

public class CoordinatorAgent extends Agent {

    private PriorityQueue<Request> queue = new PriorityQueue<>();
    private boolean busy = false;
    private int clock = 0;

    @Override
    protected void setup() {

        System.out.println("Coordinator lancé");

        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {

                ACLMessage msg = receive();

                if (msg != null) {

                    int receivedClock =
                            Integer.parseInt(msg.getContent());

                    // Mise à jour Lamport
                    clock = Math.max(clock, receivedClock) + 1;

                    if (msg.getPerformative() == ACLMessage.REQUEST) {

                        queue.add(new Request(
                                msg.getSender().getLocalName(),
                                clock
                        ));

                        tryServeNext();
                    }

                    else if (msg.getPerformative() == ACLMessage.INFORM) {

                        busy = false;
                        tryServeNext();
                    }

                } else {
                    block();
                }
            }
        });
    }

    private void tryServeNext() {

        if (!busy && !queue.isEmpty()) {

            busy = true;
            Request r = queue.poll();

            System.out.println("Ressource accordée à "
                    + r.studentName + " (clock=" + r.clock + ")");

            ACLMessage reply = new ACLMessage(ACLMessage.INFORM);
            reply.addReceiver(new jade.core.AID(
                    r.studentName, jade.core.AID.ISLOCALNAME));
            reply.setContent(String.valueOf(clock));

            send(reply);
        }
    }
}
