package org.example;

public class Trip {
    public int id;
    public int driverId;
    public int passengerId;
    public String fromAddress;
    public String toAddress;
    public double price;

    public Trip(int id, int driverId, int passengerId, String fromAddress, String toAddress, double price) {
        this.id = id;
        this.driverId = driverId;
        this.passengerId = passengerId;
        this.fromAddress = fromAddress;
        this.toAddress = toAddress;
        this.price = price;
    }
}