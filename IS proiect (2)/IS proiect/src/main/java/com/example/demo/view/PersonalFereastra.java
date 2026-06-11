package com.example.demo.view;



import com.example.demo.controller.PersonalController;
import com.example.demo.model.Comanda;
import com.example.demo.model.Produs;
import org.springframework.stereotype.Component;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

//@Component
public class PersonalFereastra extends JFrame {

    private final PersonalController personalController;
    private JTable tabelComenzi;
    private DefaultTableModel tableModel;
    private List<Comanda> listaComenziCurente;

    public PersonalFereastra(PersonalController personalController) {
        this.personalController = personalController;

        setTitle("Panou Personal - Gestiune Comenzi");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        String[] coloane = {"ID Comandă", "Produse Comandate", "Status curent", "Timp Estimat (min)", "Chitanță"};
        tableModel = new DefaultTableModel(coloane, 0);
        tabelComenzi = new JTable(tableModel);
        add(new JScrollPane(tabelComenzi), BorderLayout.CENTER);

        JPanel panelButoane = new JPanel(new FlowLayout());
        JButton btnPreluare = new JButton("Preia Comandă (Setează Timp)");
        JButton btnPlataCash = new JButton("Confirmă plată CASH");
        JButton btnPlataCard = new JButton("Confirmă plată CARD");
        JButton btnRefresh = new JButton("Actualizează");

        panelButoane.add(btnPreluare);
        panelButoane.add(btnPlataCash);
        panelButoane.add(btnPlataCard);
        panelButoane.add(btnRefresh);
        add(panelButoane, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> reincarcaDatele());
        btnPreluare.addActionListener(e -> actionPreiaComanda());
        btnPlataCash.addActionListener(e -> actionProceseazaPlata("CASH"));
        btnPlataCard.addActionListener(e -> actionProceseazaPlata("CARD"));

        reincarcaDatele();
    }

    private void reincarcaDatele() {
        tableModel.setRowCount(0);
        listaComenziCurente = personalController.obtineComenziActive();

        for (Comanda c : listaComenziCurente) {
            String txtProduse = c.getProduse().stream()
                    .map(Produs::getNume)
                    .collect(Collectors.joining(", "));

            Object[] rand = {
                    c.getIdComanda(),
                    txtProduse,
                    c.getStatus(),
                    c.getTimpEstimat(),
                    c.getNumarChitanta() != null ? c.getNumarChitanta() : "-"
            };
            tableModel.addRow(rand);
        }
    }

    private void actionPreiaComanda() {
        int randSelectat = tabelComenzi.getSelectedRow();
        if (randSelectat == -1) {
            JOptionPane.showMessageDialog(this, "Selectați o comandă din tabel!");
            return;
        }

        Long idComanda = (Long) tabelComenzi.getValueAt(randSelectat, 0);
        String inputTimp = JOptionPane.showInputDialog(this, "Introduceți timpul estimat în minute:");
        if (inputTimp != null && !inputTimp.trim().isEmpty()) {
            try {
                int minute = Integer.parseInt(inputTimp);
                personalController.preiaComanda(idComanda, minute);
                JOptionPane.showMessageDialog(this, "Comanda a trecut în stadiul: PREPARARE!");
                reincarcaDatele();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Introduceți un număr valid!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void actionProceseazaPlata(String tipPlata) {
        int randSelectat = tabelComenzi.getSelectedRow();
        if (randSelectat == -1) {
            JOptionPane.showMessageDialog(this, "Selectați o comandă din tabel pentru plată!");
            return;
        }

        Long idComanda = (Long) tabelComenzi.getValueAt(randSelectat, 0);
        String nrChitanta = personalController.proceseazaPlata(idComanda, tipPlata);
        JOptionPane.showMessageDialog(this, "Plată înregistrată ca " + tipPlata + "!\nNumăr chitanță emis: " + nrChitanta);
        reincarcaDatele();
    }
}
