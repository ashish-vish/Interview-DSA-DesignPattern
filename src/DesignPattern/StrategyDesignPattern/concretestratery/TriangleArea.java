package DesignPattern.StrategyDesignPattern.concretestratery;

import DesignPattern.StrategyDesignPattern.strategyinterface.AreaStrategy;


public class TriangleArea implements AreaStrategy{
    private int length;
    private int height;

    public TriangleArea(int length, int height){
        this.length=length;
        this.height=height;
    }

    @Override
    public Double calculateArea() {
        return 0.5 * length * height;
    }
}
