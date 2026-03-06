package com.kce.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kce.entity.Book;
import com.kce.entity.BorrowRecord;
import com.kce.entity.Member;

public class LibraryService {

    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, Member> members = new HashMap<>();

    public void addBook(int id, String title, String author, int copies) {

        if (books.containsKey(id)) {
            System.out.println("Book ID already exists!");
            return;
        }

        Book book = new Book(id, title, author, copies);
        books.put(id, book);

        System.out.println("Book added successfully.");
    }

    public void registerMember(int id, String name) {

        if (members.containsKey(id)) {
            System.out.println("Member ID already exists!");
            return;
        }

        Member member = new Member(id, name);
        members.put(id, member);

        System.out.println("Member registered successfully.");
    }

    public void borrowBook(int memberId, int bookId) {

        Member member = members.get(memberId);
        Book book = books.get(bookId);

        if (member == null || book == null) {
            System.out.println("Member or Book not found!");
            return;
        }

        if (member.getBorrowedBooks().size() >= 3) {
            System.out.println("Borrow limit reached (max 3 books)");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available.");
            return;
        }

        for (BorrowRecord br : member.getBorrowedBooks()) {
            if (br.getBook().getBookId() == bookId) {
                System.out.println("You already borrowed this book.");
                return;
            }
        }

        BorrowRecord record = new BorrowRecord(book, LocalDate.now());

        member.getBorrowedBooks().add(record);
        member.increaseBorrowCount();

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        System.out.println("Book borrowed successfully.");
    }

    public void returnBook(int memberId, int bookId) {

        Member member = members.get(memberId);
        Book book = books.get(bookId);

        if (member == null || book == null) {
            System.out.println("Member or Book not found.");
            return;
        }

        BorrowRecord target = null;

        for (BorrowRecord br : member.getBorrowedBooks()) {
            if (br.getBook().getBookId() == bookId) {
                target = br;
                break;
            }
        }

        if (target == null) {
            System.out.println("This book was not borrowed by the member.");
            return;
        }

        LocalDate today = LocalDate.now();
        long overdueDays = ChronoUnit.DAYS.between(target.getDueDate(), today);

        if (overdueDays > 0) {
            long fine = overdueDays * 2;
            System.out.println("Overdue fine: Rs." + fine);
        }

        member.getBorrowedBooks().remove(target);
        book.setAvailableCopies(book.getAvailableCopies() + 1);

        System.out.println("Book returned successfully.");
    }

    public void searchBook(String keyword) {

        keyword = keyword.toLowerCase();

        for (Book b : books.values()) {

            if (b.getTitle().toLowerCase().contains(keyword) ||
                b.getAuthor().toLowerCase().contains(keyword)) {

                System.out.println("ID: " + b.getBookId()
                        + " Title: " + b.getTitle()
                        + " Author: " + b.getAuthor()
                        + " Available: " + b.getAvailableCopies());
            }
        }
    }

    public void memberReport(int memberId) {

        Member member = members.get(memberId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        for (BorrowRecord br : member.getBorrowedBooks()) {

            System.out.println("Book: " + br.getBook().getTitle());
            System.out.println("Borrow Date: " + br.getBorrowDate());
            System.out.println("Due Date: " + br.getDueDate());
            System.out.println("---------------");
        }
    }

    public void bookReport(int bookId) {

        Book book = books.get(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.println("Title: " + book.getTitle());
        System.out.println("Available Copies: " + book.getAvailableCopies());

        for (Member m : members.values()) {
            for (BorrowRecord br : m.getBorrowedBooks()) {

                if (br.getBook().getBookId() == bookId) {
                    System.out.println("Borrowed by: " + m.getName());
                }
            }
        }
    }

    public void topBorrowers() {

        List<Member> list = new ArrayList<>(members.values());

        list.sort((a, b) -> b.getTotalBorrowCount() - a.getTotalBorrowCount());

        for (Member m : list) {

            System.out.println(m.getName() + " -> Total Borrowed: "
                    + m.getTotalBorrowCount());
        }
    }
}