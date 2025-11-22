package com.rekise.tests;

import com.rekise.pages.DashboardPage;
import com.rekise.pages.VesselDetailsModal;
import org.testng.annotations.Test;

import static org.testng.Assert.*;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class VesselDetailsTest extends BaseTest {

    @Test
    public void verifyDetailsModalShowsMissionAndSubsystems() throws Exception {
        wireMockServer.stubFor(get(urlEqualTo("/api/vessels"))
                .willReturn(aResponse().withHeader("Content-Type","application/json")
                        .withBody("[{\"name\":\"Vessel-A\",\"status\":\"online\",\"battery\":80}]")
                ));

        wireMockServer.stubFor(get(urlEqualTo("/api/vessels/Vessel-A/details"))
                .willReturn(aResponse().withHeader("Content-Type","application/json")
                        .withBody("{\"mission\":\"Survey Mission 1\",\"subsystems\":[" +
                                   "{\"name\":\"Propulsion\",\"status\":\"OK\"}," +
                                   "{\"name\":\"Battery\",\"status\":\"OK\"}]}"))
        );

        openLocalDashboard();
        Thread.sleep(800);

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.clickDetails("Vessel-A");
        Thread.sleep(500);

        VesselDetailsModal modal = new VesselDetailsModal(driver);
        assertTrue(modal.isVisible());
        assertEquals(modal.getMissionName(), "Survey Mission 1");
        assertTrue(modal.getSubsystemStatusText().contains("Propulsion"));
        assertTrue(modal.getSubsystemStatusText().contains("Battery"));
    }
}
