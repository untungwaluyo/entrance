package com.microsoft.clarity.q;

import A1.c;
import com.microsoft.clarity.models.LogLevel;
import d8.s;
import kotlin.jvm.internal.k;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static LogLevel f15423a = LogLevel.None;

    public static boolean a(LogLevel logLevel) {
        return logLevel.ordinal() >= f15423a.ordinal();
    }

    public static void b(String str) {
        if (a(LogLevel.Debug)) {
            a(str);
        }
    }

    public static final void c(String str) {
        if (a(LogLevel.Error)) {
            a(str);
        }
    }

    public static void d(String str) {
        if (a(LogLevel.Info)) {
            a(str);
        }
    }

    public static final void e(String str) {
        if (a(LogLevel.Warning)) {
            a(str);
        }
    }

    public static String a(String str) {
        String str2 = "";
        StringBuilder sb = new StringBuilder();
        try {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[5];
            StringBuilder sb2 = new StringBuilder("[");
            String fileName = stackTraceElement.getFileName();
            k.e(fileName, "stackTraceElement.fileName");
            sb2.append(s.y(s.y(fileName, ".kt", str2), ".java", str2));
            sb2.append("::");
            sb2.append(stackTraceElement.getMethodName());
            sb2.append("] ");
            str2 = sb2.toString();
        } catch (Exception unused) {
        }
        return c.n(sb, str2, str);
    }
}
