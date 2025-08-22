package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.Typeface;

public final class FaceTecFeedbackCustomization {

    /* renamed from: c  reason: collision with root package name */
    public static int f9372c;

    /* renamed from: e  reason: collision with root package name */
    public static int f9373e;
    public int backgroundColors = Color.parseColor("#417FB2");
    public int cornerRadius = -1;
    public int elevation = 10;
    public boolean enablePulsatingText = true;
    public int textColor = -1;
    public Typeface textFont = null;

    public static int c() {
        int i6 = f9373e;
        int i9 = i6 % 5196247;
        f9373e = i6 + 1;
        if (i9 != 0) {
            return f9372c;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f9372c = i10;
        return i10;
    }
}
