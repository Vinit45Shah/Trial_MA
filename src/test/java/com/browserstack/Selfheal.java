package com.browserstack;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Selfheal extends SeleniumTest {
    @Test
    public void selfHeal() throws Exception {
        // navigate to bstackdemo
        driver.get("https://www.cedarcreek.bc.ca/");
        Thread.sleep(5000);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // -----------------------------------------------------
        // STEP 1: MODIFY THE DOM (Change the Shop button)
        // -----------------------------------------------------
        
        js.executeScript(
            "let el = document.querySelector('a[href=\"/collection/winning-wines\"]');" +
            "if (el) {" +
            "   el.setAttribute('id', 'changedShopButton');" +   // <--- new fake locator +     // change class
            "   el.textContent = 'Purchase';" +         // change visible text
            "}"
        );

        Thread.sleep(10000);

 
        try {
            WebElement shopBtn = driver.findElement(By.id("changedShopButton"));
            shopBtn.click();
            System.out.println("Clicked modified Shop button");
        } catch (Exception e) {
            System.out.println("Modified locator not found, BrowserStack AI will self-heal.");
        }

        JavascriptExecutor jse = (JavascriptExecutor)driver;
        jse.executeScript("browserstack_executor: {\"action\": \"ai\", \"arguments\": [\"Click on holiday collection\"]}");


        Thread.sleep(5000);

    
    }
}
