package abstract_factory;

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        renderApplication(new WindowsUiFactory());
        renderApplication(new MacUiFactory());
    }

    private static void renderApplication(UiFactory factory) {
        factory.createButton().render();
        factory.createCheckbox().render();
    }
}
