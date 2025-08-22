package com.facetec.sdk;

public final class os {

    /* renamed from: a  reason: collision with root package name */
    public static int f12360a;

    /* renamed from: e  reason: collision with root package name */
    public static int f12361e;

    public static int a() {
        int i6 = f12360a;
        int i9 = i6 % 9697143;
        f12360a = i6 + 1;
        if (i9 != 0) {
            return f12361e;
        }
        int priority = Thread.currentThread().getPriority();
        f12361e = priority;
        return priority;
    }

    public static String b() {
        return "okhttp/3.12.13";
    }
}
