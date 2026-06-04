package DesignPattern.StrategyDesignPattern.context;

import DesignPattern.StrategyDesignPattern.strategyinterface.AreaStrategy;

public class AreaContext {
    private AreaStrategy areaStrategy;

    public void setAreaStrategy(AreaStrategy strategy){
        areaStrategy=strategy;
    }

    public double calculateArea(){
        return areaStrategy.calculateArea();
    }
}
