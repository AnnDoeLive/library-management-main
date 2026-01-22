package library.example;

import library.dao.BookDAO;

public class Main {
    public static void main(String[] args) {

        BookDAO dao = new BookDAO();
        System.out.println(dao.getAll());
        System.out.println(dao.getById(1));
    }
}
