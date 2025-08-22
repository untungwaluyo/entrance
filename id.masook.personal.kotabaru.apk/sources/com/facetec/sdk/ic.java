package com.facetec.sdk;

public class ic {

    /* renamed from: d  reason: collision with root package name */
    public static int f11856d;

    /* renamed from: e  reason: collision with root package name */
    public static int f11857e;

    public static int e() {
        int i6 = f11857e;
        int i9 = i6 % 9941910;
        f11857e = i6 + 1;
        if (i9 != 0) {
            return f11856d;
        }
        int id2 = (int) Thread.currentThread().getId();
        f11856d = id2;
        return id2;
    }
}
