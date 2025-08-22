package com.facetec.sdk;

import android.os.Process;

public final class FaceTecOverlayCustomization {

    /* renamed from: c  reason: collision with root package name */
    public static int f9394c;

    /* renamed from: d  reason: collision with root package name */
    public static int f9395d;
    public int backgroundColor = -1;
    public int brandingImage = 0;
    public boolean showBrandingImage = true;

    public static int d() {
        int i6 = f9395d;
        int i9 = i6 % 7890674;
        f9395d = i6 + 1;
        if (i9 != 0) {
            return f9394c;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f9394c = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
