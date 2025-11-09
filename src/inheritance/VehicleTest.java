/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author Chisholunnajwa
 */
    class Vehicle {
    String brand;

    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car " + brand + " is starting...");
    }
}

class Motorcycle extends Vehicle {
    @Override
    void start() {
        System.out.println("Motorcycle " + brand + " is starting...");
    }
}

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[2];
        
        Car car = new Car();
        car.brand = "Toyota";
        
        Motorcycle moto = new Motorcycle();
        moto.brand = "Honda";

        vehicles[0] = car;
        vehicles[1] = moto;

        for (Vehicle v : vehicles) {
            v.start();
        }
    }
}