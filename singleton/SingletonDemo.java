package singleton;

public class SingletonDemo {
    public static void main(String[] args) {
        Settings firstReference = Settings.getInstance();
        firstReference.setTheme("dark");

        Settings secondReference = Settings.getInstance();

        System.out.println("Theme from the second reference: " + secondReference.getTheme());
        System.out.println("Both references point to the same object: "
                + (firstReference == secondReference));
    }
}
