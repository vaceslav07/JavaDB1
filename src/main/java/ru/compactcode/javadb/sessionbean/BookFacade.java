package ru.compactcode.javadb.sessionbean;

import ru.compactcode.javadb.entities.Book;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

@Stateless
public class BookFacade {
    @PersistenceContext(unitName = "JavaDBPU")
    private EntityManager em;

    public void create(Book book) {
        em.persist(book);
    }

    public void edit(Book book) {
        em.merge(book);
    }

    public void remove(Book book) {
        em.remove(em.merge(book));
    }

    public Book find(Object id) {
        return em.find(Book.class, id);
    }

    public List<Book> findAll() {
        Query query = em.createNamedQuery("Book.findAll");
        return query.getResultList();
    }

    public List<Book> findRange(int[] range) {
        Query query = em.createNamedQuery("Book.findAll");
        query.setFirstResult(range[0]);
        query.setMaxResults(range[1] - range[0]);
        return query.getResultList();
    }

    public int count() {
        Query query = em.createQuery("SELECT COUNT(b) FROM Book b");
        return ((Long) query.getSingleResult()).intValue();
    }

    public List<Book> findByTitle(String title) {
        Query query = em.createNamedQuery("Book.findByTitle");
        query.setParameter("title", title);
        return query.getResultList();
    }

    public List<Book> findByAuthor(String author) {
        Query query = em.createNamedQuery("Book.findByAuthor");
        query.setParameter("author", author);
        return query.getResultList();
    }
}
