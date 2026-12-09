package template_method;

public class CSVProcessor extends DataProcessor {
    @Override
    void readData() {
        System.out.println("Read CSV data");
    }

    @Override
    void processData() {
        System.out.println("Process CSV data");
    }
}
