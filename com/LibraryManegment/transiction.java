package com.LibraryManegment;

import java.time.LocalDate;

public class transiction {
    int bookId;
    int memberId;
    LocalDate issuedate;
    LocalDate returnDate;

    public transiction(int bookId, int memberId, LocalDate issuedate, LocalDate returnDate){

        this.bookId=bookId;
        this.memberId=memberId;
        this.issuedate=issuedate;
        this.returnDate=returnDate;

    }

    public void display(){
        System.out.println("Book Id:"+bookId +"Membe Id:"+memberId+"Issue Date:"+issuedate+"Return Date"+returnDate);
    }
}
