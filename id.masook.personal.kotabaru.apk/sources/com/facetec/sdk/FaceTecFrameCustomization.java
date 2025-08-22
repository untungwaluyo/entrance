package com.facetec.sdk;

import android.graphics.Color;

public final class FaceTecFrameCustomization {

    /* renamed from: b  reason: collision with root package name */
    public static int f9374b;

    /* renamed from: e  reason: collision with root package name */
    public static int f9375e;
    public int backgroundColor = -1;
    public int borderColor = Color.parseColor("#417FB2");
    public int borderWidth = -1;
    public int cornerRadius = -1;
    public int elevation = 0;

    public static int d() {
        int i6 = f9374b;
        int i9 = i6 % 6795050;
        f9374b = i6 + 1;
        if (i9 != 0) {
            return f9375e;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f9375e = maxMemory;
        return maxMemory;
    }
}
