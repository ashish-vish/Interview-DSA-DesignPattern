package DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.ConcreteCreator;

import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.CreatorInterface.ShapeFactory;
import DesignPattern.FactoryDesignPattern.ProductConcrete.Circle;
import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;

public class CircleFactory implements ShapeFactory {

    @Override
    public Shape createShape() {
        return new Circle();
    }
}
