package DesignPattern.FactoryDesignPattern.ProductConcrete;

import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;


public class Square implements Shape{
    @Override
    public void draw() {
        System.out.println("Drawing Square!!");
    }
}
