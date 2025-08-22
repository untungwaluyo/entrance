package Q8;

import I2.C0083o;
import N8.a;
import N8.b;
import O8.d;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.field.MillisDurationField;
import org.joda.time.field.f;

/* renamed from: Q8.e  reason: case insensitive filesystem */
public final class C0161e implements x, v {

    /* renamed from: a  reason: collision with root package name */
    public final DateTimeFieldType f4903a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4904b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4905c;

    public C0161e(DateTimeFieldType dateTimeFieldType, int i6, int i9) {
        this.f4903a = dateTimeFieldType;
        i9 = i9 > 18 ? 18 : i9;
        this.f4904b = i6;
        this.f4905c = i9;
    }

    public final void a(StringBuilder sb, d dVar, Locale locale) {
        f(sb, dVar.c().E(dVar, 0), dVar.c());
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        f(appendable, j, aVar);
    }

    public final int c() {
        return this.f4905c;
    }

    public final int d(q qVar, String str, int i6) {
        b b9 = this.f4903a.b(qVar.f4934a);
        int min = Math.min(this.f4905c, str.length() - i6);
        long f9 = b9.l().f() * 10;
        long j = 0;
        int i9 = 0;
        while (i9 < min) {
            char charAt = str.charAt(i6 + i9);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            i9++;
            f9 /= 10;
            j += ((long) (charAt - '0')) * f9;
        }
        long j5 = j / 10;
        if (i9 == 0) {
            return ~i6;
        }
        if (j5 > 2147483647L) {
            return ~i6;
        }
        f fVar = new f(DateTimeFieldType.f21385w, MillisDurationField.f21586a, b9.l());
        o c9 = qVar.c();
        c9.f4925a = fVar;
        c9.f4926b = (int) j5;
        c9.f4927c = null;
        c9.f4928d = null;
        return i6 + i9;
    }

    public final int e() {
        return this.f4905c;
    }

    public final void f(Appendable appendable, long j, a aVar) {
        long j5;
        String str;
        b b9 = this.f4903a.b(aVar);
        int i6 = this.f4904b;
        try {
            long C2 = b9.C(j);
            if (C2 == 0) {
                while (true) {
                    i6--;
                    if (i6 >= 0) {
                        appendable.append('0');
                    } else {
                        return;
                    }
                }
            } else {
                long f9 = b9.l().f();
                int i9 = this.f4905c;
                while (true) {
                    switch (i9) {
                        case 1:
                            j5 = 10;
                            break;
                        case 2:
                            j5 = 100;
                            break;
                        case 3:
                            j5 = 1000;
                            break;
                        case 4:
                            j5 = 10000;
                            break;
                        case 5:
                            j5 = 100000;
                            break;
                        case 6:
                            j5 = 1000000;
                            break;
                        case 7:
                            j5 = 10000000;
                            break;
                        case 8:
                            j5 = 100000000;
                            break;
                        case 9:
                            j5 = 1000000000;
                            break;
                        case 10:
                            j5 = 10000000000L;
                            break;
                        case 11:
                            j5 = 100000000000L;
                            break;
                        case 12:
                            j5 = 1000000000000L;
                            break;
                        case 13:
                            j5 = 10000000000000L;
                            break;
                        case 14:
                            j5 = 100000000000000L;
                            break;
                        case 15:
                            j5 = 1000000000000000L;
                            break;
                        case 16:
                            j5 = 10000000000000000L;
                            break;
                        case 17:
                            j5 = 100000000000000000L;
                            break;
                        case 18:
                            j5 = 1000000000000000000L;
                            break;
                        default:
                            j5 = 1;
                            break;
                    }
                    if ((f9 * j5) / j5 == f9) {
                        long[] jArr = {(C2 * j5) / f9, (long) i9};
                        long j9 = jArr[0];
                        int i10 = (int) jArr[1];
                        if ((2147483647L & j9) == j9) {
                            str = Integer.toString((int) j9);
                        } else {
                            str = Long.toString(j9);
                        }
                        int length = str.length();
                        while (length < i10) {
                            appendable.append('0');
                            i6--;
                            i10--;
                        }
                        if (i6 < i10) {
                            while (i6 < i10 && length > 1 && str.charAt(length - 1) == '0') {
                                i10--;
                                length--;
                            }
                            if (length < str.length()) {
                                for (int i11 = 0; i11 < length; i11++) {
                                    appendable.append(str.charAt(i11));
                                }
                                return;
                            }
                        }
                        appendable.append(str);
                        return;
                    }
                    i9--;
                }
            }
        } catch (RuntimeException unused) {
            C0083o.n(appendable, i6);
        }
    }
}
