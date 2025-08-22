package com.facetec.sdk;

import android.hardware.Camera;

public final /* synthetic */ class I implements Camera.AutoFocusMoveCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ak f9464a;

    public /* synthetic */ I(ak akVar) {
        this.f9464a = akVar;
    }

    public final void onAutoFocusMoving(boolean z9, Camera camera) {
        this.f9464a.b(z9, camera);
    }
}
