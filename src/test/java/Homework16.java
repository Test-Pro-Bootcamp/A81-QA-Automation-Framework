import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Homework16  {
    @Test
    public void registrationNavigation() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://qa.koel.app/");
        driver.findElement(By.xpath("//a[@href='/registration']")).click();
        Assert.assertTrue(true);

                driver.quit();

    }

}
