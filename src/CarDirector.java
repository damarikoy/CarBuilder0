class CarDirector {
    public Car buildToyota(CarBuilder builder) {
        return builder.setBrand("Toyota")
                .setEngine("V4")
                .setDoors(4)
                .setColor("White")
                .setYear(2022)
                .build();
    }

    public Car buildSportCar(CarBuilder builder) {
        return builder.setBrand("Ferrari")
                .setEngine("V8")
                .setDoors(2)
                .setColor("Red")
                .setYear(2023)
                .build();
    }

    public Car buildFamilyCar(CarBuilder builder) {
        return builder.setBrand("Volkswagen")
                .setEngine("V6")
                .setDoors(5)
                .setColor("Blue")
                .setYear(2021)
                .build();
    }
}


