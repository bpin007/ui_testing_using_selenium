package com.rekise.tests;

import com.rekise.pages.DashboardPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class VesselDisplayTest extends BaseTest {

    @Test
    public void verifyAllVesselsDisplayed() throws Exception {
        wireMockServer.stubFor(get(urlEqualTo("/api/vessels"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("[{\"name\":\"Vessel-A\",\"status\":\"online\",\"battery\":80}," +
                                  "{\"name\":\"Vessel-B\",\"status\":\"offline\",\"battery\":null}," +
                                  "{\"name\":\"Vessel-C\",\"status\":\"online\",\"battery\":62}]")
                ));

        openLocalDashboard();
        Thread.sleep(800);

        DashboardPage dashboard = new DashboardPage(driver);
        assertEquals(dashboard.getAllVesselCards().size(), 3);
        assertTrue(dashboard.isVesselOfflineVisible());
    }
}
