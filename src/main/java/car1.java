public class car1 implements vehicle1 {
    String model;

    public car1(String model) {
        this.model = model;
    }

    @Override
    public void start() {
        System.out.println("Car " + model + " starting");
    }

    @Override
    public void honk() {
        System.out.println(model + " honkk");
    }
}
