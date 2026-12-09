package Model;

import jakarta.persistence;

@Entity
@Table(name = "GeschenkVerwaltung")
public class GeschenkEintrag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String geschenk;
    private boolean willTauschen;

    public GeschenkEintrag(int id, String name, String geschenk, boolean willTauschen) {
        this.id = id;
        this.name = name;
        this.geschenk = geschenk;
        this.willTauschen = willTauschen;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGeschenk() {
        return geschenk;
    }

    public boolean isWillTauschen() {
        return willTauschen;
    }
}
