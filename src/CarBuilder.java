class Car {
    private String brand;
    private String engine;
    private int doors;
    private String color;
    private int year;

    public Car(String brand, String engine, int doors, String color, int year) {
        this.brand = brand;
        this.engine = engine;
        this.doors = doors;
        this.color = color;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", engine='" + engine + '\'' +
                ", doors=" + doors +
                ", color='" + color + '\'' +
                ", year=" + year +
                '}';
    }
}

class CarBuilder {
    private String brand;
    private String engine;
    private int doors;
    private String color;
    private int year;

    public CarBuilder setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public CarBuilder setEngine(String engine) {
        this.engine = engine;
        return this;
    }

    public CarBuilder setDoors(int doors) {
        this.doors = doors;
        return this;
    }

    public CarBuilder setColor(String color) {
        this.color = color;
        return this;
    }

    public CarBuilder setYear(int year) {
        this.year = year;
        return this;
    }

    public Car build() {
        return new Car(brand, engine, doors, color, year);
    }
}
