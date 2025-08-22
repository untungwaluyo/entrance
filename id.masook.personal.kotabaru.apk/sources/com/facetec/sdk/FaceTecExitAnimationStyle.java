package com.facetec.sdk;

public enum FaceTecExitAnimationStyle {
    CIRCLE_FADE(0),
    RIPPLE_OUT(1),
    RIPPLE_IN(2),
    NONE(3);
    

    /* renamed from: c  reason: collision with root package name */
    private final int f9371c;

    private FaceTecExitAnimationStyle(int i6) {
        this.f9371c = i6;
    }

    public final int getValue() {
        return this.f9371c;
    }
}
