package org.est.projet5;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.ContainerController;

public class MainContainer {

    public static void main(String[] args) {

        Runtime rt = Runtime.instance();
        Profile p = new ProfileImpl();
        p.setParameter(Profile.GUI, "true");

        ContainerController container =
                rt.createMainContainer(p);

        try {

            container.createNewAgent(
                    "Coordinator",
                    "org.est.projet5.CoordinatorAgent",
                    null
            ).start();

            container.createNewAgent(
                    "Student1",
                    "org.est.projet5.StudentAgent",
                    null
            ).start();

            container.createNewAgent(
                    "Student2",
                    "org.est.projet5.StudentAgent",
                    null
            ).start();

            container.createNewAgent(
                    "Student3",
                    "org.est.projet5.StudentAgent",
                    null
            ).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
