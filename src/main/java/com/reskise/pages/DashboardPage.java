package com.rekise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class DashboardPage {
    private WebDriver driver;
    private By vesselCards = By.cssSelector(".vessel-card");

    public DashboardPage(WebDriver driver){ 
        this.driver = driver; 
    }

    public List<WebElement> getAllVesselCards(){ 
        return driver.findElements(vesselCards); 
    }

    public boolean isVesselOfflineVisible(){
        return driver.findElements(By.cssSelector(".vessel-card .offline")).size() > 0;
    }

    public void clickDetails(String vesselName){
        By detailsBtn = By.xpath("//div[contains(@class,'vessel-card') and .//h3[text()='" 
                                + vesselName + "']]//button[contains(@class,'details')]");
        driver.findElement(detailsBtn).click();
    }
}
