public interface vehicle1 {

    // 1. Abstract method (no implementation)
    void start();

    // 2. Default method (has implementation, can be overridden)
    default void honk() {
        logAction("Honking horn");
        System.out.println("Beep beep!");
    }

    // 3. Static method (has implementation, called via Vehicle.getWheels())
    static int getWheels() {
        return 4;
    }

    // 4. Private helper method (has implementation, used only inside this interface)
    private void logAction(String action) {
        System.out.println("Log: " + action);
    }
}
