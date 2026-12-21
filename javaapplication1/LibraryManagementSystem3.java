/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarymanagementsystem3;

/**
 *
 * @author DC
 */

//imported Libraries
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//public class extends GUI JFrame
public class LibraryManagementSystem3 extends JFrame {

    // ---------------------- Book Class ----------------------
    static class Book {
        private String title;
        private String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }

        @Override
        public String toString() {
            return "\"" + title + "\", \"" + author + "\"";
        }
    }

    // ---------------------- OperationLogger Class ----------------------
    static class OperationLogger {
        private Stack<String> history = new Stack<>();
        private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); //Date and time

        public void log(String message) {
            String date = LocalDateTime.now().format(formatter);
            history.push(message + " on " + date);
        }

        public void viewLogs() {
            if (history.isEmpty()) {
                System.out.println("No recent operations.");
                return;
            }
            System.out.println("Recent Operations:");
            for (String entry : history) {
                System.out.println("- " + entry);
            }
        }
    }

    // ---------------------- Library Class ----------------------
    static class Library {
        private List<Book> books = new ArrayList<>();
        private Queue<String> issuanceQueue = new LinkedList<>();
        private OperationLogger logger;

        public Library(OperationLogger logger) {
            this.logger = logger;
            seedBooks();
        }

        //Book and Authors Information
        private void seedBooks() {
            books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald"));
            books.add(new Book("1984", "George Orwell"));
            books.add(new Book("To Kill a Mockingbird", "Harper Lee"));
            books.add(new Book("Pride and Prejudice", "Jane Austen"));
            books.add(new Book("The Catcher in the Rye", "J.D. Salinger"));
            books.add(new Book("Dont Die", "Bryan Johnson"));
        }

        public void addBook(String title, String author) {
            books.add(new Book(title, author));
            logger.log("Added book: " + title);
            System.out.println("Book added successfully.");  //shows that book has been added
        }

        public void viewBooks() {
            if (books.isEmpty()) {
                System.out.println("No books available.");   //shows that book is not available
                return;
            }
            System.out.println("Books in Library:");
            for (Book book : books) {
                System.out.println(book);
            }
        }

        public void removeBook(String title) {
            Iterator<Book> iterator = books.iterator();
            while (iterator.hasNext()) {
                Book book = iterator.next();
                if (book.getTitle().equalsIgnoreCase(title)) {
                    iterator.remove();
                    logger.log("Removed book: " + title);
                    System.out.println("Book removed successfully.");   //shows that book has been removed
                    return;
                }
            }
            System.out.println("Book not found.");    //shows that book is not found
        }

        public void updateBook(String oldTitle, String newTitle, String newAuthor) {
            for (Book book : books) {
                if (book.getTitle().equalsIgnoreCase(oldTitle)) {
                    book.setTitle(newTitle);
                    book.setAuthor(newAuthor);
                    logger.log("Updated book: " + oldTitle + " to " + newTitle);
                    System.out.println("Book updated successfully.");    //shows that book has been updated
                    return;
                }
            }
            System.out.println("Book not found.");
        }

        public void searchBook(String title, String author) {
            for (Book book : books) {
                if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)) {
                    System.out.println("Book found: " + book);
                    logger.log("Searched and found book: " + title);
                    return;
                }
            }
            System.out.println("Book not found.");
            logger.log("Searched for book: " + title + " but not found");
        }

        public void issueBook(String title) {
            for (Book book : books) {
                if (book.getTitle().equalsIgnoreCase(title)) {
                    issuanceQueue.add(title);
                    logger.log("Requested issuance of book: " + title);
                    System.out.println("Book issuance request added.");
                    return;
                }
            }
            System.out.println("Book not available.");
        }

        public void processIssuance() {
            if (issuanceQueue.isEmpty()) {
                System.out.println("No pending issuance requests.");
                return;
            }
            String issuedBook = issuanceQueue.poll();
            logger.log("Issued book: " + issuedBook);
            System.out.println("Book issued: " + issuedBook);
        }

        public void returnBook(String title) {
            if (books.size() >= 100) {
                System.out.println("Library storage is full.");
                return;
            }
            books.add(new Book(title, "Unknown"));
            logger.log("Returned book: " + title);
            System.out.println("Book returned successfully.");
        }

        public void viewOperations() {
            logger.viewLogs();
        }
    }

    // ---------------------- GUI Components ----------------------
    private OperationLogger logger;
    private Library library;
    private JTextArea outputArea;
    private JTextField titleField, authorField;

    public LibraryManagementSystem3() {
        logger = new OperationLogger();
        library = new Library(logger);

        setTitle("Library Management System");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBounds(30, 20, 100, 25);
        add(titleLabel);

        titleField = new JTextField();
        titleField.setBounds(100, 20, 200, 25);
        add(titleField);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(30, 60, 100, 25);
        add(authorLabel);

        authorField = new JTextField();
        authorField.setBounds(100, 60, 200, 25);
        add(authorField);

        JButton addButton = new JButton("Add Book");
        addButton.setBounds(30, 100, 120, 30);
        add(addButton);

        JButton viewButton = new JButton("View Books");
        viewButton.setBounds(160, 100, 120, 30);
        add(viewButton);

        JButton removeButton = new JButton("Remove Book");
        removeButton.setBounds(290, 100, 140, 30);
        add(removeButton);

        JButton searchButton = new JButton("Search Book");
        searchButton.setBounds(440, 100, 140, 30);
        add(searchButton);

        JButton issueButton = new JButton("Issue Book");
        issueButton.setBounds(30, 140, 120, 30);
        add(issueButton);

        JButton returnButton = new JButton("Return Book");
        returnButton.setBounds(160, 140, 120, 30);
        add(returnButton);

        JButton logsButton = new JButton("View Logs");
        logsButton.setBounds(290, 140, 120, 30);
        add(logsButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBounds(30, 190, 620, 340);
        add(scrollPane);

        // ---------------------- Button Actions ----------------------
        addButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            if (!title.isEmpty() && !author.isEmpty()) {
                library.addBook(title, author);
                outputArea.setText("Book added: " + title);
            } else {
                outputArea.setText("Please enter both title and author.");
            }
        });

        viewButton.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Books in Library:\n");
            for (Book book : library.books) {
                sb.append("- ").append(book).append("\n");
            }
            outputArea.setText(sb.toString());
        });

        removeButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            if (!title.isEmpty()) {
                library.removeBook(title);
                outputArea.setText("Tried to remove book: " + title);
            } else {
                outputArea.setText("Enter a title to remove.");
            }
        });

        searchButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            if (!title.isEmpty() && !author.isEmpty()) {
                for (Book book : library.books) {
                    if (book.getTitle().equalsIgnoreCase(title) &&
                        book.getAuthor().equalsIgnoreCase(author)) {
                        outputArea.setText("Book found:\n" + book);
                        return;
                    }
                }
                outputArea.setText("Book not found.");
            } else {
                outputArea.setText("Enter title and author to search.");
            }
        });

        issueButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            if (!title.isEmpty()) {
                library.issueBook(title);
                library.processIssuance();
                outputArea.setText("Issued book: " + title);
            } else {
                outputArea.setText("Enter a title to issue.");
            }
        });

        returnButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            if (!title.isEmpty()) {
                library.returnBook(title);
                outputArea.setText("Returned book: " + title);
            } else {
                outputArea.setText("Enter a title to return.");
            }
        });

        logsButton.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Operation Logs:\n");
            for (String entry : library.logger.history) {
                sb.append("- ").append(entry).append("\n");
            }
            outputArea.setText(sb.toString());
        });

        setVisible(true);
    }

    // ---------------------- Main ----------------------
    public static void main(String[] args) {
        new LibraryManagementSystem3();
    }
}
