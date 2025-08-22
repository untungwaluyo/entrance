package com.facetec.sdk;

public class id {

    /* renamed from: a  reason: collision with root package name */
    public static int f11858a;

    /* renamed from: e  reason: collision with root package name */
    public static int f11859e;

    public static int e() {
        int i6 = f11858a;
        int i9 = i6 % 7398839;
        f11858a = i6 + 1;
        if (i9 != 0) {
            return f11859e;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f11859e = maxMemory;
        return maxMemory;
    }
}
