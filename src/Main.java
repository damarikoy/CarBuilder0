public class Main {
    public static void main(String[] args) {
        CarDirector director = new CarDirector();

        Car toyota = director.buildToyota(new CarBuilder());
        Car sportCar = director.buildSportCar(new CarBuilder());
        Car familyCar = director.buildFamilyCar(new CarBuilder());

        System.out.println(toyota);
        System.out.println(sportCar);
        System.out.println(familyCar);
    }
}