/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Vehicles.java to edit this template
 */
package vehicle;

/**
 *
 * @author STSambo
 */

    /**
     * @param args the command line arguments
     */
// Parent class
class Vehicle {
    private String brand;
    private int year;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}

// Child class
class Car extends Vehicle {
    private String fuelType;

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public void displayInfo() {
        System.out.println("Car Information:");
        System.out.println("Brand: " + getBrand());
        System.out.println("Year: " + getYear());
        System.out.println("Fuel Type: " + getFuelType());
    }
}

// Main class
public class Vehicles {
    public static void main(String[] args) {

        Car car = new Car();

        car.setBrand("Toyota");
        car.setYear(2022);
        car.setFuelType("Petrol");

        car.displayInfo();
    }
}
