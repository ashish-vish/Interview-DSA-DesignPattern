package DesignPattern.FactoryDesignPattern.FactoryPatternSimple;

import DesignPattern.FactoryDesignPattern.FactoryPatternSimple.Creator.ShapeFactory;
import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;

public class FactoryPatternSimplerDriver {
    static void main() {
        Shape circle = ShapeFactory.getShape("circle");
        circle.draw();
        Shape rectangle = ShapeFactory.getShape("rectangle");
        rectangle.draw();
    }
}
