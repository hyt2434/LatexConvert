package com.latexconverter.saas.backend.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CleanupScheduler {

    private static final Logger LOGGER = LoggerFactory.getLogger(CleanupScheduler.class);

    @Scheduled(cron = "0 0 3 * * *")
    public void cleanupTempFiles() {
        LOGGER.info("Cleanup scheduler placeholder executed");
    }
}
