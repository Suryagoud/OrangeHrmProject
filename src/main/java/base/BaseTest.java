package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.SessionNotCreatedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import utils.ConfigReader;

/**
 * BaseTest class - Responsible for initializing and closing the WebDriver.
 * 
 * Reads browser type, options, and application URL from config.properties.
 * Applies browser-specific configurations and recommended capabilities.
 */
public class BaseTest {
	protected WebDriver driver;
	protected ConfigReader config;
	
	/**
     * Initializes the WebDriver based on browser settings from the config file.
     */
	public void initializeBrowser(){
		try {
			config = new ConfigReader();
			String browserType = config.getProperty("browser");
			String url = config.getProperty("url");
			
			switch (browserType.toLowerCase()) {
			case "chrome":
				driver = initChromeDriver();
				break;
				
			case "firefox":
				driver = initFirefoxDriver();
				break;
				
			case "edge":
				driver = initEdgeDriver();
				break;
				
			default:
				throw new RuntimeException("Unsupported browser specified in config: " + browserType);
			}
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(config.getProperty("implicitWait"))));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Long.parseLong(config.getProperty("pageLoadTimeout"))));
			
			if(url == null || url.isEmpty()) {
				throw new IllegalArgumentException("URL is missing or not found in config.properties file");
			}
			
			try {
				driver.get(url);
			}catch (WebDriverException we) {
				System.out.println("Failed to launch URL: " + we.getMessage());
			}
		}catch (SessionNotCreatedException e) {
			System.out.println("Browser session could not be created. Possibly due to version mismatch.");
			e.printStackTrace();
		}catch (IllegalStateException e) {
            System.out.println("WebDriver binary not found or incorrect setup path.");
            e.printStackTrace();
        }catch (IllegalArgumentException e) {
            System.out.println("Invalid configuration: " + e.getMessage());
        }catch (WebDriverException e) {
            System.out.println("WebDriver exception occurred: " + e.getMessage());
            e.printStackTrace();
        }catch (Exception e) {
            System.out.println("Unexpected error during browser initialization: " + e.getMessage());
            e.printStackTrace();
        }
	}

	/**
     * Configure and initialize Chrome browser with options and capabilities.
     */
	private WebDriver initChromeDriver() {
		ChromeOptions options = new ChromeOptions();
		DesiredCapabilities capabilities = new DesiredCapabilities();
		
		// Recommended Chrome options
        if (Boolean.parseBoolean(config.getProperty("headless"))) {
            options.addArguments("--headless=new");
        }
        if (Boolean.parseBoolean(config.getProperty("incognito"))) {
            options.addArguments("--incognito");
        }
        if (Boolean.parseBoolean(config.getProperty("disableNotifications"))) {
            options.addArguments("--disable-notifications");
        }

     // General recommended options
        options.addArguments("--start-maximized");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-infobars");
        
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        
     // Capabilities
        capabilities.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
        options.merge(capabilities);
        
		return new ChromeDriver(options);
	}
	
	/**
     * Configure and initialize Firefox browser with options and capabilities.
     */
	private WebDriver initFirefoxDriver() {
        FirefoxOptions options = new FirefoxOptions();

        if (Boolean.parseBoolean(config.getProperty("headless"))) {
            options.addArguments("--headless");
        }

        // Accept SSL certificates
        options.setAcceptInsecureCerts(true);

        // Launch in private mode
        if (Boolean.parseBoolean(config.getProperty("incognito"))) {
            options.addArguments("-private");
        }

        return new FirefoxDriver(options);
    }
	
	/**
     * Configure and initialize Edge browser with options and capabilities.
     */
	private WebDriver initEdgeDriver() {
        EdgeOptions options = new EdgeOptions();

        if (Boolean.parseBoolean(config.getProperty("headless"))) {
            options.addArguments("--headless");
        }
        if (Boolean.parseBoolean(config.getProperty("incognito"))) {
            options.addArguments("inprivate");
        }

        options.addArguments("--start-maximized");
        
        options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);

        return new EdgeDriver(options);
    }
	
	public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully.");
        }
    }
	
	public void logTestResult(String message) {
		StackTraceElement element = Thread.currentThread().getStackTrace()[2];
		String className = element.getClassName();
		String simpleClassName = className.substring(className.lastIndexOf('.')+1);
		String methodName = element.getMethodName();
		
		System.out.println(simpleClassName + " class " + methodName + ": " + message);
	}
}
