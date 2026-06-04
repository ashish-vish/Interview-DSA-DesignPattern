package DesignPattern.FactoryDesignPattern.ProductConcrete;

import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;

public class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing Circle!!");
    }
}
