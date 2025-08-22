package com.facetec.sdk;

import android.os.Process;

public class hm {

    /* renamed from: b  reason: collision with root package name */
    public static int f11817b;

    /* renamed from: c  reason: collision with root package name */
    public static int f11818c;

    public static int d() {
        int i6 = f11818c;
        int i9 = i6 % 6492684;
        f11818c = i6 + 1;
        if (i9 != 0) {
            return f11817b;
        }
        int myUid = Process.myUid();
        f11817b = myUid;
        return myUid;
    }
}
