package com.google.protobuf;

import java.util.List;

/* renamed from: com.google.protobuf.u0  reason: case insensitive filesystem */
public final class C0703u0 extends C0705v0 {
    public final void a(long j, Object obj) {
        C0661d dVar = (C0661d) ((C0688m0) y1.f14590c.k(j, obj));
        if (dVar.f14488a) {
            dVar.f14488a = false;
        }
    }

    public final void b(long j, Object obj, Object obj2) {
        x1 x1Var = y1.f14590c;
        C0688m0 m0Var = (C0688m0) x1Var.k(j, obj);
        C0688m0 m0Var2 = (C0688m0) x1Var.k(j, obj2);
        int size = m0Var.size();
        int size2 = m0Var2.size();
        if (size > 0 && size2 > 0) {
            if (!((C0661d) m0Var).f14488a) {
                m0Var = m0Var.n(size2 + size);
            }
            m0Var.addAll(m0Var2);
        }
        if (size > 0) {
            m0Var2 = m0Var;
        }
        y1.s(j, obj, m0Var2);
    }

    public final List c(long j, Object obj) {
        int i6;
        C0688m0 m0Var = (C0688m0) y1.f14590c.k(j, obj);
        if (((C0661d) m0Var).f14488a) {
            return m0Var;
        }
        int size = m0Var.size();
        if (size == 0) {
            i6 = 10;
        } else {
            i6 = size * 2;
        }
        C0688m0 n5 = m0Var.n(i6);
        y1.s(j, obj, n5);
        return n5;
    }
}
