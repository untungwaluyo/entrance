package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f14289a;

    public b(ClockFaceView clockFaceView) {
        this.f14289a = clockFaceView;
    }

    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f14289a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f14268t.f14277d) - clockFaceView.f14261B;
        if (height != clockFaceView.f14292r) {
            clockFaceView.f14292r = height;
            clockFaceView.m();
            int i6 = clockFaceView.f14292r;
            ClockHandView clockHandView = clockFaceView.f14268t;
            clockHandView.f14284l = i6;
            clockHandView.invalidate();
        }
        return true;
    }
}
