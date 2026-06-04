package DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.ConcreteCreator;

import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.CreatorInterface.ShapeFactory;
import DesignPattern.FactoryDesignPattern.ProductConcrete.Square;
import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;

public class SquareFactory implements ShapeFactory {

    @Override
    public Shape createShape() {
        return new Square();
    }
}
