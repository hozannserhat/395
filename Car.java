public class Car {
    private int id;
    private String brand;
    private String model;
    private int year;
    private String plateNo;
    private double pricePerDay;

    public Car(String brand, String model, int year, String plateNo, double pricePerDay) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.plateNo = plateNo;
        this.pricePerDay = pricePerDay;
    }

    public Car(int id, String brand, String model, int year, String plateNo, double pricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.plateNo = plateNo;
        this.pricePerDay = pricePerDay;
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getPlateNo() { return plateNo; }
    public double getPricePerDay() { return pricePerDay; }

    @Override
    public String toString() {
        return String.format("%d | %s %s | %d | %s | %.2f",
                id, brand, model, year, plateNo, pricePerDay);
    }
}
