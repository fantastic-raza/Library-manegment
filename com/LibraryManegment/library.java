package com.LibraryManegment;

import java.time.LocalDate;

public class library implements issueable {

    book books[] = new book[100];
    members member[] = new members[100];
    transiction transictions[] = new transiction[100];

    int bookcount = 0;
    int membercount = 0;
    int transactioncount = 0;

    public void addbook(int bookid, String nameOfBook, String nameOfAurthor) {
        books[bookcount++] = new book(bookid, nameOfBook, nameOfAurthor);
        System.out.println("book added:" + nameOfBook);
    }

    public void addmemberteacher(int id, String name) {
        member[membercount++] = new teacher(id, name);
        System.out.println("teacher added:" + name);

    }

    public void addmemberstudent(int id, String name) {
        member[membercount++] = new student(id, name);
        System.out.println("member added:" + name);

    }

    @Override
    public void issuebook(int id, int memberId) {
        for (int i = 0; i < bookcount; i++) {
            if (id == books[i].bookid && books[i].available) {
                books[i].available = false;
                LocalDate issue = LocalDate.now();
                LocalDate returning = issue.plusDays(7);
                transictions[transactioncount++] = new transiction(id, memberId, issue, returning);
                System.out.println("book issued");
                return;
            }
        }
        System.out.println("this book is not available or already issued");
    }

    @Override
    public void returnbook(int id) {
        for (int i = 0; i < bookcount; i++) {
            if (id == books[i].bookid) {
                books[i].available = true;
                return;
            }
        }
        System.out.println("book not found!");
    }

    public void showAvailableBooks() {
        for (int i = 0; i < bookcount; i++) {
            if (books[i].available) books[i].display();
        }
    }

    public void history() {
        for (int i = 0; i < transactioncount; i++) {
            transictions[i].display();
        }
    }
}