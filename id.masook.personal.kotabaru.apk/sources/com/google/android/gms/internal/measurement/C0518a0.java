package com.google.android.gms.internal.measurement;

import I2.D;
import android.os.Bundle;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.a0  reason: case insensitive filesystem */
public final class C0518a0 extends C0553h0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f13408e = 1;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f13409f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f13410g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0573l0 f13411h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f13412i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0518a0(C0573l0 l0Var, W w7, String str, String str2) {
        super(l0Var, true);
        this.f13412i = w7;
        this.f13409f = str;
        this.f13410g = str2;
        Objects.requireNonNull(l0Var);
        this.f13411h = l0Var;
    }

    public final void a() {
        switch (this.f13408e) {
            case 0:
                J j = this.f13411h.f13580f;
                D.g(j);
                j.getConditionalUserProperties(this.f13409f, this.f13410g, (G) this.f13412i);
                return;
            default:
                J j5 = this.f13411h.f13580f;
                D.g(j5);
                j5.setCurrentScreenByScionActivityInfo((W) this.f13412i, this.f13409f, this.f13410g, this.f13548a);
                return;
        }
    }

    public void b() {
        switch (this.f13408e) {
            case 0:
                ((G) this.f13412i).p((Bundle) null);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0518a0(C0573l0 l0Var, String str, String str2, G g5) {
        super(l0Var, true);
        this.f13409f = str;
        this.f13410g = str2;
        this.f13412i = g5;
        this.f13411h = l0Var;
    }
}
