package org.est.projet8;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentController;
import jade.wrapper.ContainerController;

import java.util.UUID;

public class MainContainer {

    public static void main(String[] args) {
        try {
            Runtime rt = Runtime.instance();
            rt.setCloseVM(true);

            ContainerController container;
            String hostName = java.net.InetAddress.getLocalHost().getHostName();

            // =============================
            // MAIN CONTAINER
            // =============================
            if (hostName.equalsIgnoreCase("jade-main")) {

                Profile profile = new ProfileImpl();
                profile.setParameter(Profile.MAIN, "true");
                profile.setParameter(Profile.GUI, "false");

                container = rt.createMainContainer(profile);
                System.out.println("✅ MAIN CONTAINER lancé");

                container.createNewAgent(
                        "Coordinator",
                        CoordinatorAgent.class.getName(),
                        null
                ).start();

                container.createNewAgent(
                        "Monitor",
                        MonitorAgent.class.getName(),
                        null
                ).start();

                container.createNewAgent(
                        "Student",
                        StudentAgent.class.getName(),
                        null
                ).start();

            }
            // =============================
            // RESOURCE CONTAINER (SCALABLE)
            // =============================
            else {

                Profile profile = new ProfileImpl();
                profile.setParameter(Profile.MAIN_HOST, "jade-main");
                profile.setParameter(Profile.MAIN_PORT, "1099");

                container = rt.createAgentContainer(profile);
                System.out.println("✅ RESOURCE CONTAINER lancé");

                String resourceName = "Resource-" + UUID.randomUUID();

                AgentController resource = container.createNewAgent(
                        resourceName,
                        ResourceAgent.class.getName(),
                        null
                );

                resource.start();
                System.out.println("🟢 Agent créé : " + resourceName);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
