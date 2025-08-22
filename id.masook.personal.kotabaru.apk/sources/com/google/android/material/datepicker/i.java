package com.google.android.material.datepicker;

import H0.F;
import H0.k0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public final class i extends LinearLayoutManager {

    /* renamed from: E  reason: collision with root package name */
    public final /* synthetic */ int f13962E;

    /* renamed from: F  reason: collision with root package name */
    public final /* synthetic */ l f13963F;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(l lVar, int i6, int i9) {
        super(i6);
        this.f13963F = lVar;
        this.f13962E = i9;
    }

    public final void B0(k0 k0Var, int[] iArr) {
        int i6 = this.f13962E;
        l lVar = this.f13963F;
        if (i6 == 0) {
            iArr[0] = lVar.f13977s0.getWidth();
            iArr[1] = lVar.f13977s0.getWidth();
            return;
        }
        iArr[0] = lVar.f13977s0.getHeight();
        iArr[1] = lVar.f13977s0.getHeight();
    }

    public final void y0(RecyclerView recyclerView, int i6) {
        F f9 = new F(recyclerView.getContext());
        f9.f1553a = i6;
        z0(f9);
    }
}
