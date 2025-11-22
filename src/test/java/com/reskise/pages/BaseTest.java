package com.rekise.tests;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;

public class BaseTest {
    protected WebDriver driver;
    protected WireMockServer wireMockServer;
    protected WebDriverWait wait;

    @BeforeClass(alwaysRun = true)
    public void startWireMock() throws IOException {
        wireMockServer = new WireMockServer(options().port(8089));
        wireMockServer.start();
        
        // CRITICAL: Serve the HTML file through WireMock to avoid CORS issues
        String htmlContent = new String(Files.readAllBytes(Paths.get("mock/dashboard.html")));
        wireMockServer.stubFor(get(urlEqualTo("/"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "text/html")
                        .withBody(htmlContent)));
    }

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void openLocalDashboard() {
        // FIXED: Load from WireMock server instead of file://
        driver.get("http://localhost:8089/");
    }

    protected void waitForVesselsToLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".vessel-card")));
    }

    protected void waitForModalToAppear() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("vessel-details-modal")));
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) driver.quit();
    }

    @AfterClass(alwaysRun = true)
    public void stopWireMock() {
        if (wireMockServer != null) wireMockServer.stop();
    }
}