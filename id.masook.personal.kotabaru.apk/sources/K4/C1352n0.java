package k4;

import A1.c;

/* renamed from: k4.n0  reason: case insensitive filesystem */
public final class C1352n0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f20170a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20171b;

    /* renamed from: c  reason: collision with root package name */
    public final int f20172c;

    /* renamed from: d  reason: collision with root package name */
    public final long f20173d;

    /* renamed from: e  reason: collision with root package name */
    public final long f20174e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f20175f;

    /* renamed from: g  reason: collision with root package name */
    public final int f20176g;

    /* renamed from: h  reason: collision with root package name */
    public final String f20177h;

    /* renamed from: i  reason: collision with root package name */
    public final String f20178i;

    public C1352n0(int i6, String str, int i9, long j, long j5, boolean z9, int i10, String str2, String str3) {
        this.f20170a = i6;
        if (str != null) {
            this.f20171b = str;
            this.f20172c = i9;
            this.f20173d = j;
            this.f20174e = j5;
            this.f20175f = z9;
            this.f20176g = i10;
            if (str2 != null) {
                this.f20177h = str2;
                if (str3 != null) {
                    this.f20178i = str3;
                    return;
                }
                throw new NullPointerException("Null modelClass");
            }
            throw new NullPointerException("Null manufacturer");
        }
        throw new NullPointerException("Null model");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        r8 = (k4.C1352n0) r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r8 != r7) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r8 instanceof k4.C1352n0
            r2 = 0
            if (r1 == 0) goto L_0x0054
            k4.n0 r8 = (k4.C1352n0) r8
            int r1 = r8.f20170a
            int r3 = r7.f20170a
            if (r3 != r1) goto L_0x0052
            java.lang.String r1 = r7.f20171b
            java.lang.String r3 = r8.f20171b
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0052
            int r1 = r7.f20172c
            int r3 = r8.f20172c
            if (r1 != r3) goto L_0x0052
            long r3 = r7.f20173d
            long r5 = r8.f20173d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0052
            long r3 = r7.f20174e
            long r5 = r8.f20174e
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0052
            boolean r1 = r7.f20175f
            boolean r3 = r8.f20175f
            if (r1 != r3) goto L_0x0052
            int r1 = r7.f20176g
            int r3 = r8.f20176g
            if (r1 != r3) goto L_0x0052
            java.lang.String r1 = r7.f20177h
            java.lang.String r3 = r8.f20177h
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0052
            java.lang.String r1 = r7.f20178i
            java.lang.String r8 = r8.f20178i
            boolean r8 = r1.equals(r8)
            if (r8 == 0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r0 = 0
        L_0x0053:
            return r0
        L_0x0054:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.C1352n0.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        long j = this.f20173d;
        long j5 = this.f20174e;
        int hashCode = (((((((((this.f20170a ^ 1000003) * 1000003) ^ this.f20171b.hashCode()) * 1000003) ^ this.f20172c) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        if (this.f20175f) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((((((hashCode ^ i6) * 1000003) ^ this.f20176g) * 1000003) ^ this.f20177h.hashCode()) * 1000003) ^ this.f20178i.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceData{arch=");
        sb.append(this.f20170a);
        sb.append(", model=");
        sb.append(this.f20171b);
        sb.append(", availableProcessors=");
        sb.append(this.f20172c);
        sb.append(", totalRam=");
        sb.append(this.f20173d);
        sb.append(", diskSpace=");
        sb.append(this.f20174e);
        sb.append(", isEmulator=");
        sb.append(this.f20175f);
        sb.append(", state=");
        sb.append(this.f20176g);
        sb.append(", manufacturer=");
        sb.append(this.f20177h);
        sb.append(", modelClass=");
        return c.n(sb, this.f20178i, "}");
    }
}
