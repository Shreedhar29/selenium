package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.retry.IretryAnalyzer;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;


public class Test2 {

    @Test(retryAnalyzer = IretryAnalyzer.class)
   public void performTest() throws IOException {

       ChromeDriver driver = new ChromeDriver();
       driver.manage().logs().get("browser").forEach(System.out::println);
       driver.executeCdpCommand("Emulation.setGeolocationOverride",
               Map.of(
                       "latitude",12.9716,
                       "longitude", 77.5946,
                       "accuracy",1000

               ));
        driver.executeCdpCommand(
                "Performance.enable",
                Map.of()
        );
       driver.executeCdpCommand("Network.enable",
               new HashMap<>());
       driver.executeCdpCommand("Network.emulateNetworkConditions",
               Map.of(
                       "offline", false,
                       "latency", 0,
                       "downloadThroughput", 0,
                       "uploadThroughput", 0
               ));
////       driver.executeCdpCommand("Network.setBlockedURLS",
//               Map.of("urls",
//                       List.of("*.png")));



       driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");


       driver.manage().window().maximize();
//       driver.findElement(By.xpath("//a[text()='Basic Auth']")).click();
//       driver.switchTo().alert().sendKeys("admin");
        Assert.assertEquals(driver.findElement(By.cssSelector(".example p")).getText(),"Congratulations! You must have the proper credentials.");
        driver.navigate().to("https://the-internet.herokuapp.com");
        driver.findElement(By.xpath("//a[text()='Context Menu']")).click();
        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(By.id("hot-spot"))).contextClick().build().perform();
        driver.switchTo().alert().accept();
        driver.navigate().to("https://the-internet.herokuapp.com");
        driver.findElement(By.xpath("//a[text()='Dropdown']")).click();
        Select select = new Select(driver.findElement(By.id("dropdown")));
        select.selectByVisibleText("Option 1");
        driver.navigate().to("https://the-internet.herokuapp.com");
        driver.findElement(By.xpath("//a[text()='File Upload']")).click();
        String filepath="C:\\Users\\Charan\\Downloads\\shreedhara_vs_resume1706.pdf";
        driver.findElement(By.id("file-upload")).sendKeys(filepath);
        driver.findElement(By.id("file-submit")).click();


        driver.navigate().to("https://the-internet.herokuapp.com");
        action.scrollByAmount(0,500);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000));

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement keyPresses =wait.until(driver1->{
            return driver.findElement(By.xpath("//a[text()='Key Presses']"));
        });
        keyPresses.click();
        WebElement inputKey = wait.until(d->{
          return  d.findElement(By.id("target"));
        });
        inputKey.sendKeys("A");

        ObjectMapper map = new ObjectMapper();
        JsonNode js = map.readTree(new File("file"));
        js.get("name").get("firstname").asText();


   }

}

