package com.framework.rerun;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class RerunManager {

    private static final String RERUN_FILE =
            "target/failedrerun.txt";

    private RerunManager() {
    }

    public static boolean hasFailedScenarios() {

        File file = new File(RERUN_FILE);

        return file.exists()
                && file.length() > 0;
    }

    public static void clear() {

        try {

            Files.deleteIfExists(
                    Path.of(RERUN_FILE)
            );

        } catch (IOException e) {

            throw new RuntimeException(e);
        }
    }

    public static String getRerunFile() {

        return RERUN_FILE;
    }
}