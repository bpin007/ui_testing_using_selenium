package com.rekise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class VesselDetailsModal {
    private WebDriver driver;
    private By modal = By.id("vessel-details-modal");
    private By missionName = By.id("mission-name");
    private By subsystemStatus = By.id("subsystems");
    private By returnToBaseBtn = By.id("return-base");

    public VesselDetailsModal(WebDriver driver){ 
        this.driver = driver; 
    }

    public boolean isVisible(){ 
        return driver.findElement(modal).isDisplayed(); 
    }

    public String getMissionName(){ 
        return driver.findElement(missionName).getText(); 
    }

    public String getSubsystemStatusText(){ 
        return driver.findElement(subsystemStatus).getText(); 
    }

    public void clickReturnToBase(){ 
        driver.findElement(returnToBaseBtn).click(); 
    }
}
