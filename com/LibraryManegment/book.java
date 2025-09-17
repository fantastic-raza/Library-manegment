package com.LibraryManegment;

public final class book {

    int bookid;
    String nameOfBook;
    String nameOfAurthor;
    boolean available;

    public book (int bookid,String nameOfBook,String nameOfAurthor){
        this.bookid=bookid;
        this.nameOfBook=nameOfBook;
        this.nameOfAurthor=nameOfAurthor;
        this.available=true;
    }

    public void display(){
        System.out.println(bookid + "|" + nameOfAurthor+"|"+(available?"Available":"published"));
    }


}