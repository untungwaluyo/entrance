package com.facetec.sdk;

public final class pp {

    /* renamed from: a  reason: collision with root package name */
    public static int f12530a;

    /* renamed from: b  reason: collision with root package name */
    public static int f12531b;

    public static int a() {
        int i6 = f12531b;
        int i9 = i6 % 9082307;
        f12531b = i6 + 1;
        if (i9 != 0) {
            return f12530a;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f12530a = freeMemory;
        return freeMemory;
    }

    public static String e(oc ocVar) {
        String f9 = ocVar.f();
        String g5 = ocVar.g();
        if (g5 == null) {
            return f9;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f9);
        sb.append('?');
        sb.append(g5);
        return sb.toString();
    }
}
