package com.facetec.sdk;

import android.graphics.Color;
import android.support.v4.media.session.h;

public final class FaceTecOvalCustomization {

    /* renamed from: a  reason: collision with root package name */
    public static int f9392a;

    /* renamed from: d  reason: collision with root package name */
    public static int f9393d;
    public int progressColor1 = Color.parseColor("#B3417FB2");
    public int progressColor2 = Color.parseColor("#B3417FB2");
    public int progressRadialOffset = -1;
    public int progressStrokeWidth = -1;
    public int strokeColor = Color.parseColor("#417FB2");
    public int strokeWidth = -1;

    public static int b() {
        int i6 = f9392a;
        int i9 = i6 % 5391757;
        f9392a = i6 + 1;
        if (i9 != 0) {
            return f9393d;
        }
        int h5 = h.h();
        f9393d = h5;
        return h5;
    }
}
