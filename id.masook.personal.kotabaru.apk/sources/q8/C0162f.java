package Q8;

/* renamed from: Q8.f  reason: case insensitive filesystem */
public final class C0162f implements v {

    /* renamed from: a  reason: collision with root package name */
    public final v[] f4906a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4907b;

    public C0162f(v[] vVarArr) {
        int e9;
        this.f4906a = vVarArr;
        int length = vVarArr.length;
        int i6 = 0;
        while (true) {
            length--;
            if (length >= 0) {
                v vVar = vVarArr[length];
                if (vVar != null && (e9 = vVar.e()) > i6) {
                    i6 = e9;
                }
            } else {
                this.f4907b = i6;
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0053, code lost:
        if (r6 > r12) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0055, code lost:
        if (r6 != r12) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0057, code lost:
        if (r3 == false) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x005b, code lost:
        return ~r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x005c, code lost:
        if (r4 == null) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x005e, code lost:
        r10.d(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0061, code lost:
        return r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(Q8.q r10, java.lang.String r11, int r12) {
        /*
            r9 = this;
            Q8.v[] r0 = r9.f4906a
            int r1 = r0.length
            Q8.p r2 = r10.f4942i
            if (r2 != 0) goto L_0x000e
            Q8.p r2 = new Q8.p
            r2.<init>(r10)
            r10.f4942i = r2
        L_0x000e:
            Q8.p r2 = r10.f4942i
            r3 = 0
            r4 = 0
            r6 = r12
            r7 = r6
            r5 = 0
        L_0x0015:
            if (r5 >= r1) goto L_0x0053
            r8 = r0[r5]
            if (r8 != 0) goto L_0x0020
            if (r6 > r12) goto L_0x001e
            return r12
        L_0x001e:
            r3 = 1
            goto L_0x0053
        L_0x0020:
            int r8 = r8.d(r10, r11, r12)
            if (r8 < r12) goto L_0x0047
            if (r8 <= r6) goto L_0x004d
            int r4 = r11.length()
            if (r8 >= r4) goto L_0x0046
            int r4 = r5 + 1
            if (r4 >= r1) goto L_0x0046
            r4 = r0[r4]
            if (r4 != 0) goto L_0x0037
            goto L_0x0046
        L_0x0037:
            Q8.p r4 = r10.f4942i
            if (r4 != 0) goto L_0x0042
            Q8.p r4 = new Q8.p
            r4.<init>(r10)
            r10.f4942i = r4
        L_0x0042:
            Q8.p r4 = r10.f4942i
            r6 = r8
            goto L_0x004d
        L_0x0046:
            return r8
        L_0x0047:
            if (r8 >= 0) goto L_0x004d
            int r8 = ~r8
            if (r8 <= r7) goto L_0x004d
            r7 = r8
        L_0x004d:
            r10.d(r2)
            int r5 = r5 + 1
            goto L_0x0015
        L_0x0053:
            if (r6 > r12) goto L_0x005c
            if (r6 != r12) goto L_0x005a
            if (r3 == 0) goto L_0x005a
            goto L_0x005c
        L_0x005a:
            int r10 = ~r7
            return r10
        L_0x005c:
            if (r4 == 0) goto L_0x0061
            r10.d(r4)
        L_0x0061:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Q8.C0162f.d(Q8.q, java.lang.String, int):int");
    }

    public final int e() {
        return this.f4907b;
    }
}
