package com.facetec.sdk;

public final class gs implements ex {

    /* renamed from: b  reason: collision with root package name */
    private static final gn f11749b = new gn();

    /* renamed from: e  reason: collision with root package name */
    private static final gu f11750e = new gu();

    public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
        try {
            if (gjVar.d() == C0489m.class) {
                return new cg(eaVar, f11750e, f11749b);
            }
        } catch (NoClassDefFoundError unused) {
        }
        try {
            if (C0501s.class.isAssignableFrom(gjVar.d())) {
                return new cc(eaVar, f11750e, f11749b);
            }
            return null;
        } catch (NoClassDefFoundError unused2) {
            return null;
        }
    }
}
