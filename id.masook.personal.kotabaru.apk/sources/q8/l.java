package Q8;

import N8.a;
import O8.d;
import com.facebook.stetho.websocket.CloseCodes;
import java.util.Locale;
import org.joda.time.DateTimeZone;

public final class l implements x, v {

    /* renamed from: a  reason: collision with root package name */
    public final String f4917a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4918b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4919c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4920d;

    /* renamed from: e  reason: collision with root package name */
    public final int f4921e;

    public l(int i6, String str, String str2, boolean z9) {
        this.f4917a = str;
        this.f4918b = str2;
        this.f4919c = z9;
        if (i6 >= 2) {
            this.f4920d = 2;
            this.f4921e = i6;
            return;
        }
        throw new IllegalArgumentException();
    }

    public static int f(String str, int i6, int i9) {
        int i10 = 0;
        for (int min = Math.min(str.length() - i6, i9); min > 0; min--) {
            char charAt = str.charAt(i6 + i10);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            i10++;
        }
        return i10;
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        String str;
        if (dateTimeZone != null) {
            if (i6 != 0 || (str = this.f4917a) == null) {
                if (i6 >= 0) {
                    appendable.append('+');
                } else {
                    appendable.append('-');
                    i6 = -i6;
                }
                int i9 = i6 / 3600000;
                s.a(appendable, i9, 2);
                int i10 = this.f4921e;
                if (i10 != 1) {
                    int i11 = i6 - (i9 * 3600000);
                    int i12 = this.f4920d;
                    if (i11 != 0 || i12 > 1) {
                        int i13 = i11 / 60000;
                        boolean z9 = this.f4919c;
                        if (z9) {
                            appendable.append(':');
                        }
                        s.a(appendable, i13, 2);
                        if (i10 != 2) {
                            int i14 = i11 - (i13 * 60000);
                            if (i14 != 0 || i12 > 2) {
                                int i15 = i14 / CloseCodes.NORMAL_CLOSURE;
                                if (z9) {
                                    appendable.append(':');
                                }
                                s.a(appendable, i15, 2);
                                if (i10 != 3) {
                                    int i16 = i14 - (i15 * CloseCodes.NORMAL_CLOSURE);
                                    if (i16 != 0 || i12 > 3) {
                                        if (z9) {
                                            appendable.append('.');
                                        }
                                        s.a(appendable, i16, 3);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            appendable.append(str);
        }
    }

    public final int c() {
        int i6 = this.f4920d;
        int i9 = (i6 + 1) << 1;
        if (this.f4919c) {
            i9 += i6 - 1;
        }
        String str = this.f4917a;
        if (str == null || str.length() <= i9) {
            return i9;
        }
        return str.length();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x007f, code lost:
        if (r9 <= '9') goto L_0x0081;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(Q8.q r13, java.lang.String r14, int r15) {
        /*
            r12 = this;
            int r0 = r14.length()
            int r0 = r0 - r15
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r3 = 0
            r4 = 43
            r5 = 45
            java.lang.String r6 = r12.f4918b
            if (r6 == 0) goto L_0x0039
            int r7 = r6.length()
            if (r7 != 0) goto L_0x0029
            if (r0 <= 0) goto L_0x0024
            char r6 = r14.charAt(r15)
            if (r6 == r5) goto L_0x0039
            if (r6 != r4) goto L_0x0024
            goto L_0x0039
        L_0x0024:
            r13.f4942i = r3
            r13.f4938e = r2
            return r15
        L_0x0029:
            boolean r7 = I2.C0083o.p(r15, r14, r6)
            if (r7 == 0) goto L_0x0039
            r13.f4942i = r3
            r13.f4938e = r2
            int r13 = r6.length()
            int r13 = r13 + r15
            return r13
        L_0x0039:
            r2 = 1
            if (r0 > r2) goto L_0x003e
            int r13 = ~r15
            return r13
        L_0x003e:
            char r6 = r14.charAt(r15)
            if (r6 != r5) goto L_0x0046
            r4 = 1
            goto L_0x0049
        L_0x0046:
            if (r6 != r4) goto L_0x012a
            r4 = 0
        L_0x0049:
            int r5 = r15 + 1
            r6 = 2
            int r7 = f(r14, r5, r6)
            if (r7 >= r6) goto L_0x0054
            int r13 = ~r5
            return r13
        L_0x0054:
            int r7 = Q8.s.d(r5, r14)
            r8 = 23
            if (r7 <= r8) goto L_0x005e
            int r13 = ~r5
            return r13
        L_0x005e:
            r5 = 3600000(0x36ee80, float:5.044674E-39)
            int r7 = r7 * r5
            int r5 = r0 + -3
            int r8 = r15 + 3
            if (r5 > 0) goto L_0x006b
            goto L_0x011e
        L_0x006b:
            char r9 = r14.charAt(r8)
            r10 = 58
            r11 = 48
            if (r9 != r10) goto L_0x007b
            int r5 = r0 + -4
            int r8 = r15 + 4
            r1 = 1
            goto L_0x0081
        L_0x007b:
            if (r9 < r11) goto L_0x011e
            r15 = 57
            if (r9 > r15) goto L_0x011e
        L_0x0081:
            int r15 = f(r14, r8, r6)
            if (r15 != 0) goto L_0x008b
            if (r1 != 0) goto L_0x008b
            goto L_0x011e
        L_0x008b:
            if (r15 >= r6) goto L_0x008f
            int r13 = ~r8
            return r13
        L_0x008f:
            int r15 = Q8.s.d(r8, r14)
            r0 = 59
            if (r15 <= r0) goto L_0x0099
            int r13 = ~r8
            return r13
        L_0x0099:
            r9 = 60000(0xea60, float:8.4078E-41)
            int r15 = r15 * r9
            int r7 = r7 + r15
            int r15 = r5 + -2
            int r9 = r8 + 2
            if (r15 > 0) goto L_0x00a6
            goto L_0x00ae
        L_0x00a6:
            if (r1 == 0) goto L_0x00b6
            char r15 = r14.charAt(r9)
            if (r15 == r10) goto L_0x00b1
        L_0x00ae:
            r8 = r9
            goto L_0x011e
        L_0x00b1:
            int r15 = r5 + -3
            int r8 = r8 + 3
            goto L_0x00b7
        L_0x00b6:
            r8 = r9
        L_0x00b7:
            int r5 = f(r14, r8, r6)
            if (r5 != 0) goto L_0x00c0
            if (r1 != 0) goto L_0x00c0
            goto L_0x011e
        L_0x00c0:
            if (r5 >= r6) goto L_0x00c4
            int r13 = ~r8
            return r13
        L_0x00c4:
            int r5 = Q8.s.d(r8, r14)
            if (r5 <= r0) goto L_0x00cc
            int r13 = ~r8
            return r13
        L_0x00cc:
            int r5 = r5 * 1000
            int r7 = r7 + r5
            int r15 = r15 + -2
            int r0 = r8 + 2
            if (r15 > 0) goto L_0x00d6
            goto L_0x00e8
        L_0x00d6:
            if (r1 == 0) goto L_0x00ed
            char r15 = r14.charAt(r0)
            r5 = 46
            if (r15 == r5) goto L_0x00ea
            char r15 = r14.charAt(r0)
            r5 = 44
            if (r15 == r5) goto L_0x00ea
        L_0x00e8:
            r8 = r0
            goto L_0x011e
        L_0x00ea:
            int r8 = r8 + 3
            goto L_0x00ee
        L_0x00ed:
            r8 = r0
        L_0x00ee:
            r15 = 3
            int r15 = f(r14, r8, r15)
            if (r15 != 0) goto L_0x00f8
            if (r1 != 0) goto L_0x00f8
            goto L_0x011e
        L_0x00f8:
            if (r15 >= r2) goto L_0x00fc
            int r13 = ~r8
            return r13
        L_0x00fc:
            int r0 = r8 + 1
            char r1 = r14.charAt(r8)
            int r1 = r1 - r11
            int r1 = r1 * 100
            int r7 = r7 + r1
            if (r15 <= r2) goto L_0x00e8
            int r1 = r8 + 2
            char r0 = r14.charAt(r0)
            int r0 = r0 - r11
            int r0 = r0 * 10
            int r7 = r7 + r0
            if (r15 <= r6) goto L_0x011d
            int r8 = r8 + 3
            char r14 = r14.charAt(r1)
            int r14 = r14 - r11
            int r7 = r7 + r14
            goto L_0x011e
        L_0x011d:
            r8 = r1
        L_0x011e:
            if (r4 == 0) goto L_0x0121
            int r7 = -r7
        L_0x0121:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r7)
            r13.f4942i = r3
            r13.f4938e = r14
            return r8
        L_0x012a:
            int r13 = ~r15
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: Q8.l.d(Q8.q, java.lang.String, int):int");
    }

    public final int e() {
        return c();
    }

    public final void a(StringBuilder sb, d dVar, Locale locale) {
    }
}
