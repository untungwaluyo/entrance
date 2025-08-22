package io.sentry;

import io.sentry.util.c;

/* renamed from: io.sentry.a2  reason: case insensitive filesystem */
public final /* synthetic */ class C1159a2 implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18211a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m2 f18212b;

    public /* synthetic */ C1159a2(m2 m2Var, int i6) {
        this.f18211a = i6;
        this.f18212b = m2Var;
    }

    public final Object g() {
        switch (this.f18211a) {
            case 0:
                return m2.a(this.f18212b);
            case 1:
                m2 m2Var = this.f18212b;
                m2Var.getClass();
                return new C1272z0(m2Var);
            default:
                return this.f18212b.getClass();
        }
    }
}
