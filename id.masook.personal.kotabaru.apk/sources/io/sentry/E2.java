package io.sentry;

import D8.a;
import g6.V;
import io.sentry.protocol.C;
import io.sentry.protocol.t;
import k4.u0;
import v7.C1806a;

public final class E2 extends x2 {

    /* renamed from: q  reason: collision with root package name */
    public static final C f18040q = C.CUSTOM;

    /* renamed from: n  reason: collision with root package name */
    public String f18041n;

    /* renamed from: o  reason: collision with root package name */
    public C f18042o;

    /* renamed from: p  reason: collision with root package name */
    public a f18043p;

    public E2(String str, C c9, String str2, a aVar) {
        super(new t(), new z2(), str2, (z2) null);
        Boolean bool;
        Double d9;
        Double d10;
        u0.y(str, "name is required");
        this.f18041n = str;
        this.f18042o = c9;
        a(aVar);
        if (aVar == null) {
            bool = null;
        } else {
            bool = (Boolean) aVar.f671c;
        }
        if (aVar == null) {
            d9 = null;
        } else {
            d9 = (Double) aVar.f672d;
        }
        if (aVar == null) {
            d10 = null;
        } else {
            d10 = (Double) aVar.f673e;
        }
        this.f19553m = C1806a.e((C1190c) null, bool, d9, d10);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [io.sentry.x2, io.sentry.E2] */
    public static E2 b(V v9) {
        v9.getClass();
        C1190c cVar = (C1190c) v9.f16484d;
        Double d9 = cVar.f18849c;
        ? x2Var = new x2((t) v9.f16482b, (z2) v9.f16483c, "default", (z2) null);
        x2Var.f18041n = "<unlabeled transaction>";
        x2Var.f18043p = null;
        x2Var.f18042o = f18040q;
        x2Var.f19553m = C1806a.e(cVar, (Boolean) null, (Double) null, (Double) null);
        return x2Var;
    }
}
