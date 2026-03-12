package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import demo.TestCases;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public void enterValue(WebElement element, String value){
        try{
            element.sendKeys(value);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public String getEpochTime(ChromeDriver driver){
        String time = "";
        try{
            driver.switchTo().newWindow(WindowType.TAB);
            driver.get("https://www.epochconverter.com/");
            WebElement epochTime = driver.findElement(By.id("ecclock"));
            time = epochTime.getText();
            Set<String> windows = driver.getWindowHandles();
            List<String> windowList = new ArrayList<>(windows);
            driver.switchTo().window(windowList.get(0));

            return time;
        }catch (Exception e){
            System.out.println(e);
        }
        return time;
    }

    public boolean selectRadio(List<WebElement> radios, int expYear){
        if (expYear >= 0 && expYear <=2){
            radios.get(0).click();
            return true;
        }
        else if (expYear >= 3 && expYear <=5){
            radios.get(1).click();
            return true;
        }
        else if (expYear >= 6 && expYear <=10){
            radios.get(2).click();
            return true;
        }
        else if (expYear >= 10){
            radios.get(1).click();
            return true;
        }
        else{
            return false;
        }
    }

    public void selectCheckboxValue(List<WebElement> checkBoxValues, List<String> skillsList){
        for (WebElement checkBoxValue : checkBoxValues){
            String value = checkBoxValue.getAttribute("data-answer-value");
            for (String skill : skillsList){
                if (value.equals(skill)){
                    checkBoxValue.click();
                }
            }
        }
    }

    public void scrollAndClick(ChromeDriver driver, WebElement element){
        try{
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void selectPrefixDropdown(List<WebElement> elements, String prefixText){
        try{
            for (WebElement element : elements){
                if (prefixText.equals(element.getText())){
                element.click();
                Thread.sleep(2000);
                break;
                }
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public String getDateXDaysAgo(int days){
        String formattedDate = "";
        try{
            LocalDate currentDate = LocalDate.now();
            LocalDate xDaysAgo = currentDate.minusDays(days);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            formattedDate = xDaysAgo.format(formatter);
            System.out.println(currentDate);
            return formattedDate;
        }catch (Exception e){
            System.out.println(e);
        }
        return formattedDate;
    }

    public String getEpochTimeShort(){
        long epochTime = System.currentTimeMillis()/1000;
        String time = String.valueOf(epochTime);
        return time;
    }


}
