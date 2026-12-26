package org.informatics.config;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceConfig {
    private static final ExecutorService executorService =
            Executors.newFixedThreadPool(10);

    public static ExecutorService getExecutorService() {
        return executorService;
    }
}