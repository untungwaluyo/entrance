package Y7;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final c f6561a = new d();

    /* renamed from: b  reason: collision with root package name */
    public static final a f6562b;

    /* JADX WARNING: type inference failed for: r0v0, types: [Y7.c, Y7.d] */
    /* JADX WARNING: type inference failed for: r0v3, types: [Y7.d] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            Y7.c r0 = new Y7.c
            r0.<init>()
            f6561a = r0
            java.lang.Integer r0 = R7.a.f5088a
            if (r0 == 0) goto L_0x001a
            int r0 = r0.intValue()
            r1 = 34
            if (r0 < r1) goto L_0x0014
            goto L_0x001a
        L_0x0014:
            Y7.b r0 = new Y7.b
            r0.<init>()
            goto L_0x001f
        L_0x001a:
            Z7.a r0 = new Z7.a
            r0.<init>()
        L_0x001f:
            f6562b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y7.d.<clinit>():void");
    }

    public abstract int a(int i6);

    public abstract int b();

    public int c(int i6, int i9) {
        int i10;
        int b9;
        int i11;
        if (i9 > i6) {
            int i12 = i9 - i6;
            if (i12 > 0 || i12 == Integer.MIN_VALUE) {
                if (((-i12) & i12) == i12) {
                    i10 = a(31 - Integer.numberOfLeadingZeros(i12));
                } else {
                    do {
                        b9 = b() >>> 1;
                        i11 = b9 % i12;
                    } while ((i12 - 1) + (b9 - i11) < 0);
                    i10 = i11;
                }
                return i6 + i10;
            }
            while (true) {
                int b10 = b();
                if (i6 <= b10 && b10 < i9) {
                    return b10;
                }
            }
        } else {
            Integer valueOf = Integer.valueOf(i6);
            Integer valueOf2 = Integer.valueOf(i9);
            throw new IllegalArgumentException(("Random range is empty: [" + valueOf + ", " + valueOf2 + ").").toString());
        }
    }
}
