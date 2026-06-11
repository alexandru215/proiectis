package com.example.demo;

import com.example.demo.controller.ClientController;
import com.example.demo.controller.ManagerController;
import com.example.demo.controller.PersonalController;
import com.example.demo.view.ClientFereastra;
import com.example.demo.view.ManagerLoginFereastra;
import com.example.demo.view.PersonalLoginFereastra;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import java.awt.*;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = new SpringApplicationBuilder(DemoApplication.class)
                .web(WebApplicationType.NONE)
                .headless(false)
                .run(args);

        EventQueue.invokeLater(() -> {
            try {
                PersonalController personalController = context.getBean(PersonalController.class);
                PersonalLoginFereastra personalLogin = new PersonalLoginFereastra(personalController);
                personalLogin.setLocation(100, 100);
                personalLogin.setVisible(true);

                ClientController clientController = context.getBean(ClientController.class);
                ClientFereastra clientFrame = new ClientFereastra(clientController);
                clientFrame.setLocation(100, 650);
                clientFrame.setVisible(true);

                ManagerController managerController = context.getBean(ManagerController.class);
                ManagerLoginFereastra managerLogin = new ManagerLoginFereastra(managerController);
                managerLogin.setLocation(1100, 100);
                managerLogin.setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
