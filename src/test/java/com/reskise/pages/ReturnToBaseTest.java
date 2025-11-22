package com.rekise.tests;

import com.rekise.pages.DashboardPage;
import com.rekise.pages.VesselDetailsModal;
import org.testng.annotations.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class ReturnToBaseTest extends BaseTest {

    @Test
    public void verifyReturnToBaseTriggersApiCall() throws Exception {
        wireMockServer.stubFor(get(urlEqualTo("/api/vessels"))
                .willReturn(aResponse().withHeader("Content-Type","application/json")
                        .withBody("[{\"name\":\"Vessel-A\",\"status\":\"online\",\"battery\":80}]")
                ));

        wireMockServer.stubFor(get(urlEqualTo("/api/vessels/Vessel-A/details"))
                .willReturn(aResponse().withHeader("Content-Type","application/json")
                        .withBody("{\"mission\":\"Survey Mission 1\",\"subsystems\":[]}")));

        wireMockServer.stubFor(post(urlEqualTo("/api/vessels/Vessel-A/returnToBase"))
                .willReturn(aResponse().withStatus(200).withBody("{}")));

        openLocalDashboard();
        Thread.sleep(800);

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.clickDetails("Vessel-A");
        Thread.sleep(500);

        VesselDetailsModal modal = new VesselDetailsModal(driver);
        modal.clickReturnToBase();

        wireMockServer.verify(postRequestedFor(urlEqualTo("/api/vessels/Vessel-A/returnToBase")));
    }
}
