package DesignPattern.StrategyDesignPattern.concretestratery;

import DesignPattern.StrategyDesignPattern.strategyinterface.AreaStrategy;

public class RectangleArea implements AreaStrategy {

    private final int length;
    private final int width;

    public RectangleArea(int length,int width){
        this.length=length;
        this.width=width;
    }
    @Override
    public Double calculateArea() {
        return (double) (length*width);
    }
}
