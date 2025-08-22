package com.facebook.stetho.common;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import z.e;

public class LogRedirector {
    private static volatile Logger sLogger;

    public interface Logger {
        boolean isLoggable(String str, int i6);

        void log(int i6, String str, String str2);
    }

    public static void d(String str, String str2, Throwable th) {
        StringBuilder c9 = e.c(str2, "\n");
        c9.append(formatThrowable(th));
        d(str, c9.toString());
    }

    public static void e(String str, String str2, Throwable th) {
        StringBuilder c9 = e.c(str2, "\n");
        c9.append(formatThrowable(th));
        e(str, c9.toString());
    }

    private static String formatThrowable(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace();
        printWriter.flush();
        return stringWriter.toString();
    }

    public static void i(String str, String str2, Throwable th) {
        StringBuilder c9 = e.c(str2, "\n");
        c9.append(formatThrowable(th));
        i(str, c9.toString());
    }

    public static boolean isLoggable(String str, int i6) {
        Logger logger = sLogger;
        if (logger != null) {
            return logger.isLoggable(str, i6);
        }
        return Log.isLoggable(str, i6);
    }

    private static void log(int i6, String str, String str2) {
        Logger logger = sLogger;
        if (logger != null) {
            logger.log(i6, str, str2);
        } else {
            Log.println(i6, str, str2);
        }
    }

    public static void setLogger(Logger logger) {
        Util.throwIfNull(logger);
        Util.throwIfNotNull(sLogger);
        sLogger = logger;
    }

    public static void v(String str, String str2, Throwable th) {
        StringBuilder c9 = e.c(str2, "\n");
        c9.append(formatThrowable(th));
        v(str, c9.toString());
    }

    public static void w(String str, String str2, Throwable th) {
        StringBuilder c9 = e.c(str2, "\n");
        c9.append(formatThrowable(th));
        w(str, c9.toString());
    }

    public static void d(String str, String str2) {
        log(3, str, str2);
    }

    public static void e(String str, String str2) {
        log(6, str, str2);
    }

    public static void i(String str, String str2) {
        log(4, str, str2);
    }

    public static void v(String str, String str2) {
        log(2, str, str2);
    }

    public static void w(String str, String str2) {
        log(5, str, str2);
    }
}
