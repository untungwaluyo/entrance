package com.google.android.gms.internal.measurement;

import I2.D;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.measurement.f0  reason: case insensitive filesystem */
public final class C0543f0 extends C0553h0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f13531e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f13532f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f13533g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ G f13534h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C0573l0 f13535i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0543f0(C0573l0 l0Var, String str, String str2, boolean z9, G g5) {
        super(l0Var, true);
        this.f13531e = str;
        this.f13532f = str2;
        this.f13533g = z9;
        this.f13534h = g5;
        this.f13535i = l0Var;
    }

    public final void a() {
        J j = this.f13535i.f13580f;
        D.g(j);
        j.getUserProperties(this.f13531e, this.f13532f, this.f13533g, this.f13534h);
    }

    public final void b() {
        this.f13534h.p((Bundle) null);
    }
}
