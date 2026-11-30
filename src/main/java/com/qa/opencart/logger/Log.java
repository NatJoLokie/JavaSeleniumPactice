
package com.qa.opencart.logger;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log {

    private static final Logger logger =
            LogManager.getLogger(Log.class);

    public static void info(String message) {
        logger.info("LOG_INFO: " + message);
    }

    public static void error(String message) {
        logger.error("LOG_ERROR: " + message);
    }

    public static void error(String message, Exception e) {
        logger.error("LOG_ERROR: " + message, e);
    }

    public static void debug(String message) {
        logger.debug(message);
    }

    public static void warn(String message) {
        logger.warn(message);
    }
}
