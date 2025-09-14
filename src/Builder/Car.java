package Builder;

public class Car {
    private String brand;
    private String model;
    private String color;
    private int year;
    private boolean automatic;

    private Car(Builder builder) {
        this.brand = builder.brand;
        this.model = builder.model;
        this.color = builder.color;
        this.year = builder.year;
        this.automatic = builder.automatic;
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", color='" + color + '\'' +
                ", year=" + year +
                ", automatic=" + automatic +
                '}';
    }


    public static class Builder {
        private String brand;
        private String model;
        private String color;
        private int year;
        private boolean automatic;

        public Builder setBrand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder setModel(String model) {
            this.model = model;
            return this;
        }

        public Builder setColor(String color) {
            this.color = color;
            return this;
        }

        public Builder setYear(int year) {
            this.year = year;
            return this;
        }

        public Builder setAutomatic(boolean automatic) {
            this.automatic = automatic;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}

