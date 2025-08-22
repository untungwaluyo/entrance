package com.google.firebase.ktx;

import H4.a;
import a4.C0262a;
import a4.b;
import a4.c;
import a4.d;
import b4.C0405a;
import b4.C0406b;
import b4.h;
import b4.p;
import com.google.firebase.components.ComponentRegistrar;
import f8.r;
import java.util.List;
import java.util.concurrent.Executor;

public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    public List<C0406b> getComponents() {
        Class<C0262a> cls = C0262a.class;
        Class<r> cls2 = r.class;
        C0405a a3 = C0406b.a(new p(cls, cls2));
        Class<Executor> cls3 = Executor.class;
        a3.a(new h(new p(cls, cls3), 1, 0));
        a3.f8847f = a.f1992b;
        C0406b b9 = a3.b();
        Class<c> cls4 = c.class;
        C0405a a7 = C0406b.a(new p(cls4, cls2));
        a7.a(new h(new p(cls4, cls3), 1, 0));
        a7.f8847f = a.f1993c;
        C0406b b10 = a7.b();
        Class<b> cls5 = b.class;
        C0405a a9 = C0406b.a(new p(cls5, cls2));
        a9.a(new h(new p(cls5, cls3), 1, 0));
        a9.f8847f = a.f1994d;
        C0406b b11 = a9.b();
        Class<d> cls6 = d.class;
        C0405a a10 = C0406b.a(new p(cls6, cls2));
        a10.a(new h(new p(cls6, cls3), 1, 0));
        a10.f8847f = a.f1995e;
        return V3.b.G(b9, b10, b11, a10.b());
    }
}
