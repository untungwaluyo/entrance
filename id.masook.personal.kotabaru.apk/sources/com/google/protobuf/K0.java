package com.google.protobuf;

import H0.C0024w;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

public final class K0 implements Z0 {

    /* renamed from: a  reason: collision with root package name */
    public final G0 f14390a;

    /* renamed from: b  reason: collision with root package name */
    public final q1 f14391b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f14392c;

    /* renamed from: d  reason: collision with root package name */
    public final I f14393d;

    public K0(q1 q1Var, I i6, G0 g0) {
        this.f14391b = q1Var;
        i6.getClass();
        this.f14392c = g0 instanceof GeneratedMessageLite$ExtendableMessage;
        this.f14393d = i6;
        this.f14390a = g0;
    }

    public final void a(Object obj, Object obj2) {
        C0654a1.B(this.f14391b, obj, obj2);
        if (this.f14392c) {
            this.f14393d.getClass();
            P p5 = ((GeneratedMessageLite$ExtendableMessage) obj2).extensions;
            if (!p5.f14432a.isEmpty()) {
                ((GeneratedMessageLite$ExtendableMessage) obj).ensureExtensionsAreMutable().n(p5);
            }
        }
    }

    public final void b(Object obj) {
        this.f14391b.getClass();
        q1.b(obj);
        this.f14393d.getClass();
        I.e(obj);
    }

    public final boolean c(Object obj) {
        this.f14393d.getClass();
        return ((GeneratedMessageLite$ExtendableMessage) obj).extensions.j();
    }

    public final int d(C0656b0 b0Var) {
        this.f14391b.getClass();
        p1 p1Var = b0Var.unknownFields;
        int i6 = p1Var.f14527d;
        if (i6 == -1) {
            int i9 = 0;
            for (int i10 = 0; i10 < p1Var.f14524a; i10++) {
                int u02 = C0706w.u0(2, p1Var.f14525b[i10] >>> 3);
                i9 += C0706w.c0(3, (C0691o) p1Var.f14526c[i10]) + u02 + (C0706w.t0(1) * 2);
            }
            p1Var.f14527d = i9;
            i6 = i9;
        }
        if (!this.f14392c) {
            return i6;
        }
        this.f14393d.getClass();
        return i6 + ((GeneratedMessageLite$ExtendableMessage) b0Var).extensions.f();
    }

    public final void e(Object obj, C0713z0 z0Var) {
        this.f14393d.getClass();
        Iterator l5 = ((GeneratedMessageLite$ExtendableMessage) obj).extensions.l();
        while (l5.hasNext()) {
            Map.Entry entry = (Map.Entry) l5.next();
            Y y8 = (Y) entry.getKey();
            if (y8.f14457b.f14388a != K1.MESSAGE || y8.f14458c || y8.f14459d) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            Object value = entry.getValue();
            z0Var.getClass();
            boolean z9 = value instanceof C0691o;
            int i6 = y8.f14456a;
            C0706w wVar = (C0706w) z0Var.f14597a;
            if (z9) {
                wVar.N0(i6, (C0691o) value);
            } else {
                wVar.M0(i6, (G0) value);
            }
        }
        this.f14391b.getClass();
        p1 p1Var = ((C0656b0) obj).unknownFields;
        p1Var.getClass();
        z0Var.getClass();
        for (int i9 = 0; i9 < p1Var.f14524a; i9++) {
            int i10 = p1Var.f14525b[i9] >>> 3;
            Object obj2 = p1Var.f14526c[i9];
            boolean z10 = obj2 instanceof C0691o;
            C0706w wVar2 = (C0706w) z0Var.f14597a;
            if (z10) {
                wVar2.N0(i10, (C0691o) obj2);
            } else {
                wVar2.M0(i10, (G0) obj2);
            }
        }
    }

    public final boolean f(C0656b0 b0Var, C0656b0 b0Var2) {
        this.f14391b.getClass();
        if (!b0Var.unknownFields.equals(b0Var2.unknownFields)) {
            return false;
        }
        if (!this.f14392c) {
            return true;
        }
        this.f14393d.getClass();
        return ((GeneratedMessageLite$ExtendableMessage) b0Var).extensions.equals(((GeneratedMessageLite$ExtendableMessage) b0Var2).extensions);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c9 A[EDGE_INSN: B:44:0x00c9->B:32:0x00c9 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(java.lang.Object r17, byte[] r18, int r19, int r20, com.google.protobuf.C0673h r21) {
        /*
            r16 = this;
            r0 = r16
            r7 = r18
            r8 = r20
            r9 = r21
            r1 = r17
            com.google.protobuf.b0 r1 = (com.google.protobuf.C0656b0) r1
            com.google.protobuf.p1 r2 = r1.unknownFields
            com.google.protobuf.p1 r3 = com.google.protobuf.p1.f14523f
            if (r2 != r3) goto L_0x0019
            com.google.protobuf.p1 r2 = new com.google.protobuf.p1
            r2.<init>()
            r1.unknownFields = r2
        L_0x0019:
            r10 = r2
            r1 = r17
            com.google.protobuf.GeneratedMessageLite$ExtendableMessage r1 = (com.google.protobuf.GeneratedMessageLite$ExtendableMessage) r1
            com.google.protobuf.P r11 = r1.ensureExtensionsAreMutable()
            r1 = r19
            r2 = 0
        L_0x0025:
            if (r1 >= r8) goto L_0x00d7
            int r3 = com.google.protobuf.C0676i.O(r7, r1, r9)
            int r1 = r9.f14497a
            r4 = 11
            com.google.protobuf.G0 r5 = r0.f14390a
            com.google.protobuf.I r6 = r0.f14393d
            r13 = 2
            com.google.protobuf.H r14 = r9.f14500d
            if (r1 == r4) goto L_0x0071
            r4 = r1 & 7
            if (r4 != r13) goto L_0x006c
            int r2 = r1 >>> 3
            r6.getClass()
            com.google.protobuf.Z r13 = r14.a(r2, r5)
            if (r13 == 0) goto L_0x0060
            com.google.protobuf.W0 r1 = com.google.protobuf.W0.f14450c
            com.google.protobuf.G0 r2 = r13.f14466c
            java.lang.Class r2 = r2.getClass()
            com.google.protobuf.Z0 r1 = r1.a(r2)
            int r1 = com.google.protobuf.C0676i.s(r1, r7, r3, r8, r9)
            com.google.protobuf.Y r2 = r13.f14467d
            java.lang.Object r3 = r9.f14499c
            r11.p(r2, r3)
        L_0x005e:
            r2 = r13
            goto L_0x0025
        L_0x0060:
            r2 = r18
            r4 = r20
            r5 = r10
            r6 = r21
            int r1 = com.google.protobuf.C0676i.J(r1, r2, r3, r4, r5, r6)
            goto L_0x005e
        L_0x006c:
            int r1 = com.google.protobuf.C0676i.Z(r1, r7, r3, r8, r9)
            goto L_0x0025
        L_0x0071:
            r1 = 0
            r4 = 0
        L_0x0073:
            if (r3 >= r8) goto L_0x00c9
            int r3 = com.google.protobuf.C0676i.O(r7, r3, r9)
            int r15 = r9.f14497a
            int r12 = r15 >>> 3
            r0 = r15 & 7
            if (r12 == r13) goto L_0x00af
            r13 = 3
            if (r12 == r13) goto L_0x0085
            goto L_0x00bf
        L_0x0085:
            if (r2 == 0) goto L_0x00a2
            com.google.protobuf.W0 r0 = com.google.protobuf.W0.f14450c
            com.google.protobuf.G0 r12 = r2.f14466c
            java.lang.Class r12 = r12.getClass()
            com.google.protobuf.Z0 r0 = r0.a(r12)
            int r3 = com.google.protobuf.C0676i.s(r0, r7, r3, r8, r9)
            com.google.protobuf.Y r0 = r2.f14467d
            java.lang.Object r12 = r9.f14499c
            r11.p(r0, r12)
        L_0x009e:
            r13 = 2
            r0 = r16
            goto L_0x0073
        L_0x00a2:
            r12 = 2
            if (r0 != r12) goto L_0x00bf
            int r3 = com.google.protobuf.C0676i.f(r7, r3, r9)
            java.lang.Object r0 = r9.f14499c
            r4 = r0
            com.google.protobuf.o r4 = (com.google.protobuf.C0691o) r4
            goto L_0x009e
        L_0x00af:
            if (r0 != 0) goto L_0x00bf
            int r3 = com.google.protobuf.C0676i.O(r7, r3, r9)
            int r1 = r9.f14497a
            r6.getClass()
            com.google.protobuf.Z r2 = r14.a(r1, r5)
            goto L_0x009e
        L_0x00bf:
            r0 = 12
            if (r15 != r0) goto L_0x00c4
            goto L_0x00c9
        L_0x00c4:
            int r3 = com.google.protobuf.C0676i.Z(r15, r7, r3, r8, r9)
            goto L_0x009e
        L_0x00c9:
            if (r4 == 0) goto L_0x00d2
            int r0 = r1 << 3
            r1 = 2
            r0 = r0 | r1
            r10.f(r0, r4)
        L_0x00d2:
            r0 = r16
            r1 = r3
            goto L_0x0025
        L_0x00d7:
            if (r1 != r8) goto L_0x00da
            return
        L_0x00da:
            com.google.protobuf.p0 r0 = com.google.protobuf.C0694p0.f()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.K0.g(java.lang.Object, byte[], int, int, com.google.protobuf.h):void");
    }

    public final int h(C0656b0 b0Var) {
        this.f14391b.getClass();
        int hashCode = b0Var.unknownFields.hashCode();
        if (!this.f14392c) {
            return hashCode;
        }
        this.f14393d.getClass();
        return (hashCode * 53) + ((GeneratedMessageLite$ExtendableMessage) b0Var).extensions.f14432a.hashCode();
    }

    public final void i(Object obj, C0024w wVar, H h5) {
        q1 q1Var = this.f14391b;
        q1Var.getClass();
        p1 a3 = q1.a(obj);
        I i6 = this.f14393d;
        i6.getClass();
        P ensureExtensionsAreMutable = ((GeneratedMessageLite$ExtendableMessage) obj).ensureExtensionsAreMutable();
        do {
            try {
                if (wVar.d() == Integer.MAX_VALUE) {
                    break;
                }
            } finally {
                ((C0656b0) obj).unknownFields = a3;
            }
        } while (j(wVar, h5, i6, ensureExtensionsAreMutable, q1Var, a3));
    }

    public final boolean j(C0024w wVar, H h5, I i6, P p5, q1 q1Var, p1 p1Var) {
        int i9 = wVar.f1836b;
        G0 g0 = this.f14390a;
        if (i9 == 11) {
            Z z9 = null;
            C0691o oVar = null;
            int i10 = 0;
            while (wVar.d() != Integer.MAX_VALUE) {
                int i11 = wVar.f1836b;
                if (i11 == 16) {
                    wVar.U(0);
                    i10 = ((C0700t) wVar.f1839e).F();
                    i6.getClass();
                    z9 = h5.a(i10, g0);
                } else if (i11 == 26) {
                    if (z9 != null) {
                        i6.getClass();
                        p5.p(z9.f14467d, wVar.E(z9.f14466c.getClass(), h5));
                    } else {
                        oVar = wVar.l();
                    }
                } else if (!wVar.V()) {
                    break;
                }
            }
            if (wVar.f1836b == 12) {
                if (oVar != null) {
                    if (z9 != null) {
                        i6.getClass();
                        F0 newBuilderForType = z9.f14466c.newBuilderForType();
                        C0700t i12 = oVar.i();
                        newBuilderForType.mergeFrom(i12, h5);
                        p5.p(z9.f14467d, newBuilderForType.buildPartial());
                        i12.a(0);
                    } else {
                        q1Var.getClass();
                        p1Var.f((i10 << 3) | 2, oVar);
                    }
                }
                return true;
            }
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        } else if ((i9 & 7) != 2) {
            return wVar.V();
        } else {
            i6.getClass();
            Z a3 = h5.a(i9 >>> 3, g0);
            if (a3 != null) {
                p5.p(a3.f14467d, wVar.E(a3.f14466c.getClass(), h5));
                return true;
            }
            q1Var.getClass();
            return q1.c(p1Var, wVar);
        }
    }

    public final Object newInstance() {
        G0 g0 = this.f14390a;
        if (g0 instanceof C0656b0) {
            return ((C0656b0) g0).newMutableInstance();
        }
        return g0.newBuilderForType().buildPartial();
    }
}
