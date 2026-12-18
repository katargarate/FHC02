import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        // Startet Hibernate, liest persistence.xml + orm.xml und erzeugt das Schema
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tierheimPU");
        System.out.println("Mapping OK, Schema wurde erzeugt.");
        emf.close();
    }
}
