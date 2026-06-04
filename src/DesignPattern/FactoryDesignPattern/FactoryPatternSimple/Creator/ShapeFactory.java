package DesignPattern.FactoryDesignPattern.FactoryPatternSimple.Creator;

import DesignPattern.FactoryDesignPattern.ProductConcrete.Circle;
import DesignPattern.FactoryDesignPattern.ProductConcrete.Rectangle;
import DesignPattern.FactoryDesignPattern.ProductConcrete.Square;
import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;

public class ShapeFactory {

    public static Shape getShape(String shape){
        if (shape == null)
            return null;

        return switch (shape.toLowerCase()) {
            case "circle" -> new Circle();
            case "square" -> new Square();
            case "rectangle" -> new Rectangle();
            default -> throw new IllegalArgumentException("Unknown shape type");
        };
    }
}
