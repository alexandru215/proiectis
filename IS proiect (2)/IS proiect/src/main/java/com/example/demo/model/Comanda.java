package com.example.demo.model;


import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "comenzi")
public class Comanda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idComanda;

    @Enumerated(EnumType.STRING)
    private StatusComanda status = StatusComanda.IN_ASTEPTARE;

    private int timpEstimat = 0;

    private String tipPlata;

    @Column(unique = true)
    private String numarChitanta;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "detalii_comanda",
            joinColumns = @JoinColumn(name = "id_comanda"),
            inverseJoinColumns = @JoinColumn(name = "id_produs")
    )
    private List<Produs> produse = new ArrayList<>();

    public Comanda() {}

    public Long getIdComanda() { return idComanda; }
    public void setIdComanda(Long idComanda) { this.idComanda = idComanda; }

    public StatusComanda getStatus() { return status; }
    public void setStatus(StatusComanda status) { this.status = status; }

    public int getTimpEstimat() { return timpEstimat; }
    public void setTimpEstimat(int timpEstimat) { this.timpEstimat = timpEstimat; }

    public String getTipPlata() { return tipPlata; }
    public void setTipPlata(String tipPlata) { this.tipPlata = tipPlata; }

    public String getNumarChitanta() { return numarChitanta; }
    public void setNumarChitanta(String numarChitanta) { this.numarChitanta = numarChitanta; }

    public List<Produs> getProduse() { return produse; }
    public void setProduse(List<Produs> produse) { this.produse = produse; }
}
