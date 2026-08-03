package core.config;

public class ConfigurationLoader {
    public static void load() {
        System.out.println("Loaded test settings. Base URL: " + TestSettings.BASE_URL);
        System.out.println("Browser: " + TestSettings.BROWSER);
    }
}
