package fr.campus.agent;

import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

import java.util.HashMap;
import java.util.Map;



public class NodeAgent extends Agent {

    private int myId;


    private Map<String, Integer> receivedIds = new HashMap<>();

    // اسم leader
    private String leaderName = null;

    @Override
    protected void setup() {

        myId = Integer.parseInt(getLocalName().replace("node", ""));

        System.out.println(getLocalName() + " started with ID = " + myId);

        sendMyIdToOthers();


        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {

                    if (msg.getPerformative() == ACLMessage.INFORM) {


                        if (msg.getContent().startsWith("ID:")) {
                            int id = Integer.parseInt(msg.getContent().split(":")[1]);
                            receivedIds.put(msg.getSender().getLocalName(), id);

                            if (receivedIds.size() >= 2) {
                                electLeader();
                            }
                        }

                        if (msg.getContent().startsWith("LEADER:")) {
                            leaderName = msg.getContent().split(":")[1];
                            System.out.println(getLocalName()
                                    + " recognizes leader = " + leaderName);
                        }
                    }
                } else {
                    block();
                }
            }
        });
    }


    private void sendMyIdToOthers() {
        for (int i = 1; i <= 3; i++) {
            String agentName = "node" + i;

            if (!agentName.equals(getLocalName())) {
                ACLMessage msg = new ACLMessage(ACLMessage.INFORM);
                msg.addReceiver(new AID(agentName, AID.ISLOCALNAME));
                msg.setContent("ID:" + myId);
                send(msg);
            }
        }
    }


    private void electLeader() {
        int maxId = myId;
        leaderName = getLocalName();

        for (Map.Entry<String, Integer> entry : receivedIds.entrySet()) {
            if (entry.getValue() > maxId) {
                maxId = entry.getValue();
                leaderName = entry.getKey();
            }
        }

        if (leaderName.equals(getLocalName())) {
            announceLeader();
        }
    }


    private void announceLeader() {
        System.out.println(getLocalName() + " is the LEADER");

        for (int i = 1; i <= 3; i++) {
            String agentName = "node" + i;

            if (!agentName.equals(getLocalName())) {
                ACLMessage msg = new ACLMessage(ACLMessage.INFORM);
                msg.addReceiver(new AID(agentName, AID.ISLOCALNAME));
                msg.setContent("LEADER:" + getLocalName());
                send(msg);
            }
        }
    }
}
