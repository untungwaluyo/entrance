package com.facetec.sdk;

public class iu {

    /* renamed from: c  reason: collision with root package name */
    public static int f11892c;

    /* renamed from: e  reason: collision with root package name */
    public static int f11893e;

    public static int c() {
        int i6 = f11892c;
        int i9 = i6 % 5966524;
        f11892c = i6 + 1;
        if (i9 != 0) {
            return f11893e;
        }
        int priority = Thread.currentThread().getPriority();
        f11893e = priority;
        return priority;
    }
}
