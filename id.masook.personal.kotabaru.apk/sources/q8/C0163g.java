package Q8;

import org.joda.time.DateTimeFieldType;

/* renamed from: Q8.g  reason: case insensitive filesystem */
public abstract class C0163g implements x, v {

    /* renamed from: a  reason: collision with root package name */
    public final DateTimeFieldType f4908a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4909b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4910c;

    public C0163g(DateTimeFieldType dateTimeFieldType, int i6, boolean z9) {
        this.f4908a = dateTimeFieldType;
        this.f4909b = i6;
        this.f4910c = z9;
    }

    public int d(q qVar, String str, int i6) {
        int i9;
        int i10;
        int i11;
        boolean z9;
        boolean z10;
        char charAt;
        String str2 = str;
        int i12 = i6;
        int min = Math.min(this.f4909b, str.length() - i12);
        int i13 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (true) {
            if (i13 >= min) {
                break;
            }
            int i14 = i12 + i13;
            char charAt2 = str2.charAt(i14);
            if (i13 != 0 || ((charAt2 != '-' && charAt2 != '+') || !this.f4910c)) {
                if (charAt2 < '0' || charAt2 > '9') {
                    break;
                }
                i13++;
            } else {
                z9 = true;
                if (charAt2 == '-') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (charAt2 != '+') {
                    z9 = false;
                }
                int i15 = i13 + 1;
                if (i15 >= min || (charAt = str2.charAt(i14 + 1)) < '0' || charAt > '9') {
                    boolean z13 = z10;
                    z12 = z9;
                    z11 = z13;
                } else {
                    min = Math.min(min + 1, str.length() - i12);
                    i13 = i15;
                    boolean z14 = z10;
                    z12 = z9;
                    z11 = z14;
                }
            }
        }
        boolean z132 = z10;
        z12 = z9;
        z11 = z132;
        if (i13 == 0) {
            return ~i12;
        }
        if (i13 < 9) {
            if (z11 || z12) {
                i11 = i12 + 1;
            } else {
                i11 = i12;
            }
            int i16 = i11 + 1;
            try {
                int charAt3 = str2.charAt(i11) - '0';
                i9 = i12 + i13;
                while (i16 < i9) {
                    int i17 = (charAt3 << 3) + (charAt3 << 1);
                    int charAt4 = (str2.charAt(i16) + i17) - 48;
                    i16++;
                    charAt3 = charAt4;
                }
                if (z11) {
                    i10 = -charAt3;
                } else {
                    i10 = charAt3;
                }
            } catch (StringIndexOutOfBoundsException unused) {
                return ~i12;
            }
        } else if (z12) {
            int i18 = i12 + 1;
            i9 = i12 + i13;
            i10 = Integer.parseInt(str2.subSequence(i18, i9).toString());
        } else {
            int i19 = i12 + i13;
            i10 = Integer.parseInt(str2.subSequence(i12, i19).toString());
            i9 = i19;
        }
        o c9 = qVar.c();
        c9.f4925a = this.f4908a.b(qVar.f4934a);
        c9.f4926b = i10;
        c9.f4927c = null;
        c9.f4928d = null;
        return i9;
    }

    public final int e() {
        return this.f4909b;
    }
}
