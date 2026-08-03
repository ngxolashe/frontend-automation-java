package core.factories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverFactory {
    public static WebDriver createDriver(String browserName) {
        String normalizedBrowser = browserName == null ? "chrome" : browserName.toLowerCase();

        if ("firefox".equals(normalizedBrowser)) {
            return new FirefoxDriver();
        }

        if ("edge".equals(normalizedBrowser)) {
            return new EdgeDriver();
        }

        return new ChromeDriver();
    }
}
