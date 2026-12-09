package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordRepository {

    private SessionFactory sessionFactory;

    public WordRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // Save one word and return the generated ID
    public int insertWord(String word, String definition) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            Word newWord = new Word(word, definition);
            session.persist(newWord);
            transaction.commit();
            return newWord.getID();
        } catch (Exception e) {
            transaction.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    // Save many words in one transaction
    public void insertMapOfWords(HashMap<String, String> words) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            for (Map.Entry<String, String> entry : words.entrySet()) {
                Word newWord = new Word(entry.getKey(), entry.getValue());
                session.persist(newWord);
            }
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    // Returns the word or null if it does not exist
    public Word getWordById(int id) {
        Session session = sessionFactory.openSession();
        try {
            return session.get(Word.class, id);
        } finally {
            session.close();
        }
    }

    // Returns all words or null if none exist
    public List<Word> getAllWords() {
        Session session = sessionFactory.openSession();
        try {
            return session.createQuery("from Word", Word.class).list();
        } finally {
            session.close();
        }
    }

    // Returns all words starting with the given letter or null if none exist
    public List<Word> getWordsStartingWith(String prefix) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Word where word like :prefix", Word.class)
                    .setParameter("prefix", prefix + "%")
                    .list();
        }
    }

    // Update an existing word
    public void updateWord(Word word) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            session.merge(word);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    // Returns true if the word was deleted, false if it did not exist
    public boolean deleteWordById(int id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            Word word = session.get(Word.class, id);
            if (word == null) {
                transaction.rollback();
                return false;
            }
            session.remove(word);
            transaction.commit();
            return true;
        } catch (Exception e) {
            transaction.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}
