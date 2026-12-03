/*
 * Copyrights and Licenses
 *
 * Copyright (c) 2015-2016 by the Ministry of Justice. All rights reserved.
 */

package uk.gov.hmcts.pdm.publicdisplay.manager.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * MVC configuration for encrypted request parameters and form fields.
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * Register the formatter used by fields annotated with {@link EncryptedFormat}.
     *
     * @param registry the MVC formatter registry
     */
    @Override
    public void addFormatters(final FormatterRegistry registry) {
        registry.addFormatterForFieldAnnotation(new EncryptedFormatAnnotationFormatterFactory());
    }
}
