/*
 * Copyrights and Licenses
 * 
 * Copyright (c) 2015-2016 by the Ministry of Justice. All rights reserved. Redistribution and use
 * in source and binary forms, with or without modification, are permitted provided that the
 * following conditions are met: - Redistributions of source code must retain the above copyright
 * notice, this list of conditions and the following disclaimer. - Redistributions in binary form
 * must reproduce the above copyright notice, this list of conditions and the following disclaimer
 * in the documentation and/or other materials provided with the distribution. - Products derived
 * from this software may not be called "XHIBIT Public Display Manager" nor may
 * "XHIBIT Public Display Manager" appear in their names without prior written permission of the
 * Ministry of Justice. - Redistributions of any form whatsoever must retain the following
 * acknowledgment: "This product includes XHIBIT Public Display Manager." This software is provided
 * "as is" and any expressed or implied warranties, including, but not limited to, the implied
 * warranties of merchantability and fitness for a particular purpose are disclaimed. In no event
 * shall the Ministry of Justice or its contributors be liable for any direct, indirect, incidental,
 * special, exemplary, or consequential damages (including, but not limited to, procurement of
 * substitute goods or services; loss of use, data, or profits; or business interruption). However
 * caused any on any theory of liability, whether in contract, strict liability, or tort (including
 * negligence or otherwise) arising in any way out of the use of this software, even if advised of
 * the possibility of such damage.
 */

package uk.gov.hmcts.pdm.publicdisplay.manager.service;

import org.quartz.DisallowConcurrentExecution;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import uk.gov.hmcts.pdm.publicdisplay.manager.dto.XhibitCourtSiteDto;
import uk.gov.hmcts.pdm.publicdisplay.manager.service.api.ILocalProxyService;
import uk.gov.hmcts.pdm.publicdisplay.manager.service.api.IRagStatusService;

import java.util.List;


/**
 * Quartz job which runs on a regular basis and creates the individual jobs to retrieve the rag
 * status from each court site's local proxy.
 * 
 * @author uphillj
 *
 */
@DisallowConcurrentExecution
public class RagStatusSetupJob implements Job {
    /** The Constant LOGGER. */
    private static final Logger LOGGER = LoggerFactory.getLogger(RagStatusSetupJob.class);

    /** The local proxy service. */
    @Autowired
    private ILocalProxyService localProxyService;

    /** The rag status service. */
    @Autowired
    private IRagStatusService ragStatusService;

    /**
     * getLocalProxyService.
     * @return the localProxyService
     */
    public ILocalProxyService getLocalProxyService() {
        return localProxyService;
    }

    /**
     * setLocalProxyService.
     * @param localProxyService the localProxyService to set
     */
    public void setLocalProxyService(final ILocalProxyService localProxyService) {
        this.localProxyService = localProxyService;
    }

    /**
     * getRagStatusService.
     * @return the ragStatusService
     */
    public IRagStatusService getRagStatusService() {
        return ragStatusService;
    }

    /**
     * setRagStatusService.
     * @param ragStatusService the ragStatusService to set
     */
    public void setRagStatusService(final IRagStatusService ragStatusService) {
        this.ragStatusService = ragStatusService;
    }

    /*
     * (non-Javadoc)
     * 
     * @see org.quartz.Job#execute(org.quartz.JobExecutionContext)
     */
    @Override
    public void execute(final JobExecutionContext context) throws JobExecutionException {
        LOGGER.info("execute method starts");

        try {
            // Schedule a job for each court site to retrieve its rag status
            final List<XhibitCourtSiteDto> xhibitCourtSites =
                localProxyService.getXhibitCourtSitesOrderedByRagStatus();
            for (XhibitCourtSiteDto xhibitCourtSite : xhibitCourtSites) {
                ragStatusService.scheduleRagStatusJob(context.getScheduler(), xhibitCourtSite);
            }

            // CHECKSTYLE:OFF Quartz requires that jobs only throw a JobExecutionException
        } catch (final Exception ex) {
            // CHECKSTYLE:ON

            LOGGER.error("failed to create refresh rag status jobs", ex);
            // Do not retry immediately. A persistent database failure would otherwise keep this
            // worker in an unbounded, tight retry loop; the cron trigger will run the job again.
            throw new JobExecutionException(ex, false);
        }

        LOGGER.info("execute method ends");
    }
}
