package com.google.android.gms.internal.measurement;

import I2.D;
import android.app.Activity;

/* renamed from: com.google.android.gms.internal.measurement.j0  reason: case insensitive filesystem */
public final class C0563j0 extends C0553h0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f13564e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Activity f13565f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0568k0 f13566g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0563j0(C0568k0 k0Var, Activity activity, int i6) {
        super(k0Var.f13569a, true);
        this.f13564e = i6;
        switch (i6) {
            case 1:
                this.f13565f = activity;
                this.f13566g = k0Var;
                super(k0Var.f13569a, true);
                return;
            case 2:
                this.f13565f = activity;
                this.f13566g = k0Var;
                super(k0Var.f13569a, true);
                return;
            case 3:
                this.f13565f = activity;
                this.f13566g = k0Var;
                super(k0Var.f13569a, true);
                return;
            case 4:
                this.f13565f = activity;
                this.f13566g = k0Var;
                super(k0Var.f13569a, true);
                return;
            default:
                this.f13565f = activity;
                this.f13566g = k0Var;
                return;
        }
    }

    public final void a() {
        switch (this.f13564e) {
            case 0:
                J j = this.f13566g.f13569a.f13580f;
                D.g(j);
                j.onActivityStartedByScionActivityInfo(W.a(this.f13565f), this.f13549b);
                return;
            case 1:
                J j5 = this.f13566g.f13569a.f13580f;
                D.g(j5);
                j5.onActivityResumedByScionActivityInfo(W.a(this.f13565f), this.f13549b);
                return;
            case 2:
                J j9 = this.f13566g.f13569a.f13580f;
                D.g(j9);
                j9.onActivityPausedByScionActivityInfo(W.a(this.f13565f), this.f13549b);
                return;
            case 3:
                J j10 = this.f13566g.f13569a.f13580f;
                D.g(j10);
                j10.onActivityStoppedByScionActivityInfo(W.a(this.f13565f), this.f13549b);
                return;
            default:
                J j11 = this.f13566g.f13569a.f13580f;
                D.g(j11);
                j11.onActivityDestroyedByScionActivityInfo(W.a(this.f13565f), this.f13549b);
                return;
        }
    }
}
