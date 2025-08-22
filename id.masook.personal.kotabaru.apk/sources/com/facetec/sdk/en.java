package com.facetec.sdk;

public class en extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public static int f11148a;

    /* renamed from: b  reason: collision with root package name */
    public static int f11149b;

    public en(String str) {
        super(str);
    }

    public static int d() {
        int i6 = f11148a;
        int i9 = i6 % 9403831;
        f11148a = i6 + 1;
        if (i9 != 0) {
            return f11149b;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f11149b = freeMemory;
        return freeMemory;
    }

    public en(String str, Throwable th) {
        super(str, th);
    }

    public en(Throwable th) {
        super(th);
    }
}
