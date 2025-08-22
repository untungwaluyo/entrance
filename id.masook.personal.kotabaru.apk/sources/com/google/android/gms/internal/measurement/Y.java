package com.google.android.gms.internal.measurement;

import I2.D;
import P2.b;
import android.content.Intent;
import android.os.Bundle;
import b3.C0367k1;
import java.util.Objects;

public final class Y extends C0553h0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f13385e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0573l0 f13386f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f13387g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(C0573l0 l0Var, Object obj, int i6) {
        super(l0Var, true);
        this.f13385e = i6;
        this.f13387g = obj;
        this.f13386f = l0Var;
    }

    public final void a() {
        switch (this.f13385e) {
            case 0:
                J j = this.f13386f.f13580f;
                D.g(j);
                j.setConditionalUserProperty((Bundle) this.f13387g, this.f13548a);
                return;
            case 1:
                J j5 = this.f13386f.f13580f;
                D.g(j5);
                j5.retrieveAndUploadBatches(new C0528c0(this, (C0367k1) this.f13387g));
                return;
            case 2:
                J j9 = this.f13386f.f13580f;
                D.g(j9);
                j9.logHealthData(5, "Error with data collection. Data lost.", new b((Exception) this.f13387g), new b((Object) null), new b((Object) null));
                return;
            case 3:
                J j10 = this.f13386f.f13580f;
                D.g(j10);
                j10.setSgtmDebugInfo((Intent) this.f13387g);
                return;
            default:
                J j11 = this.f13386f.f13580f;
                D.g(j11);
                j11.registerOnMeasurementEventListener((C0558i0) this.f13387g);
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Y(C0573l0 l0Var, C0558i0 i0Var) {
        super(l0Var, true);
        this.f13385e = 4;
        this.f13387g = i0Var;
        Objects.requireNonNull(l0Var);
        this.f13386f = l0Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Y(C0573l0 l0Var, Exception exc) {
        super(l0Var, false);
        this.f13385e = 2;
        this.f13387g = exc;
        Objects.requireNonNull(l0Var);
        this.f13386f = l0Var;
    }
}
