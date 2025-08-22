package com.facetec.sdk;

public class je {

    /* renamed from: c  reason: collision with root package name */
    public static int f11918c;

    /* renamed from: e  reason: collision with root package name */
    public static int f11919e;

    public static int a() {
        int i6 = f11919e;
        int i9 = i6 % 5616577;
        f11919e = i6 + 1;
        if (i9 != 0) {
            return f11918c;
        }
        int priority = Thread.currentThread().getPriority();
        f11918c = priority;
        return priority;
    }
}
