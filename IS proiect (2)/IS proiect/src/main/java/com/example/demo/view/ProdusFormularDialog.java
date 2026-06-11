package com.example.demo.view;

import com.example.demo.controller.ManagerController;
import com.example.demo.model.CategorieProdus;
import com.example.demo.model.Produs;

import javax.swing.*;
import java.awt.*;

public class ProdusFormularDialog extends JDialog {

    private final ManagerController managerController;
    private final Produs produsExistent; // null => adăugare produs nou

    private JTextField campNume;
    private JTextField campPret;
    private JComboBox<CategorieProdus> comboCategorie;
    private JTextArea campIngrediente;
    private JCheckBox checkPicant;
    private JCheckBox checkVegetarian;

    private boolean salvat = false;

    public ProdusFormularDialog(Frame parinte, ManagerController managerController, Produs produsExistent) {
        super(parinte, produsExistent == null
                ? "Adăugare Produs Nou"
                : "Modificare Produs - " + produsExistent.getNume(), true);
        this.managerController = managerController;
        this.produsExistent = produsExistent;

        setSize(470, 450);
        setLocationRelativeTo(parinte);
        setLayout(new BorderLayout(10, 10));

        JPanel panelDate = new JPanel(new GridLayout(3, 2, 10, 10));
        panelDate.setBorder(BorderFactory.createTitledBorder("Date produs"));

        panelDate.add(new JLabel("  Nume:"));
        campNume = new JTextField();
        panelDate.add(campNume);

        panelDate.add(new JLabel("  Preț (RON):"));
        campPret = new JTextField();
        panelDate.add(campPret);

        panelDate.add(new JLabel("  Categorie:"));
        comboCategorie = new JComboBox<>(CategorieProdus.values());
        panelDate.add(comboCategorie);

        add(panelDate, BorderLayout.NORTH);

        JPanel panelInfo = new JPanel(new BorderLayout(10, 10));
        panelInfo.setBorder(BorderFactory.createTitledBorder("Informații produs (afișate în pop-up-ul clientului)"));

        campIngrediente = new JTextArea(5, 30);
        campIngrediente.setLineWrap(true);
        campIngrediente.setWrapStyleWord(true);
        JScrollPane scrollIngrediente = new JScrollPane(campIngrediente);
        scrollIngrediente.setBorder(BorderFactory.createTitledBorder("Listă ingrediente"));
        panelInfo.add(scrollIngrediente, BorderLayout.CENTER);

        JPanel panelOptiuni = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        checkPicant = new JCheckBox("Picant 🌶️");
        checkVegetarian = new JCheckBox("Vegetarian 🌱");
        panelOptiuni.add(checkPicant);
        panelOptiuni.add(checkVegetarian);
        panelInfo.add(panelOptiuni, BorderLayout.SOUTH);

        add(panelInfo, BorderLayout.CENTER);

        JPanel panelButoane = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnSalveaza = new JButton("Salvează 💾");
        btnSalveaza.setBackground(new Color(46, 139, 87));
        btnSalveaza.setForeground(Color.WHITE);
        btnSalveaza.setFont(new Font("Arial", Font.BOLD, 13));
        JButton btnAnuleaza = new JButton("Anulează");

        panelButoane.add(btnSalveaza);
        panelButoane.add(btnAnuleaza);
        add(panelButoane, BorderLayout.SOUTH);

        btnSalveaza.addActionListener(e -> actionSalveaza());
        btnAnuleaza.addActionListener(e -> dispose());

        if (produsExistent != null) {
            precompleteazaFormular();
        }
    }

    private void precompleteazaFormular() {
        campNume.setText(produsExistent.getNume());
        campPret.setText(String.valueOf(produsExistent.getPret()));
        comboCategorie.setSelectedItem(produsExistent.getCategorie());
        campIngrediente.setText(produsExistent.getIngrediente() != null ? produsExistent.getIngrediente() : "");
        checkPicant.setSelected(produsExistent.isPicant());
        checkVegetarian.setSelected(produsExistent.isVegetarian());
    }

    private void actionSalveaza() {
        String nume = campNume.getText();
        String textPret = campPret.getText().trim().replace(',', '.');

        double pret;
        try {
            pret = Double.parseDouble(textPret);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Introduceți un preț valid (ex: 25.5)!",
                    "Eroare", JOptionPane.ERROR_MESSAGE);
            return;
        }

        CategorieProdus categorie = (CategorieProdus) comboCategorie.getSelectedItem();
        String textIngrediente = campIngrediente.getText().trim();
        String ingrediente = textIngrediente.isEmpty() ? null : textIngrediente;

        try {
            if (produsExistent == null) {
                managerController.adaugaProdus(nume, pret, categorie, ingrediente,
                        checkPicant.isSelected(), checkVegetarian.isSelected());
                JOptionPane.showMessageDialog(this, "Produsul a fost adăugat în meniu cu succes!");
            } else {
                managerController.modificaProdus(produsExistent.getId(), nume, pret, categorie, ingrediente,
                        checkPicant.isSelected(), checkVegetarian.isSelected());
                JOptionPane.showMessageDialog(this, "Produsul a fost modificat cu succes!");
            }
            salvat = true;
            dispose();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean esteSalvat() {
        return salvat;
    }
}
