/*
 * EnumConfigurationResourceResolver.java
 *
 * Copyright by toolarium, all rights reserved.
 */
package com.github.toolarium.enumeration.configuration.store.impl;

import com.github.toolarium.enumeration.configuration.store.IEnumConfigurationResourceResolver;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Implements a {@link IEnumConfigurationResourceResolver}.
 *
 * @author patrick
 */
public class EnumConfigurationResourceResolver implements IEnumConfigurationResourceResolver {
    private static final Logger LOG = LoggerFactory.getLogger(EnumConfigurationResourceResolver.class);
    private final byte[] streamData;


    /**
     * Constructor for EnumConfigurationResourceResolver
     *
     * @param stream the stream
     */
    public EnumConfigurationResourceResolver(InputStream stream) {
        byte[] data = null;
        if (stream != null) {
            try {
                data = stream.readAllBytes();
            } catch (IOException e) {
                if (LOG.isDebugEnabled()) {
                    LOG.debug("Could not read stream: {}", e.getMessage(), e);
                }
                LOG.warn("Could not read stream: {}", e.getMessage());
            }
        }
        this.streamData = data;
    }


    /**
     * @see com.github.toolarium.enumeration.configuration.store.IEnumConfigurationResourceResolver#getEnumConfigurationResourceStream(java.lang.String, boolean)
     */
    @Override
    public InputStream getEnumConfigurationResourceStream(String configurationName, boolean ignoreCase) {
        if (streamData == null) {
            return null;
        }
        return new ByteArrayInputStream(streamData);
    }

}
