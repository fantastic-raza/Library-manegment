package com.LibraryManegment;

public class teacher extends members{
    public teacher(int id, String name){
        super(id,name);
    }

    @Override
    public int getlimit() {
        return 6;
    }
}
