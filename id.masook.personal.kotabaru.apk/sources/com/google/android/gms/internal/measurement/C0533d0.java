package com.google.android.gms.internal.measurement;

import I2.D;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.measurement.d0  reason: case insensitive filesystem */
public final class C0533d0 extends C0553h0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f13506e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ G f13507f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0573l0 f13508g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0533d0(C0573l0 l0Var, G g5, int i6) {
        super(l0Var, true);
        this.f13506e = i6;
        this.f13507f = g5;
        this.f13508g = l0Var;
    }

    public final void a() {
        switch (this.f13506e) {
            case 0:
                J j = this.f13508g.f13580f;
                D.g(j);
                j.getGmpAppId(this.f13507f);
                return;
            case 1:
                J j5 = this.f13508g.f13580f;
                D.g(j5);
                j5.getCachedAppInstanceId(this.f13507f);
                return;
            case 2:
                J j9 = this.f13508g.f13580f;
                D.g(j9);
                j9.generateEventId(this.f13507f);
                return;
            case 3:
                J j10 = this.f13508g.f13580f;
                D.g(j10);
                j10.getCurrentScreenName(this.f13507f);
                return;
            default:
                J j11 = this.f13508g.f13580f;
                D.g(j11);
                j11.getCurrentScreenClass(this.f13507f);
                return;
        }
    }

    public final void b() {
        switch (this.f13506e) {
            case 0:
                this.f13507f.p((Bundle) null);
                return;
            case 1:
                this.f13507f.p((Bundle) null);
                return;
            case 2:
                this.f13507f.p((Bundle) null);
                return;
            case 3:
                this.f13507f.p((Bundle) null);
                return;
            default:
                this.f13507f.p((Bundle) null);
                return;
        }
    }
}
