package com.facetec.sdk;

public class jb {

    /* renamed from: a  reason: collision with root package name */
    public static int f11912a;

    /* renamed from: c  reason: collision with root package name */
    public static int f11913c;

    public static int d() {
        int i6 = f11913c;
        int i9 = i6 % 8232917;
        f11913c = i6 + 1;
        if (i9 != 0) {
            return f11912a;
        }
        int activeCount = Thread.activeCount();
        f11912a = activeCount;
        return activeCount;
    }
}
