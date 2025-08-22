package com.facetec.sdk;

import android.os.Process;

public final class pl extends ok {

    /* renamed from: a  reason: collision with root package name */
    public static int f12516a;

    /* renamed from: b  reason: collision with root package name */
    public static int f12517b;

    /* renamed from: e  reason: collision with root package name */
    private final String f12518e;

    /* renamed from: h  reason: collision with root package name */
    private final qy f12519h;

    /* renamed from: i  reason: collision with root package name */
    private final long f12520i;

    public pl(String str, long j, qy qyVar) {
        this.f12518e = str;
        this.f12520i = j;
        this.f12519h = qyVar;
    }

    public static int j() {
        int i6 = f12517b;
        int i9 = i6 % 9684686;
        f12517b = i6 + 1;
        if (i9 != 0) {
            return f12516a;
        }
        int myTid = Process.myTid();
        f12516a = myTid;
        return myTid;
    }

    public final qy a() {
        return this.f12519h;
    }

    public final long b() {
        return this.f12520i;
    }

    public final og d() {
        String str = this.f12518e;
        if (str != null) {
            return og.a(str);
        }
        return null;
    }
}
