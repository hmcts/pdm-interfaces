package uk.gov.hmcts.pdm.publicdisplay.manager.web.dashboard;

import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MvcResult;
import uk.gov.hmcts.pdm.publicdisplay.common.exception.RestException;
import uk.gov.hmcts.pdm.publicdisplay.manager.dto.DashboardCourtSiteDto;
import uk.gov.hmcts.pdm.publicdisplay.manager.web.proxies.LocalProxySearchCommand;

import static org.easymock.EasyMock.expect;
import static org.easymock.EasyMock.expectLastCall;
import static org.easymock.EasyMock.replay;
import static org.easymock.EasyMock.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

/**
 * The Class DashboardControllerCourtSiteTest.
 *
 * @author boparaij
 */
@SuppressWarnings("PMD.LawOfDemeter")
class DashboardControllerCourtSiteTest extends DashboardControllerTest {

    /**
     * Test court site with refresh.
     *
     * @throws Exception the exception
     */
    @Test
    void testCourtSiteWithRefresh() throws Exception {

        final Long xhibitCourtSiteId = testXhibitCourtSites.get(0).getId();

        expect(mockLocalProxyService.getDashboardCourtSiteByXhibitCourtSiteId(xhibitCourtSiteId))
            .andReturn(testXhibitCourtSitesDashboard);
        replay(mockLocalProxyService);

        mockRagStatusService.refreshRagStatus(xhibitCourtSiteId);
        expectLastCall();
        replay(mockRagStatusService);


        // Perform the test
        final DashboardCourtSiteDto results = classUnderTest.courtSite(xhibitCourtSiteId, true);

        // Assert that the objects are as expected
        assertNotNull(results, NULL);
        assertEquals(results, testXhibitCourtSitesDashboard, NOT_EQUAL);

        verify(mockLocalProxyService);

        verify(mockRagStatusService);

    }

    /**
     * Test court site without refresh.
     *
     * @throws Exception the exception
     */
    @Test
    void testCourtSiteWithoutRefresh() throws Exception {

        final Long xhibitCourtSiteId = testXhibitCourtSites.get(0).getId();

        expect(mockLocalProxyService.getDashboardCourtSiteByXhibitCourtSiteId(xhibitCourtSiteId))
            .andReturn(testXhibitCourtSitesDashboard);
        replay(mockLocalProxyService);

        // Perform the test
        final DashboardCourtSiteDto results = classUnderTest.courtSite(xhibitCourtSiteId, false);

        // Assert that the objects are as expected
        assertNotNull(results, NULL);
        assertEquals(results, testXhibitCourtSitesDashboard, NOT_EQUAL);

        verify(mockLocalProxyService);
    }

    /**
     * Test court site when refreshing the RAG status fails.
     *
     * @throws Exception the exception
     */
    @Test
    void testCourtSiteWithRefreshFailure() throws Exception {
        final Long xhibitCourtSiteId = testXhibitCourtSites.get(0).getId();

        expect(mockLocalProxyService.getDashboardCourtSiteByXhibitCourtSiteId(xhibitCourtSiteId))
            .andReturn(testXhibitCourtSitesDashboard);
        replay(mockLocalProxyService);

        mockRagStatusService.refreshRagStatus(xhibitCourtSiteId);
        expectLastCall().andThrow(new RestException("Refresh failed"));
        replay(mockRagStatusService);

        final DashboardCourtSiteDto results = classUnderTest.courtSite(xhibitCourtSiteId, true);

        assertEquals(testXhibitCourtSitesDashboard, results, NOT_EQUAL);
        verify(mockLocalProxyService);
        verify(mockRagStatusService);
    }

    /**
     * Test search local proxy.
     *
     * @throws Exception the exception
     */
    @Test
    void testSearchLocalProxy() throws Exception {
        final MvcResult results = mockMvc.perform(
            post(mappingNameSearch).param("xhibitCourtSiteId", XHIBIT_COURT_SITE_ID.toString())
                .param("selectedMacAddress", ""))
            .andReturn();

        assertViewName(results, "proxies/view_localproxy");
        assertEquals("true", results.getModelAndView().getModelMap().get("dashboardSearch"),
            NOT_EQUAL);

        final Object searchCommand = results.getFlashMap().get("localProxySearchCommand");
        assertTrue(searchCommand instanceof LocalProxySearchCommand, FALSE);
        assertEquals(XHIBIT_COURT_SITE_ID,
            ((LocalProxySearchCommand) searchCommand).getXhibitCourtSiteId(), NOT_EQUAL);
    }

    /**
     * Test search CDU with an invalid encrypted identifier.
     *
     * @throws Exception the exception
     */
    @Test
    void testSearchCduWithInvalidEncryptedIdentifier() throws Exception {
        final String invalidIdentifier = "not-a-valid-encrypted-value";
        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken("test-user", "password"));
        try {
            final MvcResult results = mockMvc.perform(
                post(mappingNameSearch).param("xhibitCourtSiteId", XHIBIT_COURT_SITE_ID.toString())
                    .param("selectedMacAddress", invalidIdentifier))
                .andReturn();

            assertViewName(results, viewNameCdus);
            assertCduSearchCommand(results.getFlashMap(), XHIBIT_COURT_SITE_ID,
                invalidIdentifier);
        } finally {
            SecurityContextHolder.clearContext();
        }
    }
}
