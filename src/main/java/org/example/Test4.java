package org.example;

import org.example.utils.ExcelUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

public class Test4 {

    @Test
    public void test4() throws IOException {
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://the-internet.herokuapp.com");
//        driver.switchTo().newWindow(WindowType.TAB);
//        Set<String> lst = driver.getWindowHandles();
//        Iterator<String> lstIt = lst.iterator();
//        String parentWindow =lstIt .next();
//        String childWinow = lstIt.next();
//        driver.switchTo().window(parentWindow);
//
//        ExcelUtils.createExcel();

        LocalDate localDate = LocalDate.now().plusDays(29);
        System.out.println(localDate);



    }
}
