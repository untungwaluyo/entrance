package com.google.android.material.datepicker;

import com.bumptech.glide.d;

/* renamed from: com.google.android.material.datepicker.d  reason: case insensitive filesystem */
public final /* synthetic */ class C0649d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f13951a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f13952b;

    public /* synthetic */ C0649d(y yVar, long j) {
        this.f13951a = yVar;
        this.f13952b = j;
    }

    public final void run() {
        y yVar = this.f13951a;
        yVar.f14047a.setError(String.format(yVar.f14051e, new Object[]{d.m(this.f13952b).replace(' ', 160)}));
        yVar.a();
    }
}
