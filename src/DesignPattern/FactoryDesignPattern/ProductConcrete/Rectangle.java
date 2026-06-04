package DesignPattern.FactoryDesignPattern.ProductConcrete;

import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;


public class Rectangle implements Shape{
    @Override
    public void draw() {
        System.out.println("Drawing Rectangle!!");
    }
}
