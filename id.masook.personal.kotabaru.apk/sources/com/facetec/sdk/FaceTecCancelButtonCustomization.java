package com.facetec.sdk;

import android.graphics.Rect;
import android.support.v4.media.session.h;

public final class FaceTecCancelButtonCustomization {

    /* renamed from: a  reason: collision with root package name */
    public static int f9345a;

    /* renamed from: b  reason: collision with root package name */
    public static int f9346b;

    /* renamed from: c  reason: collision with root package name */
    ButtonLocation f9347c = ButtonLocation.TOP_LEFT;
    public int customImage = 0;

    /* renamed from: d  reason: collision with root package name */
    Rect f9348d = null;
    public boolean hideForCameraPermissions = false;

    public enum ButtonLocation {
        TOP_LEFT("Top Left"),
        TOP_RIGHT("Top Right"),
        CUSTOM("Custom"),
        DISABLED("Disabled");
        

        /* renamed from: a  reason: collision with root package name */
        private final String f9350a;

        private ButtonLocation(String str) {
            this.f9350a = str;
        }

        public final String toString() {
            return this.f9350a;
        }
    }

    public static int a() {
        int i6 = f9345a;
        int i9 = i6 % 9317649;
        f9345a = i6 + 1;
        if (i9 != 0) {
            return f9346b;
        }
        int h5 = h.h();
        f9346b = h5;
        return h5;
    }

    public final Rect getCustomLocation() {
        return this.f9348d;
    }

    public final ButtonLocation getLocation() {
        return this.f9347c;
    }

    public final void setCustomLocation(Rect rect) {
        this.f9348d = rect;
    }

    public final void setLocation(ButtonLocation buttonLocation) {
        if (buttonLocation == null) {
            buttonLocation = ButtonLocation.TOP_LEFT;
        }
        this.f9347c = buttonLocation;
    }
}
