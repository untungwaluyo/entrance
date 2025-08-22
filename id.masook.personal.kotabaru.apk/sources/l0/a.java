package L0;

import kotlin.jvm.internal.k;

public final class a implements R0.a {

    /* renamed from: a  reason: collision with root package name */
    public final S0.a f3668a;

    public a(S0.a aVar) {
        k.f(aVar, "db");
        this.f3668a = aVar;
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [L0.e, L0.g] */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0049, code lost:
        r4 = r5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x007b A[EDGE_INSN: B:50:0x007b->B:25:0x007b ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final L0.g C(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = "sql"
            kotlin.jvm.internal.k.f(r12, r0)
            S0.a r0 = r11.f3668a
            java.lang.String r1 = "db"
            kotlin.jvm.internal.k.f(r0, r1)
            java.lang.CharSequence r1 = d8.l.e0(r12)
            java.lang.String r1 = r1.toString()
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toUpperCase(r2)
            java.lang.String r2 = "toUpperCase(...)"
            kotlin.jvm.internal.k.e(r1, r2)
            int r2 = r1.length()
            int r2 = r2 + -2
            r3 = 0
            r4 = -1
            if (r2 >= 0) goto L_0x002a
            goto L_0x007b
        L_0x002a:
            r5 = 0
        L_0x002b:
            if (r5 >= r2) goto L_0x007b
            char r6 = r1.charAt(r5)
            r7 = 32
            int r7 = kotlin.jvm.internal.k.i(r6, r7)
            if (r7 > 0) goto L_0x003c
        L_0x0039:
            int r5 = r5 + 1
            goto L_0x002b
        L_0x003c:
            r7 = 4
            r8 = 45
            if (r6 != r8) goto L_0x0056
            int r6 = r5 + 1
            char r6 = r1.charAt(r6)
            if (r6 == r8) goto L_0x004b
        L_0x0049:
            r4 = r5
            goto L_0x007b
        L_0x004b:
            int r5 = r5 + 2
            r6 = 10
            int r5 = d8.l.K(r1, r6, r5, r7)
            if (r5 >= 0) goto L_0x0039
            goto L_0x007b
        L_0x0056:
            r8 = 47
            if (r6 != r8) goto L_0x0049
            int r6 = r5 + 1
            char r9 = r1.charAt(r6)
            r10 = 42
            if (r9 == r10) goto L_0x0065
            goto L_0x0049
        L_0x0065:
            int r6 = r6 + 1
            int r6 = d8.l.K(r1, r10, r6, r7)
            if (r6 >= 0) goto L_0x006e
            goto L_0x007b
        L_0x006e:
            int r5 = r6 + 1
            if (r5 >= r2) goto L_0x0078
            char r5 = r1.charAt(r5)
            if (r5 != r8) goto L_0x0065
        L_0x0078:
            int r5 = r6 + 2
            goto L_0x002b
        L_0x007b:
            if (r4 < 0) goto L_0x0098
            int r2 = r1.length()
            if (r4 <= r2) goto L_0x0084
            goto L_0x0098
        L_0x0084:
            int r2 = r4 + 3
            int r5 = r1.length()
            int r2 = java.lang.Math.min(r2, r5)
            java.lang.String r1 = r1.substring(r4, r2)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.k.e(r1, r2)
            goto L_0x0099
        L_0x0098:
            r1 = 0
        L_0x0099:
            if (r1 != 0) goto L_0x00a1
            L0.f r1 = new L0.f
            r1.<init>(r0, r12)
            goto L_0x00ee
        L_0x00a1:
            int r2 = r1.hashCode()
            r4 = 79487(0x1367f, float:1.11385E-40)
            if (r2 == r4) goto L_0x00c7
            r4 = 81978(0x1403a, float:1.14876E-40)
            if (r2 == r4) goto L_0x00be
            r4 = 85954(0x14fc2, float:1.20447E-40)
            if (r2 == r4) goto L_0x00b5
            goto L_0x00e9
        L_0x00b5:
            java.lang.String r2 = "WIT"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x00cf
            goto L_0x00e9
        L_0x00be:
            java.lang.String r2 = "SEL"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x00cf
            goto L_0x00e9
        L_0x00c7:
            java.lang.String r2 = "PRA"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e9
        L_0x00cf:
            L0.e r1 = new L0.e
            r1.<init>(r0, r12)
            int[] r12 = new int[r3]
            r1.f3676d = r12
            long[] r12 = new long[r3]
            r1.f3677e = r12
            double[] r12 = new double[r3]
            r1.f3678f = r12
            java.lang.String[] r12 = new java.lang.String[r3]
            r1.f3679g = r12
            byte[][] r12 = new byte[r3][]
            r1.f3680h = r12
            goto L_0x00ee
        L_0x00e9:
            L0.f r1 = new L0.f
            r1.<init>(r0, r12)
        L_0x00ee:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.a.C(java.lang.String):L0.g");
    }

    public final void close() {
        this.f3668a.close();
    }
}
