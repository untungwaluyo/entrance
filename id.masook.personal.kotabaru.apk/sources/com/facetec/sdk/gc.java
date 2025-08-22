package com.facetec.sdk;

public abstract class gc<T> extends ey<T> {

    /* renamed from: a  reason: collision with root package name */
    public static int f11509a;

    /* renamed from: c  reason: collision with root package name */
    public static int f11510c;

    public static int b() {
        int i6 = f11509a;
        int i9 = i6 % 6881927;
        f11509a = i6 + 1;
        if (i9 != 0) {
            return f11510c;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f11510c = maxMemory;
        return maxMemory;
    }

    public abstract ey<T> d();
}
