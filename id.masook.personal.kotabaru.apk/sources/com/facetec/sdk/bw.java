package com.facetec.sdk;

import android.app.Activity;
import java.lang.ref.WeakReference;

final class bw implements FaceTecIDScanResultCallback {

    /* renamed from: d  reason: collision with root package name */
    public static int f10306d;

    /* renamed from: e  reason: collision with root package name */
    public static int f10307e;

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<bf> f10308b;

    public bw(bf bfVar) {
        this.f10308b = new WeakReference<>(bfVar);
    }

    public static int d() {
        int i6 = f10307e;
        int i9 = i6 % 5214837;
        f10307e = i6 + 1;
        if (i9 != 0) {
            return f10306d;
        }
        int activeCount = Thread.activeCount();
        f10306d = activeCount;
        return activeCount;
    }

    public final void cancel() {
        bf bfVar = this.f10308b.get();
        if (ba.a((Activity) bfVar)) {
            this.f10308b.clear();
            bfVar.f10006I = true;
            bfVar.C();
        }
    }

    public final boolean proceedToNextStep(String str) {
        bf bfVar = this.f10308b.get();
        if (ba.a((Activity) bfVar)) {
            return bfVar.c(str);
        }
        return false;
    }

    public final void uploadMessageOverride(String str) {
        bf bfVar = this.f10308b.get();
        if (ba.a((Activity) bfVar)) {
            bfVar.a(str);
        }
    }

    public final void uploadProgress(float f9) {
        bf bfVar = this.f10308b.get();
        if (ba.a((Activity) bfVar)) {
            bfVar.b(f9);
        }
    }
}
