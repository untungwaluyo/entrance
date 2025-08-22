package G;

import java.util.Comparator;

public final class h implements Comparator {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ h f1378b = new h(11);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1379a;

    public /* synthetic */ h(int i6) {
        this.f1379a = i6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ec A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int compare(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            int r0 = r6.f1379a
            switch(r0) {
                case 0: goto L_0x0113;
                case 1: goto L_0x0109;
                case 2: goto L_0x00d1;
                case 3: goto L_0x00c4;
                case 4: goto L_0x00af;
                case 5: goto L_0x009a;
                case 6: goto L_0x0085;
                case 7: goto L_0x0078;
                case 8: goto L_0x006b;
                case 9: goto L_0x0062;
                case 10: goto L_0x0058;
                case 11: goto L_0x0047;
                case 12: goto L_0x0032;
                case 13: goto L_0x001d;
                case 14: goto L_0x000f;
                default: goto L_0x0005;
            }
        L_0x0005:
            z.f r7 = (z.f) r7
            z.f r8 = (z.f) r8
            int r7 = r7.f24584b
            int r8 = r8.f24584b
            int r7 = r7 - r8
            return r7
        L_0x000f:
            android.view.View r7 = (android.view.View) r7
            android.view.View r8 = (android.view.View) r8
            int r7 = r7.getTop()
            int r8 = r8.getTop()
            int r7 = r7 - r8
            return r7
        L_0x001d:
            io.sentry.rrweb.b r7 = (io.sentry.rrweb.b) r7
            long r0 = r7.f19331b
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            io.sentry.rrweb.b r8 = (io.sentry.rrweb.b) r8
            long r0 = r8.f19331b
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            int r7 = O2.a.b(r7, r8)
            return r7
        L_0x0032:
            io.sentry.android.replay.j r7 = (io.sentry.android.replay.j) r7
            long r0 = r7.f18754b
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            io.sentry.android.replay.j r8 = (io.sentry.android.replay.j) r8
            long r0 = r8.f18754b
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            int r7 = O2.a.b(r7, r8)
            return r7
        L_0x0047:
            java.lang.Long r8 = (java.lang.Long) r8
            java.lang.Long r7 = (java.lang.Long) r7
            long r0 = r7.longValue()
            long r7 = r8.longValue()
            int r7 = java.lang.Long.compare(r0, r7)
            return r7
        L_0x0058:
            a1.c r7 = (a1.C0256c) r7
            a1.c r8 = (a1.C0256c) r8
            int r7 = r7.f6677b
            int r8 = r8.f6677b
            int r7 = r7 - r8
            return r7
        L_0x0062:
            java.lang.Comparable r7 = (java.lang.Comparable) r7
            java.lang.Comparable r8 = (java.lang.Comparable) r8
            int r7 = r7.compareTo(r8)
            return r7
        L_0x006b:
            O0.r r7 = (O0.r) r7
            java.lang.String r7 = r7.f4451a
            O0.r r8 = (O0.r) r8
            java.lang.String r8 = r8.f4451a
            int r7 = O2.a.b(r7, r8)
            return r7
        L_0x0078:
            O0.p r7 = (O0.p) r7
            java.lang.String r7 = r7.f4439a
            O0.p r8 = (O0.p) r8
            java.lang.String r8 = r8.f4439a
            int r7 = O2.a.b(r7, r8)
            return r7
        L_0x0085:
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r7 = r7.getKey()
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r8 = r8.getKey()
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r7 = O2.a.b(r7, r8)
            return r7
        L_0x009a:
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r7 = r7.getKey()
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r8 = r8.getKey()
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r7 = O2.a.b(r7, r8)
            return r7
        L_0x00af:
            K8.e r7 = (K8.e) r7
            K8.e r8 = (K8.e) r8
            java.lang.String r0 = r7.f3615a
            if (r0 != 0) goto L_0x00b9
            java.lang.String r0 = r7.f3616b
        L_0x00b9:
            java.lang.String r7 = r8.f3615a
            if (r7 != 0) goto L_0x00bf
            java.lang.String r7 = r8.f3616b
        L_0x00bf:
            int r7 = r0.compareToIgnoreCase(r7)
            return r7
        L_0x00c4:
            J8.f r7 = (J8.f) r7
            I8.y r7 = r7.f3235a
            J8.f r8 = (J8.f) r8
            I8.y r8 = r8.f3235a
            int r7 = O2.a.b(r7, r8)
            return r7
        L_0x00d1:
            H0.x r7 = (H0.C0025x) r7
            H0.x r8 = (H0.C0025x) r8
            androidx.recyclerview.widget.RecyclerView r0 = r7.f1850d
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x00dd
            r3 = 1
            goto L_0x00de
        L_0x00dd:
            r3 = 0
        L_0x00de:
            androidx.recyclerview.widget.RecyclerView r4 = r8.f1850d
            if (r4 != 0) goto L_0x00e4
            r4 = 1
            goto L_0x00e5
        L_0x00e4:
            r4 = 0
        L_0x00e5:
            r5 = -1
            if (r3 == r4) goto L_0x00ee
            if (r0 != 0) goto L_0x00ec
        L_0x00ea:
            r1 = 1
            goto L_0x0108
        L_0x00ec:
            r1 = -1
            goto L_0x0108
        L_0x00ee:
            boolean r0 = r7.f1847a
            boolean r3 = r8.f1847a
            if (r0 == r3) goto L_0x00f7
            if (r0 == 0) goto L_0x00ea
            goto L_0x00ec
        L_0x00f7:
            int r0 = r8.f1848b
            int r2 = r7.f1848b
            int r0 = r0 - r2
            if (r0 == 0) goto L_0x0100
            r1 = r0
            goto L_0x0108
        L_0x0100:
            int r7 = r7.f1849c
            int r8 = r8.f1849c
            int r7 = r7 - r8
            if (r7 == 0) goto L_0x0108
            r1 = r7
        L_0x0108:
            return r1
        L_0x0109:
            H0.p r7 = (H0.C0018p) r7
            H0.p r8 = (H0.C0018p) r8
            int r7 = r7.f1755a
            int r8 = r8.f1755a
            int r7 = r7 - r8
            return r7
        L_0x0113:
            android.view.View r7 = (android.view.View) r7
            android.view.View r8 = (android.view.View) r8
            float r7 = androidx.core.view.ViewCompat.D(r7)
            float r8 = androidx.core.view.ViewCompat.D(r8)
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 <= 0) goto L_0x0125
            r7 = -1
            goto L_0x012c
        L_0x0125:
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 >= 0) goto L_0x012b
            r7 = 1
            goto L_0x012c
        L_0x012b:
            r7 = 0
        L_0x012c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: G.h.compare(java.lang.Object, java.lang.Object):int");
    }
}
