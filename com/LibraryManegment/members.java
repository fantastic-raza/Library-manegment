package com.LibraryManegment;

public  abstract class members {
    int id;
    String name;

    public members(int id,String name){
        this.id=id;
        this.name=name;
    }

    public abstract int getlimit();

    public void display(){
        System.out.println(id+"|"+name);
    }
}


