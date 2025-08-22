package com.facetec.sdk;

import android.hardware.Camera;

public final /* synthetic */ class J implements Camera.AutoFocusCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ak f9467a;

    public /* synthetic */ J(ak akVar) {
        this.f9467a = akVar;
    }

    public final void onAutoFocus(boolean z9, Camera camera) {
        this.f9467a.e(z9, camera);
    }
}
