package com.example.demo.view;

import com.example.demo.controller.ClientController;
import com.example.demo.model.CategorieProdus;
import com.example.demo.model.Produs;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ClientFereastra extends JFrame {

    private final ClientController clientController;
    private final List<Produs> cosCumparaturi = new ArrayList<>();

    private JTable tabelProduse;
    private DefaultTableModel modelTabelProduse;
    private JList<String> listaVisualaCos;
    private DefaultListModel<String> modelListaCos;
    private JLabel lblTotalPlata;
    private List<Produs> produseInTabelCurent = new ArrayList<>();

    public ClientFereastra(ClientController clientController) {
        this.clientController = clientController;

        setTitle("Meniu Restaurant - Comandă Clienți");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        JPanel panelCategorii = new JPanel(new GridLayout(1, 4, 10, 10));
        panelCategorii.setBorder(BorderFactory.createTitledBorder("Alegeți Categoria"));

        JButton btnAperitive = new JButton("APERITIVE");
        JButton btnPrincipale = new JButton("FELURI PRINCIPALE");
        JButton btnSpirtoase = new JButton("BĂUTURI SPIRTOASE");
        JButton btnNespirtoase = new JButton("BĂUTURI NESPIRTOASE");

        panelCategorii.add(btnAperitive);
        panelCategorii.add(btnPrincipale);
        panelCategorii.add(btnSpirtoase);
        panelCategorii.add(btnNespirtoase);
        add(panelCategorii, BorderLayout.NORTH);

        JPanel panelCentru = new JPanel(new BorderLayout(10, 10));
        panelCentru.setBorder(BorderFactory.createTitledBorder("Produse disponibile"));

        String[] coloane = {"Nume Produs", "Preț (RON)"};
        modelTabelProduse = new DefaultTableModel(coloane, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tabelProduse = new JTable(modelTabelProduse);
        panelCentru.add(new JScrollPane(tabelProduse), BorderLayout.CENTER);

        JPanel panelActiuniProdus = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnAdaugaCos = new JButton("Adaugă în Coș 🛒");
        JButton btnDetaliiLegale = new JButton("Informații (Ingrediente/Alergeni) 📋");
        panelActiuniProdus.add(btnAdaugaCos);
        panelActiuniProdus.add(btnDetaliiLegale);
        panelCentru.add(panelActiuniProdus, BorderLayout.SOUTH);

        add(panelCentru, BorderLayout.CENTER);

        JPanel panelEst = new JPanel(new BorderLayout(10, 10));
        panelEst.setPreferredSize(new Dimension(280, 0));
        panelEst.setBorder(BorderFactory.createTitledBorder("Coșul tău"));

        modelListaCos = new DefaultListModel<>();
        listaVisualaCos = new JList<>(modelListaCos);
        panelEst.add(new JScrollPane(listaVisualaCos), BorderLayout.CENTER);

        JPanel panelFinalizare = new JPanel(new GridLayout(3, 1, 5, 5));
        lblTotalPlata = new JLabel("Total de plată: 0.0 RON", SwingConstants.CENTER);
        lblTotalPlata.setFont(new Font("Arial", Font.BOLD, 14));

        JButton btnPlaseazaComanda = new JButton("TRIMITE COMANDA 🚀");
        btnPlaseazaComanda.setBackground(new Color(46, 139, 87));
        btnPlaseazaComanda.setForeground(Color.WHITE);
        btnPlaseazaComanda.setFont(new Font("Arial", Font.BOLD, 13));

        JButton btnGolesteCos = new JButton("Golește Coșul");

        panelFinalizare.add(lblTotalPlata);
        panelFinalizare.add(btnPlaseazaComanda);
        panelFinalizare.add(btnGolesteCos);
        panelEst.add(panelFinalizare, BorderLayout.SOUTH);

        add(panelEst, BorderLayout.EAST);

        btnAperitive.addActionListener(e -> incarcaProduse(CategorieProdus.APERITIV));
        btnPrincipale.addActionListener(e -> incarcaProduse(CategorieProdus.FEL_PRINCIPAL));
        btnSpirtoase.addActionListener(e -> incarcaProduse(CategorieProdus.BAUTURA_SPIRTOASA));
        btnNespirtoase.addActionListener(e -> incarcaProduse(CategorieProdus.BAUTURA_NESPIRTOASA));

        btnAdaugaCos.addActionListener(e -> actionAdaugaInCos());
        btnDetaliiLegale.addActionListener(e -> actionAfiseazaDetalii());
        btnGolesteCos.addActionListener(e -> actionGolesteCos());
        btnPlaseazaComanda.addActionListener(e -> actionTrimiteComanda());

        incarcaProduse(CategorieProdus.APERITIV);
    }

    private void incarcaProduse(CategorieProdus categorie) {
        modelTabelProduse.setRowCount(0);
        produseInTabelCurent = clientController.obtineProduseDupaCategorie(categorie);

        for (Produs p : produseInTabelCurent) {
            Object[] rand = { p.getNume(), p.getPret() };
            modelTabelProduse.addRow(rand);
        }
    }

    private void actionAdaugaInCos() {
        int randSelectat = tabelProduse.getSelectedRow();
        if (randSelectat == -1) {
            JOptionPane.showMessageDialog(this, "Selectați un produs din tabel!");
            return;
        }
        Produs produsSelectat = produseInTabelCurent.get(randSelectat);
        cosCumparaturi.add(produsSelectat);
        modelListaCos.addElement(produsSelectat.getNume() + " - " + produsSelectat.getPret() + " RON");
        actualizeazaTotal();
    }

    private void actionAfiseazaDetalii() {
        int randSelectat = tabelProduse.getSelectedRow();
        if (randSelectat == -1) {
            JOptionPane.showMessageDialog(this, "Selectați un produs pentru a-i vedea detaliile!");
            return;
        }
        Produs produsSelectat = produseInTabelCurent.get(randSelectat);

        DetaliiProdusDialog dialog = new DetaliiProdusDialog(this, produsSelectat);
        dialog.setVisible(true);
    }

    private void actionGolesteCos() {
        cosCumparaturi.clear();
        modelListaCos.clear();
        actualizeazaTotal();
    }

    private void actionTrimiteComanda() {
        if (cosCumparaturi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Coșul este gol! Adăugați produse înainte de a comanda.", "Atenție", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            clientController.plaseazaComanda(new ArrayList<>(cosCumparaturi));
            JOptionPane.showMessageDialog(this, "Comanda a fost trimisă cu succes la bucătărie! O puteți urmări pe panou.");
            actionGolesteCos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Eroare la trimiterea comenzii: " + ex.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizeazaTotal() {
        double total = cosCumparaturi.stream().mapToDouble(Produs::getPret).sum();
        lblTotalPlata.setText("Total de plată: " + total + " RON");
    }
}
