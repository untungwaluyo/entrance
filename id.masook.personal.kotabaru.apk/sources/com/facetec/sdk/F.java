package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.util.Size;
import com.facetec.sdk.C0483j;
import com.facetec.sdk.dv;

public final /* synthetic */ class F implements dv.d, C0483j.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9337a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9338b;

    public /* synthetic */ F(Object obj, int i6) {
        this.f9337a = i6;
        this.f9338b = obj;
    }

    public Object create() {
        switch (this.f9337a) {
            case 1:
                return dm.e((Activity) this.f9338b);
            default:
                return ((Context) this.f9338b).getResources();
        }
    }

    public void onImageAvailable(byte[] bArr, Size size) {
        ((ae) this.f9338b).c(bArr, size);
    }
}
