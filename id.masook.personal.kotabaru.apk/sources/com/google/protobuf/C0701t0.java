package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.protobuf.t0  reason: case insensitive filesystem */
public final class C0701t0 extends C0705v0 {

    /* renamed from: c  reason: collision with root package name */
    public static final Class f14565c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: com.google.protobuf.r0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: com.google.protobuf.r0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: com.google.protobuf.r0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List d(java.lang.Object r3, long r4, int r6) {
        /*
            com.google.protobuf.x1 r0 = com.google.protobuf.y1.f14590c
            java.lang.Object r0 = r0.k(r4, r3)
            java.util.List r0 = (java.util.List) r0
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0031
            boolean r1 = r0 instanceof com.google.protobuf.C0699s0
            if (r1 == 0) goto L_0x0018
            com.google.protobuf.r0 r0 = new com.google.protobuf.r0
            r0.<init>((int) r6)
            goto L_0x002d
        L_0x0018:
            boolean r1 = r0 instanceof com.google.protobuf.V0
            if (r1 == 0) goto L_0x0028
            boolean r1 = r0 instanceof com.google.protobuf.C0688m0
            if (r1 == 0) goto L_0x0028
            com.google.protobuf.m0 r0 = (com.google.protobuf.C0688m0) r0
            com.google.protobuf.m0 r6 = r0.n(r6)
            r0 = r6
            goto L_0x002d
        L_0x0028:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r6)
        L_0x002d:
            com.google.protobuf.y1.s(r4, r3, r0)
            goto L_0x0084
        L_0x0031:
            java.lang.Class r1 = r0.getClass()
            java.lang.Class r2 = f14565c
            boolean r1 = r2.isAssignableFrom(r1)
            if (r1 == 0) goto L_0x004f
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            int r2 = r2 + r6
            r1.<init>(r2)
            r1.addAll(r0)
            com.google.protobuf.y1.s(r4, r3, r1)
        L_0x004d:
            r0 = r1
            goto L_0x0084
        L_0x004f:
            boolean r1 = r0 instanceof com.google.protobuf.t1
            if (r1 == 0) goto L_0x0066
            com.google.protobuf.r0 r1 = new com.google.protobuf.r0
            int r2 = r0.size()
            int r2 = r2 + r6
            r1.<init>((int) r2)
            com.google.protobuf.t1 r0 = (com.google.protobuf.t1) r0
            r1.addAll(r0)
            com.google.protobuf.y1.s(r4, r3, r1)
            goto L_0x004d
        L_0x0066:
            boolean r1 = r0 instanceof com.google.protobuf.V0
            if (r1 == 0) goto L_0x0084
            boolean r1 = r0 instanceof com.google.protobuf.C0688m0
            if (r1 == 0) goto L_0x0084
            r1 = r0
            com.google.protobuf.m0 r1 = (com.google.protobuf.C0688m0) r1
            r2 = r1
            com.google.protobuf.d r2 = (com.google.protobuf.C0661d) r2
            boolean r2 = r2.f14488a
            if (r2 != 0) goto L_0x0084
            int r0 = r0.size()
            int r0 = r0 + r6
            com.google.protobuf.m0 r0 = r1.n(r0)
            com.google.protobuf.y1.s(r4, r3, r0)
        L_0x0084:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0701t0.d(java.lang.Object, long, int):java.util.List");
    }

    public final void a(long j, Object obj) {
        Object obj2;
        List list = (List) y1.f14590c.k(j, obj);
        if (list instanceof C0699s0) {
            obj2 = ((C0699s0) list).p();
        } else {
            if (!f14565c.isAssignableFrom(list.getClass())) {
                if (!(list instanceof V0) || !(list instanceof C0688m0)) {
                    obj2 = Collections.unmodifiableList(list);
                } else {
                    C0661d dVar = (C0661d) ((C0688m0) list);
                    boolean z9 = dVar.f14488a;
                    if (z9 && z9) {
                        dVar.f14488a = false;
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        y1.s(j, obj, obj2);
    }

    public final void b(long j, Object obj, Object obj2) {
        List list = (List) y1.f14590c.k(j, obj2);
        List d9 = d(obj, j, list.size());
        int size = d9.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            d9.addAll(list);
        }
        if (size > 0) {
            list = d9;
        }
        y1.s(j, obj, list);
    }

    public final List c(long j, Object obj) {
        return d(obj, j, 10);
    }
}
