package DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.ConcreteCreator;

import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.CreatorInterface.ShapeFactory;
import DesignPattern.FactoryDesignPattern.ProductConcrete.Rectangle;
import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;

public class RectangleFactory implements ShapeFactory {

    @Override
    public Shape createShape() {
        return new Rectangle();
    }
}
