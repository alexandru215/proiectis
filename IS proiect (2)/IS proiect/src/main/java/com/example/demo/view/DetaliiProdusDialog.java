package com.example.demo.view;

import com.example.demo.model.Produs;
import javax.swing.*;
import java.awt.*;

public class DetaliiProdusDialog extends JDialog {

    public DetaliiProdusDialog(Frame parinte, Produs produs) {
        super(parinte, "Informații Legale - " + produs.getNume(), true);
        setUndecorated(true);
        setSize(400, 250);
        setLocationRelativeTo(parinte);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));

        JPanel baraSus = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        baraSus.setBackground(new Color(240, 240, 240));

        JButton btnInchide = new JButton("X");
        btnInchide.setPreferredSize(new Dimension(40, 40));
        btnInchide.setBackground(Color.RED);
        btnInchide.setForeground(Color.WHITE);
        btnInchide.setFont(new Font("Arial", Font.BOLD, 16));
        btnInchide.setFocusPainted(false);
        btnInchide.setBorder(BorderFactory.createLineBorder(Color.RED));

        btnInchide.addActionListener(e -> dispose());
        baraSus.add(btnInchide);
        panelPrincipal.add(baraSus, BorderLayout.NORTH);

        JPanel continut = new JPanel();
        continut.setLayout(new BoxLayout(continut, BoxLayout.Y_AXIS));
        continut.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        continut.setBackground(Color.WHITE);

        JLabel lblNume = new JLabel("Produs: " + produs.getNume());
        lblNume.setFont(new Font("Arial", Font.BOLD, 16));
        lblNume.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPret = new JLabel("Preț: " + produs.getPret() + " RON");
        lblPret.setFont(new Font("Arial", Font.ITALIC, 14));
        lblPret.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea txtIngrediente = new JTextArea("Ingrediente: " +
                (produs.getIngrediente() != null ? produs.getIngrediente() : "Nespecificate"));
        txtIngrediente.setLineWrap(true);
        txtIngrediente.setWrapStyleWord(true);
        txtIngrediente.setEditable(false);
        txtIngrediente.setBackground(Color.WHITE);
        txtIngrediente.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPicant = new JLabel("Este picant: " + (produs.isPicant() ? "DA 🌶️" : "NU"));
        lblPicant.setFont(new Font("Arial", Font.PLAIN, 13));
        lblPicant.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblVeg = new JLabel("Este vegetarian: " + (produs.isVegetarian() ? "DA 🌱" : "NU"));
        lblVeg.setFont(new Font("Arial", Font.PLAIN, 13));
        lblVeg.setAlignmentX(Component.LEFT_ALIGNMENT);

        continut.add(lblNume);
        continut.add(Box.createRigidArea(new Dimension(0, 5)));
        continut.add(lblPret);
        continut.add(Box.createRigidArea(new Dimension(0, 10)));
        continut.add(txtIngrediente);
        continut.add(Box.createRigidArea(new Dimension(0, 10)));
        continut.add(lblPicant);
        continut.add(Box.createRigidArea(new Dimension(0, 5)));
        continut.add(lblVeg);

        panelPrincipal.add(continut, BorderLayout.CENTER);
        add(panelPrincipal);
    }
}
