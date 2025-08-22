package com.facetec.sdk;

import android.os.Build;
import android.os.SystemClock;

final class de {

    /* renamed from: b  reason: collision with root package name */
    public static int f10781b;

    /* renamed from: e  reason: collision with root package name */
    public static int f10782e;

    /* renamed from: a  reason: collision with root package name */
    private final String[] f10783a;

    /* renamed from: c  reason: collision with root package name */
    private final float f10784c = 0.8f;

    /* renamed from: d  reason: collision with root package name */
    final boolean f10785d;

    /* renamed from: f  reason: collision with root package name */
    private final float f10786f = 0.55f;

    /* renamed from: g  reason: collision with root package name */
    private final float f10787g = 1.0f;

    /* renamed from: h  reason: collision with root package name */
    private final float f10788h = 0.8f;

    /* renamed from: i  reason: collision with root package name */
    private final float f10789i = 0.6f;
    private final float j = 0.5f;

    /* renamed from: m  reason: collision with root package name */
    private final float f10790m = 0.45f;

    /* renamed from: n  reason: collision with root package name */
    private final float f10791n = 0.5f;

    public de() {
        String[] strArr = {"2109119DG", "M2010J19CG", "Pixel 6a"};
        this.f10783a = strArr;
        int length = strArr.length;
        boolean z9 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                break;
            }
            if (Build.MODEL.contains(strArr[i6])) {
                z9 = true;
                break;
            }
            i6++;
        }
        this.f10785d = z9;
    }

    public static int c() {
        int i6 = f10782e;
        int i9 = i6 % 7460523;
        f10782e = i6 + 1;
        if (i9 != 0) {
            return f10781b;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f10781b = uptimeMillis;
        return uptimeMillis;
    }

    public final float a() {
        if (this.f10785d) {
            return 0.6f;
        }
        return 1.0f;
    }

    public final float d() {
        if (this.f10785d) {
            return 0.45f;
        }
        return 0.5f;
    }
}
