package DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.MoreAdvanceApproach;

import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.ConcreteCreator.CircleFactory;
import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.ConcreteCreator.RectangleFactory;
import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.ConcreteCreator.SquareFactory;
import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.CreatorInterface.ShapeFactory;

/**
SINCE IN ADVANCE VERSION, CLIENT CODE (DRIVER CLASS) DIRECTLY CREATING CONCRETE CREATOR FACTORY OBJECT
 e.g. ShapeFactory factory = new CircleFactory();
 SO CLIENT STILL KNOW INTERNAL IMPLEMENTATION OF CONCRETE FACTORY CLASSES
 IT CAN BE FURTHER IMPROVED USING FACTORY PROVIDER
 */
public class FactoryProvider {
    public static ShapeFactory getShapeFactory(int input){
        return switch (input) {
            case 1 -> new CircleFactory();
            case 2 -> new RectangleFactory();
            case 3 -> new SquareFactory();
            default -> null;
        };
    }
}
