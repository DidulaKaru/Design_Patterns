package proxy;

// Virtual Proxy: delays creating the RealImage until display() is first called.
public class LazyImageProxy implements Image {
    private final String fileName;
    private RealImage realImage; // created lazily

    public LazyImageProxy(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName);
        }
        realImage.display();
    }
}
