package io.sentry;

import A1.c;
import c1.K;
import io.sentry.protocol.t;
import io.sentry.vendor.gson.stream.b;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

/* renamed from: io.sentry.d  reason: case insensitive filesystem */
public final class C1194d implements C1233o0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18900a;

    public /* synthetic */ C1194d(int i6) {
        this.f18900a = i6;
    }

    public static x2 b(C1266x0 x0Var, ILogger iLogger) {
        x0Var.e();
        t tVar = null;
        z2 z2Var = null;
        String str = null;
        ConcurrentHashMap concurrentHashMap = null;
        z2 z2Var2 = null;
        String str2 = null;
        A2 a22 = null;
        String str3 = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        Map map = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            char c9 = 65535;
            switch (t02.hashCode()) {
                case -2011840976:
                    if (t02.equals("span_id")) {
                        c9 = 0;
                        break;
                    }
                    break;
                case -1757797477:
                    if (t02.equals("parent_span_id")) {
                        c9 = 1;
                        break;
                    }
                    break;
                case -1724546052:
                    if (t02.equals("description")) {
                        c9 = 2;
                        break;
                    }
                    break;
                case -1008619738:
                    if (t02.equals("origin")) {
                        c9 = 3;
                        break;
                    }
                    break;
                case -892481550:
                    if (t02.equals("status")) {
                        c9 = 4;
                        break;
                    }
                    break;
                case 3553:
                    if (t02.equals("op")) {
                        c9 = 5;
                        break;
                    }
                    break;
                case 3076010:
                    if (t02.equals("data")) {
                        c9 = 6;
                        break;
                    }
                    break;
                case 3552281:
                    if (t02.equals("tags")) {
                        c9 = 7;
                        break;
                    }
                    break;
                case 1270300245:
                    if (t02.equals("trace_id")) {
                        c9 = 8;
                        break;
                    }
                    break;
            }
            switch (c9) {
                case 0:
                    z2Var = new z2(x0Var.w0());
                    break;
                case 1:
                    z2Var2 = (z2) x0Var.v0(iLogger, new C1194d(21));
                    break;
                case 2:
                    str2 = x0Var.w0();
                    break;
                case 3:
                    str3 = x0Var.w0();
                    break;
                case 4:
                    a22 = (A2) x0Var.v0(iLogger, new C1194d(22));
                    break;
                case 5:
                    str = x0Var.w0();
                    break;
                case 6:
                    map = (Map) x0Var.u0();
                    break;
                case 7:
                    concurrentHashMap2 = K.s((Map) x0Var.u0());
                    break;
                case 8:
                    tVar = new t(x0Var.w0());
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    x0Var.y0(iLogger, concurrentHashMap, t02);
                    break;
            }
        }
        if (tVar == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
            iLogger.q(S1.ERROR, "Missing required field \"trace_id\"", illegalStateException);
            throw illegalStateException;
        } else if (z2Var != null) {
            if (str == null) {
                str = "";
            }
            x2 x2Var = new x2(tVar, z2Var, str, z2Var2);
            x2Var.f19547f = str2;
            x2Var.f19548g = a22;
            x2Var.f19550i = str3;
            if (concurrentHashMap2 != null) {
                x2Var.f19549h = concurrentHashMap2;
            }
            if (map != null) {
                x2Var.j = map;
            }
            x2Var.f19551k = concurrentHashMap;
            x0Var.n();
            return x2Var;
        } else {
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"span_id\"");
            iLogger.q(S1.ERROR, "Missing required field \"span_id\"", illegalStateException2);
            throw illegalStateException2;
        }
    }

    private final Object c(C1266x0 x0Var, ILogger iLogger) {
        x0Var.e();
        Date f9 = u0.f();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        S1 s12 = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            char c9 = 65535;
            switch (t02.hashCode()) {
                case -1008619738:
                    if (t02.equals("origin")) {
                        c9 = 0;
                        break;
                    }
                    break;
                case 3076010:
                    if (t02.equals("data")) {
                        c9 = 1;
                        break;
                    }
                    break;
                case 3575610:
                    if (t02.equals("type")) {
                        c9 = 2;
                        break;
                    }
                    break;
                case 50511102:
                    if (t02.equals("category")) {
                        c9 = 3;
                        break;
                    }
                    break;
                case 55126294:
                    if (t02.equals("timestamp")) {
                        c9 = 4;
                        break;
                    }
                    break;
                case 102865796:
                    if (t02.equals("level")) {
                        c9 = 5;
                        break;
                    }
                    break;
                case 954925063:
                    if (t02.equals("message")) {
                        c9 = 6;
                        break;
                    }
                    break;
            }
            switch (c9) {
                case 0:
                    str4 = x0Var.x0();
                    break;
                case 1:
                    ConcurrentHashMap s3 = K.s((Map) x0Var.u0());
                    if (s3 == null) {
                        break;
                    } else {
                        concurrentHashMap = s3;
                        break;
                    }
                case 2:
                    str2 = x0Var.x0();
                    break;
                case 3:
                    str3 = x0Var.x0();
                    break;
                case 4:
                    Date r7 = x0Var.r(iLogger);
                    if (r7 == null) {
                        break;
                    } else {
                        f9 = r7;
                        break;
                    }
                case 5:
                    try {
                        s12 = S1.valueOf(x0Var.w0().toUpperCase(Locale.ROOT));
                        break;
                    } catch (Exception e9) {
                        iLogger.m(S1.ERROR, e9, "Error when deserializing SentryLevel", new Object[0]);
                        break;
                    }
                case 6:
                    str = x0Var.x0();
                    break;
                default:
                    if (concurrentHashMap2 == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }
                    x0Var.y0(iLogger, concurrentHashMap2, t02);
                    break;
            }
        }
        C1198e eVar = new C1198e(f9);
        eVar.f18931d = str;
        eVar.f18932e = str2;
        eVar.f18933f = concurrentHashMap;
        eVar.f18934g = str3;
        eVar.f18935h = str4;
        eVar.f18936i = s12;
        eVar.j = concurrentHashMap2;
        x0Var.n();
        return eVar;
    }

    public static IllegalStateException d(String str, ILogger iLogger) {
        String k2 = c.k("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(k2);
        iLogger.q(S1.ERROR, k2, illegalStateException);
        return illegalStateException;
    }

    public static IllegalStateException e(String str, ILogger iLogger) {
        String k2 = c.k("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(k2);
        iLogger.q(S1.ERROR, k2, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [io.sentry.i1, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v6, types: [io.sentry.y1, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v26, types: [java.lang.Object, io.sentry.T1] */
    /* JADX WARNING: type inference failed for: r0v15, types: [io.sentry.U1, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x03b2, code lost:
        r13.n();
     */
    /* JADX WARNING: Removed duplicated region for block: B:1106:0x03cd A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x03df A[LOOP:4: B:165:0x02f6->B:238:0x03df, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(io.sentry.C1266x0 r54, io.sentry.ILogger r55) {
        /*
            r53 = this;
            r0 = r54
            r1 = r55
            java.lang.String r5 = "release"
            java.lang.String r6 = "environment"
            java.lang.String r7 = "type"
            java.lang.String r8 = "trace_id"
            java.lang.String r10 = "timestamp"
            r16 = 5
            r18 = -1
            r2 = r53
            int r11 = r2.f18900a
            switch(r11) {
                case 0: goto L_0x13fb;
                case 1: goto L_0x1286;
                case 2: goto L_0x1240;
                case 3: goto L_0x0f25;
                case 4: goto L_0x0e55;
                case 5: goto L_0x0cc7;
                case 6: goto L_0x0b38;
                case 7: goto L_0x0aa1;
                case 8: goto L_0x09ba;
                case 9: goto L_0x0883;
                case 10: goto L_0x0874;
                case 11: goto L_0x0865;
                case 12: goto L_0x07d9;
                case 13: goto L_0x06d3;
                case 14: goto L_0x066b;
                case 15: goto L_0x061a;
                case 16: goto L_0x060b;
                case 17: goto L_0x04f7;
                case 18: goto L_0x04e8;
                case 19: goto L_0x01df;
                case 20: goto L_0x01da;
                case 21: goto L_0x01d0;
                case 22: goto L_0x01c1;
                case 23: goto L_0x00a5;
                default: goto L_0x0019;
            }
        L_0x0019:
            r54.e()
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
        L_0x0021:
            io.sentry.vendor.gson.stream.b r9 = r54.A0()
            io.sentry.vendor.gson.stream.b r10 = io.sentry.vendor.gson.stream.b.NAME
            if (r9 != r10) goto L_0x008b
            java.lang.String r9 = r54.t0()
            r9.getClass()
            int r10 = r9.hashCode()
            switch(r10) {
                case -602415628: goto L_0x005a;
                case 3373707: goto L_0x004f;
                case 96619420: goto L_0x0044;
                case 278118624: goto L_0x0039;
                default: goto L_0x0037;
            }
        L_0x0037:
            r10 = -1
            goto L_0x0064
        L_0x0039:
            java.lang.String r10 = "event_id"
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x0042
            goto L_0x0037
        L_0x0042:
            r10 = 3
            goto L_0x0064
        L_0x0044:
            java.lang.String r10 = "email"
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x004d
            goto L_0x0037
        L_0x004d:
            r10 = 2
            goto L_0x0064
        L_0x004f:
            java.lang.String r10 = "name"
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x0058
            goto L_0x0037
        L_0x0058:
            r10 = 1
            goto L_0x0064
        L_0x005a:
            java.lang.String r10 = "comments"
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x0063
            goto L_0x0037
        L_0x0063:
            r10 = 0
        L_0x0064:
            switch(r10) {
                case 0: goto L_0x0086;
                case 1: goto L_0x0081;
                case 2: goto L_0x007c;
                case 3: goto L_0x0072;
                default: goto L_0x0067;
            }
        L_0x0067:
            if (r8 != 0) goto L_0x006e
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
        L_0x006e:
            r0.y0(r1, r8, r9)
            goto L_0x0021
        L_0x0072:
            io.sentry.protocol.t r3 = new io.sentry.protocol.t
            java.lang.String r9 = r54.w0()
            r3.<init>(r9)
            goto L_0x0021
        L_0x007c:
            java.lang.String r6 = r54.x0()
            goto L_0x0021
        L_0x0081:
            java.lang.String r5 = r54.x0()
            goto L_0x0021
        L_0x0086:
            java.lang.String r7 = r54.x0()
            goto L_0x0021
        L_0x008b:
            r54.n()
            if (r3 == 0) goto L_0x0098
            io.sentry.H2 r0 = new io.sentry.H2
            r0.<init>(r3, r5, r6, r7)
            r0.f18077e = r8
            return r0
        L_0x0098:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = "Missing required field \"event_id\""
            r0.<init>(r3)
            io.sentry.S1 r4 = io.sentry.S1.ERROR
            r1.q(r4, r3, r0)
            throw r0
        L_0x00a5:
            r54.e()
            r3 = 0
            r4 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
        L_0x00b8:
            io.sentry.vendor.gson.stream.b r14 = r54.A0()
            io.sentry.vendor.gson.stream.b r12 = io.sentry.vendor.gson.stream.b.NAME
            if (r14 != r12) goto L_0x019a
            java.lang.String r12 = r54.t0()
            r12.getClass()
            int r14 = r12.hashCode()
            switch(r14) {
                case -454767501: goto L_0x0131;
                case -147132913: goto L_0x0126;
                case -85904877: goto L_0x011d;
                case 153192858: goto L_0x0112;
                case 153193045: goto L_0x0107;
                case 1090594823: goto L_0x00fe;
                case 1270300245: goto L_0x00f5;
                case 1864843258: goto L_0x00ea;
                case 1904812937: goto L_0x00de;
                case 2141246174: goto L_0x00d1;
                default: goto L_0x00ce;
            }
        L_0x00ce:
            r14 = -1
            goto L_0x013b
        L_0x00d1:
            java.lang.String r14 = "transaction"
            boolean r14 = r12.equals(r14)
            if (r14 != 0) goto L_0x00da
            goto L_0x00ce
        L_0x00da:
            r14 = 9
            goto L_0x013b
        L_0x00de:
            java.lang.String r14 = "public_key"
            boolean r14 = r12.equals(r14)
            if (r14 != 0) goto L_0x00e7
            goto L_0x00ce
        L_0x00e7:
            r14 = 8
            goto L_0x013b
        L_0x00ea:
            java.lang.String r14 = "sampled"
            boolean r14 = r12.equals(r14)
            if (r14 != 0) goto L_0x00f3
            goto L_0x00ce
        L_0x00f3:
            r14 = 7
            goto L_0x013b
        L_0x00f5:
            boolean r14 = r12.equals(r8)
            if (r14 != 0) goto L_0x00fc
            goto L_0x00ce
        L_0x00fc:
            r14 = 6
            goto L_0x013b
        L_0x00fe:
            boolean r14 = r12.equals(r5)
            if (r14 != 0) goto L_0x0105
            goto L_0x00ce
        L_0x0105:
            r14 = 5
            goto L_0x013b
        L_0x0107:
            java.lang.String r14 = "sample_rate"
            boolean r14 = r12.equals(r14)
            if (r14 != 0) goto L_0x0110
            goto L_0x00ce
        L_0x0110:
            r14 = 4
            goto L_0x013b
        L_0x0112:
            java.lang.String r14 = "sample_rand"
            boolean r14 = r12.equals(r14)
            if (r14 != 0) goto L_0x011b
            goto L_0x00ce
        L_0x011b:
            r14 = 3
            goto L_0x013b
        L_0x011d:
            boolean r14 = r12.equals(r6)
            if (r14 != 0) goto L_0x0124
            goto L_0x00ce
        L_0x0124:
            r14 = 2
            goto L_0x013b
        L_0x0126:
            java.lang.String r14 = "user_id"
            boolean r14 = r12.equals(r14)
            if (r14 != 0) goto L_0x012f
            goto L_0x00ce
        L_0x012f:
            r14 = 1
            goto L_0x013b
        L_0x0131:
            java.lang.String r14 = "replay_id"
            boolean r14 = r12.equals(r14)
            if (r14 != 0) goto L_0x013a
            goto L_0x00ce
        L_0x013a:
            r14 = 0
        L_0x013b:
            switch(r14) {
                case 0: goto L_0x018d;
                case 1: goto L_0x0187;
                case 2: goto L_0x0181;
                case 3: goto L_0x0179;
                case 4: goto L_0x0171;
                case 5: goto L_0x016b;
                case 6: goto L_0x015e;
                case 7: goto L_0x0156;
                case 8: goto L_0x0150;
                case 9: goto L_0x014a;
                default: goto L_0x013e;
            }
        L_0x013e:
            if (r4 != 0) goto L_0x0145
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
        L_0x0145:
            r0.y0(r1, r4, r12)
            goto L_0x00b8
        L_0x014a:
            java.lang.String r11 = r54.x0()
            goto L_0x00b8
        L_0x0150:
            java.lang.String r7 = r54.w0()
            goto L_0x00b8
        L_0x0156:
            java.lang.String r12 = r54.x0()
            r21 = r12
            goto L_0x00b8
        L_0x015e:
            io.sentry.protocol.t r12 = new io.sentry.protocol.t
            java.lang.String r14 = r54.w0()
            r12.<init>(r14)
            r20 = r12
            goto L_0x00b8
        L_0x016b:
            java.lang.String r3 = r54.x0()
            goto L_0x00b8
        L_0x0171:
            java.lang.String r12 = r54.x0()
            r19 = r12
            goto L_0x00b8
        L_0x0179:
            java.lang.String r12 = r54.x0()
            r24 = r12
            goto L_0x00b8
        L_0x0181:
            java.lang.String r9 = r54.x0()
            goto L_0x00b8
        L_0x0187:
            java.lang.String r10 = r54.x0()
            goto L_0x00b8
        L_0x018d:
            io.sentry.protocol.t r12 = new io.sentry.protocol.t
            java.lang.String r14 = r54.w0()
            r12.<init>(r14)
            r22 = r12
            goto L_0x00b8
        L_0x019a:
            if (r20 == 0) goto L_0x01bc
            if (r7 == 0) goto L_0x01b5
            io.sentry.C2 r1 = new io.sentry.C2
            r5 = r1
            r6 = r20
            r8 = r3
            r12 = r19
            r13 = r21
            r14 = r22
            r15 = r24
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1.f18030k = r4
            r54.n()
            return r1
        L_0x01b5:
            java.lang.String r0 = "public_key"
            java.lang.IllegalStateException r0 = e(r0, r1)
            throw r0
        L_0x01bc:
            java.lang.IllegalStateException r0 = e(r8, r1)
            throw r0
        L_0x01c1:
            java.lang.String r0 = r54.w0()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            io.sentry.A2 r0 = io.sentry.A2.valueOf(r0)
            return r0
        L_0x01d0:
            io.sentry.z2 r1 = new io.sentry.z2
            java.lang.String r0 = r54.w0()
            r1.<init>(r0)
            return r1
        L_0x01da:
            io.sentry.x2 r0 = b(r54, r55)
            return r0
        L_0x01df:
            r54.e()
            r4 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r19 = 0
            r20 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
        L_0x01f9:
            io.sentry.vendor.gson.stream.b r3 = r54.A0()
            io.sentry.vendor.gson.stream.b r13 = io.sentry.vendor.gson.stream.b.NAME
            if (r3 != r13) goto L_0x049f
            java.lang.String r3 = r54.t0()
            r3.getClass()
            int r13 = r3.hashCode()
            switch(r13) {
                case -1992012396: goto L_0x0284;
                case -1897185151: goto L_0x0279;
                case -1294635157: goto L_0x026e;
                case -892481550: goto L_0x0263;
                case 99455: goto L_0x0258;
                case 113759: goto L_0x024d;
                case 113870: goto L_0x0242;
                case 3237136: goto L_0x0237;
                case 55126294: goto L_0x022c;
                case 93152418: goto L_0x021f;
                case 213717026: goto L_0x0212;
                default: goto L_0x020f;
            }
        L_0x020f:
            r13 = -1
            goto L_0x028e
        L_0x0212:
            java.lang.String r13 = "abnormal_mechanism"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x021b
            goto L_0x020f
        L_0x021b:
            r13 = 10
            goto L_0x028e
        L_0x021f:
            java.lang.String r13 = "attrs"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0228
            goto L_0x020f
        L_0x0228:
            r13 = 9
            goto L_0x028e
        L_0x022c:
            boolean r13 = r3.equals(r10)
            if (r13 != 0) goto L_0x0233
            goto L_0x020f
        L_0x0233:
            r13 = 8
            goto L_0x028e
        L_0x0237:
            java.lang.String r13 = "init"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0240
            goto L_0x020f
        L_0x0240:
            r13 = 7
            goto L_0x028e
        L_0x0242:
            java.lang.String r13 = "sid"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x024b
            goto L_0x020f
        L_0x024b:
            r13 = 6
            goto L_0x028e
        L_0x024d:
            java.lang.String r13 = "seq"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0256
            goto L_0x020f
        L_0x0256:
            r13 = 5
            goto L_0x028e
        L_0x0258:
            java.lang.String r13 = "did"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0261
            goto L_0x020f
        L_0x0261:
            r13 = 4
            goto L_0x028e
        L_0x0263:
            java.lang.String r13 = "status"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x026c
            goto L_0x020f
        L_0x026c:
            r13 = 3
            goto L_0x028e
        L_0x026e:
            java.lang.String r13 = "errors"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0277
            goto L_0x020f
        L_0x0277:
            r13 = 2
            goto L_0x028e
        L_0x0279:
            java.lang.String r13 = "started"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x0282
            goto L_0x020f
        L_0x0282:
            r13 = 1
            goto L_0x028e
        L_0x0284:
            java.lang.String r13 = "duration"
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L_0x028d
            goto L_0x020f
        L_0x028d:
            r13 = 0
        L_0x028e:
            switch(r13) {
                case 0: goto L_0x0493;
                case 1: goto L_0x048a;
                case 2: goto L_0x0481;
                case 3: goto L_0x046f;
                case 4: goto L_0x0467;
                case 5: goto L_0x045f;
                case 6: goto L_0x0435;
                case 7: goto L_0x042b;
                case 8: goto L_0x0421;
                case 9: goto L_0x02a5;
                case 10: goto L_0x029d;
                default: goto L_0x0291;
            }
        L_0x0291:
            if (r9 != 0) goto L_0x0298
            java.util.concurrent.ConcurrentHashMap r9 = new java.util.concurrent.ConcurrentHashMap
            r9.<init>()
        L_0x0298:
            r0.y0(r1, r9, r3)
            goto L_0x049b
        L_0x029d:
            java.lang.String r3 = r54.x0()
            r30 = r3
            goto L_0x049b
        L_0x02a5:
            r54.e()
        L_0x02a8:
            io.sentry.vendor.gson.stream.b r3 = r54.A0()
            io.sentry.vendor.gson.stream.b r13 = io.sentry.vendor.gson.stream.b.NAME
            if (r3 != r13) goto L_0x0416
            java.lang.String r3 = r54.t0()
            r3.getClass()
            int r13 = r3.hashCode()
            switch(r13) {
                case -85904877: goto L_0x02df;
                case 1090594823: goto L_0x02d6;
                case 1480014044: goto L_0x02cb;
                case 1917799825: goto L_0x02c0;
                default: goto L_0x02be;
            }
        L_0x02be:
            r3 = -1
            goto L_0x02e7
        L_0x02c0:
            java.lang.String r13 = "user_agent"
            boolean r3 = r3.equals(r13)
            if (r3 != 0) goto L_0x02c9
            goto L_0x02be
        L_0x02c9:
            r3 = 3
            goto L_0x02e7
        L_0x02cb:
            java.lang.String r13 = "ip_address"
            boolean r3 = r3.equals(r13)
            if (r3 != 0) goto L_0x02d4
            goto L_0x02be
        L_0x02d4:
            r3 = 2
            goto L_0x02e7
        L_0x02d6:
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x02dd
            goto L_0x02be
        L_0x02dd:
            r3 = 1
            goto L_0x02e7
        L_0x02df:
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L_0x02e6
            goto L_0x02be
        L_0x02e6:
            r3 = 0
        L_0x02e7:
            switch(r3) {
                case 0: goto L_0x0406;
                case 1: goto L_0x03fb;
                case 2: goto L_0x03f0;
                case 3: goto L_0x03e5;
                default: goto L_0x02ea;
            }
        L_0x02ea:
            int r3 = r0.f19533a
            switch(r3) {
                case 0: goto L_0x02f5;
                default: goto L_0x02ef;
            }
        L_0x02ef:
            r33 = r9
            r9 = 9
            goto L_0x0410
        L_0x02f5:
            r3 = 0
        L_0x02f6:
            java.lang.Object r13 = r0.f19534b
            io.sentry.vendor.gson.stream.a r13 = (io.sentry.vendor.gson.stream.a) r13
            int r15 = r13.f19501h
            if (r15 != 0) goto L_0x0302
            int r15 = r13.p()
        L_0x0302:
            r2 = 3
            if (r15 != r2) goto L_0x0312
            r2 = 1
            r13.y0(r2)
            int r3 = r3 + r2
            r33 = r9
        L_0x030c:
            r2 = 0
            r9 = 9
            r15 = 1
            goto L_0x03c9
        L_0x0312:
            r2 = 1
            if (r15 != r2) goto L_0x031d
            r33 = r9
            r9 = 3
            r13.y0(r9)
            int r3 = r3 + r2
            goto L_0x030c
        L_0x031d:
            r33 = r9
            r9 = 4
            if (r15 != r9) goto L_0x032a
            int r9 = r13.f19505m
            int r9 = r9 - r2
            r13.f19505m = r9
        L_0x0327:
            int r3 = r3 + -1
            goto L_0x030c
        L_0x032a:
            r9 = 2
            if (r15 != r9) goto L_0x0333
            int r9 = r13.f19505m
            int r9 = r9 - r2
            r13.f19505m = r9
            goto L_0x0327
        L_0x0333:
            r2 = 12
            r9 = 14
            if (r15 == r9) goto L_0x036a
            r9 = 10
            if (r15 != r9) goto L_0x033e
            goto L_0x036a
        L_0x033e:
            r9 = 8
            if (r15 == r9) goto L_0x0364
            if (r15 != r2) goto L_0x0345
            goto L_0x0364
        L_0x0345:
            r2 = 9
            if (r15 == r2) goto L_0x035e
            r2 = 13
            if (r15 != r2) goto L_0x034e
            goto L_0x035e
        L_0x034e:
            r2 = 16
            if (r15 != r2) goto L_0x0359
            int r2 = r13.f19497d
            int r9 = r13.j
            int r2 = r2 + r9
            r13.f19497d = r2
        L_0x0359:
            r9 = 9
            r15 = 1
            goto L_0x03c8
        L_0x035e:
            r2 = 34
            r13.A0(r2)
            goto L_0x0359
        L_0x0364:
            r2 = 39
            r13.A0(r2)
            goto L_0x0359
        L_0x036a:
            r9 = 0
        L_0x036b:
            int r15 = r13.f19497d
            int r15 = r15 + r9
            int r2 = r13.f19498e
            if (r15 >= r2) goto L_0x03bb
            char[] r2 = r13.f19496c
            char r2 = r2[r15]
            r15 = 9
            if (r2 == r15) goto L_0x03b5
            r15 = 10
            if (r2 == r15) goto L_0x03b5
            r15 = 12
            if (r2 == r15) goto L_0x03b5
            r15 = 13
            if (r2 == r15) goto L_0x03b5
            r15 = 32
            if (r2 == r15) goto L_0x03b5
            r15 = 35
            if (r2 == r15) goto L_0x03b2
            r15 = 44
            if (r2 == r15) goto L_0x03b5
            r15 = 47
            if (r2 == r15) goto L_0x03b2
            r15 = 61
            if (r2 == r15) goto L_0x03b2
            r15 = 123(0x7b, float:1.72E-43)
            if (r2 == r15) goto L_0x03b5
            r15 = 125(0x7d, float:1.75E-43)
            if (r2 == r15) goto L_0x03b5
            r15 = 58
            if (r2 == r15) goto L_0x03b5
            r15 = 59
            if (r2 == r15) goto L_0x03b2
            switch(r2) {
                case 91: goto L_0x03b5;
                case 92: goto L_0x03b2;
                case 93: goto L_0x03b5;
                default: goto L_0x03ad;
            }
        L_0x03ad:
            r2 = 1
            int r9 = r9 + r2
            r2 = 12
            goto L_0x036b
        L_0x03b2:
            r13.n()
        L_0x03b5:
            int r2 = r13.f19497d
            int r2 = r2 + r9
            r13.f19497d = r2
            goto L_0x0359
        L_0x03bb:
            r2 = 12
            r9 = 9
            r13.f19497d = r15
            r15 = 1
            boolean r23 = r13.u(r15)
            if (r23 != 0) goto L_0x036a
        L_0x03c8:
            r2 = 0
        L_0x03c9:
            r13.f19501h = r2
            if (r3 != 0) goto L_0x03df
            int[] r2 = r13.f19507o
            int r3 = r13.f19505m
            int r3 = r3 - r15
            r23 = r2[r3]
            int r23 = r23 + 1
            r2[r3] = r23
            java.lang.String[] r2 = r13.f19506n
            java.lang.String r13 = "null"
            r2[r3] = r13
            goto L_0x0410
        L_0x03df:
            r2 = r53
            r9 = r33
            goto L_0x02f6
        L_0x03e5:
            r33 = r9
            r9 = 9
            java.lang.String r2 = r54.x0()
            r27 = r2
            goto L_0x0410
        L_0x03f0:
            r33 = r9
            r9 = 9
            java.lang.String r2 = r54.x0()
            r26 = r2
            goto L_0x0410
        L_0x03fb:
            r33 = r9
            r9 = 9
            java.lang.String r2 = r54.x0()
            r29 = r2
            goto L_0x0410
        L_0x0406:
            r33 = r9
            r9 = 9
            java.lang.String r2 = r54.x0()
            r28 = r2
        L_0x0410:
            r2 = r53
            r9 = r33
            goto L_0x02a8
        L_0x0416:
            r33 = r9
            r9 = 9
            r54.n()
        L_0x041d:
            r9 = r33
            goto L_0x049b
        L_0x0421:
            r33 = r9
            r9 = 9
            java.util.Date r2 = r54.r(r55)
            r7 = r2
            goto L_0x041d
        L_0x042b:
            r33 = r9
            r9 = 9
            java.lang.Boolean r2 = r54.p()
            r12 = r2
            goto L_0x041d
        L_0x0435:
            r33 = r9
            r9 = 9
            java.lang.String r2 = r54.x0()
            if (r2 == 0) goto L_0x0451
            int r3 = r2.length()
            r13 = 36
            if (r3 == r13) goto L_0x044f
            int r3 = r2.length()
            r13 = 32
            if (r3 != r13) goto L_0x0451
        L_0x044f:
            r11 = r2
            goto L_0x041d
        L_0x0451:
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            java.lang.String r13 = "%s sid is not valid."
            r15 = 1
            java.lang.Object[] r9 = new java.lang.Object[r15]
            r15 = 0
            r9[r15] = r2
            r1.h(r3, r13, r9)
            goto L_0x041d
        L_0x045f:
            r33 = r9
            java.lang.Long r2 = r54.r0()
            r14 = r2
            goto L_0x049b
        L_0x0467:
            r33 = r9
            java.lang.String r2 = r54.x0()
            r8 = r2
            goto L_0x049b
        L_0x046f:
            r33 = r9
            java.lang.String r2 = r54.x0()
            java.lang.String r2 = io.sentry.util.j.a(r2)
            if (r2 == 0) goto L_0x041d
            io.sentry.u2 r2 = io.sentry.u2.valueOf(r2)
            r4 = r2
            goto L_0x041d
        L_0x0481:
            r33 = r9
            java.lang.Integer r2 = r54.n0()
            r19 = r2
            goto L_0x049b
        L_0x048a:
            r33 = r9
            java.util.Date r2 = r54.r(r55)
            r20 = r2
            goto L_0x049b
        L_0x0493:
            r33 = r9
            java.lang.Double r2 = r54.u()
            r25 = r2
        L_0x049b:
            r2 = r53
            goto L_0x01f9
        L_0x049f:
            r33 = r9
            if (r4 == 0) goto L_0x04e1
            if (r20 == 0) goto L_0x04da
            if (r19 == 0) goto L_0x04d3
            if (r29 == 0) goto L_0x04ce
            io.sentry.v2 r1 = new io.sentry.v2
            int r2 = r19.intValue()
            r3 = r1
            r5 = r20
            r6 = r7
            r7 = r2
            r2 = r33
            r9 = r11
            r10 = r12
            r11 = r14
            r12 = r25
            r13 = r26
            r14 = r27
            r15 = r28
            r16 = r29
            r17 = r30
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1.f19491p = r2
            r54.n()
            return r1
        L_0x04ce:
            java.lang.IllegalStateException r0 = d(r5, r1)
            throw r0
        L_0x04d3:
            java.lang.String r0 = "errors"
            java.lang.IllegalStateException r0 = d(r0, r1)
            throw r0
        L_0x04da:
            java.lang.String r0 = "started"
            java.lang.IllegalStateException r0 = d(r0, r1)
            throw r0
        L_0x04e1:
            java.lang.String r0 = "status"
            java.lang.IllegalStateException r0 = d(r0, r1)
            throw r0
        L_0x04e8:
            java.lang.String r0 = r54.w0()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            io.sentry.n2 r0 = io.sentry.n2.valueOf(r0)
            return r0
        L_0x04f7:
            io.sentry.o2 r2 = new io.sentry.o2
            r2.<init>()
            r54.e()
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r20 = 0
        L_0x050a:
            io.sentry.vendor.gson.stream.b r14 = r54.A0()
            io.sentry.vendor.gson.stream.b r15 = io.sentry.vendor.gson.stream.b.NAME
            if (r14 != r15) goto L_0x05e7
            java.lang.String r14 = r54.t0()
            r14.getClass()
            int r15 = r14.hashCode()
            switch(r15) {
                case -454767501: goto L_0x0578;
                case -264026847: goto L_0x056d;
                case 3575610: goto L_0x0564;
                case 3598564: goto L_0x0559;
                case 55126294: goto L_0x0550;
                case 329864193: goto L_0x0545;
                case 724602046: goto L_0x053a;
                case 1055447186: goto L_0x052f;
                case 1077649831: goto L_0x0523;
                default: goto L_0x0520;
            }
        L_0x0520:
            r15 = -1
            goto L_0x0582
        L_0x0523:
            java.lang.String r15 = "segment_id"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x052c
            goto L_0x0520
        L_0x052c:
            r15 = 8
            goto L_0x0582
        L_0x052f:
            java.lang.String r15 = "replay_type"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0538
            goto L_0x0520
        L_0x0538:
            r15 = 7
            goto L_0x0582
        L_0x053a:
            java.lang.String r15 = "trace_ids"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0543
            goto L_0x0520
        L_0x0543:
            r15 = 6
            goto L_0x0582
        L_0x0545:
            java.lang.String r15 = "error_ids"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x054e
            goto L_0x0520
        L_0x054e:
            r15 = 5
            goto L_0x0582
        L_0x0550:
            boolean r15 = r14.equals(r10)
            if (r15 != 0) goto L_0x0557
            goto L_0x0520
        L_0x0557:
            r15 = 4
            goto L_0x0582
        L_0x0559:
            java.lang.String r15 = "urls"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0562
            goto L_0x0520
        L_0x0562:
            r15 = 3
            goto L_0x0582
        L_0x0564:
            boolean r15 = r14.equals(r7)
            if (r15 != 0) goto L_0x056b
            goto L_0x0520
        L_0x056b:
            r15 = 2
            goto L_0x0582
        L_0x056d:
            java.lang.String r15 = "replay_start_timestamp"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0576
            goto L_0x0520
        L_0x0576:
            r15 = 1
            goto L_0x0582
        L_0x0578:
            java.lang.String r15 = "replay_id"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0581
            goto L_0x0520
        L_0x0581:
            r15 = 0
        L_0x0582:
            switch(r15) {
                case 0: goto L_0x05d8;
                case 1: goto L_0x05d2;
                case 2: goto L_0x05cc;
                case 3: goto L_0x05c4;
                case 4: goto L_0x05be;
                case 5: goto L_0x05b6;
                case 6: goto L_0x05ae;
                case 7: goto L_0x059f;
                case 8: goto L_0x0597;
                default: goto L_0x0585;
            }
        L_0x0585:
            boolean r15 = l1.C1393f.g(r2, r14, r0, r1)
            if (r15 != 0) goto L_0x050a
            if (r5 != 0) goto L_0x0592
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L_0x0592:
            r0.y0(r1, r5, r14)
            goto L_0x050a
        L_0x0597:
            java.lang.Integer r14 = r54.n0()
            r20 = r14
            goto L_0x050a
        L_0x059f:
            io.sentry.d r3 = new io.sentry.d
            r14 = 18
            r3.<init>(r14)
            java.lang.Object r3 = r0.v0(r1, r3)
            io.sentry.n2 r3 = (io.sentry.n2) r3
            goto L_0x050a
        L_0x05ae:
            java.lang.Object r13 = r54.u0()
            java.util.List r13 = (java.util.List) r13
            goto L_0x050a
        L_0x05b6:
            java.lang.Object r11 = r54.u0()
            java.util.List r11 = (java.util.List) r11
            goto L_0x050a
        L_0x05be:
            java.util.Date r4 = r54.r(r55)
            goto L_0x050a
        L_0x05c4:
            java.lang.Object r9 = r54.u0()
            java.util.List r9 = (java.util.List) r9
            goto L_0x050a
        L_0x05cc:
            java.lang.String r12 = r54.x0()
            goto L_0x050a
        L_0x05d2:
            java.util.Date r8 = r54.r(r55)
            goto L_0x050a
        L_0x05d8:
            io.sentry.clientreport.a r6 = new io.sentry.clientreport.a
            r14 = 22
            r6.<init>(r14)
            java.lang.Object r6 = r0.v0(r1, r6)
            io.sentry.protocol.t r6 = (io.sentry.protocol.t) r6
            goto L_0x050a
        L_0x05e7:
            r54.n()
            if (r12 == 0) goto L_0x05ee
            r2.f19057q = r12
        L_0x05ee:
            if (r3 == 0) goto L_0x05f2
            r2.f19058r = r3
        L_0x05f2:
            if (r20 == 0) goto L_0x05fa
            int r0 = r20.intValue()
            r2.f19060t = r0
        L_0x05fa:
            if (r4 == 0) goto L_0x05fe
            r2.f19061u = r4
        L_0x05fe:
            r2.f19059s = r6
            r2.f19062v = r8
            r2.f19063w = r9
            r2.x = r11
            r2.f19064y = r13
            r2.f19065z = r5
            return r2
        L_0x060b:
            java.lang.String r0 = r54.w0()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            io.sentry.W1 r0 = io.sentry.W1.valueOf(r0)
            return r0
        L_0x061a:
            r54.e()
            r2 = 0
            r12 = 0
        L_0x061f:
            io.sentry.vendor.gson.stream.b r3 = r54.A0()
            io.sentry.vendor.gson.stream.b r4 = io.sentry.vendor.gson.stream.b.NAME
            if (r3 != r4) goto L_0x0650
            java.lang.String r3 = r54.t0()
            r3.getClass()
            java.lang.String r4 = "items"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0643
            if (r2 != 0) goto L_0x063d
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
        L_0x063d:
            r0.y0(r1, r2, r3)
            r4 = 13
            goto L_0x061f
        L_0x0643:
            io.sentry.d r3 = new io.sentry.d
            r4 = 13
            r3.<init>(r4)
            java.util.ArrayList r3 = r0.p0(r1, r3)
            r12 = r3
            goto L_0x061f
        L_0x0650:
            r54.n()
            if (r12 == 0) goto L_0x065e
            io.sentry.V1 r0 = new io.sentry.V1
            r1 = 0
            r0.<init>(r12, r1)
            r0.f18175c = r2
            return r0
        L_0x065e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"items\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x066b:
            r54.e()
            r2 = 0
            r3 = 0
            r12 = 0
        L_0x0671:
            io.sentry.vendor.gson.stream.b r4 = r54.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x06a4
            java.lang.String r4 = r54.t0()
            r4.getClass()
            boolean r5 = r4.equals(r7)
            if (r5 != 0) goto L_0x069e
            java.lang.String r5 = "value"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0699
            if (r3 != 0) goto L_0x0695
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L_0x0695:
            r0.y0(r1, r3, r4)
            goto L_0x0671
        L_0x0699:
            java.lang.Object r2 = r54.u0()
            goto L_0x0671
        L_0x069e:
            java.lang.String r4 = r54.x0()
            r12 = r4
            goto L_0x0671
        L_0x06a4:
            r54.n()
            if (r12 == 0) goto L_0x06c6
            io.sentry.protocol.j r0 = new io.sentry.protocol.j
            r0.<init>()
            r0.f19191b = r12
            if (r2 == 0) goto L_0x06c1
            java.lang.String r1 = "string"
            boolean r1 = r12.equals(r1)
            if (r1 == 0) goto L_0x06c1
            java.lang.String r1 = r2.toString()
            r0.f19192c = r1
            goto L_0x06c3
        L_0x06c1:
            r0.f19192c = r2
        L_0x06c3:
            r0.f19193d = r3
            return r0
        L_0x06c6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"type\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x06d3:
            r54.e()
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r12 = 0
        L_0x06dd:
            io.sentry.vendor.gson.stream.b r9 = r54.A0()
            io.sentry.vendor.gson.stream.b r11 = io.sentry.vendor.gson.stream.b.NAME
            if (r9 != r11) goto L_0x0786
            java.lang.String r9 = r54.t0()
            r9.getClass()
            int r11 = r9.hashCode()
            switch(r11) {
                case -1615012149: goto L_0x0728;
                case 3029410: goto L_0x071d;
                case 55126294: goto L_0x0714;
                case 102865796: goto L_0x0709;
                case 405645655: goto L_0x06fe;
                case 1270300245: goto L_0x06f5;
                default: goto L_0x06f3;
            }
        L_0x06f3:
            r11 = -1
            goto L_0x0732
        L_0x06f5:
            boolean r11 = r9.equals(r8)
            if (r11 != 0) goto L_0x06fc
            goto L_0x06f3
        L_0x06fc:
            r11 = 5
            goto L_0x0732
        L_0x06fe:
            java.lang.String r11 = "attributes"
            boolean r11 = r9.equals(r11)
            if (r11 != 0) goto L_0x0707
            goto L_0x06f3
        L_0x0707:
            r11 = 4
            goto L_0x0732
        L_0x0709:
            java.lang.String r11 = "level"
            boolean r11 = r9.equals(r11)
            if (r11 != 0) goto L_0x0712
            goto L_0x06f3
        L_0x0712:
            r11 = 3
            goto L_0x0732
        L_0x0714:
            boolean r11 = r9.equals(r10)
            if (r11 != 0) goto L_0x071b
            goto L_0x06f3
        L_0x071b:
            r11 = 2
            goto L_0x0732
        L_0x071d:
            java.lang.String r11 = "body"
            boolean r11 = r9.equals(r11)
            if (r11 != 0) goto L_0x0726
            goto L_0x06f3
        L_0x0726:
            r11 = 1
            goto L_0x0732
        L_0x0728:
            java.lang.String r11 = "severity_number"
            boolean r11 = r9.equals(r11)
            if (r11 != 0) goto L_0x0731
            goto L_0x06f3
        L_0x0731:
            r11 = 0
        L_0x0732:
            switch(r11) {
                case 0: goto L_0x077e;
                case 1: goto L_0x0776;
                case 2: goto L_0x076e;
                case 3: goto L_0x075d;
                case 4: goto L_0x0751;
                case 5: goto L_0x0742;
                default: goto L_0x0735;
            }
        L_0x0735:
            if (r4 != 0) goto L_0x073c
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
        L_0x073c:
            r0.y0(r1, r4, r9)
        L_0x073f:
            r9 = 14
            goto L_0x06dd
        L_0x0742:
            io.sentry.clientreport.a r9 = new io.sentry.clientreport.a
            r11 = 22
            r9.<init>(r11)
            java.lang.Object r9 = r0.v0(r1, r9)
            io.sentry.protocol.t r9 = (io.sentry.protocol.t) r9
            r12 = r9
            goto L_0x073f
        L_0x0751:
            io.sentry.d r6 = new io.sentry.d
            r9 = 14
            r6.<init>(r9)
            java.util.HashMap r6 = r0.s0(r1, r6)
            goto L_0x06dd
        L_0x075d:
            r9 = 14
            io.sentry.d r5 = new io.sentry.d
            r11 = 16
            r5.<init>(r11)
            java.lang.Object r5 = r0.v0(r1, r5)
            io.sentry.W1 r5 = (io.sentry.W1) r5
            goto L_0x06dd
        L_0x076e:
            r9 = 14
            java.lang.Double r2 = r54.u()
            goto L_0x06dd
        L_0x0776:
            r9 = 14
            java.lang.String r3 = r54.x0()
            goto L_0x06dd
        L_0x077e:
            r9 = 14
            java.lang.Integer r7 = r54.n0()
            goto L_0x06dd
        L_0x0786:
            r54.n()
            if (r12 == 0) goto L_0x07cc
            if (r2 == 0) goto L_0x07bf
            if (r3 == 0) goto L_0x07b2
            if (r5 == 0) goto L_0x07a5
            io.sentry.U1 r0 = new io.sentry.U1
            r0.<init>()
            r0.f18162a = r12
            r0.f18163b = r2
            r0.f18164c = r3
            r0.f18165d = r5
            r0.f18167f = r6
            r0.f18166e = r7
            r0.f18168g = r4
            return r0
        L_0x07a5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"level\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x07b2:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"body\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x07bf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"timestamp\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x07cc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"trace_id\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x07d9:
            io.sentry.T1 r2 = new io.sentry.T1
            r2.<init>()
            r54.e()
            r12 = 0
        L_0x07e2:
            io.sentry.vendor.gson.stream.b r3 = r54.A0()
            io.sentry.vendor.gson.stream.b r4 = io.sentry.vendor.gson.stream.b.NAME
            if (r3 != r4) goto L_0x085f
            java.lang.String r3 = r54.t0()
            r3.getClass()
            int r4 = r3.hashCode()
            switch(r4) {
                case -1877165340: goto L_0x0824;
                case -1562235024: goto L_0x0819;
                case -1147692044: goto L_0x080e;
                case -290474766: goto L_0x0803;
                case 3575610: goto L_0x07fa;
                default: goto L_0x07f8;
            }
        L_0x07f8:
            r4 = -1
            goto L_0x082e
        L_0x07fa:
            boolean r4 = r3.equals(r7)
            if (r4 != 0) goto L_0x0801
            goto L_0x07f8
        L_0x0801:
            r4 = 4
            goto L_0x082e
        L_0x0803:
            java.lang.String r4 = "class_name"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x080c
            goto L_0x07f8
        L_0x080c:
            r4 = 3
            goto L_0x082e
        L_0x080e:
            java.lang.String r4 = "address"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0817
            goto L_0x07f8
        L_0x0817:
            r4 = 2
            goto L_0x082e
        L_0x0819:
            java.lang.String r4 = "thread_id"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0822
            goto L_0x07f8
        L_0x0822:
            r4 = 1
            goto L_0x082e
        L_0x0824:
            java.lang.String r4 = "package_name"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x082d
            goto L_0x07f8
        L_0x082d:
            r4 = 0
        L_0x082e:
            switch(r4) {
                case 0: goto L_0x0858;
                case 1: goto L_0x0851;
                case 2: goto L_0x084a;
                case 3: goto L_0x0843;
                case 4: goto L_0x083c;
                default: goto L_0x0831;
            }
        L_0x0831:
            if (r12 != 0) goto L_0x0838
            java.util.concurrent.ConcurrentHashMap r12 = new java.util.concurrent.ConcurrentHashMap
            r12.<init>()
        L_0x0838:
            r0.y0(r1, r12, r3)
            goto L_0x07e2
        L_0x083c:
            int r3 = r54.y()
            r2.f18155a = r3
            goto L_0x07e2
        L_0x0843:
            java.lang.String r3 = r54.x0()
            r2.f18158d = r3
            goto L_0x07e2
        L_0x084a:
            java.lang.String r3 = r54.x0()
            r2.f18156b = r3
            goto L_0x07e2
        L_0x0851:
            java.lang.Long r3 = r54.r0()
            r2.f18159e = r3
            goto L_0x07e2
        L_0x0858:
            java.lang.String r3 = r54.x0()
            r2.f18157c = r3
            goto L_0x07e2
        L_0x085f:
            r2.f18160f = r12
            r54.n()
            return r2
        L_0x0865:
            java.lang.String r0 = r54.w0()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            io.sentry.S1 r0 = io.sentry.S1.valueOf(r0)
            return r0
        L_0x0874:
            java.lang.String r0 = r54.w0()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            io.sentry.R1 r0 = io.sentry.R1.valueOfLabel(r0)
            return r0
        L_0x0883:
            r54.e()
            io.sentry.M1 r2 = new io.sentry.M1
            r2.<init>()
            r12 = 0
        L_0x088c:
            io.sentry.vendor.gson.stream.b r3 = r54.A0()
            io.sentry.vendor.gson.stream.b r4 = io.sentry.vendor.gson.stream.b.NAME
            if (r3 != r4) goto L_0x09b4
            java.lang.String r3 = r54.t0()
            r3.getClass()
            int r4 = r3.hashCode()
            switch(r4) {
                case -1375934236: goto L_0x08fc;
                case -1337936983: goto L_0x08f1;
                case -1097337456: goto L_0x08e6;
                case 55126294: goto L_0x08dd;
                case 102865796: goto L_0x08d2;
                case 954925063: goto L_0x08c7;
                case 1227433863: goto L_0x08bc;
                case 1481625679: goto L_0x08b1;
                case 2141246174: goto L_0x08a5;
                default: goto L_0x08a2;
            }
        L_0x08a2:
            r4 = -1
            goto L_0x0906
        L_0x08a5:
            java.lang.String r4 = "transaction"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x08ae
            goto L_0x08a2
        L_0x08ae:
            r4 = 8
            goto L_0x0906
        L_0x08b1:
            java.lang.String r4 = "exception"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x08ba
            goto L_0x08a2
        L_0x08ba:
            r4 = 7
            goto L_0x0906
        L_0x08bc:
            java.lang.String r4 = "modules"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x08c5
            goto L_0x08a2
        L_0x08c5:
            r4 = 6
            goto L_0x0906
        L_0x08c7:
            java.lang.String r4 = "message"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x08d0
            goto L_0x08a2
        L_0x08d0:
            r4 = 5
            goto L_0x0906
        L_0x08d2:
            java.lang.String r4 = "level"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x08db
            goto L_0x08a2
        L_0x08db:
            r4 = 4
            goto L_0x0906
        L_0x08dd:
            boolean r4 = r3.equals(r10)
            if (r4 != 0) goto L_0x08e4
            goto L_0x08a2
        L_0x08e4:
            r4 = 3
            goto L_0x0906
        L_0x08e6:
            java.lang.String r4 = "logger"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x08ef
            goto L_0x08a2
        L_0x08ef:
            r4 = 2
            goto L_0x0906
        L_0x08f1:
            java.lang.String r4 = "threads"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x08fa
            goto L_0x08a2
        L_0x08fa:
            r4 = 1
            goto L_0x0906
        L_0x08fc:
            java.lang.String r4 = "fingerprint"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0905
            goto L_0x08a2
        L_0x0905:
            r4 = 0
        L_0x0906:
            switch(r4) {
                case 0: goto L_0x09a6;
                case 1: goto L_0x0987;
                case 2: goto L_0x097d;
                case 3: goto L_0x0971;
                case 4: goto L_0x095e;
                case 5: goto L_0x094d;
                case 6: goto L_0x0940;
                case 7: goto L_0x0924;
                case 8: goto L_0x091d;
                default: goto L_0x0909;
            }
        L_0x0909:
            boolean r4 = l1.C1393f.g(r2, r3, r0, r1)
            if (r4 != 0) goto L_0x0919
            if (r12 != 0) goto L_0x0916
            java.util.concurrent.ConcurrentHashMap r12 = new java.util.concurrent.ConcurrentHashMap
            r12.<init>()
        L_0x0916:
            r0.y0(r1, r12, r3)
        L_0x0919:
            r5 = 16
            goto L_0x088c
        L_0x091d:
            java.lang.String r3 = r54.x0()
            r2.f18125v = r3
            goto L_0x0919
        L_0x0924:
            r54.e()
            r54.t0()
            V1.c r3 = new V1.c
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r5 = 21
            r4.<init>(r5)
            java.util.ArrayList r4 = r0.p0(r1, r4)
            r3.<init>((java.util.List) r4)
            r2.f18123t = r3
            r54.n()
            goto L_0x0919
        L_0x0940:
            java.lang.Object r3 = r54.u0()
            java.util.Map r3 = (java.util.Map) r3
            java.util.concurrent.ConcurrentHashMap r3 = c1.K.s(r3)
            r2.f18127y = r3
            goto L_0x0919
        L_0x094d:
            io.sentry.clientreport.a r3 = new io.sentry.clientreport.a
            r5 = 16
            r3.<init>(r5)
            java.lang.Object r3 = r0.v0(r1, r3)
            io.sentry.protocol.l r3 = (io.sentry.protocol.l) r3
            r2.f18120q = r3
            goto L_0x088c
        L_0x095e:
            r5 = 16
            io.sentry.d r3 = new io.sentry.d
            r4 = 11
            r3.<init>(r4)
            java.lang.Object r3 = r0.v0(r1, r3)
            io.sentry.S1 r3 = (io.sentry.S1) r3
            r2.f18124u = r3
            goto L_0x088c
        L_0x0971:
            r5 = 16
            java.util.Date r3 = r54.r(r55)
            if (r3 == 0) goto L_0x088c
            r2.f18119p = r3
            goto L_0x088c
        L_0x097d:
            r5 = 16
            java.lang.String r3 = r54.x0()
            r2.f18121r = r3
            goto L_0x088c
        L_0x0987:
            r5 = 16
            r54.e()
            r54.t0()
            V1.c r3 = new V1.c
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r6 = 28
            r4.<init>(r6)
            java.util.ArrayList r4 = r0.p0(r1, r4)
            r3.<init>((java.util.List) r4)
            r2.f18122s = r3
            r54.n()
            goto L_0x088c
        L_0x09a6:
            r5 = 16
            java.lang.Object r3 = r54.u0()
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L_0x088c
            r2.f18126w = r3
            goto L_0x088c
        L_0x09b4:
            r2.x = r12
            r54.n()
            return r2
        L_0x09ba:
            r54.e()
            r12 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
        L_0x09cc:
            io.sentry.vendor.gson.stream.b r2 = r54.A0()
            io.sentry.vendor.gson.stream.b r3 = io.sentry.vendor.gson.stream.b.NAME
            if (r2 != r3) goto L_0x0a85
            java.lang.String r2 = r54.t0()
            r2.getClass()
            int r3 = r2.hashCode()
            switch(r3) {
                case -1966910237: goto L_0x0a24;
                case -1106363674: goto L_0x0a19;
                case -734768633: goto L_0x0a0e;
                case -672977706: goto L_0x0a03;
                case 3575610: goto L_0x09fa;
                case 831846208: goto L_0x09ef;
                case 1874684019: goto L_0x09e4;
                default: goto L_0x09e2;
            }
        L_0x09e2:
            r3 = -1
            goto L_0x0a2e
        L_0x09e4:
            java.lang.String r3 = "platform"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x09ed
            goto L_0x09e2
        L_0x09ed:
            r3 = 6
            goto L_0x0a2e
        L_0x09ef:
            java.lang.String r3 = "content_type"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x09f8
            goto L_0x09e2
        L_0x09f8:
            r3 = 5
            goto L_0x0a2e
        L_0x09fa:
            boolean r3 = r2.equals(r7)
            if (r3 != 0) goto L_0x0a01
            goto L_0x09e2
        L_0x0a01:
            r3 = 4
            goto L_0x0a2e
        L_0x0a03:
            java.lang.String r3 = "attachment_type"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0a0c
            goto L_0x09e2
        L_0x0a0c:
            r3 = 3
            goto L_0x0a2e
        L_0x0a0e:
            java.lang.String r3 = "filename"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0a17
            goto L_0x09e2
        L_0x0a17:
            r3 = 2
            goto L_0x0a2e
        L_0x0a19:
            java.lang.String r3 = "length"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0a22
            goto L_0x09e2
        L_0x0a22:
            r3 = 1
            goto L_0x0a2e
        L_0x0a24:
            java.lang.String r3 = "item_count"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0a2d
            goto L_0x09e2
        L_0x0a2d:
            r3 = 0
        L_0x0a2e:
            switch(r3) {
                case 0: goto L_0x0a7b;
                case 1: goto L_0x0a71;
                case 2: goto L_0x0a67;
                case 3: goto L_0x0a5d;
                case 4: goto L_0x0a4c;
                case 5: goto L_0x0a45;
                case 6: goto L_0x0a3e;
                default: goto L_0x0a31;
            }
        L_0x0a31:
            if (r12 != 0) goto L_0x0a38
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
        L_0x0a38:
            r0.y0(r1, r12, r2)
        L_0x0a3b:
            r3 = 10
            goto L_0x09cc
        L_0x0a3e:
            java.lang.String r2 = r54.x0()
            r39 = r2
            goto L_0x0a3b
        L_0x0a45:
            java.lang.String r2 = r54.x0()
            r36 = r2
            goto L_0x0a3b
        L_0x0a4c:
            io.sentry.d r2 = new io.sentry.d
            r3 = 10
            r2.<init>(r3)
            java.lang.Object r2 = r0.v0(r1, r2)
            io.sentry.R1 r2 = (io.sentry.R1) r2
            r34 = r2
            goto L_0x09cc
        L_0x0a5d:
            r3 = 10
            java.lang.String r2 = r54.x0()
            r38 = r2
            goto L_0x09cc
        L_0x0a67:
            r3 = 10
            java.lang.String r2 = r54.x0()
            r37 = r2
            goto L_0x09cc
        L_0x0a71:
            r3 = 10
            int r2 = r54.y()
            r35 = r2
            goto L_0x09cc
        L_0x0a7b:
            r3 = 10
            java.lang.Integer r2 = r54.n0()
            r40 = r2
            goto L_0x09cc
        L_0x0a85:
            if (r34 == 0) goto L_0x0a94
            io.sentry.L1 r1 = new io.sentry.L1
            r33 = r1
            r33.<init>((io.sentry.R1) r34, (int) r35, (java.lang.String) r36, (java.lang.String) r37, (java.lang.String) r38, (java.lang.String) r39, (java.lang.Integer) r40)
            r1.f18117i = r12
            r54.n()
            return r1
        L_0x0a94:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"type\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x0aa1:
            r54.e()
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r12 = 0
        L_0x0aa9:
            io.sentry.vendor.gson.stream.b r6 = r54.A0()
            io.sentry.vendor.gson.stream.b r7 = io.sentry.vendor.gson.stream.b.NAME
            if (r6 != r7) goto L_0x0b2b
            java.lang.String r6 = r54.t0()
            r6.getClass()
            int r7 = r6.hashCode()
            switch(r7) {
                case 113722: goto L_0x0ae2;
                case 110620997: goto L_0x0ad7;
                case 278118624: goto L_0x0acc;
                case 1980389946: goto L_0x0ac1;
                default: goto L_0x0abf;
            }
        L_0x0abf:
            r7 = -1
            goto L_0x0aec
        L_0x0ac1:
            java.lang.String r7 = "sent_at"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0aca
            goto L_0x0abf
        L_0x0aca:
            r7 = 3
            goto L_0x0aec
        L_0x0acc:
            java.lang.String r7 = "event_id"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0ad5
            goto L_0x0abf
        L_0x0ad5:
            r7 = 2
            goto L_0x0aec
        L_0x0ad7:
            java.lang.String r7 = "trace"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0ae0
            goto L_0x0abf
        L_0x0ae0:
            r7 = 1
            goto L_0x0aec
        L_0x0ae2:
            java.lang.String r7 = "sdk"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0aeb
            goto L_0x0abf
        L_0x0aeb:
            r7 = 0
        L_0x0aec:
            switch(r7) {
                case 0: goto L_0x0b1c;
                case 1: goto L_0x0b0e;
                case 2: goto L_0x0aff;
                case 3: goto L_0x0afa;
                default: goto L_0x0aef;
            }
        L_0x0aef:
            if (r5 != 0) goto L_0x0af6
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L_0x0af6:
            r0.y0(r1, r5, r6)
            goto L_0x0aa9
        L_0x0afa:
            java.util.Date r4 = r54.r(r55)
            goto L_0x0aa9
        L_0x0aff:
            io.sentry.clientreport.a r6 = new io.sentry.clientreport.a
            r7 = 22
            r6.<init>(r7)
            java.lang.Object r6 = r0.v0(r1, r6)
            io.sentry.protocol.t r6 = (io.sentry.protocol.t) r6
            r12 = r6
            goto L_0x0aa9
        L_0x0b0e:
            io.sentry.d r3 = new io.sentry.d
            r6 = 23
            r3.<init>(r6)
            java.lang.Object r3 = r0.v0(r1, r3)
            io.sentry.C2 r3 = (io.sentry.C2) r3
            goto L_0x0aa9
        L_0x0b1c:
            io.sentry.clientreport.a r2 = new io.sentry.clientreport.a
            r6 = 20
            r2.<init>(r6)
            java.lang.Object r2 = r0.v0(r1, r2)
            io.sentry.protocol.r r2 = (io.sentry.protocol.r) r2
            goto L_0x0aa9
        L_0x0b2b:
            io.sentry.G1 r1 = new io.sentry.G1
            r1.<init>(r12, r2, r3)
            r1.f18065d = r4
            r1.f18066e = r5
            r54.n()
            return r1
        L_0x0b38:
            r3 = 10
            r54.e()
            io.sentry.y1 r2 = new io.sentry.y1
            r2.<init>()
            r4 = 0
            r2.f19558c = r4
            r5 = 0
            r2.f19559d = r5
            r2.f19556a = r4
            r2.f19557b = r5
            r2.f19564i = r4
            r2.f19560e = r5
            r2.f19561f = r4
            r2.f19562g = r4
            io.sentry.c1 r5 = io.sentry.C1192c1.MANUAL
            r2.f19566l = r5
            r2.f19563h = r4
            r5 = 1
            r2.j = r5
            r2.f19565k = r4
            r12 = 0
        L_0x0b60:
            io.sentry.vendor.gson.stream.b r4 = r54.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0cc1
            java.lang.String r4 = r54.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case -801141276: goto L_0x0bfb;
                case -566246656: goto L_0x0bef;
                case -450071601: goto L_0x0be4;
                case -436975123: goto L_0x0bd9;
                case -116896685: goto L_0x0bce;
                case -104146616: goto L_0x0bc3;
                case -69617820: goto L_0x0bb8;
                case 401419348: goto L_0x0bad;
                case 1401020980: goto L_0x0ba0;
                case 1583866442: goto L_0x0b93;
                case 1653938779: goto L_0x0b86;
                case 2140552383: goto L_0x0b79;
                default: goto L_0x0b76;
            }
        L_0x0b76:
            r5 = -1
            goto L_0x0c06
        L_0x0b79:
            java.lang.String r5 = "profile_sample_rate"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0b82
            goto L_0x0b76
        L_0x0b82:
            r5 = 11
            goto L_0x0c06
        L_0x0b86:
            java.lang.String r5 = "trace_sample_rate"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0b8f
            goto L_0x0b76
        L_0x0b8f:
            r5 = 10
            goto L_0x0c06
        L_0x0b93:
            java.lang.String r5 = "profiling_traces_hz"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0b9c
            goto L_0x0b76
        L_0x0b9c:
            r5 = 9
            goto L_0x0c06
        L_0x0ba0:
            java.lang.String r5 = "continuous_profile_sampled"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0ba9
            goto L_0x0b76
        L_0x0ba9:
            r5 = 8
            goto L_0x0c06
        L_0x0bad:
            java.lang.String r5 = "profile_lifecycle"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0bb6
            goto L_0x0b76
        L_0x0bb6:
            r5 = 7
            goto L_0x0c06
        L_0x0bb8:
            java.lang.String r5 = "profile_sampled"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0bc1
            goto L_0x0b76
        L_0x0bc1:
            r5 = 6
            goto L_0x0c06
        L_0x0bc3:
            java.lang.String r5 = "is_start_profiler_on_app_start"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0bcc
            goto L_0x0b76
        L_0x0bcc:
            r5 = 5
            goto L_0x0c06
        L_0x0bce:
            java.lang.String r5 = "is_profiling_enabled"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0bd7
            goto L_0x0b76
        L_0x0bd7:
            r5 = 4
            goto L_0x0c06
        L_0x0bd9:
            java.lang.String r5 = "is_continuous_profiling_enabled"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0be2
            goto L_0x0b76
        L_0x0be2:
            r5 = 3
            goto L_0x0c06
        L_0x0be4:
            java.lang.String r5 = "profiling_traces_dir_path"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0bed
            goto L_0x0b76
        L_0x0bed:
            r5 = 2
            goto L_0x0c06
        L_0x0bef:
            java.lang.String r5 = "trace_sampled"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0bf9
            goto L_0x0b76
        L_0x0bf9:
            r5 = 1
            goto L_0x0c06
        L_0x0bfb:
            java.lang.String r5 = "is_enable_app_start_profiling"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0c05
            goto L_0x0b76
        L_0x0c05:
            r5 = 0
        L_0x0c06:
            switch(r5) {
                case 0: goto L_0x0cb3;
                case 1: goto L_0x0ca5;
                case 2: goto L_0x0c9b;
                case 3: goto L_0x0c8d;
                case 4: goto L_0x0c7f;
                case 5: goto L_0x0c71;
                case 6: goto L_0x0c63;
                case 7: goto L_0x0c45;
                case 8: goto L_0x0c37;
                case 9: goto L_0x0c29;
                case 10: goto L_0x0c1f;
                case 11: goto L_0x0c15;
                default: goto L_0x0c09;
            }
        L_0x0c09:
            if (r12 != 0) goto L_0x0c10
            java.util.concurrent.ConcurrentHashMap r12 = new java.util.concurrent.ConcurrentHashMap
            r12.<init>()
        L_0x0c10:
            r0.y0(r1, r12, r4)
            goto L_0x0b60
        L_0x0c15:
            java.lang.Double r4 = r54.u()
            if (r4 == 0) goto L_0x0b60
            r2.f19557b = r4
            goto L_0x0b60
        L_0x0c1f:
            java.lang.Double r4 = r54.u()
            if (r4 == 0) goto L_0x0b60
            r2.f19559d = r4
            goto L_0x0b60
        L_0x0c29:
            java.lang.Integer r4 = r54.n0()
            if (r4 == 0) goto L_0x0b60
            int r4 = r4.intValue()
            r2.f19563h = r4
            goto L_0x0b60
        L_0x0c37:
            java.lang.Boolean r4 = r54.p()
            if (r4 == 0) goto L_0x0b60
            boolean r4 = r4.booleanValue()
            r2.f19564i = r4
            goto L_0x0b60
        L_0x0c45:
            java.lang.String r4 = r54.x0()
            if (r4 == 0) goto L_0x0b60
            io.sentry.c1 r5 = io.sentry.C1192c1.valueOf(r4)     // Catch:{ IllegalArgumentException -> 0x0c53 }
            r2.f19566l = r5     // Catch:{ IllegalArgumentException -> 0x0c53 }
            goto L_0x0b60
        L_0x0c53:
            io.sentry.S1 r5 = io.sentry.S1.ERROR
            java.lang.String r6 = "Error when deserializing ProfileLifecycle: "
            java.lang.String r4 = r6.concat(r4)
            r6 = 0
            java.lang.Object[] r7 = new java.lang.Object[r6]
            r1.h(r5, r4, r7)
            goto L_0x0b60
        L_0x0c63:
            java.lang.Boolean r4 = r54.p()
            if (r4 == 0) goto L_0x0b60
            boolean r4 = r4.booleanValue()
            r2.f19556a = r4
            goto L_0x0b60
        L_0x0c71:
            java.lang.Boolean r4 = r54.p()
            if (r4 == 0) goto L_0x0b60
            boolean r4 = r4.booleanValue()
            r2.f19565k = r4
            goto L_0x0b60
        L_0x0c7f:
            java.lang.Boolean r4 = r54.p()
            if (r4 == 0) goto L_0x0b60
            boolean r4 = r4.booleanValue()
            r2.f19561f = r4
            goto L_0x0b60
        L_0x0c8d:
            java.lang.Boolean r4 = r54.p()
            if (r4 == 0) goto L_0x0b60
            boolean r4 = r4.booleanValue()
            r2.f19562g = r4
            goto L_0x0b60
        L_0x0c9b:
            java.lang.String r4 = r54.x0()
            if (r4 == 0) goto L_0x0b60
            r2.f19560e = r4
            goto L_0x0b60
        L_0x0ca5:
            java.lang.Boolean r4 = r54.p()
            if (r4 == 0) goto L_0x0b60
            boolean r4 = r4.booleanValue()
            r2.f19558c = r4
            goto L_0x0b60
        L_0x0cb3:
            java.lang.Boolean r4 = r54.p()
            if (r4 == 0) goto L_0x0b60
            boolean r4 = r4.booleanValue()
            r2.j = r4
            goto L_0x0b60
        L_0x0cc1:
            r2.f19567m = r12
            r54.n()
            return r2
        L_0x0cc7:
            io.sentry.i1 r2 = new io.sentry.i1
            r2.<init>()
            r54.e()
            r3 = 0
            r5 = 0
        L_0x0cd1:
            io.sentry.vendor.gson.stream.b r4 = r54.A0()
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r6) goto L_0x0cf8
            java.lang.String r4 = r54.t0()
            r4.getClass()
            java.lang.String r6 = "segment_id"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0cf3
            if (r5 != 0) goto L_0x0cef
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L_0x0cef:
            r0.y0(r1, r5, r4)
            goto L_0x0cd1
        L_0x0cf3:
            java.lang.Integer r3 = r54.n0()
            goto L_0x0cd1
        L_0x0cf8:
            r54.n()
            r4 = 1
            r0.B0(r4)
            java.lang.Object r4 = r54.u0()
            java.util.List r4 = (java.util.List) r4
            r6 = 0
            r0.B0(r6)
            if (r4 == 0) goto L_0x0e4d
            java.util.ArrayList r12 = new java.util.ArrayList
            int r0 = r4.size()
            r12.<init>(r0)
            java.util.Iterator r0 = r4.iterator()
        L_0x0d18:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0e4e
            java.lang.Object r4 = r0.next()
            boolean r6 = r4 instanceof java.util.Map
            if (r6 == 0) goto L_0x0e47
            java.util.Map r4 = (java.util.Map) r4
            io.sentry.x0 r6 = new io.sentry.x0
            r6.<init>((java.util.Map) r4)
            java.util.Set r8 = r4.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x0d35:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0e47
            java.lang.Object r9 = r8.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r10 = r9.getKey()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r9.getValue()
            boolean r10 = r10.equals(r7)
            if (r10 == 0) goto L_0x0e43
            io.sentry.rrweb.c[] r10 = io.sentry.rrweb.c.values()
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r9 = r10[r9]
            int[] r10 = io.sentry.C1212h1.f18965b
            int r11 = r9.ordinal()
            r10 = r10[r11]
            java.lang.String r11 = "data"
            r13 = 1
            if (r10 == r13) goto L_0x0def
            r14 = 2
            if (r10 == r14) goto L_0x0de6
            java.lang.String r14 = "Unsupported rrweb event type %s"
            r15 = 3
            if (r10 == r15) goto L_0x0d80
            io.sentry.S1 r10 = io.sentry.S1.DEBUG
            java.lang.Object[] r11 = new java.lang.Object[r13]
            r13 = 0
            r11[r13] = r9
            r1.h(r10, r14, r11)
        L_0x0d7c:
            r11 = 1
        L_0x0d7d:
            r21 = 0
            goto L_0x0d35
        L_0x0d80:
            java.lang.Object r10 = r4.get(r11)
            java.util.Map r10 = (java.util.Map) r10
            if (r10 != 0) goto L_0x0d8c
            java.util.Map r10 = java.util.Collections.emptyMap()
        L_0x0d8c:
            java.lang.String r11 = "tag"
            java.lang.Object r10 = r10.get(r11)
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L_0x0d7c
            int r11 = r10.hashCode()
            switch(r11) {
                case -226040934: goto L_0x0db5;
                case 112202875: goto L_0x0daa;
                case 1106718723: goto L_0x0d9f;
                default: goto L_0x0d9d;
            }
        L_0x0d9d:
            r10 = -1
            goto L_0x0dbf
        L_0x0d9f:
            java.lang.String r11 = "breadcrumb"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0da8
            goto L_0x0d9d
        L_0x0da8:
            r10 = 2
            goto L_0x0dbf
        L_0x0daa:
            java.lang.String r11 = "video"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0db3
            goto L_0x0d9d
        L_0x0db3:
            r10 = 1
            goto L_0x0dbf
        L_0x0db5:
            java.lang.String r11 = "performanceSpan"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0dbe
            goto L_0x0d9d
        L_0x0dbe:
            r10 = 0
        L_0x0dbf:
            switch(r10) {
                case 0: goto L_0x0dde;
                case 1: goto L_0x0dd6;
                case 2: goto L_0x0dce;
                default: goto L_0x0dc2;
            }
        L_0x0dc2:
            io.sentry.S1 r10 = io.sentry.S1.DEBUG
            r11 = 1
            java.lang.Object[] r13 = new java.lang.Object[r11]
            r11 = 0
            r13[r11] = r9
            r1.h(r10, r14, r13)
            goto L_0x0d7c
        L_0x0dce:
            io.sentry.rrweb.a r9 = io.sentry.protocol.D.b(r6, r1)
            r12.add(r9)
            goto L_0x0d7c
        L_0x0dd6:
            io.sentry.rrweb.m r9 = io.sentry.protocol.D.g(r6, r1)
            r12.add(r9)
            goto L_0x0d7c
        L_0x0dde:
            io.sentry.rrweb.l r9 = io.sentry.protocol.D.f(r6, r1)
            r12.add(r9)
            goto L_0x0d7c
        L_0x0de6:
            r15 = 3
            io.sentry.rrweb.j r9 = io.sentry.protocol.D.e(r6, r1)
            r12.add(r9)
            goto L_0x0d7c
        L_0x0def:
            r15 = 3
            java.lang.Object r9 = r4.get(r11)
            java.util.Map r9 = (java.util.Map) r9
            if (r9 != 0) goto L_0x0dfc
            java.util.Map r9 = java.util.Collections.emptyMap()
        L_0x0dfc:
            java.lang.String r10 = "source"
            java.lang.Object r9 = r9.get(r10)
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 == 0) goto L_0x0d7c
            io.sentry.rrweb.d[] r10 = io.sentry.rrweb.d.values()
            int r9 = r9.intValue()
            r9 = r10[r9]
            int[] r10 = io.sentry.C1212h1.f18964a
            int r11 = r9.ordinal()
            r10 = r10[r11]
            r11 = 1
            if (r10 == r11) goto L_0x0e38
            r13 = 2
            if (r10 == r13) goto L_0x0e2d
            io.sentry.S1 r10 = io.sentry.S1.DEBUG
            java.lang.String r13 = "Unsupported rrweb incremental snapshot type %s"
            java.lang.Object[] r14 = new java.lang.Object[r11]
            r21 = 0
            r14[r21] = r9
            r1.h(r10, r13, r14)
            goto L_0x0d35
        L_0x0e2d:
            r21 = 0
            io.sentry.rrweb.i r9 = io.sentry.protocol.D.d(r6, r1)
            r12.add(r9)
            goto L_0x0d35
        L_0x0e38:
            r21 = 0
            io.sentry.rrweb.g r9 = io.sentry.protocol.D.c(r6, r1)
            r12.add(r9)
            goto L_0x0d35
        L_0x0e43:
            r11 = 1
            r15 = 3
            goto L_0x0d7d
        L_0x0e47:
            r11 = 1
            r15 = 3
            r21 = 0
            goto L_0x0d18
        L_0x0e4d:
            r12 = 0
        L_0x0e4e:
            r2.f18986a = r3
            r2.f18987b = r12
            r2.f18988c = r5
            return r2
        L_0x0e55:
            r11 = 1
            r15 = 3
            r21 = 0
            r54.e()
            io.sentry.e1 r2 = new io.sentry.e1
            io.sentry.S0 r3 = io.sentry.S0.f18148a
            r4 = 0
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r2.<init>(r3, r4, r4)
            r12 = 0
        L_0x0e6a:
            io.sentry.vendor.gson.stream.b r3 = r54.A0()
            io.sentry.vendor.gson.stream.b r4 = io.sentry.vendor.gson.stream.b.NAME
            if (r3 != r4) goto L_0x0f1f
            java.lang.String r3 = r54.t0()
            r3.getClass()
            int r4 = r3.hashCode()
            switch(r4) {
                case -112372011: goto L_0x0ec2;
                case -84607876: goto L_0x0eb7;
                case 3355: goto L_0x0eac;
                case 3373707: goto L_0x0ea1;
                case 1270300245: goto L_0x0e98;
                case 1566648660: goto L_0x0e8d;
                case 1902256621: goto L_0x0e82;
                default: goto L_0x0e80;
            }
        L_0x0e80:
            r4 = -1
            goto L_0x0ecc
        L_0x0e82:
            java.lang.String r4 = "relative_cpu_start_ms"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0e8b
            goto L_0x0e80
        L_0x0e8b:
            r4 = 6
            goto L_0x0ecc
        L_0x0e8d:
            java.lang.String r4 = "relative_cpu_end_ms"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0e96
            goto L_0x0e80
        L_0x0e96:
            r4 = 5
            goto L_0x0ecc
        L_0x0e98:
            boolean r4 = r3.equals(r8)
            if (r4 != 0) goto L_0x0e9f
            goto L_0x0e80
        L_0x0e9f:
            r4 = 4
            goto L_0x0ecc
        L_0x0ea1:
            java.lang.String r4 = "name"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0eaa
            goto L_0x0e80
        L_0x0eaa:
            r4 = 3
            goto L_0x0ecc
        L_0x0eac:
            java.lang.String r4 = "id"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0eb5
            goto L_0x0e80
        L_0x0eb5:
            r4 = 2
            goto L_0x0ecc
        L_0x0eb7:
            java.lang.String r4 = "relative_end_ns"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0ec0
            goto L_0x0e80
        L_0x0ec0:
            r4 = 1
            goto L_0x0ecc
        L_0x0ec2:
            java.lang.String r4 = "relative_start_ns"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0ecb
            goto L_0x0e80
        L_0x0ecb:
            r4 = 0
        L_0x0ecc:
            switch(r4) {
                case 0: goto L_0x0f15;
                case 1: goto L_0x0f0b;
                case 2: goto L_0x0f01;
                case 3: goto L_0x0ef7;
                case 4: goto L_0x0eed;
                case 5: goto L_0x0ee3;
                case 6: goto L_0x0eda;
                default: goto L_0x0ecf;
            }
        L_0x0ecf:
            if (r12 != 0) goto L_0x0ed6
            java.util.concurrent.ConcurrentHashMap r12 = new java.util.concurrent.ConcurrentHashMap
            r12.<init>()
        L_0x0ed6:
            r0.y0(r1, r12, r3)
            goto L_0x0e6a
        L_0x0eda:
            java.lang.Long r3 = r54.r0()
            if (r3 == 0) goto L_0x0e6a
            r2.f18942f = r3
            goto L_0x0e6a
        L_0x0ee3:
            java.lang.Long r3 = r54.r0()
            if (r3 == 0) goto L_0x0e6a
            r2.f18943g = r3
            goto L_0x0e6a
        L_0x0eed:
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0e6a
            r2.f18938b = r3
            goto L_0x0e6a
        L_0x0ef7:
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0e6a
            r2.f18939c = r3
            goto L_0x0e6a
        L_0x0f01:
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0e6a
            r2.f18937a = r3
            goto L_0x0e6a
        L_0x0f0b:
            java.lang.Long r3 = r54.r0()
            if (r3 == 0) goto L_0x0e6a
            r2.f18941e = r3
            goto L_0x0e6a
        L_0x0f15:
            java.lang.Long r3 = r54.r0()
            if (r3 == 0) goto L_0x0e6a
            r2.f18940d = r3
            goto L_0x0e6a
        L_0x0f1f:
            r2.f18944h = r12
            r54.n()
            return r2
        L_0x0f25:
            r3 = 10
            r4 = 13
            r5 = 16
            r9 = 14
            r11 = 1
            r15 = 3
            r21 = 0
            r54.e()
            io.sentry.d1 r2 = new io.sentry.d1
            java.io.File r7 = new java.io.File
            java.lang.String r12 = "dummy"
            r7.<init>(r12)
            java.util.Date r34 = k4.u0.f()
            java.util.ArrayList r35 = new java.util.ArrayList
            r35.<init>()
            io.sentry.protocol.t r12 = io.sentry.protocol.t.f19249b
            java.lang.String r37 = r12.toString()
            io.sentry.x2 r13 = new io.sentry.x2
            io.sentry.z2 r14 = io.sentry.z2.f19575b
            java.lang.String r3 = "op"
            r4 = 0
            r13.<init>(r12, r14, r3, r4)
            io.sentry.protocol.t r3 = r13.f19542a
            java.lang.String r38 = r3.toString()
            io.sentry.G r3 = new io.sentry.G
            r12 = 2
            r3.<init>(r12)
            java.util.HashMap r12 = new java.util.HashMap
            r52 = r12
            r12.<init>()
            r50 = 0
            java.lang.String r51 = "normal"
            java.lang.String r36 = ""
            java.lang.String r39 = "0"
            r40 = 0
            java.lang.String r41 = ""
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r32 = r2
            r33 = r7
            r42 = r3
            r32.<init>(r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52)
            r12 = r4
        L_0x0f8d:
            io.sentry.vendor.gson.stream.b r3 = r54.A0()
            io.sentry.vendor.gson.stream.b r4 = io.sentry.vendor.gson.stream.b.NAME
            if (r3 != r4) goto L_0x123a
            java.lang.String r3 = r54.t0()
            r3.getClass()
            int r4 = r3.hashCode()
            switch(r4) {
                case -2133529830: goto L_0x10e6;
                case -1981468849: goto L_0x10da;
                case -1430655860: goto L_0x10ce;
                case -1172160413: goto L_0x10c2;
                case -1102636175: goto L_0x10b6;
                case -716656436: goto L_0x10aa;
                case -591076352: goto L_0x109e;
                case -512511455: goto L_0x1092;
                case -478065584: goto L_0x1084;
                case -362243017: goto L_0x1076;
                case -332426004: goto L_0x1068;
                case -212264198: goto L_0x105a;
                case -102985484: goto L_0x104c;
                case -102670958: goto L_0x103e;
                case -85904877: goto L_0x1032;
                case 55126294: goto L_0x1026;
                case 508853068: goto L_0x1019;
                case 796476189: goto L_0x100c;
                case 839674195: goto L_0x0fff;
                case 1010584092: goto L_0x0ff2;
                case 1052553990: goto L_0x0fe5;
                case 1163928186: goto L_0x0fd8;
                case 1270300245: goto L_0x0fcd;
                case 1874684019: goto L_0x0fc0;
                case 1953158756: goto L_0x0fb3;
                case 1954122069: goto L_0x0fa6;
                default: goto L_0x0fa3;
            }
        L_0x0fa3:
            r4 = -1
            goto L_0x10f1
        L_0x0fa6:
            java.lang.String r4 = "transactions"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0faf
            goto L_0x0fa3
        L_0x0faf:
            r4 = 25
            goto L_0x10f1
        L_0x0fb3:
            java.lang.String r4 = "sampled_profile"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0fbc
            goto L_0x0fa3
        L_0x0fbc:
            r4 = 24
            goto L_0x10f1
        L_0x0fc0:
            java.lang.String r4 = "platform"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0fc9
            goto L_0x0fa3
        L_0x0fc9:
            r4 = 23
            goto L_0x10f1
        L_0x0fcd:
            boolean r4 = r3.equals(r8)
            if (r4 != 0) goto L_0x0fd4
            goto L_0x0fa3
        L_0x0fd4:
            r4 = 22
            goto L_0x10f1
        L_0x0fd8:
            java.lang.String r4 = "truncation_reason"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0fe1
            goto L_0x0fa3
        L_0x0fe1:
            r4 = 21
            goto L_0x10f1
        L_0x0fe5:
            java.lang.String r4 = "device_os_version"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0fee
            goto L_0x0fa3
        L_0x0fee:
            r4 = 20
            goto L_0x10f1
        L_0x0ff2:
            java.lang.String r4 = "transaction_id"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0ffb
            goto L_0x0fa3
        L_0x0ffb:
            r4 = 19
            goto L_0x10f1
        L_0x0fff:
            java.lang.String r4 = "architecture"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1008
            goto L_0x0fa3
        L_0x1008:
            r4 = 18
            goto L_0x10f1
        L_0x100c:
            java.lang.String r4 = "device_os_name"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1015
            goto L_0x0fa3
        L_0x1015:
            r4 = 17
            goto L_0x10f1
        L_0x1019:
            java.lang.String r4 = "transaction_name"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1022
            goto L_0x0fa3
        L_0x1022:
            r4 = 16
            goto L_0x10f1
        L_0x1026:
            boolean r4 = r3.equals(r10)
            if (r4 != 0) goto L_0x102e
            goto L_0x0fa3
        L_0x102e:
            r4 = 15
            goto L_0x10f1
        L_0x1032:
            boolean r4 = r3.equals(r6)
            if (r4 != 0) goto L_0x103a
            goto L_0x0fa3
        L_0x103a:
            r4 = 14
            goto L_0x10f1
        L_0x103e:
            java.lang.String r4 = "version_name"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1048
            goto L_0x0fa3
        L_0x1048:
            r4 = 13
            goto L_0x10f1
        L_0x104c:
            java.lang.String r4 = "version_code"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1056
            goto L_0x0fa3
        L_0x1056:
            r4 = 12
            goto L_0x10f1
        L_0x105a:
            java.lang.String r4 = "device_cpu_frequencies"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1064
            goto L_0x0fa3
        L_0x1064:
            r4 = 11
            goto L_0x10f1
        L_0x1068:
            java.lang.String r4 = "device_physical_memory_bytes"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1072
            goto L_0x0fa3
        L_0x1072:
            r4 = 10
            goto L_0x10f1
        L_0x1076:
            java.lang.String r4 = "measurements"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1080
            goto L_0x0fa3
        L_0x1080:
            r4 = 9
            goto L_0x10f1
        L_0x1084:
            java.lang.String r4 = "duration_ns"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x108e
            goto L_0x0fa3
        L_0x108e:
            r4 = 8
            goto L_0x10f1
        L_0x1092:
            java.lang.String r4 = "device_is_emulator"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x109c
            goto L_0x0fa3
        L_0x109c:
            r4 = 7
            goto L_0x10f1
        L_0x109e:
            java.lang.String r4 = "device_model"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x10a8
            goto L_0x0fa3
        L_0x10a8:
            r4 = 6
            goto L_0x10f1
        L_0x10aa:
            java.lang.String r4 = "device_os_build_number"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x10b4
            goto L_0x0fa3
        L_0x10b4:
            r4 = 5
            goto L_0x10f1
        L_0x10b6:
            java.lang.String r4 = "profile_id"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x10c0
            goto L_0x0fa3
        L_0x10c0:
            r4 = 4
            goto L_0x10f1
        L_0x10c2:
            java.lang.String r4 = "device_locale"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x10cc
            goto L_0x0fa3
        L_0x10cc:
            r4 = 3
            goto L_0x10f1
        L_0x10ce:
            java.lang.String r4 = "build_id"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x10d8
            goto L_0x0fa3
        L_0x10d8:
            r4 = 2
            goto L_0x10f1
        L_0x10da:
            java.lang.String r4 = "android_api_level"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x10e4
            goto L_0x0fa3
        L_0x10e4:
            r4 = 1
            goto L_0x10f1
        L_0x10e6:
            java.lang.String r4 = "device_manufacturer"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x10f0
            goto L_0x0fa3
        L_0x10f0:
            r4 = 0
        L_0x10f1:
            switch(r4) {
                case 0: goto L_0x122f;
                case 1: goto L_0x1220;
                case 2: goto L_0x1215;
                case 3: goto L_0x120a;
                case 4: goto L_0x11ff;
                case 5: goto L_0x11f4;
                case 6: goto L_0x11e9;
                case 7: goto L_0x11da;
                case 8: goto L_0x11cf;
                case 9: goto L_0x11bb;
                case 10: goto L_0x11b0;
                case 11: goto L_0x11a3;
                case 12: goto L_0x1198;
                case 13: goto L_0x118d;
                case 14: goto L_0x1182;
                case 15: goto L_0x1177;
                case 16: goto L_0x116c;
                case 17: goto L_0x1161;
                case 18: goto L_0x1156;
                case 19: goto L_0x114b;
                case 20: goto L_0x1140;
                case 21: goto L_0x1135;
                case 22: goto L_0x112a;
                case 23: goto L_0x111f;
                case 24: goto L_0x1114;
                case 25: goto L_0x1101;
                default: goto L_0x10f4;
            }
        L_0x10f4:
            if (r12 != 0) goto L_0x10fb
            java.util.concurrent.ConcurrentHashMap r12 = new java.util.concurrent.ConcurrentHashMap
            r12.<init>()
        L_0x10fb:
            r0.y0(r1, r12, r3)
            r7 = 4
            goto L_0x0f8d
        L_0x1101:
            io.sentry.d r3 = new io.sentry.d
            r7 = 4
            r3.<init>(r7)
            java.util.ArrayList r3 = r0.p0(r1, r3)
            if (r3 == 0) goto L_0x0f8d
            java.util.ArrayList r4 = r2.f18918p
            r4.addAll(r3)
            goto L_0x0f8d
        L_0x1114:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18902B = r3
            goto L_0x0f8d
        L_0x111f:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18916n = r3
            goto L_0x0f8d
        L_0x112a:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18924v = r3
            goto L_0x0f8d
        L_0x1135:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18926y = r3
            goto L_0x0f8d
        L_0x1140:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18912i = r3
            goto L_0x0f8d
        L_0x114b:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18923u = r3
            goto L_0x0f8d
        L_0x1156:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18913k = r3
            goto L_0x0f8d
        L_0x1161:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18911h = r3
            goto L_0x0f8d
        L_0x116c:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18919q = r3
            goto L_0x0f8d
        L_0x1177:
            r7 = 4
            java.util.Date r3 = r54.r(r55)
            if (r3 == 0) goto L_0x0f8d
            r2.f18927z = r3
            goto L_0x0f8d
        L_0x1182:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.x = r3
            goto L_0x0f8d
        L_0x118d:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18922t = r3
            goto L_0x0f8d
        L_0x1198:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18921s = r3
            goto L_0x0f8d
        L_0x11a3:
            r7 = 4
            java.lang.Object r3 = r54.u0()
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L_0x0f8d
            r2.f18914l = r3
            goto L_0x0f8d
        L_0x11b0:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18915m = r3
            goto L_0x0f8d
        L_0x11bb:
            r7 = 4
            io.sentry.clientreport.a r3 = new io.sentry.clientreport.a
            r4 = 2
            r3.<init>(r4)
            java.util.HashMap r3 = r0.s0(r1, r3)
            if (r3 == 0) goto L_0x0f8d
            java.util.HashMap r4 = r2.f18901A
            r4.putAll(r3)
            goto L_0x0f8d
        L_0x11cf:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18920r = r3
            goto L_0x0f8d
        L_0x11da:
            r7 = 4
            java.lang.Boolean r3 = r54.p()
            if (r3 == 0) goto L_0x0f8d
            boolean r3 = r3.booleanValue()
            r2.j = r3
            goto L_0x0f8d
        L_0x11e9:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18909f = r3
            goto L_0x0f8d
        L_0x11f4:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18910g = r3
            goto L_0x0f8d
        L_0x11ff:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18925w = r3
            goto L_0x0f8d
        L_0x120a:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18907d = r3
            goto L_0x0f8d
        L_0x1215:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18917o = r3
            goto L_0x0f8d
        L_0x1220:
            r7 = 4
            java.lang.Integer r3 = r54.n0()
            if (r3 == 0) goto L_0x0f8d
            int r3 = r3.intValue()
            r2.f18906c = r3
            goto L_0x0f8d
        L_0x122f:
            r7 = 4
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x0f8d
            r2.f18908e = r3
            goto L_0x0f8d
        L_0x123a:
            r2.f18903C = r12
            r54.n()
            return r2
        L_0x1240:
            r4 = 0
            r54.e()
            io.sentry.b1 r2 = new io.sentry.b1
            io.sentry.protocol.t r3 = io.sentry.protocol.t.f19249b
            r2.<init>(r3)
            r12 = r4
        L_0x124c:
            io.sentry.vendor.gson.stream.b r3 = r54.A0()
            io.sentry.vendor.gson.stream.b r4 = io.sentry.vendor.gson.stream.b.NAME
            if (r3 != r4) goto L_0x1280
            java.lang.String r3 = r54.t0()
            r3.getClass()
            java.lang.String r4 = "profiler_id"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x126e
            if (r12 != 0) goto L_0x126a
            java.util.concurrent.ConcurrentHashMap r12 = new java.util.concurrent.ConcurrentHashMap
            r12.<init>()
        L_0x126a:
            r0.y0(r1, r12, r3)
            goto L_0x124c
        L_0x126e:
            io.sentry.clientreport.a r3 = new io.sentry.clientreport.a
            r4 = 22
            r3.<init>(r4)
            java.lang.Object r3 = r0.v0(r1, r3)
            io.sentry.protocol.t r3 = (io.sentry.protocol.t) r3
            if (r3 == 0) goto L_0x124c
            r2.f18838a = r3
            goto L_0x124c
        L_0x1280:
            r2.f18839b = r12
            r54.n()
            return r2
        L_0x1286:
            r4 = 0
            r7 = 4
            r11 = 1
            r15 = 3
            r21 = 0
            r54.e()
            io.sentry.a1 r2 = new io.sentry.a1
            io.sentry.protocol.t r27 = io.sentry.protocol.t.f19249b
            java.io.File r3 = new java.io.File
            java.lang.String r8 = "dummy"
            r3.<init>(r8)
            java.util.HashMap r29 = new java.util.HashMap
            r29.<init>()
            r8 = 0
            java.lang.Double r30 = java.lang.Double.valueOf(r8)
            io.sentry.m2 r31 = io.sentry.m2.empty()
            r25 = r2
            r26 = r27
            r28 = r3
            r25.<init>(r26, r27, r28, r29, r30, r31)
            r12 = r4
        L_0x12b3:
            io.sentry.vendor.gson.stream.b r3 = r54.A0()
            io.sentry.vendor.gson.stream.b r4 = io.sentry.vendor.gson.stream.b.NAME
            if (r3 != r4) goto L_0x13f5
            java.lang.String r3 = r54.t0()
            r3.getClass()
            int r4 = r3.hashCode()
            switch(r4) {
                case -1840434063: goto L_0x1339;
                case -362243017: goto L_0x132e;
                case -85904877: goto L_0x1325;
                case 55126294: goto L_0x131c;
                case 178573617: goto L_0x1311;
                case 351608024: goto L_0x1306;
                case 1090594823: goto L_0x12fd;
                case 1102774726: goto L_0x12f2;
                case 1874684019: goto L_0x12e6;
                case 1953158756: goto L_0x12d9;
                case 2005113901: goto L_0x12cc;
                default: goto L_0x12c9;
            }
        L_0x12c9:
            r4 = -1
            goto L_0x1343
        L_0x12cc:
            java.lang.String r4 = "chunk_id"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x12d5
            goto L_0x12c9
        L_0x12d5:
            r4 = 10
            goto L_0x1343
        L_0x12d9:
            java.lang.String r4 = "sampled_profile"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x12e2
            goto L_0x12c9
        L_0x12e2:
            r4 = 9
            goto L_0x1343
        L_0x12e6:
            java.lang.String r4 = "platform"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x12ef
            goto L_0x12c9
        L_0x12ef:
            r4 = 8
            goto L_0x1343
        L_0x12f2:
            java.lang.String r4 = "client_sdk"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x12fb
            goto L_0x12c9
        L_0x12fb:
            r4 = 7
            goto L_0x1343
        L_0x12fd:
            boolean r4 = r3.equals(r5)
            if (r4 != 0) goto L_0x1304
            goto L_0x12c9
        L_0x1304:
            r4 = 6
            goto L_0x1343
        L_0x1306:
            java.lang.String r4 = "version"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x130f
            goto L_0x12c9
        L_0x130f:
            r4 = 5
            goto L_0x1343
        L_0x1311:
            java.lang.String r4 = "profiler_id"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x131a
            goto L_0x12c9
        L_0x131a:
            r4 = 4
            goto L_0x1343
        L_0x131c:
            boolean r4 = r3.equals(r10)
            if (r4 != 0) goto L_0x1323
            goto L_0x12c9
        L_0x1323:
            r4 = 3
            goto L_0x1343
        L_0x1325:
            boolean r4 = r3.equals(r6)
            if (r4 != 0) goto L_0x132c
            goto L_0x12c9
        L_0x132c:
            r4 = 2
            goto L_0x1343
        L_0x132e:
            java.lang.String r4 = "measurements"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1337
            goto L_0x12c9
        L_0x1337:
            r4 = 1
            goto L_0x1343
        L_0x1339:
            java.lang.String r4 = "debug_meta"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x1342
            goto L_0x12c9
        L_0x1342:
            r4 = 0
        L_0x1343:
            switch(r4) {
                case 0: goto L_0x13df;
                case 1: goto L_0x13cb;
                case 2: goto L_0x13c0;
                case 3: goto L_0x13b1;
                case 4: goto L_0x139f;
                case 5: goto L_0x1396;
                case 6: goto L_0x138d;
                case 7: goto L_0x137b;
                case 8: goto L_0x1372;
                case 9: goto L_0x1369;
                case 10: goto L_0x1351;
                default: goto L_0x1346;
            }
        L_0x1346:
            if (r12 != 0) goto L_0x134d
            java.util.concurrent.ConcurrentHashMap r12 = new java.util.concurrent.ConcurrentHashMap
            r12.<init>()
        L_0x134d:
            r0.y0(r1, r12, r3)
            goto L_0x1362
        L_0x1351:
            io.sentry.clientreport.a r3 = new io.sentry.clientreport.a
            r4 = 22
            r3.<init>(r4)
            java.lang.Object r3 = r0.v0(r1, r3)
            io.sentry.protocol.t r3 = (io.sentry.protocol.t) r3
            if (r3 == 0) goto L_0x1362
            r2.f18201c = r3
        L_0x1362:
            r4 = 22
        L_0x1364:
            r8 = 2
        L_0x1365:
            r9 = 8
            goto L_0x12b3
        L_0x1369:
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x1362
            r2.f18209l = r3
            goto L_0x1362
        L_0x1372:
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x1362
            r2.f18204f = r3
            goto L_0x1362
        L_0x137b:
            io.sentry.clientreport.a r3 = new io.sentry.clientreport.a
            r4 = 20
            r3.<init>(r4)
            java.lang.Object r3 = r0.v0(r1, r3)
            io.sentry.protocol.r r3 = (io.sentry.protocol.r) r3
            if (r3 == 0) goto L_0x1362
            r2.f18202d = r3
            goto L_0x1362
        L_0x138d:
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x1362
            r2.f18205g = r3
            goto L_0x1362
        L_0x1396:
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x1362
            r2.f18207i = r3
            goto L_0x1362
        L_0x139f:
            io.sentry.clientreport.a r3 = new io.sentry.clientreport.a
            r4 = 22
            r3.<init>(r4)
            java.lang.Object r3 = r0.v0(r1, r3)
            io.sentry.protocol.t r3 = (io.sentry.protocol.t) r3
            if (r3 == 0) goto L_0x1364
            r2.f18200b = r3
            goto L_0x1364
        L_0x13b1:
            r4 = 22
            java.lang.Double r3 = r54.u()
            if (r3 == 0) goto L_0x1364
            double r8 = r3.doubleValue()
            r2.j = r8
            goto L_0x1364
        L_0x13c0:
            r4 = 22
            java.lang.String r3 = r54.x0()
            if (r3 == 0) goto L_0x1364
            r2.f18206h = r3
            goto L_0x1364
        L_0x13cb:
            r4 = 22
            io.sentry.clientreport.a r3 = new io.sentry.clientreport.a
            r8 = 2
            r3.<init>(r8)
            java.util.HashMap r3 = r0.s0(r1, r3)
            if (r3 == 0) goto L_0x1365
            java.util.AbstractMap r9 = r2.f18203e
            r9.putAll(r3)
            goto L_0x1365
        L_0x13df:
            r4 = 22
            r8 = 2
            io.sentry.clientreport.a r3 = new io.sentry.clientreport.a
            r9 = 8
            r3.<init>(r9)
            java.lang.Object r3 = r0.v0(r1, r3)
            io.sentry.protocol.d r3 = (io.sentry.protocol.C1241d) r3
            if (r3 == 0) goto L_0x12b3
            r2.f18199a = r3
            goto L_0x12b3
        L_0x13f5:
            r2.f18210m = r12
            r54.n()
            return r2
        L_0x13fb:
            java.lang.Object r0 = r53.c(r54, r55)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1194d.a(io.sentry.x0, io.sentry.ILogger):java.lang.Object");
    }
}
