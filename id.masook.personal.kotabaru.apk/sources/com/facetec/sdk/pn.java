package com.facetec.sdk;

public final class pn {

    /* renamed from: d  reason: collision with root package name */
    public static int f12521d;

    /* renamed from: e  reason: collision with root package name */
    public static int f12522e;

    public static boolean d(String str) {
        if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
            return true;
        }
        return false;
    }

    public static boolean e(String str) {
        return !str.equals("GET") && !str.equals("HEAD");
    }

    public static int e() {
        int i6 = f12521d;
        int i9 = i6 % 7835040;
        f12521d = i6 + 1;
        if (i9 != 0) {
            return f12522e;
        }
        int activeCount = Thread.activeCount();
        f12522e = activeCount;
        return activeCount;
    }
}
