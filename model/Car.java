package model;

public class Car {

    private int Id;
    private int releaseYear;
    private double price;
    private String model;
    private String registrationNumber;

    @Override
    public String toString() {

        return "Car Id - " + Id +"\nCar model - " + model + "\nCar price - " + price + "\nCar release year - " + releaseYear + "\nCar registration number -" + registrationNumber;
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setModel(String model) {
        this.model = model;

    }

    public String getModel() {
        return model;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;

    }

    public void setYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public int getYear() {
        return releaseYear;
    }

    public Car(int Id, String model, String registrationNumber, int releaseYear, double price) {
        this.Id = Id;
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.releaseYear = releaseYear;
        this.price = price;
    }

}
