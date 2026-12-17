public class Main {
    public static void main(String[] args){
        car1 car = new car1("Subaru");
        car.start();
        car.honk();

        car1 car2 = new car1("BMW");
        car2.start();
        car2.honk();
    }
}
