package com.example.demo.view;

import com.example.demo.controller.ManagerController;

import javax.swing.*;
import java.awt.*;

public class ManagerLoginFereastra extends JFrame {

    private final ManagerController managerController;

    private JTextField campEmail;
    private JPasswordField campParola;

    public ManagerLoginFereastra(ManagerController managerController) {
        this.managerController = managerController;

        setTitle("Autentificare Manager 🔐");
        setSize(400, 230);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampuri = new JPanel(new GridLayout(2, 2, 10, 15));
        panelCampuri.setBorder(BorderFactory.createTitledBorder("Acces restricționat - doar manager"));

        panelCampuri.add(new JLabel("  Email:"));
        campEmail = new JTextField();
        panelCampuri.add(campEmail);

        panelCampuri.add(new JLabel("  Parolă:"));
        campParola = new JPasswordField();
        panelCampuri.add(campParola);

        add(panelCampuri, BorderLayout.CENTER);

        JButton btnAutentificare = new JButton("Autentificare");
        btnAutentificare.setBackground(new Color(70, 130, 180));
        btnAutentificare.setForeground(Color.WHITE);
        btnAutentificare.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel panelJos = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelJos.add(btnAutentificare);
        add(panelJos, BorderLayout.SOUTH);

        btnAutentificare.addActionListener(e -> actionAutentificare());
        getRootPane().setDefaultButton(btnAutentificare);
    }

    private void actionAutentificare() {
        String email = campEmail.getText().trim();
        String parola = new String(campParola.getPassword());

        if (managerController.autentificare(email, parola)) {
            ManagerFereastra managerFrame = new ManagerFereastra(managerController);
            managerFrame.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Email sau parolă incorecte!",
                    "Eroare autentificare", JOptionPane.ERROR_MESSAGE);
            campParola.setText("");
        }
    }
}
