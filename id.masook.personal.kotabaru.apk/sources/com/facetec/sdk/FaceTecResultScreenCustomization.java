package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.Typeface;
import android.support.v4.media.session.h;
import com.facebook.stetho.websocket.CloseCodes;

public final class FaceTecResultScreenCustomization {

    /* renamed from: b  reason: collision with root package name */
    public static int f9396b;

    /* renamed from: d  reason: collision with root package name */
    public static int f9397d;
    public int activityIndicatorColor = Color.parseColor("#417FB2");
    public float animationRelativeScale = 1.0f;
    public int backgroundColors = -1;
    public int customActivityIndicatorAnimation = 0;
    public int customActivityIndicatorImage = 0;
    public int customActivityIndicatorRotationInterval = CloseCodes.NORMAL_CLOSURE;
    public int customResultAnimationSuccess = 0;
    public int customResultAnimationUnsuccess = 0;
    public int foregroundColor = Color.parseColor("#417FB2");
    public Typeface messageFont = null;
    public int resultAnimationBackgroundColor = Color.parseColor("#417FB2");
    public double resultAnimationDisplayTime = 2.0d;
    public int resultAnimationForegroundColor = -1;
    public int resultAnimationSuccessBackgroundImage = 0;
    public int resultAnimationUnsuccessBackgroundImage = 0;
    public boolean showUploadProgressBar = true;
    public int uploadProgressFillColor = Color.parseColor("#417FB2");
    public int uploadProgressTrackColor = Color.parseColor("#66000000");

    public static int b() {
        int i6 = f9397d;
        int i9 = i6 % 9541352;
        f9397d = i6 + 1;
        if (i9 != 0) {
            return f9396b;
        }
        int i10 = h.i(518367135);
        f9396b = i10;
        return i10;
    }
}
