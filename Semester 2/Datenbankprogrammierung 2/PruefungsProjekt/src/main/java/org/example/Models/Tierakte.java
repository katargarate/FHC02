package org.example.Models;

/**
 * Bewusst OHNE JPA-Annotationen: das komplette Mapping steht in META-INF/orm.xml.
 */
public class Tierakte {

    private Long id;
    private Long chipNummer;
    private Impfstatus impfstatus;
    private Double gewicht;
    private String bemerkung;
    private Tier tier;

    public Tierakte() {
    }

    public Tierakte(Tier tier, Long chipNummer, Impfstatus impfstatus, Double gewicht) {
        this.tier = tier;
        this.chipNummer = chipNummer;
        this.impfstatus = impfstatus;
        this.gewicht = gewicht;
    }

    public Long getId() { return id; }

    public Long getChipNummer() { return chipNummer; }
    public void setChipNummer(Long chipNummer) { this.chipNummer = chipNummer; }

    public Impfstatus getImpfstatus() { return impfstatus; }
    public void setImpfstatus(Impfstatus impfstatus) { this.impfstatus = impfstatus; }

    public Double getGewicht() { return gewicht; }
    public void setGewicht(Double gewicht) { this.gewicht = gewicht; }

    public String getBemerkung() { return bemerkung; }
    public void setBemerkung(String bemerkung) { this.bemerkung = bemerkung; }

    public Tier getTier() { return tier; }
    public void setTier(Tier tier) { this.tier = tier; }
}
