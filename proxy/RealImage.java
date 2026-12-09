package proxy;

// RealSubject: expensive to create because it loads from disk in the constructor.
public class RealImage implements Image {
    private final String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("  [RealImage] Loading " + fileName + " from disk (expensive)...");
    }

    @Override
    public void display() {
        System.out.println("  [RealImage] Displaying " + fileName);
    }
}
