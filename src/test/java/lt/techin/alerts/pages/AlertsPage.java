package lt.techin.alerts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage extends BasePage{

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    public void clickThirdButton (){
        driver.findElement(By.cssSelector("#button3")).click();
    }
}
