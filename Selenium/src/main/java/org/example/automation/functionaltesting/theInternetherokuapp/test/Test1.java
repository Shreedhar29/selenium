package org.example.automation.functionaltesting.theInternetherokuapp.test;

import org.example.automation.functionaltesting.theInternetherokuapp.hooks.Base;
import org.example.automation.functionaltesting.theInternetherokuapp.page.DynamicControlPage;
import org.example.automation.functionaltesting.theInternetherokuapp.page.HeroKuPage;
import org.openqa.selenium.devtools.v136.page.Page;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 extends Base {

    @Test
    public void test1() {
        HeroKuPage heroKuPage = new HeroKuPage(driver);
        heroKuPage.clickDynamicLoadingButton();
        heroKuPage.clickExample1Button();
        heroKuPage.clickStartButton();
        Assert.assertEquals(heroKuPage.clickLoadingButton(),"Hello World!");
    }

    @Test
    public void test2() throws InterruptedException {
        DynamicControlPage dynamicControlPage = new DynamicControlPage(driver);
        Assert.assertFalse(dynamicControlPage.dynamicControlFlow());
    }
}
