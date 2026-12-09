package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class MainGeschenkverwaltung {

    private static SessionFactory sessionFactory = null;

    public static void main(String[] args) {
        sessionFactory = new Configuration()
                .configure()
                .buildSessionFactory();

        try {
            // 1. Insert
            Geschenk g1 = new Geschenk("Anna", "DVD");
            insertGeschenk(g1);
            displayAllGeschenke();

            // 2. Read: wir suchen nach der ID, die uns die DB beim Insert gegeben hat
            //    (nicht fix "1", die DB enthält vielleicht schon andere Einträge)
            Geschenk g2 = getGeschenkById(g1.getId());
            if (g2 != null) {
                System.out.println("Geschenk mit ID " + g1.getId() + " gefunden: " + g2);
            } else {
                System.err.println("Fehler: Geschenk mit ID " + g1.getId() + " konnte nicht gefunden werden.");
            }

            // 3. Read einer nicht existierenden ID
            if (getGeschenkById(99999) == null) {
                System.err.println("Fehler: Geschenk mit ID 99999 existiert nicht (erwartet).");
            }

            // 4. Update: g1 ist detached (die Session vom Insert ist zu)
            g1.setGeschenk("Blu-ray");
            updateGeschenk(g1);
            displayAllGeschenke();

            // 5. Delete
            deleteGeschenkById(g1.getId());
            displayAllGeschenke();

            // 6. Noch ein Insert
            Geschenk g3 = new Geschenk("Max", "Buch");
            insertGeschenk(g3);
            displayAllGeschenke();

            // 7. Delete einer nicht existierenden ID
            deleteGeschenkById(99999);
            displayAllGeschenke();

        } finally {
            sessionFactory.close();
        }
    }

    public static void insertGeschenk(Geschenk geschenk) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(geschenk); // danach ist die generierte ID im Objekt
            transaction.commit();
            System.out.println("Geschenk erfolgreich gespeichert!");
            System.out.println("Geschenk-ID: " + geschenk.getId());
        }
    }

    public static Geschenk getGeschenkById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Geschenk.class, id); // null, wenn nicht gefunden
        }
    }

    public static void updateGeschenk(Geschenk geschenk) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.merge(geschenk); // Detached-Objekt in die Session übernehmen -> UPDATE
            transaction.commit();
            System.out.println("Geschenk mit ID " + geschenk.getId() + " aktualisiert.");
        }
    }

    public static void deleteGeschenkById(int id) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            Geschenk geschenk = session.get(Geschenk.class, id);
            if (geschenk != null) {
                session.remove(geschenk);
                transaction.commit();
                System.out.println("Geschenk mit ID " + id + " gelöscht.");
            } else {
                transaction.rollback();
                System.err.println("Fehler: Löschen nicht möglich, ID " + id + " existiert nicht.");
            }
        }
    }

    public static void displayAllGeschenke() {
        try (Session session = sessionFactory.openSession()) {
            List<Geschenk> geschenke = session
                    .createQuery("select g from Geschenk g", Geschenk.class)
                    .list();
            System.out.println("\nAlle Geschenke:");
            for (Geschenk g : geschenke) {
                System.out.println(g);
            }
        }
    }
}
