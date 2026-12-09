package proxy;

// Protection Proxy: controls access to the wrapped Image based on the user's role.
public class ProtectedImageProxy implements Image {
    private final Image image;
    private final String userRole;

    public ProtectedImageProxy(Image image, String userRole) {
        this.image = image;
        this.userRole = userRole;
    }

    @Override
    public void display() {
        if ("ADMIN".equals(userRole)) {
            image.display();
        } else {
            System.out.println("  [Proxy] Access denied for role: " + userRole);
        }
    }
}
