package lt.techin.alerts;

import lt.techin.alerts.pages.AlertsPage;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AlertsTest extends BaseTest{

    @Test
    void loaderTest(){
        AlertsPage alertsPage = new AlertsPage(driver);
        alertsPage.clickThirdButton();
       wait.until(ExpectedConditions.textToBe(By.cssSelector("#button1 p"), "CLICK ME!"));

        //assertEquals("CLICK ME!")
    }
}
