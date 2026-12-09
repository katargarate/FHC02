package Controller;


import Model.GeschenkEintrag;

import java.sql.*;

public class DBHelper {
    private Connection con;

    // == Verbindung ==

    public void openConnection() {
        try {
            con = DriverManager.getConnection("jdbc:sqlite:Geschenkverwaltungsdatenbank.db");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void closeConnection() {
        try {
            if (con != null) con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // == Setup ==

    // legt die Tabellen an (falls noch nicht vorhanden) und befüllt sie bei Bedarf mit Testdaten
    public void setup() {
        createTable();
    }

    private boolean istTabelleLeer(String tabellenname) {
        try (
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM " + tabellenname)
        ) {
            return rs.next() && rs.getInt(1) == 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return true;
        }
    }

    public void fillWithDummyDataIfEmpty() {
        if (!istTabelleLeer("GeschenkVerwaltung")) {
            return; // wenn GeschenkVerwaltung schon Daten hat, gehen wir davon aus, dass alles schon befüllt ist
        }

        // 1. Geschenkeinträge Objekte anlegen
        GeschenkEintrag eintrag1 = new GeschenkEintrag(0, "Alice", "Buch", true);
        GeschenkEintrag eintrag2 = new GeschenkEintrag(0, "Bob", "Spielzeug", true);
        GeschenkEintrag eintrag3 = new GeschenkEintrag(0, "Charlie", "Kleidung", false);

        // 2. Geschenkeinträge in die Datenbank einfügen
        insertGeschenk(eintrag1);
        insertGeschenk(eintrag2);
        insertGeschenk(eintrag3);

        // 3. Ausgabe der eingefügten Einträge
        System.out.println("Dummy-Daten wurden eingefügt:");
        displayAllEntries();
    }


    // == Tabellen erstellen ==

    public void createTable() {
        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS GeschenkVerwaltung (
                    ID INTEGER PRIMARY KEY AUTOINCREMENT,
                    name VARCHAR(75) NOT NULL,
                    geschenk VARCHAR(200) NOT NULL,
                    willTauschen BOOLEAN NOT NULL
                );
                """);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // gibt die generierte KDNR zurück, oder -1, falls es nicht geklappt hat
    public int insertGeschenk(GeschenkEintrag geschenkEintrag) {
        try (
                PreparedStatement pstmt = con.prepareStatement(
                        "INSERT INTO GeschenkVerwaltung (name, geschenk, willTauschen) VALUES (?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS
                )
        ) {
            pstmt.setString(1, geschenkEintrag.getName());
            pstmt.setString(2, geschenkEintrag.getGeschenk());
            pstmt.setBoolean(3, geschenkEintrag.isWillTauschen());

            // Ausführen und generierte Schlüssel abrufen
            pstmt.executeUpdate();

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                return generatedKeys.next() ? generatedKeys.getInt(1) : -1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }


    // gibt die Anzahl der geänderten Zeilen zurück
    public int updateGeschenk(GeschenkEintrag geschenkEintrag) {
        try (
                PreparedStatement pstmt = con.prepareStatement(
                        "UPDATE GeschenkVerwaltung SET name = ?, geschenk = ?, willTauschen = ? WHERE ID = ?"
                )
        ) {
            pstmt.setString(1, geschenkEintrag.getName());
            pstmt.setString(2, geschenkEintrag.getGeschenk());
            pstmt.setBoolean(3, geschenkEintrag.isWillTauschen());
            pstmt.setInt(4, geschenkEintrag.getId());

            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int deleteGeschenk(int id) {
        try (
                PreparedStatement pstmt = con.prepareStatement("DELETE FROM GeschenkVerwaltung WHERE ID = ?")
        ) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public GeschenkEintrag getGeschenk(int id) {
        try (
                PreparedStatement pstmt = con.prepareStatement("SELECT * FROM GeschenkVerwaltung WHERE ID = ?")
        ) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new GeschenkEintrag(
                        rs.getInt("ID"),
                        rs.getString("Name"),
                        rs.getString("Geschenk"),
                        rs.getBoolean("WillTauschen")
                );
            } else {
                System.out.printf("Geschenk Eintrag mit ID %d nicht gefunden.%n", id);
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }


    // wenn beide ids existieren, und beide reihen bei willTauschen true haben,
    // dann wird die erste reihe mit der zweiten getauscht
    public void geschenkTauschen(int id1, int id2) {
        try {
            con.setAutoCommit(false);

            // wir holen uns die beiden reihen
            GeschenkEintrag eintrag1 = getGeschenk(id1);
            GeschenkEintrag eintrag2 = getGeschenk(id2);

            if (eintrag1 != null && eintrag2 != null && eintrag1.isWillTauschen() && eintrag2.isWillTauschen()) {
                // wir tauschen die geschenke
                String tempGeschenk = eintrag1.getGeschenk();
                eintrag1 = new GeschenkEintrag(eintrag1.getId(), eintrag1.getName(), eintrag2.getGeschenk(), eintrag1.isWillTauschen());
                eintrag2 = new GeschenkEintrag(eintrag2.getId(), eintrag2.getName(), tempGeschenk, eintrag2.isWillTauschen());

                // wir updaten die beiden reihen
                updateGeschenk(eintrag1);
                updateGeschenk(eintrag2);

                con.commit();
                System.out.printf("Geschenke von ID %d und ID %d wurden erfolgreich getauscht.%n", id1, id2);
            } else {
                System.out.println("Tausch nicht möglich: Eine oder beide IDs existieren nicht oder sind nicht zum Tauschen bereit.");
                con.rollback();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                con.rollback();
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
        }
    }

    public void displayAllEntries() {
        try (
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM GeschenkVerwaltung")
        ) {
            System.out.println("\nAlle Geschenkeinträge:");
            while (rs.next()) {
                System.out.printf("ID: %d, Name: %s, Geschenk: %s, WillTauschen: %b%n",
                        rs.getInt("ID"),
                        rs.getString("Name"),
                        rs.getString("Geschenk"),
                        rs.getBoolean("WillTauschen"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}