package uk.gov.hmcts.pdm.publicdisplay.manager.web.dashboard;

import java.io.Serializable;

public class DashboardSearchCommand implements Serializable {

    private static final long serialVersionUID = 1L;

    /** The numeric court site identifier. */
    private Long xhibitCourtSiteId;

    /** The CDU number selected on the dashboard. */
    private String selectedCduNumber;

    /**
     * Gets the court site identifier.
     *
     * @return the court site identifier
     */
    public Long getXhibitCourtSiteId() {
        return xhibitCourtSiteId;
    }

    /**
     * Sets the court site identifier.
     *
     * @param xhibitCourtSiteId the court site identifier
     */
    public void setXhibitCourtSiteId(final Long xhibitCourtSiteId) {
        this.xhibitCourtSiteId = xhibitCourtSiteId;
    }

    /**
     * Gets the selected CDU number.
     *
     * @return the selected CDU number
     */
    public String getSelectedCduNumber() {
        return selectedCduNumber;
    }

    /**
     * Sets the selected CDU number.
     *
     * @param selectedCduNumber the selected CDU number
     */
    public void setSelectedCduNumber(final String selectedCduNumber) {
        this.selectedCduNumber = selectedCduNumber;
    }
}
