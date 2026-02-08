package obj.Utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class objectRepoDemo {
    @Test
    public void ConfigRead() throws Exception {
        configFileReader config = new configFileReader();

        System.setProperty("webdriver.edge.driver", config.getEdgePath());
        WebDriver driver = new EdgeDriver();

        driver.get(config.getAppUrl());
        driver.manage().window().maximize();

        driver.findElement(By.id(config.Uname())).sendKeys("4657595958");
        driver.findElement(By.id(config.PWord())).sendKeys("Abc");

        Thread.sleep(2000);

        driver.findElement(By.xpath(config.SignButton())).click();

        driver.quit();
    }
}
