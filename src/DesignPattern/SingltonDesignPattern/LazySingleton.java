package DesignPattern.SingltonDesignPattern;

public class LazySingleton {
    private static LazySingleton instance;

    private LazySingleton(){
    }

    public static LazySingleton getInstance(){
        if(instance == null){
            instance = new LazySingleton();
            return instance;
        }else {
            return instance;
        }
    }

    public void showMessage(){
        System.out.println("Hello!! This is Lazy initialization of Singleton Design Pattern");
    }
}
