package template_method;

public abstract class DataProcessor {
    public final void process() {
        openFile();
        readData();
        processData();
        closeFile();
    }

    void openFile() {
        System.out.println("Open file");
    }

    abstract void readData();

    abstract void processData();

    void closeFile() {
        System.out.println("Close file");
    }
}
