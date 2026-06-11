package com.example.demo.view;

import com.example.demo.controller.ManagerController;
import com.example.demo.model.Personal;
import com.example.demo.model.Produs;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ManagerFereastra extends JFrame {

    private final ManagerController managerController;

    private JTable tabelProduse;
    private DefaultTableModel modelTabelProduse;
    private List<Produs> produseInTabel = new ArrayList<>();

    private JTable tabelPersonal;
    private DefaultTableModel modelTabelPersonal;
    private List<Personal> personalInTabel = new ArrayList<>();
    private JTextField campUsername;
    private JPasswordField campParolaAngajat;

    public ManagerFereastra(ManagerController managerController) {
        this.managerController = managerController;

        setTitle("Panou Manager - Administrare Restaurant");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelSus = new JPanel(new BorderLayout());
        JLabel lblAutentificat = new JLabel("  Autentificat ca: " + ManagerController.EMAIL_MANAGER);
        lblAutentificat.setFont(new Font("Arial", Font.ITALIC, 12));
        panelSus.add(lblAutentificat, BorderLayout.WEST);

        JButton btnDelogare = new JButton("Delogare 🚪");
        JPanel panelDelogare = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        panelDelogare.add(btnDelogare);
        panelSus.add(panelDelogare, BorderLayout.EAST);
        add(panelSus, BorderLayout.NORTH);

        JTabbedPane taburi = new JTabbedPane();
        taburi.addTab("Gestiune Meniu 🍽️", construiestePanelMeniu());
        taburi.addTab("Gestiune Personal 👥", construiestePanelPersonal());
        add(taburi, BorderLayout.CENTER);

        btnDelogare.addActionListener(e -> actionDelogare());

        reincarcaProduse();
        reincarcaPersonal();
    }

    private JPanel construiestePanelMeniu() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Articolele din meniu (inclusiv cele indisponibile)"));

        String[] coloane = {"ID", "Nume", "Categorie", "Preț (RON)", "Picant", "Vegetarian", "Disponibil"};
        modelTabelProduse = new DefaultTableModel(coloane, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tabelProduse = new JTable(modelTabelProduse);
        panel.add(new JScrollPane(tabelProduse), BorderLayout.CENTER);

        JPanel panelButoane = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnAdauga = new JButton("Adaugă Produs Nou ➕");
        JButton btnModifica = new JButton("Modifică Produsul Selectat ✏️");
        JButton btnSterge = new JButton("Șterge Produsul Selectat 🗑️");
        JButton btnRefresh = new JButton("Actualizează");

        panelButoane.add(btnAdauga);
        panelButoane.add(btnModifica);
        panelButoane.add(btnSterge);
        panelButoane.add(btnRefresh);
        panel.add(panelButoane, BorderLayout.SOUTH);

        btnAdauga.addActionListener(e -> actionAdaugaProdus());
        btnModifica.addActionListener(e -> actionModificaProdus());
        btnSterge.addActionListener(e -> actionStergeProdus());
        btnRefresh.addActionListener(e -> reincarcaProduse());

        return panel;
    }

    private void reincarcaProduse() {
        modelTabelProduse.setRowCount(0);
        produseInTabel = managerController.obtineToateProdusele();

        for (Produs p : produseInTabel) {
            Object[] rand = {
                    p.getId(),
                    p.getNume(),
                    p.getCategorie(),
                    p.getPret(),
                    p.isPicant() ? "DA" : "NU",
                    p.isVegetarian() ? "DA" : "NU",
                    p.isDisponibil() ? "DA" : "NU"
            };
            modelTabelProduse.addRow(rand);
        }
    }

    private void actionAdaugaProdus() {
        ProdusFormularDialog dialog = new ProdusFormularDialog(this, managerController, null);
        dialog.setVisible(true);
        if (dialog.esteSalvat()) {
            reincarcaProduse();
        }
    }

    private void actionModificaProdus() {
        int randSelectat = tabelProduse.getSelectedRow();
        if (randSelectat == -1) {
            JOptionPane.showMessageDialog(this, "Selectați un produs din tabel!");
            return;
        }
        Produs produsSelectat = produseInTabel.get(randSelectat);
        ProdusFormularDialog dialog = new ProdusFormularDialog(this, managerController, produsSelectat);
        dialog.setVisible(true);
        if (dialog.esteSalvat()) {
            reincarcaProduse();
        }
    }

    private void actionStergeProdus() {
        int randSelectat = tabelProduse.getSelectedRow();
        if (randSelectat == -1) {
            JOptionPane.showMessageDialog(this, "Selectați un produs din tabel!");
            return;
        }
        Produs produsSelectat = produseInTabel.get(randSelectat);

        int raspuns = JOptionPane.showConfirmDialog(this,
                "Sigur doriți să ștergeți produsul \"" + produsSelectat.getNume() + "\" din meniu?",
                "Confirmare ștergere", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (raspuns != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            managerController.stergeProdus(produsSelectat.getId());
            JOptionPane.showMessageDialog(this,
                    "Produsul \"" + produsSelectat.getNume() + "\" a fost șters din meniu!");
            reincarcaProduse();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel construiestePanelPersonal() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Angajații restaurantului"));

        String[] coloane = {"ID", "Username"};
        modelTabelPersonal = new DefaultTableModel(coloane, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tabelPersonal = new JTable(modelTabelPersonal);
        panel.add(new JScrollPane(tabelPersonal), BorderLayout.CENTER);

        JPanel panelJos = new JPanel(new GridLayout(2, 1, 5, 5));

        JPanel panelAdaugare = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelAdaugare.setBorder(BorderFactory.createTitledBorder("Adăugare angajat nou"));

        panelAdaugare.add(new JLabel("Username:"));
        campUsername = new JTextField(12);
        panelAdaugare.add(campUsername);

        panelAdaugare.add(new JLabel("Parolă:"));
        campParolaAngajat = new JPasswordField(12);
        panelAdaugare.add(campParolaAngajat);

        JButton btnAdaugaAngajat = new JButton("Adaugă Angajat ➕");
        panelAdaugare.add(btnAdaugaAngajat);

        JPanel panelActiuni = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnStergeAngajat = new JButton("Șterge Angajatul Selectat 🗑️");
        JButton btnRefreshPersonal = new JButton("Actualizează");
        panelActiuni.add(btnStergeAngajat);
        panelActiuni.add(btnRefreshPersonal);

        panelJos.add(panelAdaugare);
        panelJos.add(panelActiuni);
        panel.add(panelJos, BorderLayout.SOUTH);

        btnAdaugaAngajat.addActionListener(e -> actionAdaugaAngajat());
        btnStergeAngajat.addActionListener(e -> actionStergeAngajat());
        btnRefreshPersonal.addActionListener(e -> reincarcaPersonal());

        return panel;
    }

    private void reincarcaPersonal() {
        modelTabelPersonal.setRowCount(0);
        personalInTabel = managerController.obtinePersonal();

        for (Personal angajat : personalInTabel) {
            Object[] rand = { angajat.getId(), angajat.getUsername() };
            modelTabelPersonal.addRow(rand);
        }
    }

    private void actionAdaugaAngajat() {
        String username = campUsername.getText();
        String parola = new String(campParolaAngajat.getPassword());

        try {
            managerController.adaugaPersonal(username, parola);
            JOptionPane.showMessageDialog(this, "Angajatul \"" + username.trim() + "\" a fost adăugat cu succes!");
            campUsername.setText("");
            campParolaAngajat.setText("");
            reincarcaPersonal();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actionStergeAngajat() {
        int randSelectat = tabelPersonal.getSelectedRow();
        if (randSelectat == -1) {
            JOptionPane.showMessageDialog(this, "Selectați un angajat din tabel!");
            return;
        }
        Personal angajatSelectat = personalInTabel.get(randSelectat);

        int raspuns = JOptionPane.showConfirmDialog(this,
                "Sigur doriți să ștergeți angajatul \"" + angajatSelectat.getUsername() + "\"?",
                "Confirmare ștergere", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (raspuns != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            managerController.stergePersonal(angajatSelectat.getId());
            JOptionPane.showMessageDialog(this,
                    "Angajatul \"" + angajatSelectat.getUsername() + "\" a fost șters!");
            reincarcaPersonal();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actionDelogare() {
        dispose();
        ManagerLoginFereastra login = new ManagerLoginFereastra(managerController);
        login.setLocationRelativeTo(null);
        login.setVisible(true);
    }
}
