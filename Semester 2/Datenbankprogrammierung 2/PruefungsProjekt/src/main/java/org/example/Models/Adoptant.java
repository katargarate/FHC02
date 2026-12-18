package org.example.Models;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "adoptant")
public class Adoptant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "adoptant_id")
    private Long id;

    @Column(name = "vorname", nullable = false, length = 75)
    private String vorname;

    @Column(name = "nachname", nullable = false, length = 75)
    private String nachname;

    @Column(name = "email", nullable = false, length = 150)
    private String email;

    @Column(name = "telefon", nullable = false, length = 15)
    private String telefon;

    // 1:n, bidirektional: inverse Seite (mappedBy), LAZY ist der Standard
    @OneToMany(mappedBy = "adoptant")
    private List<Tier> adoptierteTiere = new ArrayList<>();

    // n:m, unidirektional ueber die Join-Tabelle "patenschaft"
    @ManyToMany
    @JoinTable(name = "patenschaft",
            joinColumns = @JoinColumn(name = "adoptant_id"),
            inverseJoinColumns = @JoinColumn(name = "tier_id"))
    private Set<Tier> patenTiere = new HashSet<>();

    public Adoptant() {
    }

    public Adoptant(String vorname, String nachname, String email, String telefon) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.email = email;
        this.telefon = telefon;
    }

    /** Haelt beide Seiten der bidirektionalen Beziehung synchron. */
    public void addAdoptiertesTier(Tier tier) {
        adoptierteTiere.add(tier);
        tier.setAdoptant(this);
        tier.setAdoptiert(true);
    }

    public void addPatenTier(Tier tier) {
        patenTiere.add(tier);
    }

    public Long getId() { return id; }

    public String getVorname() { return vorname; }
    public void setVorname(String vorname) { this.vorname = vorname; }

    public String getNachname() { return nachname; }
    public void setNachname(String nachname) { this.nachname = nachname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public List<Tier> getAdoptierteTiere() { return adoptierteTiere; }
    public Set<Tier> getPatenTiere() { return patenTiere; }

    @Override
    public String toString() {
        return "Adoptant{id=" + id + ", " + vorname + " " + nachname + "}";
    }
}
