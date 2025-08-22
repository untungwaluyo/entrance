package io.sentry;

import D8.a;
import l1.C1393f;

public final class D2 {

    /* renamed from: a  reason: collision with root package name */
    public final m2 f18036a;

    public D2(m2 m2Var) {
        this.f18036a = m2Var;
    }

    public final a a(C1219j1 j1Var) {
        boolean z9;
        Double valueOf;
        E2 e22 = (E2) j1Var.f19015b;
        a aVar = e22.f19545d;
        if (aVar != null) {
            return C1393f.a(aVar);
        }
        m2 m2Var = this.f18036a;
        m2Var.getProfilesSampler();
        Double profilesSampleRate = m2Var.getProfilesSampleRate();
        boolean z10 = false;
        Double d9 = (Double) j1Var.f19016c;
        if (profilesSampleRate == null || profilesSampleRate.doubleValue() < d9.doubleValue()) {
            z9 = false;
        } else {
            z9 = true;
        }
        Boolean valueOf2 = Boolean.valueOf(z9);
        m2Var.getTracesSampler();
        a aVar2 = e22.f18043p;
        if (aVar2 != null) {
            return C1393f.a(aVar2);
        }
        Double tracesSampleRate = m2Var.getTracesSampleRate();
        double pow = Math.pow(2.0d, (double) m2Var.getBackpressureMonitor().a());
        if (tracesSampleRate == null) {
            valueOf = null;
        } else {
            valueOf = Double.valueOf(tracesSampleRate.doubleValue() / pow);
        }
        Double d10 = valueOf;
        if (d10 != null) {
            if (d10.doubleValue() >= d9.doubleValue()) {
                z10 = true;
            }
            return new a(Boolean.valueOf(z10), d10, d9, valueOf2, profilesSampleRate);
        }
        Boolean bool = Boolean.FALSE;
        return new a(bool, (Double) null, d9, bool, (Double) null);
    }
}
