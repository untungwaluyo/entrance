package io.sentry;

import io.sentry.vendor.gson.stream.a;

/* renamed from: io.sentry.p0  reason: case insensitive filesystem */
public final /* synthetic */ class C1236p0 implements C1248r0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19075a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1266x0 f19076b;

    public /* synthetic */ C1236p0(C1266x0 x0Var, int i6) {
        this.f19075a = i6;
        this.f19076b = x0Var;
    }

    public final Object i() {
        switch (this.f19075a) {
            case 0:
                return ((a) this.f19076b.f19534b).v0();
            default:
                return Boolean.valueOf(((a) this.f19076b.f19534b).y());
        }
    }
}
