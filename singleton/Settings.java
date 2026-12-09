package singleton;

public final class Settings {
    private static final Settings INSTANCE = new Settings();

    private String theme = "light";

    private Settings() {
    }

    public static Settings getInstance() {
        return INSTANCE;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }
}
