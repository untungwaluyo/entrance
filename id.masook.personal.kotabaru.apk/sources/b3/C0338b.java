package b3;

import I2.D;
import com.google.android.gms.internal.measurement.C0555h2;
import com.google.android.gms.internal.measurement.C0593p0;
import com.google.android.gms.internal.measurement.C0617u0;
import com.google.android.gms.internal.measurement.C0627w0;
import com.google.android.gms.internal.measurement.C0632x0;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: b3.b  reason: case insensitive filesystem */
public final class C0338b {

    /* renamed from: a  reason: collision with root package name */
    public final String f8451a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8452b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f8453c;

    /* renamed from: d  reason: collision with root package name */
    public Boolean f8454d;

    /* renamed from: e  reason: collision with root package name */
    public Long f8455e;

    /* renamed from: f  reason: collision with root package name */
    public Long f8456f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f8457g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0341c f8458h;

    /* renamed from: i  reason: collision with root package name */
    public final C0555h2 f8459i;

    public C0338b(String str, int i6) {
        this.f8451a = str;
        this.f8452b = i6;
    }

    public static Boolean c(Boolean bool, boolean z9) {
        boolean z10;
        if (bool == null) {
            return null;
        }
        if (bool.booleanValue() != z9) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public static Boolean d(String str, C0632x0 x0Var, Y y8) {
        String str2;
        List<String> list;
        String str3;
        int i6;
        D.g(x0Var);
        if (str == null || !x0Var.p() || x0Var.x() == 1) {
            return null;
        }
        if (x0Var.x() == 7) {
            if (x0Var.v() == 0) {
                return null;
            }
        } else if (!x0Var.q()) {
            return null;
        }
        int x = x0Var.x();
        boolean t2 = x0Var.t();
        if (t2 || x == 2 || x == 7) {
            str2 = x0Var.r();
        } else {
            str2 = x0Var.r().toUpperCase(Locale.ENGLISH);
        }
        if (x0Var.v() == 0) {
            list = null;
        } else {
            list = x0Var.u();
            if (!t2) {
                ArrayList arrayList = new ArrayList(list.size());
                for (String upperCase : list) {
                    arrayList.add(upperCase.toUpperCase(Locale.ENGLISH));
                }
                list = Collections.unmodifiableList(arrayList);
            }
        }
        if (x == 2) {
            str3 = str2;
        } else {
            str3 = null;
        }
        if (x == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!t2 && x != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (x - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                if (true != t2) {
                    i6 = 66;
                } else {
                    i6 = 0;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, i6).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (y8 == null) {
                        return null;
                    }
                    y8.j.b(str3, "Invalid regular expression in REGEXP audience filter. expression");
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    public static Boolean e(long j, C0617u0 u0Var) {
        try {
            return f(new BigDecimal(j), u0Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean f(BigDecimal bigDecimal, C0617u0 u0Var, double d9) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        D.g(u0Var);
        if (u0Var.p()) {
            boolean z9 = true;
            if (u0Var.z() != 1) {
                if (u0Var.z() == 5) {
                    if (!u0Var.u() || !u0Var.w()) {
                        return null;
                    }
                } else if (!u0Var.s()) {
                    return null;
                }
                int z10 = u0Var.z();
                if (u0Var.z() == 5) {
                    if (C0342c0.S(u0Var.v()) && C0342c0.S(u0Var.x())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(u0Var.v());
                            bigDecimal3 = new BigDecimal(u0Var.x());
                            bigDecimal2 = bigDecimal5;
                            bigDecimal4 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                } else if (!C0342c0.S(u0Var.t())) {
                    return null;
                } else {
                    try {
                        bigDecimal4 = new BigDecimal(u0Var.t());
                        bigDecimal2 = null;
                        bigDecimal3 = null;
                    } catch (NumberFormatException unused2) {
                    }
                }
                if (z10 == 5) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                } else if (bigDecimal4 == null) {
                    return null;
                }
                int i6 = z10 - 1;
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 != 4 || bigDecimal2 == null) {
                                return null;
                            }
                            if (bigDecimal.compareTo(bigDecimal2) < 0 || bigDecimal.compareTo(bigDecimal3) > 0) {
                                z9 = false;
                            }
                            return Boolean.valueOf(z9);
                        } else if (bigDecimal4 == null) {
                            return null;
                        } else {
                            if (d9 != 0.0d) {
                                if (bigDecimal.compareTo(bigDecimal4.subtract(new BigDecimal(d9).multiply(new BigDecimal(2)))) <= 0 || bigDecimal.compareTo(bigDecimal4.add(new BigDecimal(d9).multiply(new BigDecimal(2)))) >= 0) {
                                    z9 = false;
                                }
                                return Boolean.valueOf(z9);
                            }
                            if (bigDecimal.compareTo(bigDecimal4) != 0) {
                                z9 = false;
                            }
                            return Boolean.valueOf(z9);
                        }
                    } else if (bigDecimal4 == null) {
                        return null;
                    } else {
                        if (bigDecimal.compareTo(bigDecimal4) <= 0) {
                            z9 = false;
                        }
                        return Boolean.valueOf(z9);
                    }
                } else if (bigDecimal4 == null) {
                    return null;
                } else {
                    if (bigDecimal.compareTo(bigDecimal4) >= 0) {
                        z9 = false;
                    }
                    return Boolean.valueOf(z9);
                }
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:154:0x039b  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x039e  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x03a6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x03a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(java.lang.Long r19, java.lang.Long r20, com.google.android.gms.internal.measurement.C0529c1 r21, long r22, b3.C0391t r24, boolean r25) {
        /*
            r18 = this;
            r0 = r18
            com.google.android.gms.internal.measurement.C0605r3.a()
            b3.c r1 = r0.f8458h
            java.lang.Object r2 = r1.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.g r3 = r2.f8735d
            b3.G r4 = b3.H.f8111G0
            java.lang.String r5 = r0.f8451a
            boolean r3 = r3.w(r5, r4)
            com.google.android.gms.internal.measurement.h2 r4 = r0.f8459i
            com.google.android.gms.internal.measurement.p0 r4 = (com.google.android.gms.internal.measurement.C0593p0) r4
            boolean r6 = r4.A()
            if (r6 == 0) goto L_0x0024
            r6 = r24
            long r6 = r6.f8763e
            goto L_0x0026
        L_0x0024:
            r6 = r22
        L_0x0026:
            b3.Y r8 = r2.f8737f
            b3.C0389s0.l(r8)
            java.lang.String r9 = r8.w()
            r10 = 2
            boolean r9 = android.util.Log.isLoggable(r9, r10)
            r11 = 0
            b3.W r13 = r8.f8428o
            int r14 = r0.f8452b
            b3.T r2 = r2.j
            if (r9 == 0) goto L_0x00fe
            b3.C0389s0.l(r8)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r14)
            boolean r16 = r4.p()
            if (r16 == 0) goto L_0x0055
            int r16 = r4.q()
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)
            r12 = r16
            goto L_0x0056
        L_0x0055:
            r12 = 0
        L_0x0056:
            java.lang.String r10 = r4.r()
            java.lang.String r10 = r2.a(r10)
            java.lang.String r15 = "Evaluating filter. audience, filter, event"
            r13.d(r15, r9, r12, r10)
            b3.C0389s0.l(r8)
            b3.K1 r1 = r1.f8030c
            b3.c0 r1 = r1.f8242g
            b3.K1.S(r1)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "\nevent_filter {\n"
            r9.append(r10)
            boolean r10 = r4.p()
            if (r10 == 0) goto L_0x008a
            int r10 = r4.q()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r12 = "filter_id"
            b3.C0342c0.E(r9, r11, r12, r10)
        L_0x008a:
            java.lang.Object r10 = r1.f2148b
            b3.s0 r10 = (b3.C0389s0) r10
            b3.T r10 = r10.j
            java.lang.String r12 = r4.r()
            java.lang.String r10 = r10.a(r12)
            java.lang.String r12 = "event_name"
            b3.C0342c0.E(r9, r11, r12, r10)
            boolean r10 = r4.x()
            boolean r12 = r4.y()
            boolean r15 = r4.A()
            java.lang.String r10 = b3.C0342c0.A(r10, r12, r15)
            boolean r12 = r10.isEmpty()
            if (r12 != 0) goto L_0x00b8
            java.lang.String r12 = "filter_type"
            b3.C0342c0.E(r9, r11, r12, r10)
        L_0x00b8:
            boolean r10 = r4.v()
            if (r10 == 0) goto L_0x00c8
            com.google.android.gms.internal.measurement.u0 r10 = r4.w()
            java.lang.String r12 = "event_count_filter"
            r15 = 1
            b3.C0342c0.F(r9, r15, r12, r10)
        L_0x00c8:
            int r10 = r4.t()
            if (r10 <= 0) goto L_0x00ec
            java.lang.String r10 = "  filters {\n"
            r9.append(r10)
            java.util.List r10 = r4.s()
            java.util.Iterator r10 = r10.iterator()
        L_0x00db:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L_0x00ec
            java.lang.Object r12 = r10.next()
            com.google.android.gms.internal.measurement.r0 r12 = (com.google.android.gms.internal.measurement.C0602r0) r12
            r15 = 2
            r1.x(r9, r15, r12)
            goto L_0x00db
        L_0x00ec:
            r1 = 1
            b3.C0342c0.y(r1, r9)
            java.lang.String r1 = "}\n}\n"
            r9.append(r1)
            java.lang.String r1 = r9.toString()
            java.lang.String r9 = "Filter definition"
            r13.b(r1, r9)
        L_0x00fe:
            boolean r1 = r4.p()
            b3.W r9 = r8.j
            if (r1 == 0) goto L_0x03ea
            int r1 = r4.q()
            r10 = 256(0x100, float:3.59E-43)
            if (r1 <= r10) goto L_0x0110
            goto L_0x03ea
        L_0x0110:
            boolean r1 = r4.x()
            boolean r5 = r4.y()
            boolean r10 = r4.A()
            if (r1 != 0) goto L_0x0122
            if (r5 != 0) goto L_0x0122
            if (r10 == 0) goto L_0x0124
        L_0x0122:
            r15 = 1
            goto L_0x0125
        L_0x0124:
            r15 = 0
        L_0x0125:
            if (r25 == 0) goto L_0x0147
            if (r15 != 0) goto L_0x0147
            b3.C0389s0.l(r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            boolean r2 = r4.p()
            if (r2 == 0) goto L_0x013f
            int r2 = r4.q()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            goto L_0x0140
        L_0x013f:
            r12 = 0
        L_0x0140:
            java.lang.String r2 = "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"
            r13.c(r1, r12, r2)
            r1 = 1
            return r1
        L_0x0147:
            java.lang.String r1 = r21.s()
            boolean r5 = r4.v()
            if (r5 == 0) goto L_0x0168
            com.google.android.gms.internal.measurement.u0 r5 = r4.w()
            java.lang.Boolean r5 = e(r6, r5)
            if (r5 != 0) goto L_0x015e
        L_0x015b:
            r12 = 0
            goto L_0x0396
        L_0x015e:
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L_0x0168
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x0396
        L_0x0168:
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            java.util.List r6 = r4.s()
            java.util.Iterator r6 = r6.iterator()
        L_0x0175:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x01a0
            java.lang.Object r7 = r6.next()
            com.google.android.gms.internal.measurement.r0 r7 = (com.google.android.gms.internal.measurement.C0602r0) r7
            java.lang.String r10 = r7.w()
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L_0x0198
            b3.C0389s0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = "null or empty param name in filter. event"
            r9.b(r1, r2)
            goto L_0x015b
        L_0x0198:
            java.lang.String r7 = r7.w()
            r5.add(r7)
            goto L_0x0175
        L_0x01a0:
            u.e r6 = new u.e
            r6.<init>(r11)
            java.util.List r7 = r21.p()
            java.util.Iterator r7 = r7.iterator()
        L_0x01ad:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto L_0x0227
            java.lang.Object r10 = r7.next()
            com.google.android.gms.internal.measurement.f1 r10 = (com.google.android.gms.internal.measurement.C0544f1) r10
            java.lang.String r12 = r10.q()
            boolean r12 = r5.contains(r12)
            if (r12 == 0) goto L_0x01ad
            boolean r12 = r10.t()
            if (r12 == 0) goto L_0x01e1
            java.lang.String r12 = r10.q()
            boolean r14 = r10.t()
            if (r14 == 0) goto L_0x01dc
            long r16 = r10.u()
            java.lang.Long r10 = java.lang.Long.valueOf(r16)
            goto L_0x01dd
        L_0x01dc:
            r10 = 0
        L_0x01dd:
            r6.put(r12, r10)
            goto L_0x01ad
        L_0x01e1:
            boolean r12 = r10.x()
            if (r12 == 0) goto L_0x01ff
            java.lang.String r12 = r10.q()
            boolean r14 = r10.x()
            if (r14 == 0) goto L_0x01fa
            double r16 = r10.y()
            java.lang.Double r10 = java.lang.Double.valueOf(r16)
            goto L_0x01fb
        L_0x01fa:
            r10 = 0
        L_0x01fb:
            r6.put(r12, r10)
            goto L_0x01ad
        L_0x01ff:
            boolean r12 = r10.r()
            if (r12 == 0) goto L_0x0211
            java.lang.String r12 = r10.q()
            java.lang.String r10 = r10.s()
            r6.put(r12, r10)
            goto L_0x01ad
        L_0x0211:
            b3.C0389s0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r5 = r10.q()
            java.lang.String r2 = r2.b(r5)
            java.lang.String r5 = "Unknown value for param. event, param"
            r9.c(r1, r2, r5)
            goto L_0x015b
        L_0x0227:
            java.util.List r5 = r4.s()
            java.util.Iterator r5 = r5.iterator()
        L_0x022f:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0394
            java.lang.Object r7 = r5.next()
            com.google.android.gms.internal.measurement.r0 r7 = (com.google.android.gms.internal.measurement.C0602r0) r7
            boolean r10 = r7.t()
            if (r10 == 0) goto L_0x0249
            boolean r10 = r7.u()
            if (r10 == 0) goto L_0x0249
            r10 = 1
            goto L_0x024a
        L_0x0249:
            r10 = 0
        L_0x024a:
            java.lang.String r12 = r7.w()
            boolean r14 = r12.isEmpty()
            if (r14 == 0) goto L_0x0262
            b3.C0389s0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = "Event has empty param name. event"
            r9.b(r1, r2)
            goto L_0x015b
        L_0x0262:
            java.lang.Object r14 = r6.get(r12)
            boolean r11 = r14 instanceof java.lang.Long
            if (r11 == 0) goto L_0x02a0
            boolean r11 = r7.r()
            if (r11 != 0) goto L_0x0282
            b3.C0389s0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r5 = "No number filter for long param. event, param"
            r9.c(r1, r2, r5)
            goto L_0x015b
        L_0x0282:
            java.lang.Long r14 = (java.lang.Long) r14
            long r11 = r14.longValue()
            com.google.android.gms.internal.measurement.u0 r7 = r7.s()
            java.lang.Boolean r7 = e(r11, r7)
            if (r7 != 0) goto L_0x0294
            goto L_0x015b
        L_0x0294:
            boolean r7 = r7.booleanValue()
            if (r7 != r10) goto L_0x029e
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x0396
        L_0x029e:
            r11 = 0
            goto L_0x022f
        L_0x02a0:
            boolean r11 = r14 instanceof java.lang.Double
            if (r11 == 0) goto L_0x02e4
            boolean r11 = r7.r()
            if (r11 != 0) goto L_0x02bc
            b3.C0389s0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r5 = "No number filter for double param. event, param"
            r9.c(r1, r2, r5)
            goto L_0x015b
        L_0x02bc:
            java.lang.Double r14 = (java.lang.Double) r14
            double r11 = r14.doubleValue()
            com.google.android.gms.internal.measurement.u0 r7 = r7.s()
            java.math.BigDecimal r14 = new java.math.BigDecimal     // Catch:{ NumberFormatException -> 0x02d4 }
            r14.<init>(r11)     // Catch:{ NumberFormatException -> 0x02d4 }
            double r11 = java.lang.Math.ulp(r11)     // Catch:{ NumberFormatException -> 0x02d4 }
            java.lang.Boolean r7 = f(r14, r7, r11)     // Catch:{ NumberFormatException -> 0x02d4 }
            goto L_0x02d6
        L_0x02d4:
            r7 = 0
        L_0x02d6:
            if (r7 != 0) goto L_0x02da
            goto L_0x015b
        L_0x02da:
            boolean r7 = r7.booleanValue()
            if (r7 != r10) goto L_0x029e
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x0396
        L_0x02e4:
            boolean r11 = r14 instanceof java.lang.String
            if (r11 == 0) goto L_0x036d
            boolean r11 = r7.p()
            if (r11 == 0) goto L_0x0300
            java.lang.String r14 = (java.lang.String) r14
            com.google.android.gms.internal.measurement.x0 r7 = r7.q()
            b3.C0389s0.l(r8)
            java.lang.Boolean r7 = d(r14, r7, r8)
            r16 = r5
            r25 = r6
            goto L_0x0336
        L_0x0300:
            boolean r11 = r7.r()
            if (r11 == 0) goto L_0x035b
            java.lang.String r14 = (java.lang.String) r14
            boolean r11 = b3.C0342c0.S(r14)
            if (r11 == 0) goto L_0x0349
            com.google.android.gms.internal.measurement.u0 r7 = r7.s()
            boolean r11 = b3.C0342c0.S(r14)
            if (r11 != 0) goto L_0x031e
            r16 = r5
            r25 = r6
        L_0x031c:
            r7 = 0
            goto L_0x0336
        L_0x031e:
            java.math.BigDecimal r11 = new java.math.BigDecimal     // Catch:{ NumberFormatException -> 0x0331 }
            r11.<init>(r14)     // Catch:{ NumberFormatException -> 0x0331 }
            r16 = r5
            r25 = r6
            r5 = 0
            java.lang.Boolean r5 = f(r11, r7, r5)     // Catch:{ NumberFormatException -> 0x032f }
            r7 = r5
            goto L_0x0336
        L_0x032f:
            goto L_0x031c
        L_0x0331:
            r16 = r5
            r25 = r6
            goto L_0x032f
        L_0x0336:
            if (r7 != 0) goto L_0x033a
            goto L_0x015b
        L_0x033a:
            boolean r5 = r7.booleanValue()
            if (r5 != r10) goto L_0x0343
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x0396
        L_0x0343:
            r6 = r25
            r5 = r16
            goto L_0x029e
        L_0x0349:
            b3.C0389s0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r5 = "Invalid param value for number filter. event, param"
            r9.c(r1, r2, r5)
            goto L_0x015b
        L_0x035b:
            b3.C0389s0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r5 = "No filter for String param. event, param"
            r9.c(r1, r2, r5)
            goto L_0x015b
        L_0x036d:
            if (r14 != 0) goto L_0x0382
            b3.C0389s0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r5 = "Missing param for filter. event, param"
            r13.c(r1, r2, r5)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x0396
        L_0x0382:
            b3.C0389s0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r5 = "Unknown param type. event, param"
            r9.c(r1, r2, r5)
            goto L_0x015b
        L_0x0394:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
        L_0x0396:
            b3.C0389s0.l(r8)
            if (r12 != 0) goto L_0x039e
            java.lang.String r1 = "null"
            goto L_0x039f
        L_0x039e:
            r1 = r12
        L_0x039f:
            java.lang.String r2 = "Event filter result"
            r13.b(r1, r2)
            if (r12 != 0) goto L_0x03a8
            r1 = 0
            return r1
        L_0x03a8:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.f8453c = r1
            boolean r2 = r12.booleanValue()
            if (r2 != 0) goto L_0x03b4
            r2 = 1
            return r2
        L_0x03b4:
            r0.f8454d = r1
            if (r15 == 0) goto L_0x03d9
            boolean r1 = r21.t()
            if (r1 == 0) goto L_0x03d9
            long r1 = r21.u()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            boolean r2 = r4.y()
            if (r2 == 0) goto L_0x03db
            if (r3 == 0) goto L_0x03d7
            boolean r2 = r4.v()
            if (r2 != 0) goto L_0x03d5
            goto L_0x03d7
        L_0x03d5:
            r1 = r19
        L_0x03d7:
            r0.f8456f = r1
        L_0x03d9:
            r1 = 1
            goto L_0x03e9
        L_0x03db:
            if (r3 == 0) goto L_0x03e6
            boolean r2 = r4.v()
            if (r2 != 0) goto L_0x03e4
            goto L_0x03e6
        L_0x03e4:
            r1 = r20
        L_0x03e6:
            r0.f8455e = r1
            goto L_0x03d9
        L_0x03e9:
            return r1
        L_0x03ea:
            b3.C0389s0.l(r8)
            b3.X r1 = b3.Y.u(r5)
            boolean r2 = r4.p()
            if (r2 == 0) goto L_0x0400
            int r2 = r4.q()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            goto L_0x0401
        L_0x0400:
            r12 = 0
        L_0x0401:
            java.lang.String r2 = java.lang.String.valueOf(r12)
            java.lang.String r3 = "Invalid event filter ID. appId, id"
            r9.c(r1, r2, r3)
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0338b.a(java.lang.Long, java.lang.Long, com.google.android.gms.internal.measurement.c1, long, b3.t, boolean):boolean");
    }

    /* JADX WARNING: type inference failed for: r5v13, types: [java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(java.lang.Long r16, java.lang.Long r17, com.google.android.gms.internal.measurement.C0613t1 r18, boolean r19) {
        /*
            r15 = this;
            r0 = r15
            com.google.android.gms.internal.measurement.C0605r3.a()
            b3.c r1 = r0.f8458h
            java.lang.Object r1 = r1.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.g r2 = r1.f8735d
            java.lang.String r3 = r0.f8451a
            b3.G r4 = b3.H.f8107E0
            boolean r2 = r2.w(r3, r4)
            com.google.android.gms.internal.measurement.h2 r3 = r0.f8459i
            com.google.android.gms.internal.measurement.w0 r3 = (com.google.android.gms.internal.measurement.C0627w0) r3
            boolean r4 = r3.t()
            boolean r5 = r3.u()
            boolean r6 = r3.w()
            r7 = 0
            r8 = 1
            if (r4 != 0) goto L_0x002c
            if (r5 != 0) goto L_0x002c
            if (r6 == 0) goto L_0x002e
        L_0x002c:
            r4 = 1
            goto L_0x002f
        L_0x002e:
            r4 = 0
        L_0x002f:
            r5 = 0
            b3.Y r9 = r1.f8737f
            if (r19 == 0) goto L_0x0055
            if (r4 != 0) goto L_0x0055
            b3.C0389s0.l(r9)
            int r1 = r0.f8452b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r2 = r3.p()
            if (r2 == 0) goto L_0x004d
            int r2 = r3.q()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
        L_0x004d:
            java.lang.String r2 = "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"
            b3.W r3 = r9.f8428o
            r3.c(r1, r5, r2)
            return r8
        L_0x0055:
            com.google.android.gms.internal.measurement.r0 r10 = r3.s()
            boolean r11 = r10.u()
            boolean r12 = r18.u()
            b3.T r1 = r1.j
            if (r12 == 0) goto L_0x0091
            boolean r12 = r10.r()
            if (r12 != 0) goto L_0x007f
            b3.C0389s0.l(r9)
            java.lang.String r10 = r18.r()
            java.lang.String r1 = r1.c(r10)
            java.lang.String r10 = "No number filter for long property. property"
            b3.W r11 = r9.j
            r11.b(r1, r10)
            goto L_0x0157
        L_0x007f:
            long r12 = r18.v()
            com.google.android.gms.internal.measurement.u0 r1 = r10.s()
            java.lang.Boolean r1 = e(r12, r1)
            java.lang.Boolean r5 = c(r1, r11)
            goto L_0x0157
        L_0x0091:
            boolean r12 = r18.y()
            if (r12 == 0) goto L_0x00cc
            boolean r12 = r10.r()
            if (r12 != 0) goto L_0x00b1
            b3.C0389s0.l(r9)
            java.lang.String r10 = r18.r()
            java.lang.String r1 = r1.c(r10)
            java.lang.String r10 = "No number filter for double property. property"
            b3.W r11 = r9.j
            r11.b(r1, r10)
            goto L_0x0157
        L_0x00b1:
            double r12 = r18.z()
            com.google.android.gms.internal.measurement.u0 r1 = r10.s()
            java.math.BigDecimal r10 = new java.math.BigDecimal     // Catch:{ NumberFormatException -> 0x00c6 }
            r10.<init>(r12)     // Catch:{ NumberFormatException -> 0x00c6 }
            double r12 = java.lang.Math.ulp(r12)     // Catch:{ NumberFormatException -> 0x00c6 }
            java.lang.Boolean r5 = f(r10, r1, r12)     // Catch:{ NumberFormatException -> 0x00c6 }
        L_0x00c6:
            java.lang.Boolean r5 = c(r5, r11)
            goto L_0x0157
        L_0x00cc:
            boolean r12 = r18.s()
            if (r12 == 0) goto L_0x0145
            boolean r12 = r10.p()
            if (r12 != 0) goto L_0x0131
            boolean r12 = r10.r()
            if (r12 != 0) goto L_0x00f1
            b3.C0389s0.l(r9)
            java.lang.String r10 = r18.r()
            java.lang.String r1 = r1.c(r10)
            java.lang.String r10 = "No string or number filter defined. property"
            b3.W r11 = r9.j
            r11.b(r1, r10)
            goto L_0x0157
        L_0x00f1:
            java.lang.String r12 = r18.t()
            boolean r12 = b3.C0342c0.S(r12)
            if (r12 == 0) goto L_0x011a
            java.lang.String r1 = r18.t()
            com.google.android.gms.internal.measurement.u0 r10 = r10.s()
            boolean r12 = b3.C0342c0.S(r1)
            if (r12 != 0) goto L_0x010a
            goto L_0x0115
        L_0x010a:
            java.math.BigDecimal r12 = new java.math.BigDecimal     // Catch:{ NumberFormatException -> 0x0115 }
            r12.<init>(r1)     // Catch:{ NumberFormatException -> 0x0115 }
            r13 = 0
            java.lang.Boolean r5 = f(r12, r10, r13)     // Catch:{ NumberFormatException -> 0x0115 }
        L_0x0115:
            java.lang.Boolean r5 = c(r5, r11)
            goto L_0x0157
        L_0x011a:
            b3.C0389s0.l(r9)
            java.lang.String r10 = r18.r()
            java.lang.String r1 = r1.c(r10)
            java.lang.String r10 = r18.t()
            java.lang.String r11 = "Invalid user property value for Numeric number filter. property, value"
            b3.W r12 = r9.j
            r12.c(r1, r10, r11)
            goto L_0x0157
        L_0x0131:
            java.lang.String r1 = r18.t()
            com.google.android.gms.internal.measurement.x0 r5 = r10.q()
            b3.C0389s0.l(r9)
            java.lang.Boolean r1 = d(r1, r5, r9)
            java.lang.Boolean r5 = c(r1, r11)
            goto L_0x0157
        L_0x0145:
            b3.C0389s0.l(r9)
            java.lang.String r10 = r18.r()
            java.lang.String r1 = r1.c(r10)
            java.lang.String r10 = "User property has no value, property"
            b3.W r11 = r9.j
            r11.b(r1, r10)
        L_0x0157:
            b3.C0389s0.l(r9)
            if (r5 != 0) goto L_0x015f
            java.lang.String r1 = "null"
            goto L_0x0160
        L_0x015f:
            r1 = r5
        L_0x0160:
            java.lang.String r10 = "Property filter result"
            b3.W r9 = r9.f8428o
            r9.b(r1, r10)
            if (r5 != 0) goto L_0x016a
            return r7
        L_0x016a:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.f8453c = r1
            if (r6 == 0) goto L_0x0178
            boolean r1 = r5.booleanValue()
            if (r1 == 0) goto L_0x0177
            goto L_0x0178
        L_0x0177:
            return r8
        L_0x0178:
            if (r19 == 0) goto L_0x0180
            boolean r1 = r3.t()
            if (r1 == 0) goto L_0x0182
        L_0x0180:
            r0.f8454d = r5
        L_0x0182:
            boolean r1 = r5.booleanValue()
            if (r1 == 0) goto L_0x01c1
            if (r4 == 0) goto L_0x01c1
            boolean r1 = r18.p()
            if (r1 == 0) goto L_0x01c1
            long r4 = r18.q()
            if (r16 == 0) goto L_0x019a
            long r4 = r16.longValue()
        L_0x019a:
            if (r2 == 0) goto L_0x01ae
            boolean r1 = r3.t()
            if (r1 == 0) goto L_0x01ae
            boolean r1 = r3.u()
            if (r1 != 0) goto L_0x01ae
            if (r17 == 0) goto L_0x01ae
            long r4 = r17.longValue()
        L_0x01ae:
            boolean r1 = r3.u()
            if (r1 == 0) goto L_0x01bb
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            r0.f8456f = r1
            goto L_0x01c1
        L_0x01bb:
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            r0.f8455e = r1
        L_0x01c1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0338b.b(java.lang.Long, java.lang.Long, com.google.android.gms.internal.measurement.t1, boolean):boolean");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0338b(C0341c cVar, String str, int i6, C0593p0 p0Var) {
        this(str, i6);
        this.f8457g = 0;
        Objects.requireNonNull(cVar);
        this.f8458h = cVar;
        this.f8459i = p0Var;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0338b(C0341c cVar, String str, int i6, C0627w0 w0Var) {
        this(str, i6);
        this.f8457g = 1;
        Objects.requireNonNull(cVar);
        this.f8458h = cVar;
        this.f8459i = w0Var;
    }
}
