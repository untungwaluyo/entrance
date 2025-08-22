package com.google.android.gms.internal.measurement;

import C.c;

public final class W1 extends C0567k {

    /* renamed from: b  reason: collision with root package name */
    public final c f13377b;

    public W1(c cVar) {
        this.f13377b = cVar;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.measurement.C0582n j(java.lang.String r17, I4.w r18, java.util.ArrayList r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            int r3 = r17.hashCode()
            java.lang.String r4 = "getEventName"
            r5 = 3
            java.lang.String r6 = "getTimestamp"
            java.lang.String r7 = "getParamValue"
            java.lang.String r8 = "getParams"
            java.lang.String r10 = "setParamValue"
            r11 = 4
            java.lang.String r12 = "setEventName"
            r13 = 2
            r14 = 1
            switch(r3) {
                case 21624207: goto L_0x0048;
                case 45521504: goto L_0x0040;
                case 146575578: goto L_0x0038;
                case 700587132: goto L_0x0030;
                case 920706790: goto L_0x0028;
                case 1570616835: goto L_0x001e;
                default: goto L_0x001d;
            }
        L_0x001d:
            goto L_0x0050
        L_0x001e:
            boolean r3 = r0.equals(r12)
            if (r3 == 0) goto L_0x0050
            r3 = 4
        L_0x0025:
            r15 = r16
            goto L_0x0052
        L_0x0028:
            boolean r3 = r0.equals(r10)
            if (r3 == 0) goto L_0x0050
            r3 = 5
            goto L_0x0025
        L_0x0030:
            boolean r3 = r0.equals(r8)
            if (r3 == 0) goto L_0x0050
            r3 = 2
            goto L_0x0025
        L_0x0038:
            boolean r3 = r0.equals(r7)
            if (r3 == 0) goto L_0x0050
            r3 = 1
            goto L_0x0025
        L_0x0040:
            boolean r3 = r0.equals(r6)
            if (r3 == 0) goto L_0x0050
            r3 = 3
            goto L_0x0025
        L_0x0048:
            boolean r3 = r0.equals(r4)
            if (r3 == 0) goto L_0x0050
            r3 = 0
            goto L_0x0025
        L_0x0050:
            r3 = -1
            goto L_0x0025
        L_0x0052:
            C.c r9 = r15.f13377b
            if (r3 == 0) goto L_0x0156
            if (r3 == r14) goto L_0x0129
            if (r3 == r13) goto L_0x00f9
            if (r3 == r5) goto L_0x00e4
            if (r3 == r11) goto L_0x00a6
            r4 = 5
            if (r3 == r4) goto L_0x0066
            com.google.android.gms.internal.measurement.n r0 = super.j(r17, r18, r19)
            return r0
        L_0x0066:
            O2.a.o(r10, r13, r2)
            r0 = 0
            java.lang.Object r0 = r2.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r3 = r1.f2684c
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C0611t) r3
            com.google.android.gms.internal.measurement.n r0 = r3.c(r1, r0)
            java.lang.String r0 = r0.b()
            java.lang.Object r2 = r2.get(r14)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C0582n) r2
            java.lang.Object r3 = r1.f2684c
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C0611t) r3
            com.google.android.gms.internal.measurement.n r1 = r3.c(r1, r2)
            java.lang.Object r2 = r9.f465d
            com.google.android.gms.internal.measurement.b r2 = (com.google.android.gms.internal.measurement.C0522b) r2
            java.lang.Object r3 = O2.a.w(r1)
            java.util.HashMap r2 = r2.f13419c
            if (r3 != 0) goto L_0x009a
            r2.remove(r0)
            goto L_0x00a5
        L_0x009a:
            java.lang.Object r4 = r2.get(r0)
            java.lang.Object r3 = com.google.android.gms.internal.measurement.C0522b.b(r4, r3, r0)
            r2.put(r0, r3)
        L_0x00a5:
            return r1
        L_0x00a6:
            O2.a.o(r12, r14, r2)
            r0 = 0
            java.lang.Object r0 = r2.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r2 = r1.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r0 = r2.c(r1, r0)
            com.google.android.gms.internal.measurement.r r1 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x00dc
            com.google.android.gms.internal.measurement.l r1 = com.google.android.gms.internal.measurement.C0582n.g0
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x00dc
            java.lang.Object r1 = r9.f465d
            com.google.android.gms.internal.measurement.b r1 = (com.google.android.gms.internal.measurement.C0522b) r1
            java.lang.String r2 = r0.b()
            r1.f13417a = r2
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            java.lang.String r0 = r0.b()
            r1.<init>(r0)
            return r1
        L_0x00dc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Illegal event name"
            r0.<init>(r1)
            throw r0
        L_0x00e4:
            r0 = 0
            O2.a.o(r6, r0, r2)
            java.lang.Object r0 = r9.f465d
            com.google.android.gms.internal.measurement.b r0 = (com.google.android.gms.internal.measurement.C0522b) r0
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            long r2 = r0.f13418b
            double r2 = (double) r2
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            r1.<init>(r0)
            return r1
        L_0x00f9:
            r0 = 0
            O2.a.o(r8, r0, r2)
            java.lang.Object r0 = r9.f465d
            com.google.android.gms.internal.measurement.b r0 = (com.google.android.gms.internal.measurement.C0522b) r0
            java.util.HashMap r0 = r0.f13419c
            com.google.android.gms.internal.measurement.k r1 = new com.google.android.gms.internal.measurement.k
            r1.<init>()
            java.util.Set r2 = r0.keySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0110:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0128
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r4 = O3.b.t(r4)
            r1.i(r3, r4)
            goto L_0x0110
        L_0x0128:
            return r1
        L_0x0129:
            O2.a.o(r7, r14, r2)
            r0 = 0
            java.lang.Object r0 = r2.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r2 = r1.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r0 = r2.c(r1, r0)
            java.lang.String r0 = r0.b()
            java.lang.Object r1 = r9.f465d
            com.google.android.gms.internal.measurement.b r1 = (com.google.android.gms.internal.measurement.C0522b) r1
            java.util.HashMap r1 = r1.f13419c
            boolean r2 = r1.containsKey(r0)
            if (r2 == 0) goto L_0x0150
            java.lang.Object r0 = r1.get(r0)
            goto L_0x0151
        L_0x0150:
            r0 = 0
        L_0x0151:
            com.google.android.gms.internal.measurement.n r0 = O3.b.t(r0)
            return r0
        L_0x0156:
            r0 = 0
            O2.a.o(r4, r0, r2)
            java.lang.Object r0 = r9.f465d
            com.google.android.gms.internal.measurement.b r0 = (com.google.android.gms.internal.measurement.C0522b) r0
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            java.lang.String r0 = r0.f13417a
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.W1.j(java.lang.String, I4.w, java.util.ArrayList):com.google.android.gms.internal.measurement.n");
    }
}
