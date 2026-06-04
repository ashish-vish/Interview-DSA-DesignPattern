package DesignPattern.SingltonDesignPattern;

public class DriverClass {
    static void main() {
        EarlySingleton earlyInstance = EarlySingleton.getInstance();
        LazySingleton lazyInstance = LazySingleton.getInstance();

        earlyInstance.showMessage();
        lazyInstance.showMessage();

    }
}
