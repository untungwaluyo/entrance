package io.sentry.android.core.internal.threaddump;

import c1.K;
import io.sentry.B0;
import io.sentry.T1;
import io.sentry.m2;
import io.sentry.protocol.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class b {

    /* renamed from: f  reason: collision with root package name */
    public static final Pattern f18482f = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");

    /* renamed from: g  reason: collision with root package name */
    public static final Pattern f18483g = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");

    /* renamed from: h  reason: collision with root package name */
    public static final Pattern f18484h = Pattern.compile(" *(?:native: )?#(\\d+) \\S+ ([0-9a-fA-F]+)\\s+((.*?)(?:\\s+\\(deleted\\))?(?:\\s+\\(offset (.*?)\\))?)(?:\\s+\\((?:\\?\\?\\?|(.*?)(?:\\+(\\d+))?)\\))?(?:\\s+\\(BuildId: (.*?)\\))?");

    /* renamed from: i  reason: collision with root package name */
    public static final Pattern f18485i = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");
    public static final Pattern j = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");

    /* renamed from: k  reason: collision with root package name */
    public static final Pattern f18486k = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: l  reason: collision with root package name */
    public static final Pattern f18487l = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: m  reason: collision with root package name */
    public static final Pattern f18488m = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: n  reason: collision with root package name */
    public static final Pattern f18489n = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: o  reason: collision with root package name */
    public static final Pattern f18490o = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");

    /* renamed from: p  reason: collision with root package name */
    public static final Pattern f18491p = Pattern.compile(" *- waiting to lock an unknown object");

    /* renamed from: q  reason: collision with root package name */
    public static final Pattern f18492q = Pattern.compile("\\s+");

    /* renamed from: a  reason: collision with root package name */
    public final m2 f18493a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f18494b;

    /* renamed from: c  reason: collision with root package name */
    public final B0 f18495c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f18496d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f18497e = new ArrayList();

    public b(m2 m2Var, boolean z9) {
        this.f18493a = m2Var;
        this.f18494b = z9;
        this.f18495c = new B0(m2Var);
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Object, io.sentry.T1] */
    public static void a(z zVar, T1 t12) {
        Map map = zVar.j;
        if (map == null) {
            map = new HashMap();
        }
        T1 t13 = (T1) map.get(t12.f18156b);
        if (t13 != null) {
            t13.f18155a = Math.max(t13.f18155a, t12.f18155a);
        } else {
            String str = t12.f18156b;
            ? obj = new Object();
            obj.f18155a = t12.f18155a;
            obj.f18156b = str;
            obj.f18157c = t12.f18157c;
            obj.f18158d = t12.f18158d;
            obj.f18159e = t12.f18159e;
            obj.f18160f = K.s(t12.f18160f);
            map.put(str, obj);
        }
        zVar.j = map;
    }

    public static Long b(Matcher matcher, int i6) {
        String group = matcher.group(i6);
        if (group == null || group.length() == 0) {
            return null;
        }
        return Long.valueOf(Long.parseLong(group));
    }

    public static boolean c(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    /* JADX WARNING: type inference failed for: r14v5, types: [io.sentry.protocol.z, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r13v13, types: [java.lang.Object, io.sentry.T1] */
    /* JADX WARNING: type inference failed for: r13v14, types: [java.lang.Object, io.sentry.T1] */
    /* JADX WARNING: type inference failed for: r3v11, types: [java.lang.Object, io.sentry.T1] */
    /* JADX WARNING: type inference failed for: r2v8, types: [java.lang.Object, io.sentry.T1] */
    /* JADX WARNING: type inference failed for: r1v13, types: [java.lang.Object, io.sentry.T1] */
    /* JADX WARNING: type inference failed for: r1v14, types: [java.lang.Object, io.sentry.T1] */
    /* JADX WARNING: type inference failed for: r10v7, types: [java.lang.Object, io.sentry.protocol.x] */
    /* JADX WARNING: type inference failed for: r1v21, types: [java.lang.Object, io.sentry.protocol.x] */
    /* JADX WARNING: type inference failed for: r10v16, types: [java.lang.Object, io.sentry.protocol.x] */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x03a7, code lost:
        if (c(r9, r13) == false) goto L_0x03cd;
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x03a9, code lost:
        if (r10 == null) goto L_0x0376;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x03ab, code lost:
        r1 = new java.lang.Object();
        r1.f18155a = 2;
        r1.f18156b = r9.group(1);
        r1.f18157c = r9.group(2);
        r1.f18158d = r9.group(3);
        r10.f19289u = r1;
        a(r14, r1);
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x03cd, code lost:
        r1 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x03d3, code lost:
        if (c(r1, r13) == false) goto L_0x03fb;
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x03d5, code lost:
        if (r10 == null) goto L_0x0330;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x03d7, code lost:
        r2 = new java.lang.Object();
        r2.f18155a = 4;
        r2.f18156b = r1.group(1);
        r2.f18157c = r1.group(2);
        r2.f18158d = r1.group(3);
        r10.f19289u = r2;
        a(r14, r2);
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x03fb, code lost:
        r2 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0401, code lost:
        if (c(r2, r13) == false) goto L_0x0435;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0403, code lost:
        if (r10 == null) goto L_0x042d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0405, code lost:
        r3 = new java.lang.Object();
        r3.f18155a = 8;
        r3.f18156b = r2.group(1);
        r3.f18157c = r2.group(2);
        r3.f18158d = r2.group(3);
        r3.f18159e = b(r2, 4);
        r10.f19289u = r3;
        a(r14, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x042d, code lost:
        r3 = r25;
        r7 = r26;
        r15 = r28;
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0435, code lost:
        r3 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x043c, code lost:
        if (c(r3, r13) == false) goto L_0x0469;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x043e, code lost:
        if (r10 == null) goto L_0x0467;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0440, code lost:
        r13 = new java.lang.Object();
        r13.f18155a = 8;
        r13.f18156b = r3.group(1);
        r13.f18157c = r3.group(2);
        r13.f18158d = r3.group(3);
        r10.f19289u = r13;
        a(r14, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0461, code lost:
        r7 = r26;
        r15 = r28;
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0469, code lost:
        r7 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0472, code lost:
        if (c(r7, r13) == false) goto L_0x0485;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0474, code lost:
        if (r10 == null) goto L_0x0482;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0476, code lost:
        r13 = new java.lang.Object();
        r13.f18155a = 8;
        r10.f19289u = r13;
        a(r14, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0482, code lost:
        r15 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0489, code lost:
        if (r13.length() == 0) goto L_0x04a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x048b, code lost:
        r15 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0491, code lost:
        if (c(r15, r13) == false) goto L_0x0494;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0494, code lost:
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0494, code lost:
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01e0, code lost:
        if (r3 >= 0) goto L_0x01e5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02fe  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x04b8  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x04bd A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(E.g r37) {
        /*
            r36 = this;
            r0 = r36
            r1 = r37
            r4 = 4
            r7 = 1
            r8 = 0
            java.util.regex.Pattern r9 = f18482f
            java.lang.String r10 = ""
            java.util.regex.Matcher r11 = r9.matcher(r10)
            java.util.regex.Pattern r12 = f18483g
            java.util.regex.Matcher r13 = r12.matcher(r10)
        L_0x0015:
            int r14 = r1.f769c
            int r15 = r1.f768b
            if (r14 >= r15) goto L_0x04ce
            io.sentry.android.core.internal.threaddump.a r14 = r37.a()
            java.lang.String r2 = "Internal error while parsing thread dump."
            io.sentry.m2 r3 = r0.f18493a
            if (r14 != 0) goto L_0x0031
            io.sentry.ILogger r1 = r3.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.WARNING
            java.lang.Object[] r4 = new java.lang.Object[r8]
            r1.h(r3, r2, r4)
            return
        L_0x0031:
            java.lang.String r14 = r14.f18481a
            boolean r17 = c(r11, r14)
            if (r17 != 0) goto L_0x0052
            boolean r14 = c(r13, r14)
            if (r14 == 0) goto L_0x0040
            goto L_0x0052
        L_0x0040:
            r21 = r9
            r27 = r10
            r22 = r11
            r23 = r12
            r24 = r13
            r11 = 3
            r12 = 6
            r16 = 1
            r20 = 0
            goto L_0x04bd
        L_0x0052:
            int r14 = r1.f769c
            int r14 = r14 - r7
            r1.f769c = r14
            io.sentry.protocol.z r14 = new io.sentry.protocol.z
            r14.<init>()
            java.util.regex.Matcher r6 = r9.matcher(r10)
            java.util.regex.Matcher r5 = r12.matcher(r10)
            int r7 = r1.f769c
            if (r7 >= r15) goto L_0x006a
            r7 = 1
            goto L_0x006b
        L_0x006a:
            r7 = 0
        L_0x006b:
            r18 = 0
            if (r7 != 0) goto L_0x0083
        L_0x006f:
            r21 = r9
            r27 = r10
            r22 = r11
            r23 = r12
            r24 = r13
            r14 = r18
            r11 = 3
            r12 = 6
            r16 = 1
            r20 = 0
            goto L_0x04b6
        L_0x0083:
            io.sentry.android.core.internal.threaddump.a r7 = r37.a()
            if (r7 != 0) goto L_0x0095
            io.sentry.ILogger r3 = r3.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.WARNING
            java.lang.Object[] r6 = new java.lang.Object[r8]
            r3.h(r5, r2, r6)
            goto L_0x006f
        L_0x0095:
            java.lang.String r7 = r7.f18481a
            boolean r19 = c(r6, r7)
            java.lang.String r8 = "No thread id in the dump, skipping thread."
            if (r19 == 0) goto L_0x00db
            java.lang.Long r5 = b(r6, r4)
            if (r5 != 0) goto L_0x00b2
            io.sentry.ILogger r2 = r3.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.DEBUG
            r5 = 0
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r2.h(r3, r8, r6)
            goto L_0x006f
        L_0x00b2:
            r14.f19294a = r5
            r5 = 1
            java.lang.String r7 = r6.group(r5)
            r14.f19296c = r7
            r5 = 5
            java.lang.String r6 = r6.group(r5)
            if (r6 == 0) goto L_0x00ff
            java.lang.String r5 = " "
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L_0x00d8
            r5 = 32
            int r5 = r6.indexOf(r5)
            r7 = 0
            java.lang.String r5 = r6.substring(r7, r5)
            r14.f19297d = r5
            goto L_0x00ff
        L_0x00d8:
            r14.f19297d = r6
            goto L_0x00ff
        L_0x00db:
            boolean r6 = c(r5, r7)
            if (r6 == 0) goto L_0x00ff
            r6 = 3
            java.lang.Long r7 = b(r5, r6)
            if (r7 != 0) goto L_0x00f6
            io.sentry.ILogger r2 = r3.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.DEBUG
            r5 = 0
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r2.h(r3, r8, r6)
            goto L_0x006f
        L_0x00f6:
            r14.f19294a = r7
            r6 = 1
            java.lang.String r5 = r5.group(r6)
            r14.f19296c = r5
        L_0x00ff:
            java.lang.String r5 = r14.f19296c
            if (r5 == 0) goto L_0x0124
            java.lang.String r6 = "main"
            boolean r5 = r5.equals(r6)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            r14.f19301h = r6
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            r14.f19298e = r6
            if (r5 == 0) goto L_0x011d
            boolean r5 = r0.f18494b
            if (r5 != 0) goto L_0x011d
            r5 = 1
            goto L_0x011e
        L_0x011d:
            r5 = 0
        L_0x011e:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r14.f19299f = r5
        L_0x0124:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.regex.Pattern r6 = f18484h
            java.util.regex.Matcher r6 = r6.matcher(r10)
            java.util.regex.Pattern r7 = f18485i
            java.util.regex.Matcher r7 = r7.matcher(r10)
            java.util.regex.Pattern r8 = j
            java.util.regex.Matcher r8 = r8.matcher(r10)
            java.util.regex.Pattern r4 = f18486k
            java.util.regex.Matcher r4 = r4.matcher(r10)
            r21 = r9
            java.util.regex.Pattern r9 = f18488m
            java.util.regex.Matcher r9 = r9.matcher(r10)
            r22 = r11
            java.util.regex.Pattern r11 = f18487l
            java.util.regex.Matcher r11 = r11.matcher(r10)
            r23 = r12
            java.util.regex.Pattern r12 = f18490o
            java.util.regex.Matcher r12 = r12.matcher(r10)
            r24 = r13
            java.util.regex.Pattern r13 = f18489n
            java.util.regex.Matcher r13 = r13.matcher(r10)
            r25 = r13
            java.util.regex.Pattern r13 = f18491p
            java.util.regex.Matcher r13 = r13.matcher(r10)
            r26 = r13
            java.util.regex.Pattern r13 = f18492q
            java.util.regex.Matcher r13 = r13.matcher(r10)
            r27 = r10
            r28 = r13
            r10 = r18
        L_0x0177:
            int r13 = r1.f769c
            if (r13 >= r15) goto L_0x018d
            io.sentry.android.core.internal.threaddump.a r13 = r37.a()
            if (r13 != 0) goto L_0x0195
            io.sentry.ILogger r3 = r3.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.WARNING
            r6 = 0
            java.lang.Object[] r7 = new java.lang.Object[r6]
            r3.h(r4, r2, r7)
        L_0x018d:
            r11 = 3
            r12 = 6
            r16 = 1
            r20 = 0
            goto L_0x04a8
        L_0x0195:
            java.lang.String r13 = r13.f18481a
            boolean r29 = c(r7, r13)
            io.sentry.B0 r1 = r0.f18495c
            r30 = r2
            java.lang.String r2 = "."
            if (r29 == 0) goto L_0x0202
            io.sentry.protocol.x r10 = new io.sentry.protocol.x
            r10.<init>()
            r29 = r3
            r13 = 1
            java.lang.String r3 = r7.group(r13)
            r31 = r15
            r13 = 2
            java.lang.String r15 = r7.group(r13)
            java.lang.String r2 = kotlin.jvm.internal.j.g(r3, r2, r15)
            r10.f19274e = r2
            r3 = 3
            java.lang.String r13 = r7.group(r3)
            r10.f19273d = r13
            r3 = 4
            java.lang.String r13 = r7.group(r3)
            r10.f19272c = r13
            r3 = 5
            java.lang.String r13 = r7.group(r3)
            if (r13 == 0) goto L_0x01e3
            int r3 = r13.length()
            if (r3 != 0) goto L_0x01d8
            goto L_0x01e3
        L_0x01d8:
            int r3 = java.lang.Integer.parseInt(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r3)
            if (r3 < 0) goto L_0x01e3
            goto L_0x01e5
        L_0x01e3:
            r13 = r18
        L_0x01e5:
            r10.f19275f = r13
            java.lang.Boolean r1 = r1.c(r2)
            r10.j = r1
            r5.add(r10)
            r33 = r7
            r1 = r11
            r2 = r12
            r3 = r25
            r7 = r26
            r15 = r28
            r11 = 3
            r12 = 6
            r16 = 1
            r20 = 0
            goto L_0x0494
        L_0x0202:
            r29 = r3
            r31 = r15
            boolean r3 = c(r6, r13)
            r15 = 8
            if (r3 == 0) goto L_0x033d
            io.sentry.protocol.x r1 = new io.sentry.protocol.x
            r1.<init>()
            r2 = 3
            java.lang.String r3 = r6.group(r2)
            r1.f19279k = r3
            r2 = 6
            java.lang.String r3 = r6.group(r2)
            r1.f19273d = r3
            r2 = 7
            java.lang.String r2 = r6.group(r2)
            if (r2 == 0) goto L_0x0238
            int r3 = r2.length()
            if (r3 != 0) goto L_0x022f
            goto L_0x0238
        L_0x022f:
            int r2 = java.lang.Integer.parseInt(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x023a
        L_0x0238:
            r2 = r18
        L_0x023a:
            r1.f19275f = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "0x"
            r2.<init>(r3)
            r3 = 2
            java.lang.String r10 = r6.group(r3)
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            r1.f19284p = r2
            java.lang.String r2 = "native"
            r1.f19281m = r2
            java.lang.String r2 = r6.group(r15)
            if (r2 != 0) goto L_0x0269
            r33 = r7
            r16 = r11
            r35 = r12
            r3 = r18
            r7 = 5
            r12 = 6
            r20 = 0
            goto L_0x02fc
        L_0x0269:
            java.lang.String r3 = "10"
            java.math.BigInteger r10 = new java.math.BigInteger     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            r13.<init>(r3)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            r13.append(r2)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            java.lang.String r3 = r13.toString()     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            r13 = 16
            r10.<init>(r3, r13)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            byte[] r3 = r10.toByteArray()     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            r3.get()     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            java.lang.String r10 = "%08x-%04x-%04x-%04x-%04x%08x"
            java.nio.ByteOrder r13 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            java.nio.ByteBuffer r13 = r3.order(r13)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            int r13 = r13.getInt()     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            short r15 = r3.getShort()     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            java.lang.Short r15 = java.lang.Short.valueOf(r15)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            short r32 = r3.getShort()     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            java.lang.Short r32 = java.lang.Short.valueOf(r32)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02f7 }
            r33 = r7
            java.nio.ByteOrder r7 = java.nio.ByteOrder.BIG_ENDIAN     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ee }
            java.nio.ByteBuffer r7 = r3.order(r7)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ee }
            short r7 = r7.getShort()     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ee }
            java.lang.Short r7 = java.lang.Short.valueOf(r7)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ee }
            short r34 = r3.getShort()     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ee }
            java.lang.Short r34 = java.lang.Short.valueOf(r34)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ee }
            int r3 = r3.getInt()     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ee }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ee }
            r16 = r11
            r35 = r12
            r12 = 6
            java.lang.Object[] r11 = new java.lang.Object[r12]     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ec }
            r20 = 0
            r11[r20] = r13     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ea }
            r13 = 1
            r11[r13] = r15     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ea }
            r13 = 2
            r11[r13] = r32     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ea }
            r13 = 3
            r11[r13] = r7     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ea }
            r7 = 4
            r11[r7] = r34     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02ea }
            r7 = 5
            r11[r7] = r3     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02e8 }
            java.lang.String r3 = java.lang.String.format(r10, r11)     // Catch:{ NumberFormatException | BufferUnderflowException -> 0x02e8 }
            goto L_0x02fc
        L_0x02e8:
            goto L_0x02fa
        L_0x02ea:
            r7 = 5
            goto L_0x02e8
        L_0x02ec:
            r7 = 5
            goto L_0x02f4
        L_0x02ee:
            r16 = r11
            r35 = r12
            r7 = 5
            r12 = 6
        L_0x02f4:
            r20 = 0
            goto L_0x02e8
        L_0x02f7:
            r33 = r7
            goto L_0x02ee
        L_0x02fa:
            r3 = r18
        L_0x02fc:
            if (r3 == 0) goto L_0x0329
            java.util.HashMap r10 = r0.f18496d
            boolean r11 = r10.containsKey(r3)
            if (r11 != 0) goto L_0x0321
            io.sentry.protocol.DebugImage r11 = new io.sentry.protocol.DebugImage
            r11.<init>()
            r11.setDebugId(r3)
            java.lang.String r13 = "elf"
            r11.setType(r13)
            r13 = 4
            java.lang.String r15 = r6.group(r13)
            r11.setCodeFile(r15)
            r11.setCodeId(r2)
            r10.put(r3, r11)
        L_0x0321:
            java.lang.String r2 = "rel:"
            java.lang.String r2 = r2.concat(r3)
            r1.f19285q = r2
        L_0x0329:
            r5.add(r1)
            r1 = r16
            r10 = r18
        L_0x0330:
            r3 = r25
            r7 = r26
            r15 = r28
            r2 = r35
        L_0x0338:
            r11 = 3
        L_0x0339:
            r16 = 1
            goto L_0x0494
        L_0x033d:
            r33 = r7
            r16 = r11
            r35 = r12
            r7 = 5
            r12 = 6
            r20 = 0
            boolean r3 = c(r8, r13)
            if (r3 == 0) goto L_0x0379
            io.sentry.protocol.x r10 = new io.sentry.protocol.x
            r10.<init>()
            r3 = 1
            java.lang.String r11 = r8.group(r3)
            r3 = 2
            java.lang.String r13 = r8.group(r3)
            java.lang.String r2 = kotlin.jvm.internal.j.g(r11, r2, r13)
            r10.f19274e = r2
            r3 = 3
            java.lang.String r11 = r8.group(r3)
            r10.f19273d = r11
            java.lang.Boolean r1 = r1.c(r2)
            r10.j = r1
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r10.f19280l = r1
            r5.add(r10)
        L_0x0376:
            r1 = r16
            goto L_0x0330
        L_0x0379:
            boolean r1 = c(r4, r13)
            if (r1 == 0) goto L_0x03a3
            if (r10 == 0) goto L_0x0376
            io.sentry.T1 r1 = new io.sentry.T1
            r1.<init>()
            r2 = 1
            r1.f18155a = r2
            java.lang.String r3 = r4.group(r2)
            r1.f18156b = r3
            r2 = 2
            java.lang.String r3 = r4.group(r2)
            r1.f18157c = r3
            r2 = 3
            java.lang.String r3 = r4.group(r2)
            r1.f18158d = r3
            r10.f19289u = r1
            a(r14, r1)
            goto L_0x0376
        L_0x03a3:
            boolean r1 = c(r9, r13)
            if (r1 == 0) goto L_0x03cd
            if (r10 == 0) goto L_0x0376
            io.sentry.T1 r1 = new io.sentry.T1
            r1.<init>()
            r2 = 2
            r1.f18155a = r2
            r3 = 1
            java.lang.String r11 = r9.group(r3)
            r1.f18156b = r11
            java.lang.String r3 = r9.group(r2)
            r1.f18157c = r3
            r2 = 3
            java.lang.String r3 = r9.group(r2)
            r1.f18158d = r3
            r10.f19289u = r1
            a(r14, r1)
            goto L_0x0376
        L_0x03cd:
            r1 = r16
            boolean r2 = c(r1, r13)
            if (r2 == 0) goto L_0x03fb
            if (r10 == 0) goto L_0x0330
            io.sentry.T1 r2 = new io.sentry.T1
            r2.<init>()
            r3 = 4
            r2.f18155a = r3
            r3 = 1
            java.lang.String r11 = r1.group(r3)
            r2.f18156b = r11
            r3 = 2
            java.lang.String r11 = r1.group(r3)
            r2.f18157c = r11
            r3 = 3
            java.lang.String r11 = r1.group(r3)
            r2.f18158d = r11
            r10.f19289u = r2
            a(r14, r2)
            goto L_0x0330
        L_0x03fb:
            r2 = r35
            boolean r3 = c(r2, r13)
            if (r3 == 0) goto L_0x0435
            if (r10 == 0) goto L_0x042d
            io.sentry.T1 r3 = new io.sentry.T1
            r3.<init>()
            r3.f18155a = r15
            r11 = 1
            java.lang.String r13 = r2.group(r11)
            r3.f18156b = r13
            r11 = 2
            java.lang.String r13 = r2.group(r11)
            r3.f18157c = r13
            r11 = 3
            java.lang.String r13 = r2.group(r11)
            r3.f18158d = r13
            r11 = 4
            java.lang.Long r13 = b(r2, r11)
            r3.f18159e = r13
            r10.f19289u = r3
            a(r14, r3)
        L_0x042d:
            r3 = r25
            r7 = r26
            r15 = r28
            goto L_0x0338
        L_0x0435:
            r3 = r25
            r11 = 4
            boolean r16 = c(r3, r13)
            if (r16 == 0) goto L_0x0469
            if (r10 == 0) goto L_0x0467
            io.sentry.T1 r13 = new io.sentry.T1
            r13.<init>()
            r13.f18155a = r15
            r15 = 1
            java.lang.String r7 = r3.group(r15)
            r13.f18156b = r7
            r7 = 2
            java.lang.String r11 = r3.group(r7)
            r13.f18157c = r11
            r11 = 3
            java.lang.String r7 = r3.group(r11)
            r13.f18158d = r7
            r10.f19289u = r13
            a(r14, r13)
        L_0x0461:
            r7 = r26
            r15 = r28
            goto L_0x0339
        L_0x0467:
            r11 = 3
            goto L_0x0461
        L_0x0469:
            r7 = r26
            r11 = 3
            r16 = 1
            boolean r17 = c(r7, r13)
            if (r17 == 0) goto L_0x0485
            if (r10 == 0) goto L_0x0482
            io.sentry.T1 r13 = new io.sentry.T1
            r13.<init>()
            r13.f18155a = r15
            r10.f19289u = r13
            a(r14, r13)
        L_0x0482:
            r15 = r28
            goto L_0x0494
        L_0x0485:
            int r15 = r13.length()
            if (r15 == 0) goto L_0x04a8
            r15 = r28
            boolean r13 = c(r15, r13)
            if (r13 == 0) goto L_0x0494
            goto L_0x04a8
        L_0x0494:
            r11 = r1
            r12 = r2
            r25 = r3
            r26 = r7
            r28 = r15
            r3 = r29
            r2 = r30
            r15 = r31
            r7 = r33
            r1 = r37
            goto L_0x0177
        L_0x04a8:
            java.util.Collections.reverse(r5)
            io.sentry.protocol.y r1 = new io.sentry.protocol.y
            r1.<init>(r5)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.f19292c = r2
            r14.f19302i = r1
        L_0x04b6:
            if (r14 == 0) goto L_0x04bd
            java.util.ArrayList r1 = r0.f18497e
            r1.add(r14)
        L_0x04bd:
            r1 = r37
            r9 = r21
            r11 = r22
            r12 = r23
            r13 = r24
            r10 = r27
            r4 = 4
            r7 = 1
            r8 = 0
            goto L_0x0015
        L_0x04ce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.threaddump.b.d(E.g):void");
    }
}
