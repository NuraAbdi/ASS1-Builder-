package Builder;

public class Main {
    public static void main(String[] args) {
        Car car1 = new Car.Builder()
                .setBrand("Toyota")
                .setModel("Corolla")
                .setColor("Black")
                .setYear(2023)
                .setAutomatic(true)
                .build();


        Car car2 = new Car.Builder()
                .setBrand("Tesla")
                .setModel("Model 3")
                .setColor("White")
                .setYear(2024)
                .setAutomatic(true)
                .build();


        System.out.println(car1);
        System.out.println(car2);
    }
}

