package ru.compactcode.javadb.controller;

import ru.compactcode.javadb.entities.Book;
import ru.compactcode.javadb.sessionbean.BookFacade;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "bookController")
@SessionScoped
public class BookController implements Serializable {
    private static final long serialVersionUID = 1L;

    @EJB
    private BookFacade bookFacade;

    private List<Book> bookList;
    private Book current;
    private Book selected;

    public BookController() {
    }

    @PostConstruct
    public void init() {
        bookList = new ArrayList<>();
    }

    public void refreshList() {
        try {
            bookList = bookFacade.findAll();
        } catch (Exception e) {
            bookList = new ArrayList<>();
        }
    }

    public List<Book> getBookList() {
        if (bookList == null || bookList.isEmpty()) {
            refreshList();
        }
        return bookList;
    }

    public String prepareCreate() {
        current = new Book();
        return "create";
    }

    public String create() {
        try {
            bookFacade.create(current);
            addSuccessMessage("Book added successfully");
            refreshList();
            return "list";
        } catch (Exception e) {
            addErrorMessage("Error creating book: " + e.getMessage());
            return null;
        }
    }

    public String prepareEdit() {
        if (selected != null) {
            current = selected;
            return "edit";
        }
        return null;
    }

    public String update() {
        try {
            bookFacade.edit(current);
            addSuccessMessage("Book updated successfully");
            refreshList();
            return "list";
        } catch (Exception e) {
            addErrorMessage("Error updating book: " + e.getMessage());
            return null;
        }
    }

    public String delete() {
        try {
            bookFacade.remove(selected);
            addSuccessMessage("Book deleted successfully");
            refreshList();
            return "list";
        } catch (Exception e) {
            addErrorMessage("Error deleting book: " + e.getMessage());
            return null;
        }
    }

    public void addSuccessMessage(String msg) {
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, msg, msg);
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);
    }

    public void addErrorMessage(String msg) {
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, msg);
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);
    }

    public void setBookList(List<Book> bookList) {
        this.bookList = bookList;
    }

    public Book getCurrent() {
        return current;
    }

    public void setCurrent(Book current) {
        this.current = current;
    }

    public Book getSelected() {
        return selected;
    }

    public void setSelected(Book selected) {
        this.selected = selected;
    }

    public BookFacade getBookFacade() {
        return bookFacade;
    }

    public void setBookFacade(BookFacade bookFacade) {
        this.bookFacade = bookFacade;
    }
}
