package org.example;

import org.example.adapter.FahrenheitSensor;
import org.example.adapter.SensorAdapter;
import org.example.adapter.TemperatureProvider;
import org.example.builder.Person;
import org.example.chain_of_responsibilities.Handler;
import org.example.chain_of_responsibilities.NegativeNumberHandler;
import org.example.chain_of_responsibilities.PositiveNumberHandler;
import org.example.chain_of_responsibilities.ZeroNumberHandler;
import org.example.decorator.Coffee;
import org.example.decorator.MilkDecorator;
import org.example.decorator.SimpleCoffee;
import org.example.decorator.SugarDecorator;
import org.example.proxy.CarInterfaceProxy;
import org.example.proxy.CarInterface;
import org.example.strategy.CreditCardPayment;
import org.example.strategy.QRCodePayment;
import org.example.strategy.ShoppingCart;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // decorator
        Coffee order = new SimpleCoffee();
        order = new MilkDecorator(order);
        order = new SugarDecorator(order);

        System.out.println(order.getDescription());
        System.out.println(order.getCost());


        // strategy
        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456"));
        cart.checkout(150.00);
        cart.setPaymentStrategy(new QRCodePayment("QR1234567890"));
        cart.checkout(75.50);


        // chain of responsibilities
        Handler negativeHandler = new NegativeNumberHandler();
        Handler zeroHandler = new ZeroNumberHandler();
        Handler positiveHandler = new PositiveNumberHandler();

        negativeHandler.setNext(zeroHandler);
        zeroHandler.setNext(positiveHandler);

        negativeHandler.handleRequest(-5);
        zeroHandler.handleRequest(0);
        positiveHandler.handleRequest(7);


        // builder
        Person person = new Person.Builder()
                .withName("Иван")
                .withSurname("Петров")
                .withAge(30)
                .withHeight(180)
                .withWeight(75)
                .build();


        // proxy
        CarInterface car = new CarInterfaceProxy();
        car.drive();


        // adapter
        FahrenheitSensor sensor = new FahrenheitSensor(98.6);
        TemperatureProvider provider = new SensorAdapter(sensor);
        System.out.println("Temperature: " + String.format("%.1f", provider.getTemperatureCelsius()) + " C"); 


    }
}