package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.Typeface;
import android.support.v4.media.session.h;
import com.facebook.stetho.websocket.CloseCodes;

public final class FaceTecInitialLoadingAnimationCustomization {

    /* renamed from: c  reason: collision with root package name */
    public static int f9388c;

    /* renamed from: e  reason: collision with root package name */
    public static int f9389e;
    public float animationRelativeScale = 1.0f;
    public int backgroundColors = -1;
    public int customAnimation = 0;
    public int customAnimationImage = 0;
    public int customAnimationImageRotationInterval = CloseCodes.NORMAL_CLOSURE;
    public int defaultAnimationBackgroundColor = Color.parseColor("#E6E6E6");
    public int defaultAnimationForegroundColor = Color.parseColor("#417FB2");
    public int foregroundColor = Color.parseColor("#417FB2");
    public Typeface messageFont = null;

    public static int b() {
        int i6 = f9389e;
        int i9 = i6 % 9539390;
        f9389e = i6 + 1;
        if (i9 != 0) {
            return f9388c;
        }
        int h5 = h.h();
        f9388c = h5;
        return h5;
    }
}
