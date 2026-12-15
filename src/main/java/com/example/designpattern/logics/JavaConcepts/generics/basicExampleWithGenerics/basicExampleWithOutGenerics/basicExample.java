package com.example.designpattern.logics.JavaConcepts.generics.basicExampleWithGenerics.basicExampleWithOutGenerics;

import com.example.designpattern.logics.JavaConcepts.generics.basicExampleWithOutGenerics.Glass;
import com.example.designpattern.logics.JavaConcepts.generics.basicExampleWithOutGenerics.Water;

public class basicExample {

    public static void main(String[] args) {
        Water water = new Water();
        Glass glass = new Glass(water);


        Water water1= (Water) glass.getLiquid();
        System.out.println("Result : " + water1);
    }
}
