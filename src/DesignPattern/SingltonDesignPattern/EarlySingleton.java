package DesignPattern.SingltonDesignPattern;

public class EarlySingleton {

    private static final EarlySingleton instance = new EarlySingleton();

    private EarlySingleton(){
    }

    public static EarlySingleton getInstance(){
        return instance;
    }

    public void showMessage(){
        System.out.println("Hello!! This is Early initialization of Singleton Design Pattern");
    }
}
