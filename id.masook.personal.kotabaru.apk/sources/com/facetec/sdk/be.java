package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import java.lang.ref.WeakReference;

final class be implements FaceTecFaceScanResultCallback {

    /* renamed from: b  reason: collision with root package name */
    public static int f9995b;

    /* renamed from: e  reason: collision with root package name */
    public static int f9996e;

    /* renamed from: d  reason: collision with root package name */
    private final WeakReference<bf> f9997d;

    public be(bf bfVar) {
        this.f9997d = new WeakReference<>(bfVar);
    }

    public static int b() {
        int i6 = f9995b;
        int i9 = i6 % 5181440;
        f9995b = i6 + 1;
        if (i9 != 0) {
            return f9996e;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f9996e = uptimeMillis;
        return uptimeMillis;
    }

    private bf d(boolean z9) {
        bf bfVar = this.f9997d.get();
        if (z9) {
            this.f9997d.clear();
        }
        return bfVar;
    }

    public final void cancel() {
        FaceTecSDK.f9404h++;
        bf d9 = d(true);
        if (ba.a((Activity) d9)) {
            d9.f10006I = true;
            C0497q.d((Context) d9, C0469c.DEVELOPER_USED_FACESCAN_CALLBACK, "cancel", (Throwable) null);
            d9.d(d9.f9999B.getStatus());
        }
    }

    public final boolean proceedToNextStep(String str) {
        return proceedToNextStep(str, FaceTecIDScanNextStep.SELECTION_SCREEN);
    }

    public final void retry() {
        FaceTecSDK.f9403f++;
        bf d9 = d(true);
        if (ba.a((Activity) d9)) {
            d9.y();
        }
    }

    public final void succeed() {
        succeed(FaceTecIDScanNextStep.SELECTION_SCREEN);
    }

    public final void uploadMessageOverride(String str) {
        bf d9 = d(false);
        if (ba.a((Activity) d9)) {
            d9.a(str);
        }
    }

    public final void uploadProgress(float f9) {
        bf d9 = d(false);
        if (ba.a((Activity) d9)) {
            d9.b(f9);
        }
    }

    public final boolean proceedToNextStep(String str, FaceTecIDScanNextStep faceTecIDScanNextStep) {
        bf d9 = d(true);
        if (ba.a((Activity) d9)) {
            return d9.b(str, faceTecIDScanNextStep);
        }
        return false;
    }

    public final void succeed(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        FaceTecSDK.f9401d++;
        bf d9 = d(true);
        if (ba.a((Activity) d9)) {
            d9.c(faceTecIDScanNextStep);
        }
    }
}
