package com.facetec.sdk;

import android.renderscript.Allocation;

public final /* synthetic */ class p1 implements Allocation.OnBufferAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dv f12428a;

    public /* synthetic */ p1(dv dvVar) {
        this.f12428a = dvVar;
    }

    public final void onBufferAvailable(Allocation allocation) {
        this.f12428a.b(allocation);
    }
}
