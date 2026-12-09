import Controller.DBHelper;
import Model.GeschenkEintrag;

public class Main {
    static void main(String[] args) {
        DBHelper dbHelper = new DBHelper();

        // Datenbankverbindung öffnen und Tabellen anlegen falls sie noch nicht existieren
        dbHelper.openConnection();
        dbHelper.setup();

        dbHelper.fillWithDummyDataIfEmpty();

        // -- Alle Funktionalitäten testen --

        // 1. Tausch der Geschenke von Alice und Bob
        System.out.println("\n--Tausche Geschenke von Alice (ID 1) und Bob (ID 2):");
        dbHelper.geschenkTauschen(1, 2);
        dbHelper.displayAllEntries();

        //2. Tauschversuch von Alice (ID 1) und Charlie (ID 3), der fehlschlagen sollte
        System.out.println("\n--Versuche Geschenke von Alice (ID 1) und Charlie (ID 3) zu tauschen:");
        dbHelper.geschenkTauschen(1, 3);
        dbHelper.displayAllEntries();

        // 3. Tauschversuch von nicht existierenden IDs
        System.out.println("\n--Versuche Geschenke von nicht existierende IDs 99 und existierende 1 zu tauschen:");
        dbHelper.geschenkTauschen(99, 1);
        dbHelper.displayAllEntries();

        // 4. Löschen eines Eintrags
        System.out.println("\n--Lösche Eintrag mit ID 2 (Bob):");
        dbHelper.deleteGeschenk(2);
        dbHelper.displayAllEntries();

        // 5. Update eines Eintrags
        System.out.println("\n--Update Eintrag mit ID 1 (Alice):");
        GeschenkEintrag aktualisiert = new GeschenkEintrag(1, "Alice", "Neues Buch", true);
        dbHelper.updateGeschenk(aktualisiert);
        dbHelper.displayAllEntries();

        // Datenbankverbindung schließen, damit Ressourcen freigegeben werden
        dbHelper.closeConnection();
    }
}