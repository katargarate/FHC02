package org.example.Models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "tier")
public class Tier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tier_id")
    private Long id;

    @Column(name = "name", nullable = false, length = 75)
    private String name;

    @Column(name = "tierart", nullable = false, length = 75)
    private String tierart;

    @Column(name = "geburtsdatum")
    private LocalDate geburtsdatum;

    @Column(name = "aufnahmedatum", nullable = false)
    private LocalDate aufnahmedatum;

    @Column(name = "adoptiert", nullable = false)
    private boolean adoptiert;

    // Annotation: nur Spaltenname; Precision/Scale kommen aus orm.xml
    @Column(name = "schutzgebuehr")
    private BigDecimal schutzgebuehr;

    // n:1-Seite, Eigentuemerseite (FK adoptant_id), null = noch nicht adoptiert
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adoptant_id")
    private Adoptant adoptant;

    public Tier() {
    }

    public Tier(String name, String tierart, LocalDate aufnahmedatum) {
        this.name = name;
        this.tierart = tierart;
        this.aufnahmedatum = aufnahmedatum;
    }

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTierart() { return tierart; }
    public void setTierart(String tierart) { this.tierart = tierart; }

    public LocalDate getGeburtsdatum() { return geburtsdatum; }
    public void setGeburtsdatum(LocalDate geburtsdatum) { this.geburtsdatum = geburtsdatum; }

    public LocalDate getAufnahmedatum() { return aufnahmedatum; }
    public void setAufnahmedatum(LocalDate aufnahmedatum) { this.aufnahmedatum = aufnahmedatum; }

    public boolean isAdoptiert() { return adoptiert; }
    public void setAdoptiert(boolean adoptiert) { this.adoptiert = adoptiert; }

    public BigDecimal getSchutzgebuehr() { return schutzgebuehr; }
    public void setSchutzgebuehr(BigDecimal schutzgebuehr) { this.schutzgebuehr = schutzgebuehr; }

    public Adoptant getAdoptant() { return adoptant; }
    public void setAdoptant(Adoptant adoptant) { this.adoptant = adoptant; }

    @Override
    public String toString() {
        return "Tier{id=" + id + ", name='" + name + "', tierart='" + tierart + "'}";
    }
}
