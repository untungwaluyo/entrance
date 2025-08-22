package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import z.e;

public final class W0 {

    /* renamed from: c  reason: collision with root package name */
    public static final W0 f14450c = new W0();

    /* renamed from: a  reason: collision with root package name */
    public final C0713z0 f14451a = new C0713z0();

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f14452b = new ConcurrentHashMap();

    public final Z0 a(Class cls) {
        Z0 z0;
        K0 k02;
        Class cls2;
        C0690n0.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f14452b;
        Z0 z02 = (Z0) concurrentHashMap.get(cls);
        if (z02 != null) {
            return z02;
        }
        C0713z0 z0Var = this.f14451a;
        z0Var.getClass();
        Class cls3 = C0654a1.f14478a;
        Class<C0656b0> cls4 = C0656b0.class;
        if (cls4.isAssignableFrom(cls) || (cls2 = C0654a1.f14478a) == null || cls2.isAssignableFrom(cls)) {
            Y0 a3 = ((C0711y0) z0Var.f14597a).a(cls);
            if ((a3.f14463d & 2) == 2) {
                boolean isAssignableFrom = cls4.isAssignableFrom(cls);
                G0 g0 = a3.f14460a;
                if (isAssignableFrom) {
                    k02 = new K0(C0654a1.f14480c, J.f14365a, g0);
                } else {
                    q1 q1Var = C0654a1.f14479b;
                    I i6 = J.f14366b;
                    if (i6 != null) {
                        k02 = new K0(q1Var, i6, g0);
                    } else {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                }
                z0 = k02;
            } else if (cls4.isAssignableFrom(cls)) {
                if (e.d(a3.d()) != 1) {
                    z0 = J0.A(a3, Q0.f14440b, C0705v0.f14575b, C0654a1.f14480c, J.f14365a, D0.f14349b);
                } else {
                    z0 = J0.A(a3, Q0.f14440b, C0705v0.f14575b, C0654a1.f14480c, (I) null, D0.f14349b);
                }
            } else if (e.d(a3.d()) != 1) {
                P0 p02 = Q0.f14439a;
                C0701t0 t0Var = C0705v0.f14574a;
                q1 q1Var2 = C0654a1.f14479b;
                I i9 = J.f14366b;
                if (i9 != null) {
                    z0 = J0.A(a3, p02, t0Var, q1Var2, i9, D0.f14348a);
                } else {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
            } else {
                z0 = J0.A(a3, Q0.f14439a, C0705v0.f14574a, C0654a1.f14479b, (I) null, D0.f14348a);
            }
            Z0 z03 = (Z0) concurrentHashMap.putIfAbsent(cls, z0);
            if (z03 != null) {
                return z03;
            }
            return z0;
        }
        throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
    }

    public final Z0 b(Object obj) {
        return a(obj.getClass());
    }
}
