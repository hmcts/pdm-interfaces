package uk.gov.hmcts.pdm.publicdisplay.manager.web.dashboard;

import java.io.Serializable;

public class DashboardSearchCommand implements Serializable {

    private static final long serialVersionUID = 1L;

    /** The numeric court site identifier. */
    private Long xhibitCourtSiteId;

    /** The raw MAC address selected on the dashboard. */
    private String selectedMacAddress;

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
     * Gets the selected MAC address.
     *
     * @return the selected MAC address
     */
    public String getSelectedMacAddress() {
        return selectedMacAddress;
    }

    /**
     * Sets the selected MAC address.
     *
     * @param selectedMacAddress the selected MAC address
     */
    public void setSelectedMacAddress(final String selectedMacAddress) {
        this.selectedMacAddress = selectedMacAddress;
    }
}
