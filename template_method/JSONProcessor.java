package template_method;

public class JSONProcessor extends DataProcessor {
    @Override
    void readData() {
        System.out.println("Read JSON data");
    }

    @Override
    void processData() {
        System.out.println("Process JSON data");
    }
}
