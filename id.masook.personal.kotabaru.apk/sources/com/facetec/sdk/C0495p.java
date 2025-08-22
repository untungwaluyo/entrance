package com.facetec.sdk;

import java.io.PrintWriter;
import java.io.StringWriter;

/* renamed from: com.facetec.sdk.p  reason: case insensitive filesystem */
final class C0495p {

    /* renamed from: c  reason: collision with root package name */
    public static int f12423c;

    /* renamed from: d  reason: collision with root package name */
    public static int f12424d;

    public static int d() {
        int i6 = f12424d;
        int i9 = i6 % 8976976;
        f12424d = i6 + 1;
        if (i9 != 0) {
            return f12423c;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f12423c = freeMemory;
        return freeMemory;
    }

    public static String e(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
