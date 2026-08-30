package org.example.proxy;

public class CarInterfaceProxy implements CarInterface {

    CarInterface car = new Reno();

    @Override
    public void drive() {
        System.out.println("proxy code");
        car.drive();
    }
}