package org.joda.time.format;

import I2.C0083o;
import N8.a;
import O8.d;
import Q8.q;
import Q8.v;
import Q8.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.joda.time.DateTimeZone;
import z.e;

enum DateTimeFormatterBuilder$TimeZoneId implements x, v {
    ;
    

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap f21611b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final ArrayList f21612c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final int f21613d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final int f21614e = 0;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: org.joda.time.format.DateTimeFormatterBuilder$TimeZoneId[]} */
    /* JADX WARNING: type inference failed for: r2v0, types: [org.joda.time.format.DateTimeFormatterBuilder$TimeZoneId, java.lang.Enum] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 0
            r1 = 1
            org.joda.time.format.DateTimeFormatterBuilder$TimeZoneId r2 = new org.joda.time.format.DateTimeFormatterBuilder$TimeZoneId
            java.lang.String r3 = "INSTANCE"
            r2.<init>(r3, r0)
            f21610a = r2
            org.joda.time.format.DateTimeFormatterBuilder$TimeZoneId[] r3 = new org.joda.time.format.DateTimeFormatterBuilder$TimeZoneId[r1]
            r3[r0] = r2
            f21615f = r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            f21612c = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            org.joda.time.tz.f r3 = org.joda.time.DateTimeZone.n()
            java.util.Set r3 = r3.b()
            r2.<init>(r3)
            java.util.Collections.sort(r2)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            f21611b = r3
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
            r4 = 0
        L_0x0035:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0086
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            r6 = 47
            int r6 = r5.indexOf(r6)
            if (r6 < 0) goto L_0x0078
            int r7 = r5.length()
            if (r6 >= r7) goto L_0x0050
            int r6 = r6 + r1
        L_0x0050:
            int r4 = java.lang.Math.max(r4, r6)
            int r7 = r6 + 1
            java.lang.String r7 = r5.substring(r0, r7)
            java.lang.String r6 = r5.substring(r6)
            java.util.HashMap r8 = f21611b
            boolean r9 = r8.containsKey(r7)
            if (r9 != 0) goto L_0x006e
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r8.put(r7, r9)
        L_0x006e:
            java.lang.Object r7 = r8.get(r7)
            java.util.List r7 = (java.util.List) r7
            r7.add(r6)
            goto L_0x007d
        L_0x0078:
            java.util.ArrayList r6 = f21612c
            r6.add(r5)
        L_0x007d:
            int r5 = r5.length()
            int r3 = java.lang.Math.max(r3, r5)
            goto L_0x0035
        L_0x0086:
            f21613d = r3
            f21614e = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.format.DateTimeFormatterBuilder$TimeZoneId.<clinit>():void");
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        String str;
        if (dateTimeZone != null) {
            str = dateTimeZone.g();
        } else {
            str = "";
        }
        appendable.append(str);
    }

    public final int c() {
        return f21613d;
    }

    public final int d(q qVar, String str, int i6) {
        String str2;
        int i9;
        String str3;
        List list = f21612c;
        int length = str.length();
        int min = Math.min(length, f21614e + i6);
        int i10 = i6;
        while (true) {
            if (i10 >= min) {
                str2 = "";
                i9 = i6;
                break;
            } else if (str.charAt(i10) == '/') {
                int i11 = i10 + 1;
                str2 = str.subSequence(i6, i11).toString();
                i9 = str2.length() + i6;
                if (i10 < length - 1) {
                    StringBuilder b9 = e.b(str2);
                    b9.append(str.charAt(i11));
                    str3 = b9.toString();
                } else {
                    str3 = str2;
                }
                list = (List) f21611b.get(str3);
                if (list == null) {
                    return ~i6;
                }
            } else {
                i10++;
            }
        }
        String str4 = null;
        for (int i12 = 0; i12 < list.size(); i12++) {
            String str5 = (String) list.get(i12);
            if (C0083o.o(i9, str, str5) && (str4 == null || str5.length() > str4.length())) {
                str4 = str5;
            }
        }
        if (str4 == null) {
            return ~i6;
        }
        DateTimeZone c9 = DateTimeZone.c(str2.concat(str4));
        qVar.f4942i = null;
        qVar.f4937d = c9;
        return str4.length() + i9;
    }

    public final int e() {
        return f21613d;
    }

    public final void a(StringBuilder sb, d dVar, Locale locale) {
    }
}
