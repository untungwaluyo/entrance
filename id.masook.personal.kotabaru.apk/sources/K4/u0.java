package k4;

import A1.c;
import A1.d;
import A1.e;
import B1.m;
import C0.b;
import I.y;
import I0.I;
import I7.g;
import android.content.Context;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import d7.C0855b;
import d8.l;
import io.sentry.vendor.gson.internal.bind.util.a;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.k;
import p1.h;
import v1.C1782a;
import v1.C1783b;
import w1.C1811c;
import z1.C1904f;
import z1.p;

public abstract class u0 {
    public static final boolean a(Object[] objArr, int i6, int i9, List list) {
        if (i9 != list.size()) {
            return false;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            if (!k.a(objArr[i6 + i10], list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final String b(Object[] objArr, int i6, int i9, g gVar) {
        StringBuilder sb = new StringBuilder((i9 * 3) + 2);
        sb.append("[");
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            g gVar2 = objArr[i6 + i10];
            if (gVar2 == gVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(gVar2);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        k.e(sb2, "toString(...)");
        return sb2;
    }

    public static final I c(Context context, Class cls, String str) {
        if (l.N(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        } else if (!str.equals(":memory:")) {
            return new I(context, cls, str);
        } else {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj == obj2 || (obj != null && obj.equals(obj2))) {
            return true;
        }
        return false;
    }

    public static final b e(V7.l lVar, V7.l lVar2) {
        k.g(lVar, "selector");
        return new b(lVar, lVar2);
    }

    public static Date f() {
        return Calendar.getInstance(a.f19493a).getTime();
    }

    public static Date g(long j) {
        Calendar instance = Calendar.getInstance(a.f19493a);
        instance.setTimeInMillis(j);
        return instance.getTime();
    }

    public static Date h(String str) {
        try {
            return a.c(str, new ParsePosition(0));
        } catch (ParseException unused) {
            throw new IllegalArgumentException(c.j("timestamp is not ISO format ", str));
        }
    }

    public static Date i(String str) {
        try {
            return g(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(c.j("timestamp is not millis format ", str));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002f, code lost:
        if (r8.intValue() != 0) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final H7.g k(android.content.Context r12, L5.f r13, java.util.List r14, int r15) {
        /*
            java.lang.String r0 = "3"
            java.lang.String r1 = "listKuesioner"
            kotlin.jvm.internal.k.f(r14, r1)
            r1 = 0
            org.joda.time.DateTime r2 = new org.joda.time.DateTime     // Catch:{ Exception -> 0x005d }
            r2.<init>()     // Catch:{ Exception -> 0x005d }
            java.lang.String r3 = "yyyy-MM-dd HH:mm:ss"
            java.lang.String r2 = r2.g(r3)     // Catch:{ Exception -> 0x005d }
            kotlin.jvm.internal.k.c(r2)     // Catch:{ Exception -> 0x005d }
            b7.a r12 = V3.b.p(r12, r2, r13)     // Catch:{ Exception -> 0x005d }
            java.lang.String r2 = r12.f8901b
            java.lang.String r3 = "Collection contains no element matching the predicate."
            r4 = 4636737291354636288(0x4059000000000000, double:100.0)
            r6 = 0
            if (r13 == 0) goto L_0x01de
            java.lang.Integer r8 = r13.f3741G     // Catch:{ Exception -> 0x005d }
            java.lang.String r9 = "toLowerCase(...)"
            if (r8 != 0) goto L_0x002b
            goto L_0x0031
        L_0x002b:
            int r8 = r8.intValue()     // Catch:{ Exception -> 0x005d }
            if (r8 == 0) goto L_0x0092
        L_0x0031:
            java.lang.Integer r13 = r13.f3740F     // Catch:{ Exception -> 0x005d }
            if (r13 != 0) goto L_0x0036
            goto L_0x0092
        L_0x0036:
            int r13 = r13.intValue()     // Catch:{ Exception -> 0x005d }
            r8 = 1
            if (r13 == r8) goto L_0x003e
            goto L_0x0092
        L_0x003e:
            java.util.Iterator r12 = r14.iterator()     // Catch:{ Exception -> 0x005d }
        L_0x0042:
            boolean r13 = r12.hasNext()     // Catch:{ Exception -> 0x005d }
            if (r13 == 0) goto L_0x008c
            java.lang.Object r13 = r12.next()     // Catch:{ Exception -> 0x005d }
            r14 = r13
            L5.g r14 = (L5.g) r14     // Catch:{ Exception -> 0x005d }
            java.lang.String r0 = r14.f3773h     // Catch:{ Exception -> 0x005d }
            if (r0 == 0) goto L_0x0060
            java.util.Locale r2 = java.util.Locale.ROOT     // Catch:{ Exception -> 0x005d }
            java.lang.String r0 = r0.toLowerCase(r2)     // Catch:{ Exception -> 0x005d }
            kotlin.jvm.internal.k.e(r0, r9)     // Catch:{ Exception -> 0x005d }
            goto L_0x0061
        L_0x005d:
            r12 = move-exception
            goto L_0x0218
        L_0x0060:
            r0 = r1
        L_0x0061:
            java.lang.String r2 = "null"
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)     // Catch:{ Exception -> 0x005d }
            if (r0 == 0) goto L_0x0042
            java.lang.Integer r0 = r14.j     // Catch:{ Exception -> 0x005d }
            if (r0 != 0) goto L_0x006e
            goto L_0x0042
        L_0x006e:
            int r0 = r0.intValue()     // Catch:{ Exception -> 0x005d }
            if (r0 != r15) goto L_0x0042
            java.lang.String r14 = r14.f3771f     // Catch:{ Exception -> 0x005d }
            if (r14 == 0) goto L_0x007d
            double r10 = java.lang.Double.parseDouble(r14)     // Catch:{ Exception -> 0x005d }
            goto L_0x007e
        L_0x007d:
            r10 = r6
        L_0x007e:
            int r14 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r14 >= 0) goto L_0x0042
            L5.g r13 = (L5.g) r13     // Catch:{ Exception -> 0x005d }
            H7.g r12 = new H7.g     // Catch:{ Exception -> 0x005d }
            java.lang.Boolean r14 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x005d }
            r12.<init>(r14, r13)     // Catch:{ Exception -> 0x005d }
            return r12
        L_0x008c:
            java.util.NoSuchElementException r12 = new java.util.NoSuchElementException     // Catch:{ Exception -> 0x005d }
            r12.<init>(r3)     // Catch:{ Exception -> 0x005d }
            throw r12     // Catch:{ Exception -> 0x005d }
        L_0x0092:
            java.util.Iterator r13 = r14.iterator()     // Catch:{ Exception -> 0x005d }
        L_0x0096:
            boolean r14 = r13.hasNext()     // Catch:{ Exception -> 0x005d }
            if (r14 == 0) goto L_0x01d8
            java.lang.Object r14 = r13.next()     // Catch:{ Exception -> 0x005d }
            r8 = r14
            L5.g r8 = (L5.g) r8     // Catch:{ Exception -> 0x005d }
            java.lang.String r10 = "1"
            boolean r10 = kotlin.jvm.internal.k.a(r2, r10)     // Catch:{ Exception -> 0x005d }
            if (r10 != 0) goto L_0x019d
            java.lang.String r10 = "2"
            boolean r10 = kotlin.jvm.internal.k.a(r2, r10)     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x00b5
            goto L_0x019d
        L_0x00b5:
            boolean r10 = kotlin.jvm.internal.k.a(r2, r0)     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0127
            java.lang.String r10 = r12.f8903d     // Catch:{ Exception -> 0x005d }
            boolean r10 = kotlin.jvm.internal.k.a(r10, r0)     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x00f5
            java.lang.String r10 = r8.f3773h     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x00d1
            java.util.Locale r11 = java.util.Locale.ROOT     // Catch:{ Exception -> 0x005d }
            java.lang.String r10 = r10.toLowerCase(r11)     // Catch:{ Exception -> 0x005d }
            kotlin.jvm.internal.k.e(r10, r9)     // Catch:{ Exception -> 0x005d }
            goto L_0x00d2
        L_0x00d1:
            r10 = r1
        L_0x00d2:
            java.lang.String r11 = "awal_istirahat"
            boolean r10 = kotlin.jvm.internal.k.a(r10, r11)     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0096
            java.lang.Integer r10 = r8.j     // Catch:{ Exception -> 0x005d }
            if (r10 != 0) goto L_0x00df
            goto L_0x0096
        L_0x00df:
            int r10 = r10.intValue()     // Catch:{ Exception -> 0x005d }
            if (r10 != r15) goto L_0x0096
            java.lang.String r8 = r8.f3771f     // Catch:{ Exception -> 0x005d }
            if (r8 == 0) goto L_0x00ee
            double r10 = java.lang.Double.parseDouble(r8)     // Catch:{ Exception -> 0x005d }
            goto L_0x00ef
        L_0x00ee:
            r10 = r6
        L_0x00ef:
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x0096
            goto L_0x01ce
        L_0x00f5:
            java.lang.String r10 = r8.f3773h     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0103
            java.util.Locale r11 = java.util.Locale.ROOT     // Catch:{ Exception -> 0x005d }
            java.lang.String r10 = r10.toLowerCase(r11)     // Catch:{ Exception -> 0x005d }
            kotlin.jvm.internal.k.e(r10, r9)     // Catch:{ Exception -> 0x005d }
            goto L_0x0104
        L_0x0103:
            r10 = r1
        L_0x0104:
            java.lang.String r11 = "akhir_istirahat"
            boolean r10 = kotlin.jvm.internal.k.a(r10, r11)     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0096
            java.lang.Integer r10 = r8.j     // Catch:{ Exception -> 0x005d }
            if (r10 != 0) goto L_0x0111
            goto L_0x0096
        L_0x0111:
            int r10 = r10.intValue()     // Catch:{ Exception -> 0x005d }
            if (r10 != r15) goto L_0x0096
            java.lang.String r8 = r8.f3771f     // Catch:{ Exception -> 0x005d }
            if (r8 == 0) goto L_0x0120
            double r10 = java.lang.Double.parseDouble(r8)     // Catch:{ Exception -> 0x005d }
            goto L_0x0121
        L_0x0120:
            r10 = r6
        L_0x0121:
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x0096
            goto L_0x01ce
        L_0x0127:
            java.lang.String r10 = "4"
            boolean r10 = kotlin.jvm.internal.k.a(r2, r10)     // Catch:{ Exception -> 0x005d }
            if (r10 != 0) goto L_0x016b
            java.lang.String r10 = "5"
            boolean r10 = kotlin.jvm.internal.k.a(r2, r10)     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0138
            goto L_0x016b
        L_0x0138:
            java.lang.String r10 = r8.f3773h     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0146
            java.util.Locale r11 = java.util.Locale.ROOT     // Catch:{ Exception -> 0x005d }
            java.lang.String r10 = r10.toLowerCase(r11)     // Catch:{ Exception -> 0x005d }
            kotlin.jvm.internal.k.e(r10, r9)     // Catch:{ Exception -> 0x005d }
            goto L_0x0147
        L_0x0146:
            r10 = r1
        L_0x0147:
            java.lang.String r11 = ""
            boolean r10 = kotlin.jvm.internal.k.a(r10, r11)     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0096
            java.lang.Integer r10 = r8.j     // Catch:{ Exception -> 0x005d }
            if (r10 != 0) goto L_0x0155
            goto L_0x0096
        L_0x0155:
            int r10 = r10.intValue()     // Catch:{ Exception -> 0x005d }
            if (r10 != r15) goto L_0x0096
            java.lang.String r8 = r8.f3771f     // Catch:{ Exception -> 0x005d }
            if (r8 == 0) goto L_0x0164
            double r10 = java.lang.Double.parseDouble(r8)     // Catch:{ Exception -> 0x005d }
            goto L_0x0165
        L_0x0164:
            r10 = r6
        L_0x0165:
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x0096
            goto L_0x01ce
        L_0x016b:
            java.lang.String r10 = r8.f3773h     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0179
            java.util.Locale r11 = java.util.Locale.ROOT     // Catch:{ Exception -> 0x005d }
            java.lang.String r10 = r10.toLowerCase(r11)     // Catch:{ Exception -> 0x005d }
            kotlin.jvm.internal.k.e(r10, r9)     // Catch:{ Exception -> 0x005d }
            goto L_0x017a
        L_0x0179:
            r10 = r1
        L_0x017a:
            java.lang.String r11 = "pulang"
            boolean r10 = kotlin.jvm.internal.k.a(r10, r11)     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0096
            java.lang.Integer r10 = r8.j     // Catch:{ Exception -> 0x005d }
            if (r10 != 0) goto L_0x0188
            goto L_0x0096
        L_0x0188:
            int r10 = r10.intValue()     // Catch:{ Exception -> 0x005d }
            if (r10 != r15) goto L_0x0096
            java.lang.String r8 = r8.f3771f     // Catch:{ Exception -> 0x005d }
            if (r8 == 0) goto L_0x0197
            double r10 = java.lang.Double.parseDouble(r8)     // Catch:{ Exception -> 0x005d }
            goto L_0x0198
        L_0x0197:
            r10 = r6
        L_0x0198:
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x0096
            goto L_0x01ce
        L_0x019d:
            java.lang.String r10 = r8.f3773h     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x01ab
            java.util.Locale r11 = java.util.Locale.ROOT     // Catch:{ Exception -> 0x005d }
            java.lang.String r10 = r10.toLowerCase(r11)     // Catch:{ Exception -> 0x005d }
            kotlin.jvm.internal.k.e(r10, r9)     // Catch:{ Exception -> 0x005d }
            goto L_0x01ac
        L_0x01ab:
            r10 = r1
        L_0x01ac:
            java.lang.String r11 = "datang"
            boolean r10 = kotlin.jvm.internal.k.a(r10, r11)     // Catch:{ Exception -> 0x005d }
            if (r10 == 0) goto L_0x0096
            java.lang.Integer r10 = r8.j     // Catch:{ Exception -> 0x005d }
            if (r10 != 0) goto L_0x01ba
            goto L_0x0096
        L_0x01ba:
            int r10 = r10.intValue()     // Catch:{ Exception -> 0x005d }
            if (r10 != r15) goto L_0x0096
            java.lang.String r8 = r8.f3771f     // Catch:{ Exception -> 0x005d }
            if (r8 == 0) goto L_0x01c9
            double r10 = java.lang.Double.parseDouble(r8)     // Catch:{ Exception -> 0x005d }
            goto L_0x01ca
        L_0x01c9:
            r10 = r6
        L_0x01ca:
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x0096
        L_0x01ce:
            L5.g r14 = (L5.g) r14     // Catch:{ Exception -> 0x005d }
            H7.g r12 = new H7.g     // Catch:{ Exception -> 0x005d }
            java.lang.Boolean r13 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x005d }
            r12.<init>(r13, r14)     // Catch:{ Exception -> 0x005d }
            return r12
        L_0x01d8:
            java.util.NoSuchElementException r12 = new java.util.NoSuchElementException     // Catch:{ Exception -> 0x005d }
            r12.<init>(r3)     // Catch:{ Exception -> 0x005d }
            throw r12     // Catch:{ Exception -> 0x005d }
        L_0x01de:
            java.util.Iterator r12 = r14.iterator()     // Catch:{ Exception -> 0x005d }
        L_0x01e2:
            boolean r13 = r12.hasNext()     // Catch:{ Exception -> 0x005d }
            if (r13 == 0) goto L_0x0212
            java.lang.Object r13 = r12.next()     // Catch:{ Exception -> 0x005d }
            r14 = r13
            L5.g r14 = (L5.g) r14     // Catch:{ Exception -> 0x005d }
            java.lang.Integer r0 = r14.j     // Catch:{ Exception -> 0x005d }
            if (r0 != 0) goto L_0x01f4
            goto L_0x01e2
        L_0x01f4:
            int r0 = r0.intValue()     // Catch:{ Exception -> 0x005d }
            if (r0 != r15) goto L_0x01e2
            java.lang.String r14 = r14.f3771f     // Catch:{ Exception -> 0x005d }
            if (r14 == 0) goto L_0x0203
            double r8 = java.lang.Double.parseDouble(r14)     // Catch:{ Exception -> 0x005d }
            goto L_0x0204
        L_0x0203:
            r8 = r6
        L_0x0204:
            int r14 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r14 >= 0) goto L_0x01e2
            L5.g r13 = (L5.g) r13     // Catch:{ Exception -> 0x005d }
            H7.g r12 = new H7.g     // Catch:{ Exception -> 0x005d }
            java.lang.Boolean r14 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x005d }
            r12.<init>(r14, r13)     // Catch:{ Exception -> 0x005d }
            return r12
        L_0x0212:
            java.util.NoSuchElementException r12 = new java.util.NoSuchElementException     // Catch:{ Exception -> 0x005d }
            r12.<init>(r3)     // Catch:{ Exception -> 0x005d }
            throw r12     // Catch:{ Exception -> 0x005d }
        L_0x0218:
            r12.printStackTrace()
            H7.g r12 = new H7.g
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r12.<init>(r13, r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.u0.k(android.content.Context, L5.f, java.util.List, int):H7.g");
    }

    public static String l(Date date) {
        int i6;
        TimeZone timeZone = a.f19493a;
        Locale locale = Locale.US;
        TimeZone timeZone2 = a.f19493a;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone2, locale);
        gregorianCalendar.setTime(date);
        if (timeZone2.getRawOffset() == 0) {
            i6 = 1;
        } else {
            i6 = 6;
        }
        StringBuilder sb = new StringBuilder(23 + i6);
        a.b(sb, gregorianCalendar.get(1), 4);
        char c9 = '-';
        sb.append('-');
        a.b(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        a.b(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        a.b(sb, gregorianCalendar.get(11), 2);
        sb.append(':');
        a.b(sb, gregorianCalendar.get(12), 2);
        sb.append(':');
        a.b(sb, gregorianCalendar.get(13), 2);
        sb.append('.');
        a.b(sb, gregorianCalendar.get(14), 3);
        int offset = timeZone2.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i9 = offset / 60000;
            int abs = Math.abs(i9 / 60);
            int abs2 = Math.abs(i9 % 60);
            if (offset >= 0) {
                c9 = '+';
            }
            sb.append(c9);
            a.b(sb, abs, 2);
            sb.append(':');
            a.b(sb, abs2, 2);
        } else {
            sb.append('Z');
        }
        return sb.toString();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: java.io.InputStream} */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x008f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0092, code lost:
        r0.printStackTrace();
        r0 = false;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0079 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean n() {
        /*
            java.lang.String r0 = "su"
            java.lang.String r1 = android.os.Build.TAGS
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0012
            java.lang.String r4 = "test-keys"
            boolean r1 = d8.l.D(r1, r4, r2)
            if (r1 == 0) goto L_0x0012
            goto L_0x00e3
        L_0x0012:
            java.lang.String r13 = "/system/bin/failsafe/su"
            java.lang.String r14 = "/system/usr/we-need-root/"
            java.lang.String r4 = "/system/app/Superuser.apk"
            java.lang.String r5 = "/sbin/su"
            java.lang.String r6 = "/su/bin/su"
            java.lang.String r7 = "/data/local/xbin/su"
            java.lang.String r8 = "/data/local/bin/su"
            java.lang.String r9 = "/data/local/su"
            java.lang.String r10 = "/system/bin/su"
            java.lang.String r11 = "/system/xbin/su"
            java.lang.String r12 = "/system/sd/xbin/su"
            java.lang.String[] r1 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            r4 = 0
        L_0x002d:
            r5 = 11
            if (r4 >= r5) goto L_0x0043
            r5 = r1[r4]
            java.io.File r6 = new java.io.File
            r6.<init>(r5)
            boolean r5 = r6.exists()
            if (r5 == 0) goto L_0x0040
            goto L_0x00e3
        L_0x0040:
            int r4 = r4 + 1
            goto L_0x002d
        L_0x0043:
            r1 = 0
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()     // Catch:{ all -> 0x006f }
            java.lang.String r5 = "/system/xbin/which"
            java.lang.String[] r5 = new java.lang.String[]{r5, r0}     // Catch:{ all -> 0x006f }
            java.lang.Process r4 = r4.exec(r5)     // Catch:{ all -> 0x006f }
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch:{ all -> 0x006d }
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch:{ all -> 0x006d }
            java.io.InputStream r7 = r4.getInputStream()     // Catch:{ all -> 0x006d }
            r6.<init>(r7)     // Catch:{ all -> 0x006d }
            r5.<init>(r6)     // Catch:{ all -> 0x006d }
            java.lang.String r5 = r5.readLine()     // Catch:{ all -> 0x006d }
            if (r5 == 0) goto L_0x0068
            r5 = 1
            goto L_0x0069
        L_0x0068:
            r5 = 0
        L_0x0069:
            r4.destroy()
            goto L_0x0077
        L_0x006d:
            goto L_0x0071
        L_0x006f:
            r4 = r1
        L_0x0071:
            if (r4 == 0) goto L_0x0076
            r4.destroy()
        L_0x0076:
            r5 = 0
        L_0x0077:
            if (r5 != 0) goto L_0x00e3
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x008f, all -> 0x008d }
            java.lang.Process r0 = r4.exec(r0)     // Catch:{ Exception -> 0x008f, all -> 0x008d }
            if (r0 == 0) goto L_0x008b
            r0.destroy()     // Catch:{ Exception -> 0x0087 }
            goto L_0x008b
        L_0x0087:
            r0 = move-exception
            r0.printStackTrace()
        L_0x008b:
            r0 = 1
            goto L_0x0096
        L_0x008d:
            r0 = move-exception
            goto L_0x0091
        L_0x008f:
            r0 = move-exception
            goto L_0x0092
        L_0x0091:
            throw r0
        L_0x0092:
            r0.printStackTrace()
            r0 = 0
        L_0x0096:
            if (r0 != 0) goto L_0x00e3
            c7.d r0 = c7.d.f9178b
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x00db }
            java.lang.String[] r0 = r0.f9180a     // Catch:{ Exception -> 0x00db }
            java.lang.Process r0 = r5.exec(r0)     // Catch:{ Exception -> 0x00db }
            java.io.BufferedWriter r5 = new java.io.BufferedWriter
            java.io.OutputStreamWriter r6 = new java.io.OutputStreamWriter
            if (r0 == 0) goto L_0x00b4
            java.io.OutputStream r7 = r0.getOutputStream()
            goto L_0x00b5
        L_0x00b4:
            r7 = r1
        L_0x00b5:
            r6.<init>(r7)
            r5.<init>(r6)
            java.io.BufferedReader r5 = new java.io.BufferedReader
            java.io.InputStreamReader r6 = new java.io.InputStreamReader
            if (r0 == 0) goto L_0x00c5
            java.io.InputStream r1 = r0.getInputStream()
        L_0x00c5:
            r6.<init>(r1)
            r5.<init>(r6)
        L_0x00cb:
            java.lang.String r0 = r5.readLine()     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x00d9
            r4.add(r0)     // Catch:{ Exception -> 0x00d5 }
            goto L_0x00cb
        L_0x00d5:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00d9:
            r1 = r4
            goto L_0x00dc
        L_0x00db:
        L_0x00dc:
            if (r1 == 0) goto L_0x00e0
            r0 = 1
            goto L_0x00e1
        L_0x00e0:
            r0 = 0
        L_0x00e1:
            if (r0 == 0) goto L_0x00e4
        L_0x00e3:
            r2 = 1
        L_0x00e4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.u0.n():boolean");
    }

    public static boolean p(String str) {
        if ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static String q(String str, Object... objArr) {
        int indexOf;
        String str2;
        String str3;
        int i6 = 0;
        for (int i9 = 0; i9 < objArr.length; i9++) {
            Object obj = objArr[i9];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e9) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + name.length() + 1);
                    sb.append(name);
                    sb.append('@');
                    sb.append(hexString);
                    String sb2 = sb.toString();
                    Logger logger = Logger.getLogger("com.google.common.base.Strings");
                    Level level = Level.WARNING;
                    String valueOf = String.valueOf(sb2);
                    if (valueOf.length() != 0) {
                        str3 = "Exception during lenientFormat for ".concat(valueOf);
                    } else {
                        str3 = new String("Exception during lenientFormat for ");
                    }
                    logger.log(level, str3, e9);
                    String name2 = e9.getClass().getName();
                    StringBuilder sb3 = new StringBuilder(name2.length() + String.valueOf(sb2).length() + 9);
                    sb3.append("<");
                    sb3.append(sb2);
                    sb3.append(" threw ");
                    sb3.append(name2);
                    sb3.append(">");
                    str2 = sb3.toString();
                }
            }
            objArr[i9] = str2;
        }
        StringBuilder sb4 = new StringBuilder((objArr.length * 16) + str.length());
        int i10 = 0;
        while (i6 < objArr.length && (indexOf = str.indexOf("%s", i10)) != -1) {
            sb4.append(str, i10, indexOf);
            sb4.append(objArr[i6]);
            int i11 = i6 + 1;
            i10 = indexOf + 2;
            i6 = i11;
        }
        sb4.append(str, i10, str.length());
        if (i6 < objArr.length) {
            sb4.append(" [");
            sb4.append(objArr[i6]);
            for (int i12 = i6 + 1; i12 < objArr.length; i12++) {
                sb4.append(", ");
                sb4.append(objArr[i12]);
            }
            sb4.append(']');
        }
        return sb4.toString();
    }

    public static C1782a s(e eVar, h hVar) {
        return new C1782a(0, p.a(eVar, hVar, 1.0f, C1904f.f24607b, false));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [I.y, v1.b] */
    public static C1783b t(d dVar, h hVar, boolean z9) {
        float f9;
        if (z9) {
            f9 = m.c();
        } else {
            f9 = 1.0f;
        }
        return new y((List) p.a(dVar, hVar, f9, C1904f.f24608c, false));
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [z1.D, java.lang.Object, Q2.h] */
    public static C1782a u(e eVar, h hVar, int i6) {
        ? obj = new Object();
        obj.f4766a = i6;
        ArrayList a3 = p.a(eVar, hVar, 1.0f, obj, false);
        for (int i9 = 0; i9 < a3.size(); i9++) {
            C1.a aVar = (C1.a) a3.get(i9);
            C1811c cVar = (C1811c) aVar.f515b;
            C1811c cVar2 = (C1811c) aVar.f516c;
            if (!(cVar == null || cVar2 == null)) {
                float[] fArr = cVar.f23809a;
                int length = fArr.length;
                float[] fArr2 = cVar2.f23809a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f9 = Float.NaN;
                    int i10 = 0;
                    for (int i11 = 0; i11 < length2; i11++) {
                        float f10 = fArr3[i11];
                        if (f10 != f9) {
                            fArr3[i10] = f10;
                            i10++;
                            f9 = fArr3[i11];
                        }
                    }
                    float[] copyOfRange = Arrays.copyOfRange(fArr3, 0, i10);
                    aVar = new C1.a(cVar.b(copyOfRange), cVar2.b(copyOfRange));
                }
            }
            a3.set(i9, aVar);
        }
        return new C1782a(1, a3);
    }

    public static C1782a v(d dVar, h hVar) {
        return new C1782a(2, p.a(dVar, hVar, 1.0f, C1904f.f24609d, false));
    }

    public static C1782a w(e eVar, h hVar) {
        return new C1782a(3, p.a(eVar, hVar, m.c(), C1904f.f24611f, true));
    }

    public static final void x(HashMap hashMap, V7.l lVar) {
        int i6;
        k.f(hashMap, "map");
        HashMap hashMap2 = new HashMap(999);
        loop0:
        while (true) {
            i6 = 0;
            for (Object next : hashMap.keySet()) {
                k.e(next, "next(...)");
                hashMap2.put(next, hashMap.get(next));
                i6++;
                if (i6 == 999) {
                    lVar.invoke(hashMap2);
                    hashMap2.clear();
                }
            }
            break loop0;
        }
        if (i6 > 0) {
            lVar.invoke(hashMap2);
        }
    }

    public static void y(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static final void z(Object[] objArr, int i6, int i9) {
        k.f(objArr, "<this>");
        while (i6 < i9) {
            objArr[i6] = null;
            i6++;
        }
    }

    public abstract void A(boolean z9);

    public abstract void D(boolean z9);

    public abstract TransformationMethod E(TransformationMethod transformationMethod);

    public abstract InputFilter[] j(InputFilter[] inputFilterArr);

    public boolean m() {
        return false;
    }

    public abstract boolean o();

    public abstract void r(C0855b bVar);

    public void B(boolean z9) {
    }

    public void C(boolean z9) {
    }
}
