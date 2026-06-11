package com.example.demo.view;

import com.example.demo.controller.PersonalController;
import com.example.demo.model.Personal;

import javax.swing.*;
import java.awt.*;

public class PersonalLoginFereastra extends JFrame {

    private final PersonalController personalController;

    private JTextField campUsername;
    private JPasswordField campParola;

    public PersonalLoginFereastra(PersonalController personalController) {
        this.personalController = personalController;

        setTitle("Autentificare Personal 👤");
        setSize(400, 230);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampuri = new JPanel(new GridLayout(2, 2, 10, 15));
        panelCampuri.setBorder(BorderFactory.createTitledBorder("Acces personal restaurant"));

        panelCampuri.add(new JLabel("  Username:"));
        campUsername = new JTextField();
        panelCampuri.add(campUsername);

        panelCampuri.add(new JLabel("  Parolă:"));
        campParola = new JPasswordField();
        panelCampuri.add(campParola);

        add(panelCampuri, BorderLayout.CENTER);

        JButton btnAutentificare = new JButton("Autentificare");
        btnAutentificare.setBackground(new Color(184, 134, 11));
        btnAutentificare.setForeground(Color.WHITE);
        btnAutentificare.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel panelJos = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelJos.add(btnAutentificare);
        add(panelJos, BorderLayout.SOUTH);

        btnAutentificare.addActionListener(e -> actionAutentificare());
        getRootPane().setDefaultButton(btnAutentificare);
    }

    private void actionAutentificare() {
        String username = campUsername.getText();
        String parola = new String(campParola.getPassword());

        Personal angajat = personalController.autentificare(username, parola);

        if (angajat != null) {
            PersonalFereastra personalFrame = new PersonalFereastra(personalController);
            personalFrame.setTitle(personalFrame.getTitle() + " - " + angajat.getUsername());
            personalFrame.setLocation(getLocation());
            personalFrame.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Username sau parolă incorecte!\nConturile de personal sunt create de manager.",
                    "Eroare autentificare", JOptionPane.ERROR_MESSAGE);
            campParola.setText("");
        }
    }
}
