package DesignPattern.FactoryDesignPattern.FactoryPatternAdvance;

import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.ConcreteCreator.CircleFactory;
import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.ConcreteCreator.RectangleFactory;
import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.ConcreteCreator.SquareFactory;
import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.CreatorInterface.ShapeFactory;
import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;

import java.util.Scanner;

public class FactoryPatternDriver {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int input = 0;
        while (true){
            System.out.println("Select 1 for circle");
            System.out.println("Select 2 for square");
            System.out.println("Select 3 for rectangle");
            System.out.println("Select 4 to exit");

            input = sc.nextInt();

            switch (input){
                case 1 : {
                    ShapeFactory factory = new CircleFactory();
                    Shape shape = factory.createShape();
                    shape.draw();
                    break;
                }
                case 2: {
                    ShapeFactory factory = new SquareFactory();
                    Shape shape = factory.createShape();
                    shape.draw();
                    break;
                }
                case 3: {
                    ShapeFactory factory = new RectangleFactory();
                    Shape shape = factory.createShape();
                    shape.draw();
                    break;
                }
                case 4: {
                    System.out.println("Exiting the program.");
                    sc.close();
                    return;
                }
                default: {
                    System.out.println("Invalid selection. Please try again.");
                    break;
                }
            }
        }
    }
}
