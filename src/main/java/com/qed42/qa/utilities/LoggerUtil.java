package com.qed42.qa.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtil {

    private static final Logger logger = LogManager.getLogger(LoggerUtil.class);

    // ✅ CI environments like GitHub Actions or Jenkins
    private static final boolean IS_CI = System.getenv("CI") != null;
    private static final boolean ENABLE_COLORS = !IS_CI;

    // ✅ ANSI Color Codes
    private static final String RESET = "\033[0m";
    private static final String GREEN = "\033[0;32m";
    private static final String RED = "\033[0;31m";
    private static final String YELLOW = "\033[0;33m";
    private static final String BLUE = "\033[0;34m";

    // ✅ Info log
    public static void logInfo(String message) {
        logger.info("🔧 [ElementActions] ℹ️ " + message);
    }

    // ✅ Success log
    public static void logPass(String message) {
        String msg = "🔧 [ElementActions] ✅ " + message;
        logger.info(ENABLE_COLORS ? GREEN + msg + RESET : msg);
    }

    // ✅ Failure log (with exception)
    public static void logFail(String message, Throwable t) {
        String msg = "🔧 [ElementActions] ❌ " + message + " | " + t.getMessage();
        logger.error(ENABLE_COLORS ? RED + msg + RESET : msg, t);
    }

    // ✅ Failure log (without exception)
    public static void logFail(String message) {
        String msg = "🔧 [ElementActions] ❌ " + message;
        logger.error(ENABLE_COLORS ? RED + msg + RESET : msg);
    }

    // ✅ Warning log
    public static void logWarning(String message) {
        String msg = "🔧 [ElementActions] ⚠️ " + message;
        logger.warn(ENABLE_COLORS ? YELLOW + msg + RESET : msg);
    }

    // ✅ Debug log
    public static void logDebug(String message) {
        String msg = "🔧 [ElementActions] 🐞 " + message;
        logger.debug(ENABLE_COLORS ? BLUE + msg + RESET : msg);
    }

    // ✅ Step log
    public static void logStep(String message) {
        String msg = "🔧 [ElementActions] 🚀 " + message;
        logger.info(ENABLE_COLORS ? BLUE + msg + RESET : msg);
    }

    // ✅ Custom module log (optional)
    public static void logPass(String module, String message) {
        String msg = "🔧 [" + module + "] ✅ " + message;
        logger.info(ENABLE_COLORS ? GREEN + msg + RESET : msg);
    }

}
