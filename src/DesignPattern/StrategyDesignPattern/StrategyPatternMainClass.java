package DesignPattern.StrategyDesignPattern;

import DesignPattern.StrategyDesignPattern.concretestratery.RectangleArea;
import DesignPattern.StrategyDesignPattern.concretestratery.SquareArea;
import DesignPattern.StrategyDesignPattern.concretestratery.TriangleArea;
import DesignPattern.StrategyDesignPattern.context.AreaContext;
import DesignPattern.StrategyDesignPattern.strategyinterface.AreaStrategy;

public class StrategyPatternMainClass {
    static void main() {
        AreaStrategy squareStrategy = new SquareArea(5);
        AreaStrategy rectangleStrategy = new RectangleArea(2,3);
        AreaStrategy triangleArea = new TriangleArea(2, 3);

        AreaContext areaContext = new AreaContext();
        areaContext.setAreaStrategy(squareStrategy);
        System.out.println("SQUARE AREA -> "+areaContext.calculateArea());

        areaContext.setAreaStrategy(rectangleStrategy);
        System.out.println("RECTANGLE AREA -> "+areaContext.calculateArea());

        areaContext.setAreaStrategy(triangleArea);
        System.out.println("TRIANGLE AREA -> "+areaContext.calculateArea());
    }
}
