package com.browserstack;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import io.percy.selenium.Percy;
public class BStackDemoTest extends SeleniumTest {
    @Test
    public void visualtest() throws Exception {
        // navigate to bstackdemo
        Thread.sleep(5000);
        driver.get("https://www.cedarcreek.bc.ca/collection/holiday-collection");
        Percy percy = new Percy(driver);

        JavascriptExecutor js = (JavascriptExecutor) driver;
   
        Thread.sleep(10000);

 
        js.executeScript(
            "let el = document.querySelector('.c7-product-collection__product-list');" +
            "if (el) { el.style.flexDirection = 'row-reverse'; }"
        );
        js.executeScript(
            "let h1 = document.querySelector('#c7-content > section > div > h1');" +
            "if (h1) { h1.style.color = 'blue'; }"
        );
        Thread.sleep(5000);
        Map<String, Object> options = new HashMap<>();
        options.put("fullPage", true);
        percy.screenshot("test",options);
        

    
    }
}
