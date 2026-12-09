package org.example;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    public static void main(String[] args) {
        // Set Hibernate logging level to SEVERE to reduce console output
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);

        // Initialize Hibernate and create a SessionFactory
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // Create a hashmap of words and definitions
        HashMap<String, String> words = new HashMap<>();
        words.put("World", "The earth, together with all of its countries and peoples");
        words.put("Java", "A high-level programming language");
        words.put("Hibernate", "An object-relational mapping tool for Java");
        words.put("Dictionary", "A reference book containing words and their meanings");
        words.put("Database", "An organized collection of data");

        try {
            WordRepository repository = new WordRepository(sessionFactory);

            System.out.println("--- Adding 1 word (Hello) ---");
            int helloId = repository.insertWord("Hello", "A greeting");

            System.out.println("\n--- Adding multiple words (Word, Java, Hibernate, Dictionary, Database) ---");
            repository.insertMapOfWords(words);

            System.out.println("\n--- Displaying all words ---");
            printWords(repository.getAllWords());

            System.out.println("\n--- Displaying all words starting with 'D' ---");
            printWords(repository.getWordsStartingWith("D"));

            System.out.println("\n--- Getting word by ID " + helloId + " ---");
            Word word = repository.getWordById(helloId);
            if (word != null) {
                System.out.println(word);
            } else {
                System.out.println("Word not found.");
            }

            System.out.println("\n--- Updating word (Hello's definition)  ---");
            if (word != null) {
                word.setDefinition("A common greeting or expression of goodwill");
                repository.updateWord(word);
                System.out.println(repository.getWordById(helloId));
            }

            System.out.println("\n--- Get non-existing word (ID 99999) ---");
            Word missing = repository.getWordById(99999);
            if (missing == null) {
                System.out.println("Word with ID 99999 not found.");
            }

            System.out.println("\n--- Deleting word " + helloId + " ---");
            if (repository.deleteWordById(helloId)) {
                System.out.println("Deleted.");
            } else {
                System.out.println("Could not be deleted.");
            }

            System.out.println("\n--- Displaying all words after deletion ---");
            printWords(repository.getAllWords());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sessionFactory.close();
        }
    }

    // Helper method to print a list of words
    private static void printWords(List<Word> words) {
        for (Word w : words) {
            System.out.println(w);
        }
    }
}