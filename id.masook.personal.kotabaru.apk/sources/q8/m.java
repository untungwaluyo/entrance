package Q8;

import N8.a;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

public final class m implements x, v {

    /* renamed from: a  reason: collision with root package name */
    public final DateTimeFieldType f4922a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4923b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4924c;

    public m(DateTimeFieldType dateTimeFieldType, int i6, boolean z9) {
        this.f4922a = dateTimeFieldType;
        this.f4923b = i6;
        this.f4924c = z9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.StringBuilder r2, O8.d r3, java.util.Locale r4) {
        /*
            r1 = this;
            org.joda.time.DateTimeFieldType r4 = r1.f4922a
            boolean r0 = r3.j(r4)
            if (r0 == 0) goto L_0x0012
            int r3 = r3.b(r4)     // Catch:{ RuntimeException -> 0x0012 }
            if (r3 >= 0) goto L_0x000f
            int r3 = -r3
        L_0x000f:
            int r3 = r3 % 100
            goto L_0x0013
        L_0x0012:
            r3 = -1
        L_0x0013:
            if (r3 >= 0) goto L_0x001f
            r3 = 65533(0xfffd, float:9.1831E-41)
            r2.append(r3)
            r2.append(r3)
            goto L_0x0023
        L_0x001f:
            r4 = 2
            Q8.s.a(r2, r3, r4)
        L_0x0023:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Q8.m.a(java.lang.StringBuilder, O8.d, java.util.Locale):void");
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        int i9;
        try {
            int c9 = this.f4922a.b(aVar).c(j);
            if (c9 < 0) {
                c9 = -c9;
            }
            i9 = c9 % 100;
        } catch (RuntimeException unused) {
            i9 = -1;
        }
        if (i9 < 0) {
            appendable.append(65533);
            appendable.append(65533);
            return;
        }
        s.a(appendable, i9, 2);
    }

    public final int c() {
        return 2;
    }

    public final int d(q qVar, String str, int i6) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        String str2 = str;
        int i14 = i6;
        int length = str.length() - i14;
        DateTimeFieldType dateTimeFieldType = this.f4922a;
        a aVar = qVar.f4934a;
        if (this.f4924c) {
            int i15 = 0;
            boolean z9 = false;
            boolean z10 = false;
            while (i15 < length) {
                char charAt = str2.charAt(i14 + i15);
                if (i15 != 0 || (charAt != '-' && charAt != '+')) {
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    i15++;
                } else {
                    if (charAt == '-') {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        i15++;
                    } else {
                        i14++;
                        length--;
                    }
                    z9 = true;
                }
            }
            if (i15 == 0) {
                return ~i14;
            }
            if (z9 || i15 != 2) {
                if (i15 >= 9) {
                    i11 = i15 + i14;
                    i12 = Integer.parseInt(str2.subSequence(i14, i11).toString());
                } else {
                    if (z10) {
                        i13 = i14 + 1;
                    } else {
                        i13 = i14;
                    }
                    int i16 = i13 + 1;
                    try {
                        int charAt2 = str2.charAt(i13) - '0';
                        i11 = i15 + i14;
                        while (i16 < i11) {
                            int charAt3 = (str2.charAt(i16) + ((charAt2 << 3) + (charAt2 << 1))) - 48;
                            i16++;
                            charAt2 = charAt3;
                        }
                        if (z10) {
                            i12 = -charAt2;
                        } else {
                            i12 = charAt2;
                        }
                    } catch (StringIndexOutOfBoundsException unused) {
                        return ~i14;
                    }
                }
                o c9 = qVar.c();
                c9.f4925a = dateTimeFieldType.b(aVar);
                c9.f4926b = i12;
                c9.f4927c = null;
                c9.f4928d = null;
                return i11;
            }
        } else if (Math.min(2, length) < 2) {
            return ~i14;
        }
        char charAt4 = str2.charAt(i14);
        if (charAt4 < '0' || charAt4 > '9') {
            return ~i14;
        }
        int i17 = charAt4 - '0';
        char charAt5 = str2.charAt(i14 + 1);
        if (charAt5 < '0' || charAt5 > '9') {
            return ~i14;
        }
        int i18 = (((i17 << 3) + (i17 << 1)) + charAt5) - 48;
        int i19 = this.f4923b;
        int i20 = i19 - 50;
        if (i20 >= 0) {
            i9 = i20 % 100;
        } else {
            i9 = ((i19 - 49) % 100) + 99;
        }
        if (i18 < i9) {
            i10 = 100;
        } else {
            i10 = 0;
        }
        o c10 = qVar.c();
        c10.f4925a = dateTimeFieldType.b(aVar);
        c10.f4926b = ((i20 + i10) - i9) + i18;
        c10.f4927c = null;
        c10.f4928d = null;
        return i14 + 2;
    }

    public final int e() {
        if (this.f4924c) {
            return 4;
        }
        return 2;
    }
}
