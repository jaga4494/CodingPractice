package com.example.explore;
class Animal {

    public String publicField = "Public Field";
    protected String name;
    protected int number;



    // Animal(){
    //     System.out.println("animal default cons");
    // }

protected void print() {
    //
}

    Animal(String name, int number) {
        System.out.println("animal 2 arg cons");
        this.name = name;
        this.number = number;
    }
}