package com.example.epoll.util;

import java.util.logging.Level;
import java.util.logging.Logger;

public class ExceptionUtil {
    private static final Logger logger = Logger.getLogger(ExceptionUtil.class.getName());

    public static void handleException(Exception e) {
        logger.log(Level.SEVERE, "Exception caught", e);
    }
}