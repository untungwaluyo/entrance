package com.google.android.gms.internal.measurement;

import I2.D;
import android.os.Bundle;
import java.util.Objects;

public final class Z extends C0553h0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f13394e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f13395f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f13396g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Bundle f13397h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C0573l0 f13398i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Z(C0573l0 l0Var, String str, String str2, Bundle bundle, int i6) {
        super(l0Var, true);
        this.f13394e = i6;
        switch (i6) {
            case 1:
                this.f13395f = str;
                this.f13396g = str2;
                this.f13397h = bundle;
                Objects.requireNonNull(l0Var);
                this.f13398i = l0Var;
                super(l0Var, true);
                return;
            default:
                this.f13395f = str;
                this.f13396g = str2;
                this.f13397h = bundle;
                this.f13398i = l0Var;
                return;
        }
    }

    public final void a() {
        switch (this.f13394e) {
            case 0:
                J j = this.f13398i.f13580f;
                D.g(j);
                j.clearConditionalUserProperty(this.f13395f, this.f13396g, this.f13397h);
                return;
            default:
                long j5 = this.f13548a;
                J j9 = this.f13398i.f13580f;
                D.g(j9);
                j9.logEvent(this.f13395f, this.f13396g, this.f13397h, true, true, j5);
                return;
        }
    }
}
