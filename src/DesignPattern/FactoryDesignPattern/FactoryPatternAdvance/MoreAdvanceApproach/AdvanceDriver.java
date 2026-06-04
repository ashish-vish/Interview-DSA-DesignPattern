package DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.MoreAdvanceApproach;

import DesignPattern.FactoryDesignPattern.FactoryPatternAdvance.CreatorInterface.ShapeFactory;
import DesignPattern.FactoryDesignPattern.ProductInterface.Shape;

import java.util.Scanner;

public class AdvanceDriver {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int input = 0;
        while (true) {
            System.out.println("Select 1 for circle");
            System.out.println("Select 2 for square");
            System.out.println("Select 3 for rectangle");
            System.out.println("Select 4 to exit");

            input = sc.nextInt();
            if (input == 4) {
                System.out.println("Exiting the program.");
                sc.close();
                return;
            } else if (input < 1 || input > 4) {
                System.out.println("Invalid selection. Please try again.");
            } else {
                ShapeFactory shapeFactory = FactoryProvider.getShapeFactory(input);
                Shape shape = shapeFactory.createShape();
                shape.draw();
            }
        }
    }
}
