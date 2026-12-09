package org.example;
import jakarta.persistence.*;

@Entity
public class Word {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // automatische Generierung der ID
    private Integer ID; // Integer statt int, damit Hibernate null als default value setzen kann
    private String word;
    private String definition;

    public Word(int ID, String word, String definition) {
        this.ID = ID;
        this.word = word;
        this.definition = definition;
    }

    public Word(String word, String definition) {
        this.word = word;
        this.definition = definition;
    }

    // empty constructor for Hibernate
    public Word() {

    }

    @Override
    public String toString() {
       return String.format("%d - %s: %s", ID, word, definition);
    }


    /**
     * Getters und Setters for the attributes
     */

    public Integer getID() {
        return ID;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }


}
