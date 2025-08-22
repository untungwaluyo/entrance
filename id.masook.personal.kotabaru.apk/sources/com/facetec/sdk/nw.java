package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

public final class nw {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f12082a = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: b  reason: collision with root package name */
    private static final Pattern f12083b = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: e  reason: collision with root package name */
    private static final Pattern f12084e = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: i  reason: collision with root package name */
    private static final Pattern f12085i = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: l  reason: collision with root package name */
    private static char f12086l;

    /* renamed from: o  reason: collision with root package name */
    private static char f12087o;

    /* renamed from: p  reason: collision with root package name */
    private static char f12088p;

    /* renamed from: s  reason: collision with root package name */
    private static char f12089s;

    /* renamed from: c  reason: collision with root package name */
    public final String f12090c;

    /* renamed from: d  reason: collision with root package name */
    public final String f12091d;

    /* renamed from: f  reason: collision with root package name */
    private final String f12092f;

    /* renamed from: g  reason: collision with root package name */
    private final String f12093g;

    /* renamed from: h  reason: collision with root package name */
    private final long f12094h;
    private final boolean j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f12095k;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f12096m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f12097n;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r6, byte r7, short r8) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 117
            int r8 = r8 * 4
            int r8 = 4 - r8
            byte[] r0 = $$a
            int r7 = r7 * 3
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r3 = r7
            r6 = r8
            r5 = 0
            goto L_0x0027
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L_0x0025
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0025:
            byte r3 = r0[r8]
        L_0x0027:
            int r3 = -r3
            int r8 = r8 + 1
            int r6 = r6 + r3
            r3 = r5
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nw.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        d();
    }

    private nw(String str, String str2, long j5, String str3, String str4, boolean z9, boolean z10, boolean z11, boolean z12) {
        this.f12091d = str;
        this.f12090c = str2;
        this.f12094h = j5;
        this.f12093g = str3;
        this.f12092f = str4;
        this.j = z9;
        this.f12095k = z10;
        this.f12097n = z11;
        this.f12096m = z12;
    }

    private static int a(String str, int i6, int i9, boolean z9) {
        boolean z10;
        while (i6 < i9) {
            char charAt = str.charAt(i6);
            if ((charAt >= ' ' || charAt == 9) && charAt < 127 && ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != ':')))) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10 == (!z9)) {
                return i6;
            }
            i6++;
        }
        return i9;
    }

    private static long c(String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 0) {
                return Long.MIN_VALUE;
            }
            return parseLong;
        } catch (NumberFormatException e9) {
            if (!str.matches("-?\\d+")) {
                throw e9;
            } else if (str.startsWith("-")) {
                return Long.MIN_VALUE;
            } else {
                return Long.MAX_VALUE;
            }
        }
    }

    public static List<nw> d(oc ocVar, od odVar) {
        List list;
        int a3 = odVar.a();
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < a3; i6++) {
            if ("Set-Cookie".equalsIgnoreCase(odVar.d(i6))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(odVar.c(i6));
            }
        }
        if (arrayList != null) {
            list = Collections.unmodifiableList(arrayList);
        } else {
            list = Collections.emptyList();
        }
        int size = list.size();
        ArrayList arrayList2 = null;
        int i9 = 0;
        while (i9 < size) {
            String str = (String) list.get(i9);
            try {
                Object[] objArr = new Object[1];
                q("練깋묋눫犿瘟記簄怹䙡林銹쫾켑", 15 - TextUtils.lastIndexOf("", '0'), objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                q("ᆙꯜ즞␽?ᗉݵ㘨軱ꖅ㺡趠캀횧", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 17, objArr2);
                nw e9 = e(((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue(), ocVar, str);
                if (e9 != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(e9);
                }
                i9++;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (arrayList2 != null) {
            return Collections.unmodifiableList(arrayList2);
        }
        return Collections.emptyList();
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x026f  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x0271  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02fb A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x030a  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x030c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.facetec.sdk.nw e(long r29, com.facetec.sdk.oc r31, java.lang.String r32) {
        /*
            r0 = r32
            java.lang.String r1 = "."
            int r2 = r32.length()
            r3 = 0
            r4 = 59
            int r5 = com.facetec.sdk.or.d(r0, r3, r2, r4)
            r6 = 61
            int r7 = com.facetec.sdk.or.d(r0, r3, r5, r6)
            r8 = 0
            if (r7 != r5) goto L_0x0019
            return r8
        L_0x0019:
            java.lang.String r10 = com.facetec.sdk.or.a(r0, r3, r7)
            boolean r9 = r10.isEmpty()
            if (r9 != 0) goto L_0x002a
            int r9 = com.facetec.sdk.or.a((java.lang.String) r10)
            r11 = -1
            if (r9 == r11) goto L_0x002d
        L_0x002a:
            r0 = r8
            goto L_0x0327
        L_0x002d:
            r9 = 1
            int r7 = r7 + r9
            java.lang.String r7 = com.facetec.sdk.or.a(r0, r7, r5)
            int r12 = com.facetec.sdk.or.a((java.lang.String) r7)
            if (r12 == r11) goto L_0x003a
            return r8
        L_0x003a:
            int r5 = r5 + r9
            r22 = r8
            r16 = 0
            r17 = 0
            r18 = 1
            r19 = 0
            r20 = -1
            r23 = 253402300799999(0xe677d21fdbff, double:1.251973714024093E-309)
        L_0x004c:
            if (r5 >= r2) goto L_0x022b
            int r14 = com.facetec.sdk.or.d(r0, r5, r2, r4)
            int r15 = com.facetec.sdk.or.d(r0, r5, r14, r6)
            java.lang.String r5 = com.facetec.sdk.or.a(r0, r5, r15)
            if (r15 >= r14) goto L_0x0063
            int r15 = r15 + 1
            java.lang.String r15 = com.facetec.sdk.or.a(r0, r15, r14)
            goto L_0x0065
        L_0x0063:
            java.lang.String r15 = ""
        L_0x0065:
            java.lang.String r6 = "expires"
            boolean r6 = r5.equalsIgnoreCase(r6)
            if (r6 == 0) goto L_0x01bf
            int r5 = r15.length()     // Catch:{ IllegalArgumentException -> 0x00bb }
            int r6 = a(r15, r3, r5, r3)     // Catch:{ IllegalArgumentException -> 0x00bb }
            java.util.regex.Pattern r12 = f12085i     // Catch:{ IllegalArgumentException -> 0x00bb }
            java.util.regex.Matcher r12 = r12.matcher(r15)     // Catch:{ IllegalArgumentException -> 0x00bb }
            r3 = -1
            r4 = -1
            r13 = -1
            r25 = -1
            r26 = -1
            r27 = -1
        L_0x0084:
            if (r6 >= r5) goto L_0x0127
            int r11 = r6 + 1
            int r11 = a(r15, r11, r5, r9)     // Catch:{ IllegalArgumentException -> 0x00bb }
            r12.region(r6, r11)     // Catch:{ IllegalArgumentException -> 0x00bb }
            r6 = -1
            if (r4 != r6) goto L_0x00c0
            java.util.regex.Pattern r6 = f12085i     // Catch:{ IllegalArgumentException -> 0x00bb }
            java.util.regex.Matcher r6 = r12.usePattern(r6)     // Catch:{ IllegalArgumentException -> 0x00bb }
            boolean r6 = r6.matches()     // Catch:{ IllegalArgumentException -> 0x00bb }
            if (r6 == 0) goto L_0x00c0
            java.lang.String r4 = r12.group(r9)     // Catch:{ IllegalArgumentException -> 0x00bb }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ IllegalArgumentException -> 0x00bb }
            r6 = 2
            java.lang.String r6 = r12.group(r6)     // Catch:{ IllegalArgumentException -> 0x00bb }
            int r26 = java.lang.Integer.parseInt(r6)     // Catch:{ IllegalArgumentException -> 0x00bb }
            r6 = 3
            java.lang.String r6 = r12.group(r6)     // Catch:{ IllegalArgumentException -> 0x00bb }
            int r27 = java.lang.Integer.parseInt(r6)     // Catch:{ IllegalArgumentException -> 0x00bb }
            r6 = r25
            goto L_0x0118
        L_0x00bb:
            r0 = -1
            r9 = 59
            goto L_0x021e
        L_0x00c0:
            r6 = r25
            r9 = -1
            if (r6 != r9) goto L_0x00dc
            java.util.regex.Pattern r9 = f12083b     // Catch:{ IllegalArgumentException -> 0x00bb }
            java.util.regex.Matcher r9 = r12.usePattern(r9)     // Catch:{ IllegalArgumentException -> 0x00bb }
            boolean r9 = r9.matches()     // Catch:{ IllegalArgumentException -> 0x00bb }
            if (r9 == 0) goto L_0x00db
            r9 = 1
            java.lang.String r6 = r12.group(r9)     // Catch:{ IllegalArgumentException -> 0x00bb }
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ IllegalArgumentException -> 0x00bb }
            goto L_0x0118
        L_0x00db:
            r9 = -1
        L_0x00dc:
            if (r3 != r9) goto L_0x0100
            java.util.regex.Pattern r9 = f12082a     // Catch:{ IllegalArgumentException -> 0x00bb }
            java.util.regex.Matcher r28 = r12.usePattern(r9)     // Catch:{ IllegalArgumentException -> 0x00bb }
            boolean r28 = r28.matches()     // Catch:{ IllegalArgumentException -> 0x00bb }
            if (r28 == 0) goto L_0x0100
            r0 = 1
            java.lang.String r3 = r12.group(r0)     // Catch:{ IllegalArgumentException -> 0x00bb }
            java.util.Locale r0 = java.util.Locale.US     // Catch:{ IllegalArgumentException -> 0x00bb }
            java.lang.String r0 = r3.toLowerCase(r0)     // Catch:{ IllegalArgumentException -> 0x00bb }
            java.lang.String r3 = r9.pattern()     // Catch:{ IllegalArgumentException -> 0x00bb }
            int r0 = r3.indexOf(r0)     // Catch:{ IllegalArgumentException -> 0x00bb }
            int r3 = r0 / 4
            goto L_0x0118
        L_0x0100:
            r0 = -1
            if (r13 != r0) goto L_0x0118
            java.util.regex.Pattern r0 = f12084e     // Catch:{ IllegalArgumentException -> 0x00bb }
            java.util.regex.Matcher r0 = r12.usePattern(r0)     // Catch:{ IllegalArgumentException -> 0x00bb }
            boolean r0 = r0.matches()     // Catch:{ IllegalArgumentException -> 0x00bb }
            if (r0 == 0) goto L_0x0118
            r0 = 1
            java.lang.String r9 = r12.group(r0)     // Catch:{ IllegalArgumentException -> 0x00bb }
            int r13 = java.lang.Integer.parseInt(r9)     // Catch:{ IllegalArgumentException -> 0x00bb }
        L_0x0118:
            int r11 = r11 + 1
            r0 = 0
            int r9 = a(r15, r11, r5, r0)     // Catch:{ IllegalArgumentException -> 0x00bb }
            r0 = r32
            r25 = r6
            r6 = r9
            r9 = 1
            goto L_0x0084
        L_0x0127:
            r6 = r25
            r0 = 70
            if (r13 < r0) goto L_0x0133
            r0 = 99
            if (r13 > r0) goto L_0x0133
            int r13 = r13 + 1900
        L_0x0133:
            if (r13 < 0) goto L_0x013b
            r0 = 69
            if (r13 > r0) goto L_0x013b
            int r13 = r13 + 2000
        L_0x013b:
            r0 = 1601(0x641, float:2.243E-42)
            if (r13 < r0) goto L_0x01b6
            r0 = -1
            if (r3 == r0) goto L_0x01ae
            if (r6 <= 0) goto L_0x01a6
            r5 = 31
            if (r6 > r5) goto L_0x01a6
            if (r4 < 0) goto L_0x019e
            r5 = 23
            if (r4 > r5) goto L_0x019e
            r11 = r26
            r9 = 59
            if (r11 < 0) goto L_0x0198
            if (r11 > r9) goto L_0x0198
            r5 = r27
            if (r5 < 0) goto L_0x0192
            if (r5 > r9) goto L_0x0192
            java.util.GregorianCalendar r12 = new java.util.GregorianCalendar     // Catch:{ IllegalArgumentException -> 0x021e }
            java.util.TimeZone r15 = com.facetec.sdk.or.f12338b     // Catch:{ IllegalArgumentException -> 0x021e }
            r12.<init>(r15)     // Catch:{ IllegalArgumentException -> 0x021e }
            r15 = 0
            r12.setLenient(r15)     // Catch:{ IllegalArgumentException -> 0x021e }
            r15 = 1
            r12.set(r15, r13)     // Catch:{ IllegalArgumentException -> 0x021e }
            int r3 = r3 + -1
            r13 = 2
            r12.set(r13, r3)     // Catch:{ IllegalArgumentException -> 0x021e }
            r3 = 5
            r12.set(r3, r6)     // Catch:{ IllegalArgumentException -> 0x021e }
            r3 = 11
            r12.set(r3, r4)     // Catch:{ IllegalArgumentException -> 0x021e }
            r3 = 12
            r12.set(r3, r11)     // Catch:{ IllegalArgumentException -> 0x021e }
            r3 = 13
            r12.set(r3, r5)     // Catch:{ IllegalArgumentException -> 0x021e }
            r3 = 14
            r4 = 0
            r12.set(r3, r4)     // Catch:{ IllegalArgumentException -> 0x021e }
            long r23 = r12.getTimeInMillis()     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x018e:
            r19 = 1
            goto L_0x021e
        L_0x0192:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x021e }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x021e }
            throw r3     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x0198:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x021e }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x021e }
            throw r3     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x019e:
            r9 = 59
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x021e }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x021e }
            throw r3     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x01a6:
            r9 = 59
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x021e }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x021e }
            throw r3     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x01ae:
            r9 = 59
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x021e }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x021e }
            throw r3     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x01b6:
            r0 = -1
            r9 = 59
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x021e }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x021e }
            throw r3     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x01bf:
            r0 = -1
            r9 = 59
            java.lang.String r3 = "max-age"
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x01cf
            long r20 = c(r15)     // Catch:{  }
            goto L_0x018e
        L_0x01cf:
            java.lang.String r3 = "domain"
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x01fe
            boolean r3 = r15.endsWith(r1)     // Catch:{ IllegalArgumentException -> 0x021e }
            if (r3 != 0) goto L_0x01f8
            boolean r3 = r15.startsWith(r1)     // Catch:{ IllegalArgumentException -> 0x021e }
            if (r3 == 0) goto L_0x01e8
            r3 = 1
            java.lang.String r15 = r15.substring(r3)     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x01e8:
            java.lang.String r3 = com.facetec.sdk.or.c((java.lang.String) r15)     // Catch:{ IllegalArgumentException -> 0x021e }
            if (r3 == 0) goto L_0x01f2
            r8 = r3
            r18 = 0
            goto L_0x021e
        L_0x01f2:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x021e }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x021e }
            throw r3     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x01f8:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x021e }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x021e }
            throw r3     // Catch:{ IllegalArgumentException -> 0x021e }
        L_0x01fe:
            java.lang.String r3 = "path"
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0209
            r22 = r15
            goto L_0x021e
        L_0x0209:
            java.lang.String r3 = "secure"
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0214
            r16 = 1
            goto L_0x021e
        L_0x0214:
            java.lang.String r3 = "httponly"
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x021e
            r17 = 1
        L_0x021e:
            int r5 = r14 + 1
            r0 = r32
            r3 = 0
            r4 = 59
            r6 = 61
            r9 = 1
            r11 = -1
            goto L_0x004c
        L_0x022b:
            r0 = -9223372036854775808
            int r2 = (r20 > r0 ? 1 : (r20 == r0 ? 0 : -1))
            if (r2 != 0) goto L_0x0233
        L_0x0231:
            r12 = r0
            goto L_0x0267
        L_0x0233:
            r0 = -1
            int r2 = (r20 > r0 ? 1 : (r20 == r0 ? 0 : -1))
            if (r2 == 0) goto L_0x0265
            r0 = 9223372036854775(0x20c49ba5e353f7, double:4.663754807431093E-308)
            int r2 = (r20 > r0 ? 1 : (r20 == r0 ? 0 : -1))
            if (r2 > 0) goto L_0x0247
            r0 = 1000(0x3e8, double:4.94E-321)
            long r20 = r20 * r0
            goto L_0x024c
        L_0x0247:
            r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L_0x024c:
            long r20 = r29 + r20
            int r0 = (r20 > r29 ? 1 : (r20 == r29 ? 0 : -1))
            if (r0 < 0) goto L_0x025f
            r0 = 253402300799999(0xe677d21fdbff, double:1.251973714024093E-309)
            int r2 = (r20 > r0 ? 1 : (r20 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x025c
            goto L_0x0231
        L_0x025c:
            r12 = r20
            goto L_0x0267
        L_0x025f:
            r0 = 253402300799999(0xe677d21fdbff, double:1.251973714024093E-309)
            goto L_0x0231
        L_0x0265:
            r12 = r23
        L_0x0267:
            java.lang.String r0 = r31.i()
            r1 = 46
            if (r8 != 0) goto L_0x0271
            r14 = r0
            goto L_0x0296
        L_0x0271:
            boolean r2 = r0.equals(r8)
            if (r2 == 0) goto L_0x0278
            goto L_0x0295
        L_0x0278:
            boolean r2 = r0.endsWith(r8)
            if (r2 == 0) goto L_0x0326
            int r2 = r0.length()
            int r3 = r8.length()
            int r2 = r2 - r3
            r3 = 1
            int r2 = r2 - r3
            char r2 = r0.charAt(r2)
            if (r2 != r1) goto L_0x0326
            boolean r2 = com.facetec.sdk.or.d(r0)
            if (r2 != 0) goto L_0x0326
        L_0x0295:
            r14 = r8
        L_0x0296:
            int r0 = r0.length()
            int r2 = r14.length()
            if (r0 == r2) goto L_0x02fd
            com.facetec.sdk.qq r0 = com.facetec.sdk.qq.b()
            java.lang.String r2 = java.net.IDN.toUnicode(r14)
            java.lang.String r3 = "\\."
            java.lang.String[] r2 = r2.split(r3)
            java.lang.String[] r0 = r0.d(r2)
            int r4 = r2.length
            int r5 = r0.length
            r6 = 33
            if (r4 != r5) goto L_0x02c3
            r4 = 0
            r5 = r0[r4]
            char r5 = r5.charAt(r4)
            if (r5 == r6) goto L_0x02c4
            r0 = 0
            goto L_0x02f9
        L_0x02c3:
            r4 = 0
        L_0x02c4:
            r5 = r0[r4]
            char r5 = r5.charAt(r4)
            if (r5 != r6) goto L_0x02d0
            int r2 = r2.length
            int r0 = r0.length
        L_0x02ce:
            int r2 = r2 - r0
            goto L_0x02d5
        L_0x02d0:
            int r2 = r2.length
            int r0 = r0.length
            r4 = 1
            int r0 = r0 + r4
            goto L_0x02ce
        L_0x02d5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String[] r3 = r14.split(r3)
        L_0x02de:
            int r4 = r3.length
            if (r2 >= r4) goto L_0x02ec
            r4 = r3[r2]
            r0.append(r4)
            r0.append(r1)
            int r2 = r2 + 1
            goto L_0x02de
        L_0x02ec:
            int r1 = r0.length()
            r2 = 1
            int r1 = r1 - r2
            r0.deleteCharAt(r1)
            java.lang.String r0 = r0.toString()
        L_0x02f9:
            if (r0 != 0) goto L_0x02fd
            r0 = 0
            return r0
        L_0x02fd:
            java.lang.String r0 = "/"
            r8 = r22
            if (r8 == 0) goto L_0x030c
            boolean r1 = r8.startsWith(r0)
            if (r1 != 0) goto L_0x030a
            goto L_0x030c
        L_0x030a:
            r15 = r8
            goto L_0x031e
        L_0x030c:
            java.lang.String r1 = r31.f()
            r2 = 47
            int r2 = r1.lastIndexOf(r2)
            if (r2 == 0) goto L_0x031d
            r3 = 0
            java.lang.String r0 = r1.substring(r3, r2)
        L_0x031d:
            r15 = r0
        L_0x031e:
            com.facetec.sdk.nw r0 = new com.facetec.sdk.nw
            r9 = r0
            r11 = r7
            r9.<init>(r10, r11, r12, r14, r15, r16, r17, r18, r19)
            return r0
        L_0x0326:
            r0 = 0
        L_0x0327:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nw.e(long, com.facetec.sdk.oc, java.lang.String):com.facetec.sdk.nw");
    }

    public static void init$0() {
        $$a = new byte[]{117, -100, -47, -121};
        $$b = 55;
    }

    private static void q(String str, int i6, Object[] objArr) {
        Object obj;
        char c9 = 2;
        int i9 = 0;
        int i10 = 1;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hi hiVar = new hi();
        char[] cArr2 = new char[cArr.length];
        hiVar.f11810a = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i11 = hiVar.f11810a;
            if (i11 < cArr.length) {
                cArr3[i9] = cArr[i11];
                cArr3[i10] = cArr[i11 + i10];
                int i12 = 58224;
                int i13 = 0;
                while (i13 < 16) {
                    char c10 = cArr3[i10];
                    char c11 = cArr3[i9];
                    char[] cArr4 = cArr;
                    int i14 = (c11 + i12) ^ ((c11 << 4) + ((char) ((int) (((long) f12088p) ^ -3091661611424409753L))));
                    int i15 = c11 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f12089s);
                        objArr2[c9] = Integer.valueOf(i15);
                        objArr2[1] = Integer.valueOf(i14);
                        objArr2[i9] = Integer.valueOf(c10);
                        Object c12 = jf.c(1517008257);
                        if (c12 == null) {
                            int axisFromString = MotionEvent.axisFromString("") + 97;
                            Class[] clsArr = new Class[4];
                            Class cls = Integer.TYPE;
                            clsArr[i9] = cls;
                            clsArr[1] = cls;
                            clsArr[c9] = cls;
                            clsArr[3] = cls;
                            c12 = jf.c(24 - TextUtils.indexOf("", "", i9), (char) (636 - Color.argb(i9, i9, i9, i9)), axisFromString, -1963920977, false, "x", clsArr);
                        }
                        char charValue = ((Character) ((Method) c12).invoke((Object) null, objArr2)).charValue();
                        cArr3[1] = charValue;
                        char c13 = cArr3[i9];
                        int i16 = (charValue + i12) ^ ((charValue << 4) + ((char) ((int) (((long) f12086l) ^ -3091661611424409753L))));
                        int i17 = charValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(f12087o);
                        objArr3[2] = Integer.valueOf(i17);
                        objArr3[1] = Integer.valueOf(i16);
                        objArr3[0] = Integer.valueOf(c13);
                        Object c14 = jf.c(1517008257);
                        if (c14 == null) {
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(0) + 97;
                            Class cls2 = Integer.TYPE;
                            c14 = jf.c((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 24, (char) (636 - TextUtils.indexOf("", "", 0)), packedPositionChild, -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
                        }
                        cArr3[0] = ((Character) ((Method) c14).invoke((Object) null, objArr3)).charValue();
                        i12 -= 40503;
                        i13++;
                        cArr = cArr4;
                        c9 = 2;
                        i9 = 0;
                        i10 = 1;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                }
                char[] cArr5 = cArr;
                int i18 = hiVar.f11810a;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = hiVar;
                objArr4[0] = hiVar;
                Object c15 = jf.c(-1573561634);
                if (c15 == null) {
                    byte b9 = (byte) 0;
                    byte b10 = (byte) b9;
                    String $$c = $$c(b9, b10, (byte) b10);
                    Class<Object> cls3 = Object.class;
                    c15 = jf.c(25 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (11927 - (Process.myPid() >> 22)), ((byte) KeyEvent.getModifierMetaStateMask()) + 1972, 1924013808, false, $$c, new Class[]{cls3, cls3});
                }
                ((Method) c15).invoke((Object) null, objArr4);
                cArr = cArr5;
                c9 = 2;
                i9 = 0;
                i10 = 1;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nw)) {
            return false;
        }
        nw nwVar = (nw) obj;
        if (nwVar.f12091d.equals(this.f12091d) && nwVar.f12090c.equals(this.f12090c) && nwVar.f12093g.equals(this.f12093g) && nwVar.f12092f.equals(this.f12092f) && nwVar.f12094h == this.f12094h && nwVar.j == this.j && nwVar.f12095k == this.f12095k && nwVar.f12096m == this.f12096m && nwVar.f12097n == this.f12097n) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f12090c.hashCode();
        int hashCode2 = this.f12093g.hashCode();
        int hashCode3 = this.f12092f.hashCode();
        long j5 = this.f12094h;
        return ((((((((((hashCode3 + ((hashCode2 + ((hashCode + ((this.f12091d.hashCode() + 527) * 31)) * 31)) * 31)) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.j ^ true ? 1 : 0)) * 31) + (this.f12095k ^ true ? 1 : 0)) * 31) + (this.f12096m ^ true ? 1 : 0)) * 31) + (this.f12097n ^ true ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12091d);
        sb.append('=');
        sb.append(this.f12090c);
        if (this.f12096m) {
            if (this.f12094h == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(pk.c(new Date(this.f12094h)));
            }
        }
        if (!this.f12097n) {
            sb.append("; domain=");
            sb.append(this.f12093g);
        }
        sb.append("; path=");
        sb.append(this.f12092f);
        if (this.j) {
            sb.append("; secure");
        }
        if (this.f12095k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public static void d() {
        f12086l = 41348;
        f12087o = 33287;
        f12088p = 53213;
        f12089s = 29281;
    }
}
