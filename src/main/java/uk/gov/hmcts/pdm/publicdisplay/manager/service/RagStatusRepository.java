package uk.gov.hmcts.pdm.publicdisplay.manager.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import uk.gov.hmcts.pdm.business.entities.xhbdispmgrcdu.XhbDispMgrCduRepository;
import uk.gov.hmcts.pdm.business.entities.xhbdispmgrcourtsite.XhbDispMgrCourtSiteRepository;
import uk.gov.hmcts.pdm.business.entities.xhbdispmgrlocalproxy.XhbDispMgrLocalProxyRepository;

@SuppressWarnings("PMD.NullAssignment")
public class RagStatusRepository {

    @PersistenceContext
    private EntityManager entityManager;

    private XhbDispMgrCduRepository xhbDispMgrCduRepository;

    private XhbDispMgrCourtSiteRepository xhbDispMgrCourtSiteRepository;

    private XhbDispMgrLocalProxyRepository xhbDispMgrLocalProxyRepository;

    protected EntityManager getEntityManager() {
        return entityManager;
    }
    
    protected void clearRepositories() {
        xhbDispMgrCduRepository = null;
        xhbDispMgrCourtSiteRepository = null;
        xhbDispMgrLocalProxyRepository = null;
    }

    protected XhbDispMgrCourtSiteRepository getXhbDispMgrCourtSiteRepository() {
        return xhbDispMgrCourtSiteRepository != null ? xhbDispMgrCourtSiteRepository
            : new XhbDispMgrCourtSiteRepository(getEntityManager());
    }

    protected XhbDispMgrCduRepository getXhbDispMgrCduRepository() {
        return xhbDispMgrCduRepository != null ? xhbDispMgrCduRepository
            : new XhbDispMgrCduRepository(getEntityManager());
    }

    protected XhbDispMgrLocalProxyRepository getXhbDispMgrLocalProxyRepository() {
        return xhbDispMgrLocalProxyRepository != null ? xhbDispMgrLocalProxyRepository
            : new XhbDispMgrLocalProxyRepository(getEntityManager());
    }

}
