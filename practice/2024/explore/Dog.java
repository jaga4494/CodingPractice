package com.example.explore;
public class Dog extends Animal {
    private String breed;





    // Dog() {
    //     // System.out.println("dog default cons");
    // }

    // Dog(String name, int number) {
    //     super(name, number);

    // }

    Dog(String name, int number, String breed) {
        super(name, number);

        System.out.println("dog 2 arg cons");
        this.breed = breed;
    }




    // Dog(String name, int number) {
        
    //     super();
    // }


    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return this.name + "---" + this.number + "---" + this.breed;
    }
}