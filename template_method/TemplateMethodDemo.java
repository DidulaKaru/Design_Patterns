package template_method;

public class TemplateMethodDemo {
    public static void main(String[] args) {
        DataProcessor csv = new CSVProcessor();
        csv.process();

        System.out.println();

        DataProcessor json = new JSONProcessor();
        json.process();
    }
}
