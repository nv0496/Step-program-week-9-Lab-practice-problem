class Car {
    String brand;
    String model;
    double price;

    Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Brand: " + brand + ", Model: " + model + ", Price: " + price;
    }

    public static void main(String[] args) {
        Car c1 = new Car("Tesla", "Model S", 80000);
        System.out.println(c1);
        System.out.println(c1.getClass().getName());
    }
}
