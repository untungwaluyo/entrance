package com.google.android.gms.internal.measurement;

import I2.D;
import P2.b;
import java.util.Objects;

public final class X extends C0553h0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f13380e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f13381f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0573l0 f13382g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(C0573l0 l0Var, String str, int i6) {
        super(l0Var, true);
        this.f13380e = i6;
        this.f13381f = str;
        this.f13382g = l0Var;
    }

    public final void a() {
        switch (this.f13380e) {
            case 0:
                J j = this.f13382g.f13580f;
                D.g(j);
                j.setUserProperty("fcm", "_ln", new b(this.f13381f), true, this.f13548a);
                return;
            case 1:
                J j5 = this.f13382g.f13580f;
                D.g(j5);
                j5.beginAdUnitExposure(this.f13381f, this.f13549b);
                return;
            default:
                J j9 = this.f13382g.f13580f;
                D.g(j9);
                j9.endAdUnitExposure(this.f13381f, this.f13549b);
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public X(C0573l0 l0Var, String str) {
        super(l0Var, true);
        this.f13380e = 0;
        this.f13381f = str;
        Objects.requireNonNull(l0Var);
        this.f13382g = l0Var;
    }
}
