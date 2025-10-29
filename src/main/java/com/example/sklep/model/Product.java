package com.example.sklep.model;

import javax.persistence.*;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nazwa;

    @Column(nullable = false)
    private String opis;

    @Column(nullable = false)
    private double cena;

    @Column(nullable = false)
    private int iloscKupionychSztuk = 0;

    @Column(nullable = false)
    private String dataDodania;

    @Column(nullable = false)
    private Long userId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNazwa() { return nazwa; }
    public void setNazwa(String nazwa) { this.nazwa = nazwa; }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public double getCena() { return cena; }
    public void setCena(double cena) { this.cena = cena; }

    public int getIloscKupionychSztuk() { return iloscKupionychSztuk; }
    public void setIloscKupionychSztuk(int iloscKupionychSztuk) { this.iloscKupionychSztuk = iloscKupionychSztuk; }

    public String getDataDodania() { return dataDodania; }
    public void setDataDodania(String dataDodania) { this.dataDodania = dataDodania; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}