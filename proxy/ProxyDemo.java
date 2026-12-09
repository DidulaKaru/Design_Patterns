package proxy;

public class ProxyDemo {
    public static void main(String[] args) {
        System.out.println("== Virtual proxy (lazy loading) ==");
        Image photo = new LazyImageProxy("holiday.jpg");
        System.out.println("Proxy created - nothing loaded yet.");
        System.out.println("First display():");
        photo.display();
        System.out.println("Second display() (already loaded):");
        photo.display();

        System.out.println();
        System.out.println("== Protection proxy (access control) ==");
        Image secret = new LazyImageProxy("confidential.png");
        new ProtectedImageProxy(secret, "GUEST").display();
        new ProtectedImageProxy(secret, "ADMIN").display();
    }
}
