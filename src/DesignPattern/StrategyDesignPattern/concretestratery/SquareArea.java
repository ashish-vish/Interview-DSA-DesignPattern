package DesignPattern.StrategyDesignPattern.concretestratery;

import DesignPattern.StrategyDesignPattern.strategyinterface.AreaStrategy;


public class SquareArea implements AreaStrategy{
    private int side;
    public SquareArea(int side){
        this.side=side;
    }
    @Override
    public Double calculateArea() {
        return (double) (side*side);
    }
}
