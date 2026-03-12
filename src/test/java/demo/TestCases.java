package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import bsh.Capabilities;

import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @Test
    @Parameters({"name", "why", "expYear", "skills", "prefixString", "days"})
    public void testCase01(String name, String why, int expYear, String skills, String prefixString, int days) throws TimeoutException, InterruptedException{

        try{
            driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");


            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
            
            //Add name
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@type='text'])[1]")));
            Wrappers wrappers = new Wrappers();
            Thread.sleep(2000);
            wrappers.enterValue(nameField, name);

            //Add why and concat epoch time
            String time = wrappers.getEpochTime(driver);
            WebElement whyAutomationField = driver.findElement(By.xpath("//textarea[@class = 'KHxj8b tL9Q4c']"));
            whyAutomationField.sendKeys(why + time);

            //Select radio button for years of exp
            List<WebElement> radios = driver.findElements(By.xpath("//div[@role='radio']"));
            wrappers.selectRadio(radios, expYear);

            //Select all skills learnt
            List<WebElement> checkBoxValues = driver.findElements(By.xpath(
                "//div[contains (@class, 'uVccjd aiSeRd FXLARc wGQFbe BJHAP oLlshd')]"));
            List<String> skillsList = Arrays.asList(skills.split(",\\s*"));
            wrappers.selectCheckboxValue(checkBoxValues, skillsList);


            //Click on dropdown field
            Thread.sleep(3000);
            WebElement dropDownField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Choose')]")));
            wrappers.scrollAndClick(driver, dropDownField);
            //Wait for dropdown options to appear and click on option
            // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> prefix = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath
                ("//div[contains(@class, 'MocG8c') and @role=\"option\" and @tabindex=\"-1\"]/span[(not(contains(text(), 'PM')))]")));
                wait.until(ExpectedConditions.elementToBeClickable(prefix.get(0)));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", prefix.get(0));
            wrappers.selectPrefixDropdown(prefix, prefixString);

            //Enter data into date field
            WebElement dateField = driver.findElement(By.xpath("//input[@type='date']"));
            String xDaysAgo = wrappers.getDateXDaysAgo(days);
            wrappers.enterValue(dateField, xDaysAgo);

            //Enter time into time field
            WebElement hourField = driver.findElement(By.xpath("//input[@type='text' and @aria-label='Hour']"));
            WebElement minuteField = driver.findElement(By.xpath("//input[@type='text' and @aria-label='Minute']"));
            LocalTime currentTime = LocalTime.now();
            String currentTimeInString = String.valueOf(currentTime);
            String hour = currentTimeInString.charAt(0)+ "" +currentTimeInString.charAt(1);
            String minutes = currentTimeInString.charAt(3)+ "" +currentTimeInString.charAt(4);
            wrappers.enterValue(hourField, hour);
            wrappers.enterValue(minuteField, minutes);

            Thread.sleep(5000);

            //Click on submit button
            WebElement submitButton = driver.findElement(By.xpath("//span[text()='Submit']"));
            submitButton.click();

            Thread.sleep(3000);

            //Print the message
            WebElement finalMessage = driver.findElement(By.className("vHW8K"));
            System.out.println(finalMessage.getText());

        }catch (Exception e){
            e.printStackTrace();
        }
        
    }

    @AfterTest
    public void endTest() throws InterruptedException
    {
        driver.close();
        driver.quit();
    }
}