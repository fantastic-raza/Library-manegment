package com.LibraryManegment;

public class student extends members{
    public student(int id , String name){
        super(id, name);
    }

    @Override
    public int getlimit() {
        return 4;
    }

}
