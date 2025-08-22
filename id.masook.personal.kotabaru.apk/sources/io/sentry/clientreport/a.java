package io.sentry.clientreport;

import A1.c;
import c1.K;
import io.sentry.C1233o0;
import io.sentry.C1266x0;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.protocol.C1238a;
import io.sentry.protocol.C1244g;
import io.sentry.protocol.i;
import io.sentry.protocol.m;
import io.sentry.protocol.t;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class a implements C1233o0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18887a;

    public /* synthetic */ a(int i6) {
        this.f18887a = i6;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [io.sentry.protocol.a, java.lang.Object] */
    public static C1238a b(C1266x0 x0Var, ILogger iLogger) {
        x0Var.e();
        ? obj = new Object();
        ConcurrentHashMap concurrentHashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            char c9 = 65535;
            switch (t02.hashCode()) {
                case -1950148125:
                    if (t02.equals("split_names")) {
                        c9 = 0;
                        break;
                    }
                    break;
                case -1898053579:
                    if (t02.equals("device_app_hash")) {
                        c9 = 1;
                        break;
                    }
                    break;
                case -1573129993:
                    if (t02.equals("start_type")) {
                        c9 = 2;
                        break;
                    }
                    break;
                case -1524619986:
                    if (t02.equals("view_names")) {
                        c9 = 3;
                        break;
                    }
                    break;
                case -901870406:
                    if (t02.equals("app_version")) {
                        c9 = 4;
                        break;
                    }
                    break;
                case -650544995:
                    if (t02.equals("in_foreground")) {
                        c9 = 5;
                        break;
                    }
                    break;
                case -470395285:
                    if (t02.equals("build_type")) {
                        c9 = 6;
                        break;
                    }
                    break;
                case 746297735:
                    if (t02.equals("app_identifier")) {
                        c9 = 7;
                        break;
                    }
                    break;
                case 791585128:
                    if (t02.equals("app_start_time")) {
                        c9 = 8;
                        break;
                    }
                    break;
                case 1133704324:
                    if (t02.equals("permissions")) {
                        c9 = 9;
                        break;
                    }
                    break;
                case 1167648233:
                    if (t02.equals("app_name")) {
                        c9 = 10;
                        break;
                    }
                    break;
                case 1826866896:
                    if (t02.equals("app_build")) {
                        c9 = 11;
                        break;
                    }
                    break;
                case 1965003281:
                    if (t02.equals("is_split_apks")) {
                        c9 = 12;
                        break;
                    }
                    break;
            }
            switch (c9) {
                case 0:
                    List list = (List) x0Var.u0();
                    if (list == null) {
                        break;
                    } else {
                        obj.f19127m = list;
                        break;
                    }
                case 1:
                    obj.f19118c = x0Var.x0();
                    break;
                case 2:
                    obj.j = x0Var.x0();
                    break;
                case 3:
                    List list2 = (List) x0Var.u0();
                    if (list2 == null) {
                        break;
                    } else {
                        obj.f19124i = list2;
                        break;
                    }
                case 4:
                    obj.f19121f = x0Var.x0();
                    break;
                case 5:
                    obj.f19125k = x0Var.p();
                    break;
                case 6:
                    obj.f19119d = x0Var.x0();
                    break;
                case 7:
                    obj.f19116a = x0Var.x0();
                    break;
                case 8:
                    obj.f19117b = x0Var.r(iLogger);
                    break;
                case 9:
                    obj.f19123h = K.s((Map) x0Var.u0());
                    break;
                case 10:
                    obj.f19120e = x0Var.x0();
                    break;
                case 11:
                    obj.f19122g = x0Var.x0();
                    break;
                case 12:
                    obj.f19126l = x0Var.p();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    x0Var.y0(iLogger, concurrentHashMap, t02);
                    break;
            }
        }
        obj.f19128n = concurrentHashMap;
        x0Var.n();
        return obj;
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [io.sentry.protocol.B, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v2, types: [io.sentry.protocol.p, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v9, types: [io.sentry.protocol.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v24, types: [io.sentry.protocol.v, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static io.sentry.protocol.C1240c c(io.sentry.C1266x0 r16, io.sentry.ILogger r17) {
        /*
            r0 = r16
            r1 = r17
            java.lang.String r2 = "version"
            java.lang.String r3 = "name"
            java.lang.String r5 = "feedback"
            java.lang.String r7 = "profile"
            r8 = 0
            r9 = 2
            r10 = 1
            r11 = 0
            r12 = -1
            io.sentry.protocol.c r13 = new io.sentry.protocol.c
            r13.<init>()
            r16.e()
        L_0x0019:
            io.sentry.vendor.gson.stream.b r14 = r16.A0()
            io.sentry.vendor.gson.stream.b r15 = io.sentry.vendor.gson.stream.b.NAME
            if (r14 != r15) goto L_0x02cd
            java.lang.String r14 = r16.t0()
            r14.getClass()
            int r15 = r14.hashCode()
            switch(r15) {
                case -1335157162: goto L_0x00a1;
                case -895679987: goto L_0x0096;
                case -340323263: goto L_0x008b;
                case -309425751: goto L_0x0082;
                case -191501435: goto L_0x0079;
                case 3556: goto L_0x006e;
                case 96801: goto L_0x0063;
                case 102572: goto L_0x0058;
                case 110620997: goto L_0x004c;
                case 150940456: goto L_0x003f;
                case 1550962648: goto L_0x0032;
                default: goto L_0x002f;
            }
        L_0x002f:
            r15 = -1
            goto L_0x00ab
        L_0x0032:
            java.lang.String r15 = "runtime"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x003b
            goto L_0x002f
        L_0x003b:
            r15 = 10
            goto L_0x00ab
        L_0x003f:
            java.lang.String r15 = "browser"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0048
            goto L_0x002f
        L_0x0048:
            r15 = 9
            goto L_0x00ab
        L_0x004c:
            java.lang.String r15 = "trace"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0055
            goto L_0x002f
        L_0x0055:
            r15 = 8
            goto L_0x00ab
        L_0x0058:
            java.lang.String r15 = "gpu"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0061
            goto L_0x002f
        L_0x0061:
            r15 = 7
            goto L_0x00ab
        L_0x0063:
            java.lang.String r15 = "app"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x006c
            goto L_0x002f
        L_0x006c:
            r15 = 6
            goto L_0x00ab
        L_0x006e:
            java.lang.String r15 = "os"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0077
            goto L_0x002f
        L_0x0077:
            r15 = 5
            goto L_0x00ab
        L_0x0079:
            boolean r15 = r14.equals(r5)
            if (r15 != 0) goto L_0x0080
            goto L_0x002f
        L_0x0080:
            r15 = 4
            goto L_0x00ab
        L_0x0082:
            boolean r15 = r14.equals(r7)
            if (r15 != 0) goto L_0x0089
            goto L_0x002f
        L_0x0089:
            r15 = 3
            goto L_0x00ab
        L_0x008b:
            java.lang.String r15 = "response"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0094
            goto L_0x002f
        L_0x0094:
            r15 = 2
            goto L_0x00ab
        L_0x0096:
            java.lang.String r15 = "spring"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x009f
            goto L_0x002f
        L_0x009f:
            r15 = 1
            goto L_0x00ab
        L_0x00a1:
            java.lang.String r15 = "device"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x00aa
            goto L_0x002f
        L_0x00aa:
            r15 = 0
        L_0x00ab:
            switch(r15) {
                case 0: goto L_0x02c4;
                case 1: goto L_0x027b;
                case 2: goto L_0x01e0;
                case 3: goto L_0x0197;
                case 4: goto L_0x018e;
                case 5: goto L_0x0185;
                case 6: goto L_0x017c;
                case 7: goto L_0x0173;
                case 8: goto L_0x016a;
                case 9: goto L_0x0123;
                case 10: goto L_0x00b9;
                default: goto L_0x00ae;
            }
        L_0x00ae:
            java.lang.Object r15 = r16.u0()
            if (r15 == 0) goto L_0x0019
            r13.j(r15, r14)
            goto L_0x0019
        L_0x00b9:
            r16.e()
            io.sentry.protocol.v r14 = new io.sentry.protocol.v
            r14.<init>()
            r15 = r8
        L_0x00c2:
            io.sentry.vendor.gson.stream.b r4 = r16.A0()
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r6) goto L_0x0119
            java.lang.String r4 = r16.t0()
            r4.getClass()
            int r6 = r4.hashCode()
            switch(r6) {
                case -339173787: goto L_0x00ec;
                case 3373707: goto L_0x00e3;
                case 351608024: goto L_0x00da;
                default: goto L_0x00d8;
            }
        L_0x00d8:
            r6 = -1
            goto L_0x00f6
        L_0x00da:
            boolean r6 = r4.equals(r2)
            if (r6 != 0) goto L_0x00e1
            goto L_0x00d8
        L_0x00e1:
            r6 = 2
            goto L_0x00f6
        L_0x00e3:
            boolean r6 = r4.equals(r3)
            if (r6 != 0) goto L_0x00ea
            goto L_0x00d8
        L_0x00ea:
            r6 = 1
            goto L_0x00f6
        L_0x00ec:
            java.lang.String r6 = "raw_description"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x00f5
            goto L_0x00d8
        L_0x00f5:
            r6 = 0
        L_0x00f6:
            switch(r6) {
                case 0: goto L_0x0112;
                case 1: goto L_0x010b;
                case 2: goto L_0x0104;
                default: goto L_0x00f9;
            }
        L_0x00f9:
            if (r15 != 0) goto L_0x0100
            java.util.concurrent.ConcurrentHashMap r15 = new java.util.concurrent.ConcurrentHashMap
            r15.<init>()
        L_0x0100:
            r0.y0(r1, r15, r4)
            goto L_0x00c2
        L_0x0104:
            java.lang.String r4 = r16.x0()
            r14.f19255b = r4
            goto L_0x00c2
        L_0x010b:
            java.lang.String r4 = r16.x0()
            r14.f19254a = r4
            goto L_0x00c2
        L_0x0112:
            java.lang.String r4 = r16.x0()
            r14.f19256c = r4
            goto L_0x00c2
        L_0x0119:
            r14.f19257d = r15
            r16.n()
            r13.r(r14)
            goto L_0x0019
        L_0x0123:
            r16.e()
            io.sentry.protocol.b r4 = new io.sentry.protocol.b
            r4.<init>()
            r6 = r8
        L_0x012c:
            io.sentry.vendor.gson.stream.b r14 = r16.A0()
            io.sentry.vendor.gson.stream.b r15 = io.sentry.vendor.gson.stream.b.NAME
            if (r14 != r15) goto L_0x0160
            java.lang.String r14 = r16.t0()
            r14.getClass()
            boolean r15 = r14.equals(r3)
            if (r15 != 0) goto L_0x0159
            boolean r15 = r14.equals(r2)
            if (r15 != 0) goto L_0x0152
            if (r6 != 0) goto L_0x014e
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
        L_0x014e:
            r0.y0(r1, r6, r14)
            goto L_0x012c
        L_0x0152:
            java.lang.String r14 = r16.x0()
            r4.f19130b = r14
            goto L_0x012c
        L_0x0159:
            java.lang.String r14 = r16.x0()
            r4.f19129a = r14
            goto L_0x012c
        L_0x0160:
            r4.f19131c = r6
            r16.n()
            r13.m(r4)
            goto L_0x0019
        L_0x016a:
            io.sentry.x2 r4 = io.sentry.C1194d.b(r16, r17)
            r13.t(r4)
            goto L_0x0019
        L_0x0173:
            io.sentry.protocol.i r4 = f(r16, r17)
            r13.o(r4)
            goto L_0x0019
        L_0x017c:
            io.sentry.protocol.a r4 = b(r16, r17)
            r13.l(r4)
            goto L_0x0019
        L_0x0185:
            io.sentry.protocol.m r4 = g(r16, r17)
            r13.p(r4)
            goto L_0x0019
        L_0x018e:
            io.sentry.protocol.g r4 = e(r16, r17)
            r13.j(r4, r5)
            goto L_0x0019
        L_0x0197:
            r16.e()
            io.sentry.b1 r4 = new io.sentry.b1
            io.sentry.protocol.t r6 = io.sentry.protocol.t.f19249b
            r4.<init>(r6)
            r6 = r8
        L_0x01a2:
            io.sentry.vendor.gson.stream.b r14 = r16.A0()
            io.sentry.vendor.gson.stream.b r15 = io.sentry.vendor.gson.stream.b.NAME
            if (r14 != r15) goto L_0x01d6
            java.lang.String r14 = r16.t0()
            r14.getClass()
            java.lang.String r15 = "profiler_id"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x01c4
            if (r6 != 0) goto L_0x01c0
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
        L_0x01c0:
            r0.y0(r1, r6, r14)
            goto L_0x01a2
        L_0x01c4:
            io.sentry.clientreport.a r14 = new io.sentry.clientreport.a
            r15 = 22
            r14.<init>(r15)
            java.lang.Object r14 = r0.v0(r1, r14)
            io.sentry.protocol.t r14 = (io.sentry.protocol.t) r14
            if (r14 == 0) goto L_0x01a2
            r4.f18838a = r14
            goto L_0x01a2
        L_0x01d6:
            r4.f18839b = r6
            r16.n()
            r13.j(r4, r7)
            goto L_0x0019
        L_0x01e0:
            r16.e()
            io.sentry.protocol.p r4 = new io.sentry.protocol.p
            r4.<init>()
            r6 = r8
        L_0x01e9:
            io.sentry.vendor.gson.stream.b r14 = r16.A0()
            io.sentry.vendor.gson.stream.b r15 = io.sentry.vendor.gson.stream.b.NAME
            if (r14 != r15) goto L_0x0271
            java.lang.String r14 = r16.t0()
            r14.getClass()
            int r15 = r14.hashCode()
            switch(r15) {
                case -891699686: goto L_0x022d;
                case 3076010: goto L_0x0222;
                case 795307910: goto L_0x0217;
                case 952189583: goto L_0x020c;
                case 1252988030: goto L_0x0201;
                default: goto L_0x01ff;
            }
        L_0x01ff:
            r15 = -1
            goto L_0x0237
        L_0x0201:
            java.lang.String r15 = "body_size"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x020a
            goto L_0x01ff
        L_0x020a:
            r15 = 4
            goto L_0x0237
        L_0x020c:
            java.lang.String r15 = "cookies"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0215
            goto L_0x01ff
        L_0x0215:
            r15 = 3
            goto L_0x0237
        L_0x0217:
            java.lang.String r15 = "headers"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0220
            goto L_0x01ff
        L_0x0220:
            r15 = 2
            goto L_0x0237
        L_0x0222:
            java.lang.String r15 = "data"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x022b
            goto L_0x01ff
        L_0x022b:
            r15 = 1
            goto L_0x0237
        L_0x022d:
            java.lang.String r15 = "status_code"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x0236
            goto L_0x01ff
        L_0x0236:
            r15 = 0
        L_0x0237:
            switch(r15) {
                case 0: goto L_0x0269;
                case 1: goto L_0x0262;
                case 2: goto L_0x0253;
                case 3: goto L_0x024c;
                case 4: goto L_0x0245;
                default: goto L_0x023a;
            }
        L_0x023a:
            if (r6 != 0) goto L_0x0241
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
        L_0x0241:
            r0.y0(r1, r6, r14)
            goto L_0x01e9
        L_0x0245:
            java.lang.Long r14 = r16.r0()
            r4.f19229d = r14
            goto L_0x01e9
        L_0x024c:
            java.lang.String r14 = r16.x0()
            r4.f19226a = r14
            goto L_0x01e9
        L_0x0253:
            java.lang.Object r14 = r16.u0()
            java.util.Map r14 = (java.util.Map) r14
            if (r14 == 0) goto L_0x01e9
            java.util.concurrent.ConcurrentHashMap r14 = c1.K.s(r14)
            r4.f19227b = r14
            goto L_0x01e9
        L_0x0262:
            java.lang.Object r14 = r16.u0()
            r4.f19230e = r14
            goto L_0x01e9
        L_0x0269:
            java.lang.Integer r14 = r16.n0()
            r4.f19228c = r14
            goto L_0x01e9
        L_0x0271:
            r4.f19231f = r6
            r16.n()
            r13.q(r4)
            goto L_0x0019
        L_0x027b:
            r16.e()
            io.sentry.protocol.B r4 = new io.sentry.protocol.B
            r4.<init>()
            r6 = r8
        L_0x0284:
            io.sentry.vendor.gson.stream.b r14 = r16.A0()
            io.sentry.vendor.gson.stream.b r15 = io.sentry.vendor.gson.stream.b.NAME
            if (r14 != r15) goto L_0x02ba
            java.lang.String r14 = r16.t0()
            r14.getClass()
            java.lang.String r15 = "active_profiles"
            boolean r15 = r14.equals(r15)
            if (r15 != 0) goto L_0x02a6
            if (r6 != 0) goto L_0x02a2
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
        L_0x02a2:
            r0.y0(r1, r6, r14)
            goto L_0x0284
        L_0x02a6:
            java.lang.Object r14 = r16.u0()
            java.util.List r14 = (java.util.List) r14
            if (r14 == 0) goto L_0x0284
            int r15 = r14.size()
            java.lang.String[] r15 = new java.lang.String[r15]
            r14.toArray(r15)
            r4.f19091a = r15
            goto L_0x0284
        L_0x02ba:
            r4.f19092b = r6
            r16.n()
            r13.s(r4)
            goto L_0x0019
        L_0x02c4:
            io.sentry.protocol.f r4 = d(r16, r17)
            r13.n(r4)
            goto L_0x0019
        L_0x02cd:
            r16.n()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.clientreport.a.c(io.sentry.x0, io.sentry.ILogger):io.sentry.protocol.c");
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [io.sentry.protocol.f, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static io.sentry.protocol.C1243f d(io.sentry.C1266x0 r7, io.sentry.ILogger r8) {
        /*
            r0 = 10
            r1 = 0
            r7.e()
            io.sentry.protocol.f r2 = new io.sentry.protocol.f
            r2.<init>()
            r3 = r1
        L_0x000c:
            io.sentry.vendor.gson.stream.b r4 = r7.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0355
            java.lang.String r4 = r7.t0()
            r4.getClass()
            r5 = -1
            int r6 = r4.hashCode()
            switch(r6) {
                case -2076227591: goto L_0x01de;
                case -2012489734: goto L_0x01d3;
                case -1981332476: goto L_0x01c8;
                case -1969347631: goto L_0x01bd;
                case -1608004830: goto L_0x01b2;
                case -1439500848: goto L_0x01a7;
                case -1410521534: goto L_0x019c;
                case -1281860764: goto L_0x0191;
                case -1097462182: goto L_0x0183;
                case -1012222381: goto L_0x0175;
                case -877252910: goto L_0x0167;
                case -619038223: goto L_0x0159;
                case -568274923: goto L_0x014b;
                case -417046774: goto L_0x013d;
                case -136523212: goto L_0x012f;
                case 3355: goto L_0x0121;
                case 3373707: goto L_0x0113;
                case 59142220: goto L_0x0105;
                case 93076189: goto L_0x00f7;
                case 93997959: goto L_0x00e9;
                case 104069929: goto L_0x00db;
                case 115746789: goto L_0x00cd;
                case 244497903: goto L_0x00bf;
                case 731866107: goto L_0x00b1;
                case 746402966: goto L_0x00a3;
                case 817830969: goto L_0x0095;
                case 823882553: goto L_0x0087;
                case 897428293: goto L_0x0079;
                case 1331465768: goto L_0x006b;
                case 1418777727: goto L_0x005d;
                case 1436115569: goto L_0x004f;
                case 1450613660: goto L_0x0041;
                case 1524159400: goto L_0x0033;
                case 1556284978: goto L_0x0025;
                default: goto L_0x0023;
            }
        L_0x0023:
            goto L_0x01e8
        L_0x0025:
            java.lang.String r6 = "screen_height_pixels"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x002f
            goto L_0x01e8
        L_0x002f:
            r5 = 33
            goto L_0x01e8
        L_0x0033:
            java.lang.String r6 = "free_storage"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x003d
            goto L_0x01e8
        L_0x003d:
            r5 = 32
            goto L_0x01e8
        L_0x0041:
            java.lang.String r6 = "external_free_storage"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x004b
            goto L_0x01e8
        L_0x004b:
            r5 = 31
            goto L_0x01e8
        L_0x004f:
            java.lang.String r6 = "charging"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0059
            goto L_0x01e8
        L_0x0059:
            r5 = 30
            goto L_0x01e8
        L_0x005d:
            java.lang.String r6 = "memory_size"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0067
            goto L_0x01e8
        L_0x0067:
            r5 = 29
            goto L_0x01e8
        L_0x006b:
            java.lang.String r6 = "usable_memory"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0075
            goto L_0x01e8
        L_0x0075:
            r5 = 28
            goto L_0x01e8
        L_0x0079:
            java.lang.String r6 = "storage_size"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0083
            goto L_0x01e8
        L_0x0083:
            r5 = 27
            goto L_0x01e8
        L_0x0087:
            java.lang.String r6 = "external_storage_size"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0091
            goto L_0x01e8
        L_0x0091:
            r5 = 26
            goto L_0x01e8
        L_0x0095:
            java.lang.String r6 = "screen_width_pixels"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x009f
            goto L_0x01e8
        L_0x009f:
            r5 = 25
            goto L_0x01e8
        L_0x00a3:
            java.lang.String r6 = "chipset"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x00ad
            goto L_0x01e8
        L_0x00ad:
            r5 = 24
            goto L_0x01e8
        L_0x00b1:
            java.lang.String r6 = "connection_type"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x00bb
            goto L_0x01e8
        L_0x00bb:
            r5 = 23
            goto L_0x01e8
        L_0x00bf:
            java.lang.String r6 = "processor_frequency"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x00c9
            goto L_0x01e8
        L_0x00c9:
            r5 = 22
            goto L_0x01e8
        L_0x00cd:
            java.lang.String r6 = "cpu_description"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x00d7
            goto L_0x01e8
        L_0x00d7:
            r5 = 21
            goto L_0x01e8
        L_0x00db:
            java.lang.String r6 = "model"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x00e5
            goto L_0x01e8
        L_0x00e5:
            r5 = 20
            goto L_0x01e8
        L_0x00e9:
            java.lang.String r6 = "brand"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x00f3
            goto L_0x01e8
        L_0x00f3:
            r5 = 19
            goto L_0x01e8
        L_0x00f7:
            java.lang.String r6 = "archs"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0101
            goto L_0x01e8
        L_0x0101:
            r5 = 18
            goto L_0x01e8
        L_0x0105:
            java.lang.String r6 = "low_memory"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x010f
            goto L_0x01e8
        L_0x010f:
            r5 = 17
            goto L_0x01e8
        L_0x0113:
            java.lang.String r6 = "name"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x011d
            goto L_0x01e8
        L_0x011d:
            r5 = 16
            goto L_0x01e8
        L_0x0121:
            java.lang.String r6 = "id"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x012b
            goto L_0x01e8
        L_0x012b:
            r5 = 15
            goto L_0x01e8
        L_0x012f:
            java.lang.String r6 = "free_memory"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0139
            goto L_0x01e8
        L_0x0139:
            r5 = 14
            goto L_0x01e8
        L_0x013d:
            java.lang.String r6 = "screen_dpi"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0147
            goto L_0x01e8
        L_0x0147:
            r5 = 13
            goto L_0x01e8
        L_0x014b:
            java.lang.String r6 = "screen_density"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0155
            goto L_0x01e8
        L_0x0155:
            r5 = 12
            goto L_0x01e8
        L_0x0159:
            java.lang.String r6 = "model_id"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0163
            goto L_0x01e8
        L_0x0163:
            r5 = 11
            goto L_0x01e8
        L_0x0167:
            java.lang.String r6 = "battery_level"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x0171
            goto L_0x01e8
        L_0x0171:
            r5 = 10
            goto L_0x01e8
        L_0x0175:
            java.lang.String r6 = "online"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x017f
            goto L_0x01e8
        L_0x017f:
            r5 = 9
            goto L_0x01e8
        L_0x0183:
            java.lang.String r6 = "locale"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x018d
            goto L_0x01e8
        L_0x018d:
            r5 = 8
            goto L_0x01e8
        L_0x0191:
            java.lang.String r6 = "family"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x019a
            goto L_0x01e8
        L_0x019a:
            r5 = 7
            goto L_0x01e8
        L_0x019c:
            java.lang.String r6 = "battery_temperature"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x01a5
            goto L_0x01e8
        L_0x01a5:
            r5 = 6
            goto L_0x01e8
        L_0x01a7:
            java.lang.String r6 = "orientation"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x01b0
            goto L_0x01e8
        L_0x01b0:
            r5 = 5
            goto L_0x01e8
        L_0x01b2:
            java.lang.String r6 = "processor_count"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x01bb
            goto L_0x01e8
        L_0x01bb:
            r5 = 4
            goto L_0x01e8
        L_0x01bd:
            java.lang.String r6 = "manufacturer"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x01c6
            goto L_0x01e8
        L_0x01c6:
            r5 = 3
            goto L_0x01e8
        L_0x01c8:
            java.lang.String r6 = "simulator"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x01d1
            goto L_0x01e8
        L_0x01d1:
            r5 = 2
            goto L_0x01e8
        L_0x01d3:
            java.lang.String r6 = "boot_time"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x01dc
            goto L_0x01e8
        L_0x01dc:
            r5 = 1
            goto L_0x01e8
        L_0x01de:
            java.lang.String r6 = "timezone"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L_0x01e7
            goto L_0x01e8
        L_0x01e7:
            r5 = 0
        L_0x01e8:
            switch(r5) {
                case 0: goto L_0x031b;
                case 1: goto L_0x030b;
                case 2: goto L_0x0303;
                case 3: goto L_0x02fb;
                case 4: goto L_0x02f3;
                case 5: goto L_0x02e4;
                case 6: goto L_0x02dc;
                case 7: goto L_0x02d4;
                case 8: goto L_0x02cc;
                case 9: goto L_0x02c4;
                case 10: goto L_0x02bc;
                case 11: goto L_0x02b4;
                case 12: goto L_0x02ac;
                case 13: goto L_0x02a4;
                case 14: goto L_0x029c;
                case 15: goto L_0x0294;
                case 16: goto L_0x028c;
                case 17: goto L_0x0284;
                case 18: goto L_0x026f;
                case 19: goto L_0x0267;
                case 20: goto L_0x025f;
                case 21: goto L_0x0257;
                case 22: goto L_0x024f;
                case 23: goto L_0x0247;
                case 24: goto L_0x023f;
                case 25: goto L_0x0237;
                case 26: goto L_0x022f;
                case 27: goto L_0x0227;
                case 28: goto L_0x021f;
                case 29: goto L_0x0217;
                case 30: goto L_0x020f;
                case 31: goto L_0x0207;
                case 32: goto L_0x01ff;
                case 33: goto L_0x01f7;
                default: goto L_0x01eb;
            }
        L_0x01eb:
            if (r3 != 0) goto L_0x01f2
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x01f2:
            r7.y0(r8, r3, r4)
            goto L_0x000c
        L_0x01f7:
            java.lang.Integer r4 = r7.n0()
            r2.f19166v = r4
            goto L_0x000c
        L_0x01ff:
            java.lang.Long r4 = r7.r0()
            r2.f19162r = r4
            goto L_0x000c
        L_0x0207:
            java.lang.Long r4 = r7.r0()
            r2.f19164t = r4
            goto L_0x000c
        L_0x020f:
            java.lang.Boolean r4 = r7.p()
            r2.f19154i = r4
            goto L_0x000c
        L_0x0217:
            java.lang.Long r4 = r7.r0()
            r2.f19157m = r4
            goto L_0x000c
        L_0x021f:
            java.lang.Long r4 = r7.r0()
            r2.f19159o = r4
            goto L_0x000c
        L_0x0227:
            java.lang.Long r4 = r7.r0()
            r2.f19161q = r4
            goto L_0x000c
        L_0x022f:
            java.lang.Long r4 = r7.r0()
            r2.f19163s = r4
            goto L_0x000c
        L_0x0237:
            java.lang.Integer r4 = r7.n0()
            r2.f19165u = r4
            goto L_0x000c
        L_0x023f:
            java.lang.String r4 = r7.x0()
            r2.f19144H = r4
            goto L_0x000c
        L_0x0247:
            java.lang.String r4 = r7.x0()
            r2.f19139C = r4
            goto L_0x000c
        L_0x024f:
            java.lang.Double r4 = r7.u()
            r2.f19142F = r4
            goto L_0x000c
        L_0x0257:
            java.lang.String r4 = r7.x0()
            r2.f19143G = r4
            goto L_0x000c
        L_0x025f:
            java.lang.String r4 = r7.x0()
            r2.f19150e = r4
            goto L_0x000c
        L_0x0267:
            java.lang.String r4 = r7.x0()
            r2.f19148c = r4
            goto L_0x000c
        L_0x026f:
            java.lang.Object r4 = r7.u0()
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L_0x000c
            int r5 = r4.size()
            java.lang.String[] r5 = new java.lang.String[r5]
            r4.toArray(r5)
            r2.f19152g = r5
            goto L_0x000c
        L_0x0284:
            java.lang.Boolean r4 = r7.p()
            r2.f19160p = r4
            goto L_0x000c
        L_0x028c:
            java.lang.String r4 = r7.x0()
            r2.f19146a = r4
            goto L_0x000c
        L_0x0294:
            java.lang.String r4 = r7.x0()
            r2.f19137A = r4
            goto L_0x000c
        L_0x029c:
            java.lang.Long r4 = r7.r0()
            r2.f19158n = r4
            goto L_0x000c
        L_0x02a4:
            java.lang.Integer r4 = r7.n0()
            r2.x = r4
            goto L_0x000c
        L_0x02ac:
            java.lang.Float r4 = r7.x()
            r2.f19167w = r4
            goto L_0x000c
        L_0x02b4:
            java.lang.String r4 = r7.x0()
            r2.f19151f = r4
            goto L_0x000c
        L_0x02bc:
            java.lang.Float r4 = r7.x()
            r2.f19153h = r4
            goto L_0x000c
        L_0x02c4:
            java.lang.Boolean r4 = r7.p()
            r2.j = r4
            goto L_0x000c
        L_0x02cc:
            java.lang.String r4 = r7.x0()
            r2.f19138B = r4
            goto L_0x000c
        L_0x02d4:
            java.lang.String r4 = r7.x0()
            r2.f19149d = r4
            goto L_0x000c
        L_0x02dc:
            java.lang.Float r4 = r7.x()
            r2.f19140D = r4
            goto L_0x000c
        L_0x02e4:
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r4.<init>(r0)
            java.lang.Object r4 = r7.v0(r8, r4)
            io.sentry.protocol.e r4 = (io.sentry.protocol.C1242e) r4
            r2.f19155k = r4
            goto L_0x000c
        L_0x02f3:
            java.lang.Integer r4 = r7.n0()
            r2.f19141E = r4
            goto L_0x000c
        L_0x02fb:
            java.lang.String r4 = r7.x0()
            r2.f19147b = r4
            goto L_0x000c
        L_0x0303:
            java.lang.Boolean r4 = r7.p()
            r2.f19156l = r4
            goto L_0x000c
        L_0x030b:
            io.sentry.vendor.gson.stream.b r4 = r7.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.STRING
            if (r4 != r5) goto L_0x000c
            java.util.Date r4 = r7.r(r8)
            r2.f19168y = r4
            goto L_0x000c
        L_0x031b:
            int r4 = r7.f19533a
            switch(r4) {
                case 0: goto L_0x032f;
                default: goto L_0x0320;
            }
        L_0x0320:
            java.lang.Object r4 = r7.z0()
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L_0x032d
            java.util.TimeZone r4 = java.util.TimeZone.getTimeZone(r4)
            goto L_0x0351
        L_0x032d:
            r4 = r1
            goto L_0x0351
        L_0x032f:
            java.lang.Object r4 = r7.f19534b
            io.sentry.vendor.gson.stream.a r4 = (io.sentry.vendor.gson.stream.a) r4
            io.sentry.vendor.gson.stream.b r5 = r4.x0()
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NULL
            if (r5 != r6) goto L_0x033f
            r4.t0()
            goto L_0x032d
        L_0x033f:
            java.lang.String r4 = r4.v0()     // Catch:{ Exception -> 0x0348 }
            java.util.TimeZone r4 = java.util.TimeZone.getTimeZone(r4)     // Catch:{ Exception -> 0x0348 }
            goto L_0x0351
        L_0x0348:
            r4 = move-exception
            io.sentry.S1 r5 = io.sentry.S1.ERROR
            java.lang.String r6 = "Error when deserializing TimeZone"
            r8.q(r5, r6, r4)
            goto L_0x032d
        L_0x0351:
            r2.f19169z = r4
            goto L_0x000c
        L_0x0355:
            r2.f19145I = r3
            r7.n()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.clientreport.a.d(io.sentry.x0, io.sentry.ILogger):io.sentry.protocol.f");
    }

    /* JADX WARNING: type inference failed for: r11v2, types: [java.lang.Object, io.sentry.protocol.g] */
    public static C1244g e(C1266x0 x0Var, ILogger iLogger) {
        x0Var.e();
        String str = null;
        String str2 = null;
        String str3 = null;
        t tVar = null;
        t tVar2 = null;
        String str4 = null;
        HashMap hashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            char c9 = 65535;
            switch (t02.hashCode()) {
                case -964729863:
                    if (t02.equals("associated_event_id")) {
                        c9 = 0;
                        break;
                    }
                    break;
                case -454767501:
                    if (t02.equals("replay_id")) {
                        c9 = 1;
                        break;
                    }
                    break;
                case 116079:
                    if (t02.equals("url")) {
                        c9 = 2;
                        break;
                    }
                    break;
                case 3373707:
                    if (t02.equals("name")) {
                        c9 = 3;
                        break;
                    }
                    break;
                case 947010237:
                    if (t02.equals("contact_email")) {
                        c9 = 4;
                        break;
                    }
                    break;
                case 954925063:
                    if (t02.equals("message")) {
                        c9 = 5;
                        break;
                    }
                    break;
            }
            switch (c9) {
                case 0:
                    tVar = new t(x0Var.w0());
                    break;
                case 1:
                    tVar2 = new t(x0Var.w0());
                    break;
                case 2:
                    str4 = x0Var.x0();
                    break;
                case 3:
                    str3 = x0Var.x0();
                    break;
                case 4:
                    str2 = x0Var.x0();
                    break;
                case 5:
                    str = x0Var.x0();
                    break;
                default:
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    x0Var.y0(iLogger, hashMap, t02);
                    break;
            }
        }
        x0Var.n();
        if (str != null) {
            ? obj = new Object();
            if (str.length() > 4096) {
                obj.f19170a = str.substring(0, 4096);
            } else {
                obj.f19170a = str;
            }
            obj.f19171b = str2;
            obj.f19172c = str3;
            obj.f19173d = tVar;
            obj.f19174e = tVar2;
            obj.f19175f = str4;
            obj.f19176g = hashMap;
            return obj;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"message\"");
        iLogger.q(S1.ERROR, "Missing required field \"message\"", illegalStateException);
        throw illegalStateException;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [io.sentry.protocol.i, java.lang.Object] */
    public static i f(C1266x0 x0Var, ILogger iLogger) {
        x0Var.e();
        ? obj = new Object();
        ConcurrentHashMap concurrentHashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            char c9 = 65535;
            switch (t02.hashCode()) {
                case -1421884745:
                    if (t02.equals("npot_support")) {
                        c9 = 0;
                        break;
                    }
                    break;
                case -1085970574:
                    if (t02.equals("vendor_id")) {
                        c9 = 1;
                        break;
                    }
                    break;
                case -1009234244:
                    if (t02.equals("multi_threaded_rendering")) {
                        c9 = 2;
                        break;
                    }
                    break;
                case 3355:
                    if (t02.equals("id")) {
                        c9 = 3;
                        break;
                    }
                    break;
                case 3373707:
                    if (t02.equals("name")) {
                        c9 = 4;
                        break;
                    }
                    break;
                case 59480866:
                    if (t02.equals("vendor_name")) {
                        c9 = 5;
                        break;
                    }
                    break;
                case 351608024:
                    if (t02.equals("version")) {
                        c9 = 6;
                        break;
                    }
                    break;
                case 967446079:
                    if (t02.equals("api_type")) {
                        c9 = 7;
                        break;
                    }
                    break;
                case 1418777727:
                    if (t02.equals("memory_size")) {
                        c9 = 8;
                        break;
                    }
                    break;
            }
            switch (c9) {
                case 0:
                    obj.f19189i = x0Var.x0();
                    break;
                case 1:
                    obj.f19183c = x0Var.x0();
                    break;
                case 2:
                    obj.f19187g = x0Var.p();
                    break;
                case 3:
                    obj.f19182b = x0Var.n0();
                    break;
                case 4:
                    obj.f19181a = x0Var.x0();
                    break;
                case 5:
                    obj.f19184d = x0Var.x0();
                    break;
                case 6:
                    obj.f19188h = x0Var.x0();
                    break;
                case 7:
                    obj.f19186f = x0Var.x0();
                    break;
                case 8:
                    obj.f19185e = x0Var.n0();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    x0Var.y0(iLogger, concurrentHashMap, t02);
                    break;
            }
        }
        obj.j = concurrentHashMap;
        x0Var.n();
        return obj;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, io.sentry.protocol.m] */
    public static m g(C1266x0 x0Var, ILogger iLogger) {
        x0Var.e();
        ? obj = new Object();
        ConcurrentHashMap concurrentHashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            char c9 = 65535;
            switch (t02.hashCode()) {
                case -925311743:
                    if (t02.equals("rooted")) {
                        c9 = 0;
                        break;
                    }
                    break;
                case -339173787:
                    if (t02.equals("raw_description")) {
                        c9 = 1;
                        break;
                    }
                    break;
                case 3373707:
                    if (t02.equals("name")) {
                        c9 = 2;
                        break;
                    }
                    break;
                case 94094958:
                    if (t02.equals("build")) {
                        c9 = 3;
                        break;
                    }
                    break;
                case 351608024:
                    if (t02.equals("version")) {
                        c9 = 4;
                        break;
                    }
                    break;
                case 2015527638:
                    if (t02.equals("kernel_version")) {
                        c9 = 5;
                        break;
                    }
                    break;
            }
            switch (c9) {
                case 0:
                    obj.f19213f = x0Var.p();
                    break;
                case 1:
                    obj.f19210c = x0Var.x0();
                    break;
                case 2:
                    obj.f19208a = x0Var.x0();
                    break;
                case 3:
                    obj.f19211d = x0Var.x0();
                    break;
                case 4:
                    obj.f19209b = x0Var.x0();
                    break;
                case 5:
                    obj.f19212e = x0Var.x0();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    x0Var.y0(iLogger, concurrentHashMap, t02);
                    break;
            }
        }
        obj.f19214g = concurrentHashMap;
        x0Var.n();
        return obj;
    }

    public static IllegalStateException h(String str, ILogger iLogger) {
        String k2 = c.k("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(k2);
        iLogger.q(S1.ERROR, k2, illegalStateException);
        return illegalStateException;
    }

    public static IllegalStateException i(String str, ILogger iLogger) {
        String k2 = c.k("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(k2);
        iLogger.q(S1.ERROR, k2, illegalStateException);
        return illegalStateException;
    }

    public static IllegalStateException j(String str, ILogger iLogger) {
        String k2 = c.k("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(k2);
        iLogger.q(S1.ERROR, k2, illegalStateException);
        return illegalStateException;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v2, resolved type: java.util.HashMap} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v3, resolved type: io.sentry.z2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v3, resolved type: io.sentry.A2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v3, resolved type: java.util.Map} */
    /* JADX WARNING: type inference failed for: r2v8, types: [io.sentry.protocol.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v10, types: [io.sentry.protocol.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v11, types: [java.lang.Object, io.sentry.protocol.h] */
    /* JADX WARNING: type inference failed for: r3v48, types: [java.lang.Object, io.sentry.protocol.k] */
    /* JADX WARNING: type inference failed for: r2v18, types: [java.lang.Object, io.sentry.protocol.l] */
    /* JADX WARNING: type inference failed for: r3v54, types: [java.lang.Object, io.sentry.protocol.n] */
    /* JADX WARNING: type inference failed for: r2v19, types: [io.sentry.protocol.q, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v23, types: [io.sentry.protocol.s, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v30, types: [io.sentry.protocol.v, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v31, types: [java.lang.Object, io.sentry.protocol.x] */
    /* JADX WARNING: type inference failed for: r2v32, types: [io.sentry.protocol.y, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v33, types: [io.sentry.protocol.z, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(io.sentry.C1266x0 r37, io.sentry.ILogger r38) {
        /*
            r36 = this;
            r0 = r37
            r1 = r38
            java.lang.String r2 = "data"
            r4 = 12
            r5 = 14
            java.lang.String r6 = "start_timestamp"
            r7 = 4652007308841189376(0x408f400000000000, double:1000.0)
            java.lang.String r9 = "version"
            java.lang.String r10 = "type"
            java.lang.String r12 = "name"
            java.lang.String r13 = "timestamp"
            r15 = 7
            r16 = 6
            r17 = 5
            r18 = 4
            r19 = 2
            r20 = -1
            r21 = 0
            r11 = 1
            r22 = 0
            r14 = r36
            int r3 = r14.f18887a
            switch(r3) {
                case 0: goto L_0x0fc6;
                case 1: goto L_0x0f43;
                case 2: goto L_0x0ee9;
                case 3: goto L_0x0e4e;
                case 4: goto L_0x0e49;
                case 5: goto L_0x0e05;
                case 6: goto L_0x0e00;
                case 7: goto L_0x0d15;
                case 8: goto L_0x0cbf;
                case 9: goto L_0x0cba;
                case 10: goto L_0x0cab;
                case 11: goto L_0x0ca6;
                case 12: goto L_0x0c3b;
                case 13: goto L_0x0c36;
                case 14: goto L_0x0bdf;
                case 15: goto L_0x0adf;
                case 16: goto L_0x0a70;
                case 17: goto L_0x0a6b;
                case 18: goto L_0x0948;
                case 19: goto L_0x08cb;
                case 20: goto L_0x080f;
                case 21: goto L_0x0759;
                case 22: goto L_0x074f;
                case 23: goto L_0x06ef;
                case 24: goto L_0x0688;
                case 25: goto L_0x04d2;
                case 26: goto L_0x02f1;
                case 27: goto L_0x0279;
                case 28: goto L_0x016e;
                default: goto L_0x0030;
            }
        L_0x0030:
            r37.e()
            io.sentry.protocol.A r2 = new io.sentry.protocol.A
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            io.sentry.V1 r9 = new io.sentry.V1
            io.sentry.protocol.C r12 = io.sentry.protocol.C.CUSTOM
            java.lang.String r12 = r12.apiName()
            r9.<init>(r12, r11)
            r2.<init>(r3, r4, r9)
            r3 = r22
        L_0x004f:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r9 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r9) goto L_0x0168
            java.lang.String r4 = r37.t0()
            r4.getClass()
            int r9 = r4.hashCode()
            switch(r9) {
                case -1526966919: goto L_0x00a5;
                case -362243017: goto L_0x009a;
                case 3575610: goto L_0x0091;
                case 55126294: goto L_0x0088;
                case 109638249: goto L_0x007d;
                case 508716399: goto L_0x0072;
                case 2141246174: goto L_0x0067;
                default: goto L_0x0065;
            }
        L_0x0065:
            r9 = -1
            goto L_0x00ad
        L_0x0067:
            java.lang.String r9 = "transaction"
            boolean r9 = r4.equals(r9)
            if (r9 != 0) goto L_0x0070
            goto L_0x0065
        L_0x0070:
            r9 = 6
            goto L_0x00ad
        L_0x0072:
            java.lang.String r9 = "transaction_info"
            boolean r9 = r4.equals(r9)
            if (r9 != 0) goto L_0x007b
            goto L_0x0065
        L_0x007b:
            r9 = 5
            goto L_0x00ad
        L_0x007d:
            java.lang.String r9 = "spans"
            boolean r9 = r4.equals(r9)
            if (r9 != 0) goto L_0x0086
            goto L_0x0065
        L_0x0086:
            r9 = 4
            goto L_0x00ad
        L_0x0088:
            boolean r9 = r4.equals(r13)
            if (r9 != 0) goto L_0x008f
            goto L_0x0065
        L_0x008f:
            r9 = 3
            goto L_0x00ad
        L_0x0091:
            boolean r9 = r4.equals(r10)
            if (r9 != 0) goto L_0x0098
            goto L_0x0065
        L_0x0098:
            r9 = 2
            goto L_0x00ad
        L_0x009a:
            java.lang.String r9 = "measurements"
            boolean r9 = r4.equals(r9)
            if (r9 != 0) goto L_0x00a3
            goto L_0x0065
        L_0x00a3:
            r9 = 1
            goto L_0x00ad
        L_0x00a5:
            boolean r9 = r4.equals(r6)
            if (r9 != 0) goto L_0x00ac
            goto L_0x0065
        L_0x00ac:
            r9 = 0
        L_0x00ad:
            switch(r9) {
                case 0: goto L_0x0149;
                case 1: goto L_0x0138;
                case 2: goto L_0x0134;
                case 3: goto L_0x0117;
                case 4: goto L_0x0104;
                case 5: goto L_0x00ca;
                case 6: goto L_0x00c2;
                default: goto L_0x00b0;
            }
        L_0x00b0:
            boolean r9 = l1.C1393f.g(r2, r4, r0, r1)
            if (r9 != 0) goto L_0x0165
            if (r3 != 0) goto L_0x00bd
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x00bd:
            r0.y0(r1, r3, r4)
            goto L_0x0165
        L_0x00c2:
            java.lang.String r4 = r37.x0()
            r2.f19084p = r4
            goto L_0x0165
        L_0x00ca:
            r37.e()
            r4 = r22
            r9 = r4
        L_0x00d0:
            io.sentry.vendor.gson.stream.b r12 = r37.A0()
            io.sentry.vendor.gson.stream.b r15 = io.sentry.vendor.gson.stream.b.NAME
            if (r12 != r15) goto L_0x00f7
            java.lang.String r12 = r37.t0()
            r12.getClass()
            java.lang.String r15 = "source"
            boolean r15 = r12.equals(r15)
            if (r15 != 0) goto L_0x00f2
            if (r9 != 0) goto L_0x00ee
            java.util.concurrent.ConcurrentHashMap r9 = new java.util.concurrent.ConcurrentHashMap
            r9.<init>()
        L_0x00ee:
            r0.y0(r1, r9, r12)
            goto L_0x00d0
        L_0x00f2:
            java.lang.String r4 = r37.x0()
            goto L_0x00d0
        L_0x00f7:
            io.sentry.V1 r12 = new io.sentry.V1
            r12.<init>(r4, r11)
            r12.f18175c = r9
            r37.n()
            r2.f19089u = r12
            goto L_0x0165
        L_0x0104:
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r9 = 25
            r4.<init>(r9)
            java.util.ArrayList r4 = r0.p0(r1, r4)
            if (r4 == 0) goto L_0x0165
            java.util.ArrayList r9 = r2.f19087s
            r9.addAll(r4)
            goto L_0x0165
        L_0x0117:
            java.lang.Double r4 = r37.u()     // Catch:{ NumberFormatException -> 0x0120 }
            if (r4 == 0) goto L_0x0165
            r2.f19086r = r4     // Catch:{ NumberFormatException -> 0x0120 }
            goto L_0x0165
        L_0x0120:
            java.util.Date r4 = r37.r(r38)
            if (r4 == 0) goto L_0x0165
            long r11 = r4.getTime()
            double r11 = (double) r11
            double r11 = r11 / r7
            java.lang.Double r4 = java.lang.Double.valueOf(r11)
            r2.f19086r = r4
            goto L_0x0165
        L_0x0134:
            r37.w0()
            goto L_0x0165
        L_0x0138:
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r4.<init>(r5)
            java.util.HashMap r4 = r0.s0(r1, r4)
            if (r4 == 0) goto L_0x0165
            java.util.HashMap r9 = r2.f19088t
            r9.putAll(r4)
            goto L_0x0165
        L_0x0149:
            java.lang.Double r4 = r37.u()     // Catch:{ NumberFormatException -> 0x0152 }
            if (r4 == 0) goto L_0x0165
            r2.f19085q = r4     // Catch:{ NumberFormatException -> 0x0152 }
            goto L_0x0165
        L_0x0152:
            java.util.Date r4 = r37.r(r38)
            if (r4 == 0) goto L_0x0165
            long r11 = r4.getTime()
            double r11 = (double) r11
            double r11 = r11 / r7
            java.lang.Double r4 = java.lang.Double.valueOf(r11)
            r2.f19085q = r4
        L_0x0165:
            r11 = 1
            goto L_0x004f
        L_0x0168:
            r2.f19090v = r3
            r37.n()
            return r2
        L_0x016e:
            io.sentry.protocol.z r2 = new io.sentry.protocol.z
            r2.<init>()
            r37.e()
            r3 = r22
        L_0x0178:
            io.sentry.vendor.gson.stream.b r5 = r37.A0()
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NAME
            if (r5 != r6) goto L_0x0273
            java.lang.String r5 = r37.t0()
            r5.getClass()
            int r6 = r5.hashCode()
            switch(r6) {
                case -1339353468: goto L_0x01f5;
                case -1165461084: goto L_0x01ea;
                case -502917346: goto L_0x01df;
                case 3355: goto L_0x01d4;
                case 3343801: goto L_0x01c9;
                case 3373707: goto L_0x01c0;
                case 109757585: goto L_0x01b5;
                case 1025385094: goto L_0x01aa;
                case 1126940025: goto L_0x019e;
                case 2055832509: goto L_0x0191;
                default: goto L_0x018e;
            }
        L_0x018e:
            r6 = -1
            goto L_0x01ff
        L_0x0191:
            java.lang.String r6 = "stacktrace"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x019a
            goto L_0x018e
        L_0x019a:
            r6 = 9
            goto L_0x01ff
        L_0x019e:
            java.lang.String r6 = "current"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x01a7
            goto L_0x018e
        L_0x01a7:
            r6 = 8
            goto L_0x01ff
        L_0x01aa:
            java.lang.String r6 = "crashed"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x01b3
            goto L_0x018e
        L_0x01b3:
            r6 = 7
            goto L_0x01ff
        L_0x01b5:
            java.lang.String r6 = "state"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x01be
            goto L_0x018e
        L_0x01be:
            r6 = 6
            goto L_0x01ff
        L_0x01c0:
            boolean r6 = r5.equals(r12)
            if (r6 != 0) goto L_0x01c7
            goto L_0x018e
        L_0x01c7:
            r6 = 5
            goto L_0x01ff
        L_0x01c9:
            java.lang.String r6 = "main"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x01d2
            goto L_0x018e
        L_0x01d2:
            r6 = 4
            goto L_0x01ff
        L_0x01d4:
            java.lang.String r6 = "id"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x01dd
            goto L_0x018e
        L_0x01dd:
            r6 = 3
            goto L_0x01ff
        L_0x01df:
            java.lang.String r6 = "held_locks"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x01e8
            goto L_0x018e
        L_0x01e8:
            r6 = 2
            goto L_0x01ff
        L_0x01ea:
            java.lang.String r6 = "priority"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x01f3
            goto L_0x018e
        L_0x01f3:
            r6 = 1
            goto L_0x01ff
        L_0x01f5:
            java.lang.String r6 = "daemon"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x01fe
            goto L_0x018e
        L_0x01fe:
            r6 = 0
        L_0x01ff:
            switch(r6) {
                case 0: goto L_0x026b;
                case 1: goto L_0x0263;
                case 2: goto L_0x024f;
                case 3: goto L_0x0247;
                case 4: goto L_0x023f;
                case 5: goto L_0x0237;
                case 6: goto L_0x022f;
                case 7: goto L_0x0227;
                case 8: goto L_0x021f;
                case 9: goto L_0x020e;
                default: goto L_0x0202;
            }
        L_0x0202:
            if (r3 != 0) goto L_0x0209
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x0209:
            r0.y0(r1, r3, r5)
            goto L_0x0178
        L_0x020e:
            io.sentry.clientreport.a r5 = new io.sentry.clientreport.a
            r6 = 27
            r5.<init>(r6)
            java.lang.Object r5 = r0.v0(r1, r5)
            io.sentry.protocol.y r5 = (io.sentry.protocol.y) r5
            r2.f19302i = r5
            goto L_0x0178
        L_0x021f:
            java.lang.Boolean r5 = r37.p()
            r2.f19299f = r5
            goto L_0x0178
        L_0x0227:
            java.lang.Boolean r5 = r37.p()
            r2.f19298e = r5
            goto L_0x0178
        L_0x022f:
            java.lang.String r5 = r37.x0()
            r2.f19297d = r5
            goto L_0x0178
        L_0x0237:
            java.lang.String r5 = r37.x0()
            r2.f19296c = r5
            goto L_0x0178
        L_0x023f:
            java.lang.Boolean r5 = r37.p()
            r2.f19301h = r5
            goto L_0x0178
        L_0x0247:
            java.lang.Long r5 = r37.r0()
            r2.f19294a = r5
            goto L_0x0178
        L_0x024f:
            io.sentry.d r5 = new io.sentry.d
            r5.<init>(r4)
            java.util.HashMap r5 = r0.s0(r1, r5)
            if (r5 == 0) goto L_0x0178
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>(r5)
            r2.j = r6
            goto L_0x0178
        L_0x0263:
            java.lang.Integer r5 = r37.n0()
            r2.f19295b = r5
            goto L_0x0178
        L_0x026b:
            java.lang.Boolean r5 = r37.p()
            r2.f19300g = r5
            goto L_0x0178
        L_0x0273:
            r2.f19303k = r3
            r37.n()
            return r2
        L_0x0279:
            io.sentry.protocol.y r2 = new io.sentry.protocol.y
            r2.<init>()
            r37.e()
            r3 = r22
        L_0x0283:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x02eb
            java.lang.String r4 = r37.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case -1266514778: goto L_0x02b1;
                case 78226992: goto L_0x02a6;
                case 284874180: goto L_0x029b;
                default: goto L_0x0299;
            }
        L_0x0299:
            r5 = -1
            goto L_0x02bb
        L_0x029b:
            java.lang.String r5 = "snapshot"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x02a4
            goto L_0x0299
        L_0x02a4:
            r5 = 2
            goto L_0x02bb
        L_0x02a6:
            java.lang.String r5 = "registers"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x02af
            goto L_0x0299
        L_0x02af:
            r5 = 1
            goto L_0x02bb
        L_0x02b1:
            java.lang.String r5 = "frames"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x02ba
            goto L_0x0299
        L_0x02ba:
            r5 = 0
        L_0x02bb:
            switch(r5) {
                case 0: goto L_0x02dd;
                case 1: goto L_0x02d0;
                case 2: goto L_0x02c9;
                default: goto L_0x02be;
            }
        L_0x02be:
            if (r3 != 0) goto L_0x02c5
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x02c5:
            r0.y0(r1, r3, r4)
            goto L_0x0283
        L_0x02c9:
            java.lang.Boolean r4 = r37.p()
            r2.f19292c = r4
            goto L_0x0283
        L_0x02d0:
            java.lang.Object r4 = r37.u0()
            java.util.Map r4 = (java.util.Map) r4
            java.util.concurrent.ConcurrentHashMap r4 = c1.K.s(r4)
            r2.f19291b = r4
            goto L_0x0283
        L_0x02dd:
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r5 = 26
            r4.<init>(r5)
            java.util.ArrayList r4 = r0.p0(r1, r4)
            r2.f19290a = r4
            goto L_0x0283
        L_0x02eb:
            r2.f19293d = r3
            r37.n()
            return r2
        L_0x02f1:
            io.sentry.protocol.x r2 = new io.sentry.protocol.x
            r2.<init>()
            r37.e()
            r3 = r22
        L_0x02fb:
            io.sentry.vendor.gson.stream.b r6 = r37.A0()
            io.sentry.vendor.gson.stream.b r7 = io.sentry.vendor.gson.stream.b.NAME
            if (r6 != r7) goto L_0x04cc
            java.lang.String r6 = r37.t0()
            r6.getClass()
            int r7 = r6.hashCode()
            switch(r7) {
                case -1641491184: goto L_0x0407;
                case -1443345323: goto L_0x03fb;
                case -1184392185: goto L_0x03ef;
                case -1113875953: goto L_0x03e3;
                case -1102671691: goto L_0x03d7;
                case -1068784020: goto L_0x03cb;
                case -1052618729: goto L_0x03bf;
                case -887523944: goto L_0x03b3;
                case -807062458: goto L_0x03a5;
                case -734768633: goto L_0x0397;
                case -330260936: goto L_0x0389;
                case 3327275: goto L_0x037c;
                case 94842689: goto L_0x036f;
                case 410194178: goto L_0x0362;
                case 822688787: goto L_0x0355;
                case 868820273: goto L_0x0348;
                case 1116694660: goto L_0x033b;
                case 1380938712: goto L_0x032e;
                case 1713445842: goto L_0x0321;
                case 1874684019: goto L_0x0314;
                default: goto L_0x0311;
            }
        L_0x0311:
            r7 = -1
            goto L_0x0412
        L_0x0314:
            java.lang.String r7 = "platform"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x031d
            goto L_0x0311
        L_0x031d:
            r7 = 19
            goto L_0x0412
        L_0x0321:
            java.lang.String r7 = "abs_path"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x032a
            goto L_0x0311
        L_0x032a:
            r7 = 18
            goto L_0x0412
        L_0x032e:
            java.lang.String r7 = "function"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0337
            goto L_0x0311
        L_0x0337:
            r7 = 17
            goto L_0x0412
        L_0x033b:
            java.lang.String r7 = "context_line"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0344
            goto L_0x0311
        L_0x0344:
            r7 = 16
            goto L_0x0412
        L_0x0348:
            java.lang.String r7 = "addr_mode"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0351
            goto L_0x0311
        L_0x0351:
            r7 = 15
            goto L_0x0412
        L_0x0355:
            java.lang.String r7 = "pre_context"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x035e
            goto L_0x0311
        L_0x035e:
            r7 = 14
            goto L_0x0412
        L_0x0362:
            java.lang.String r7 = "instruction_addr"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x036b
            goto L_0x0311
        L_0x036b:
            r7 = 13
            goto L_0x0412
        L_0x036f:
            java.lang.String r7 = "colno"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0378
            goto L_0x0311
        L_0x0378:
            r7 = 12
            goto L_0x0412
        L_0x037c:
            java.lang.String r7 = "lock"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0385
            goto L_0x0311
        L_0x0385:
            r7 = 11
            goto L_0x0412
        L_0x0389:
            java.lang.String r7 = "symbol_addr"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0393
            goto L_0x0311
        L_0x0393:
            r7 = 10
            goto L_0x0412
        L_0x0397:
            java.lang.String r7 = "filename"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x03a1
            goto L_0x0311
        L_0x03a1:
            r7 = 9
            goto L_0x0412
        L_0x03a5:
            java.lang.String r7 = "package"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x03af
            goto L_0x0311
        L_0x03af:
            r7 = 8
            goto L_0x0412
        L_0x03b3:
            java.lang.String r7 = "symbol"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x03bd
            goto L_0x0311
        L_0x03bd:
            r7 = 7
            goto L_0x0412
        L_0x03bf:
            java.lang.String r7 = "native"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x03c9
            goto L_0x0311
        L_0x03c9:
            r7 = 6
            goto L_0x0412
        L_0x03cb:
            java.lang.String r7 = "module"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x03d5
            goto L_0x0311
        L_0x03d5:
            r7 = 5
            goto L_0x0412
        L_0x03d7:
            java.lang.String r7 = "lineno"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x03e1
            goto L_0x0311
        L_0x03e1:
            r7 = 4
            goto L_0x0412
        L_0x03e3:
            java.lang.String r7 = "raw_function"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x03ed
            goto L_0x0311
        L_0x03ed:
            r7 = 3
            goto L_0x0412
        L_0x03ef:
            java.lang.String r7 = "in_app"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x03f9
            goto L_0x0311
        L_0x03f9:
            r7 = 2
            goto L_0x0412
        L_0x03fb:
            java.lang.String r7 = "image_addr"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0405
            goto L_0x0311
        L_0x0405:
            r7 = 1
            goto L_0x0412
        L_0x0407:
            java.lang.String r7 = "post_context"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0411
            goto L_0x0311
        L_0x0411:
            r7 = 0
        L_0x0412:
            switch(r7) {
                case 0: goto L_0x04c2;
                case 1: goto L_0x04ba;
                case 2: goto L_0x04b2;
                case 3: goto L_0x04aa;
                case 4: goto L_0x04a2;
                case 5: goto L_0x049a;
                case 6: goto L_0x0492;
                case 7: goto L_0x048a;
                case 8: goto L_0x0482;
                case 9: goto L_0x047a;
                case 10: goto L_0x0472;
                case 11: goto L_0x0463;
                case 12: goto L_0x045b;
                case 13: goto L_0x0453;
                case 14: goto L_0x0449;
                case 15: goto L_0x0441;
                case 16: goto L_0x0439;
                case 17: goto L_0x0431;
                case 18: goto L_0x0429;
                case 19: goto L_0x0421;
                default: goto L_0x0415;
            }
        L_0x0415:
            if (r3 != 0) goto L_0x041c
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x041c:
            r0.y0(r1, r3, r6)
            goto L_0x02fb
        L_0x0421:
            java.lang.String r6 = r37.x0()
            r2.f19281m = r6
            goto L_0x02fb
        L_0x0429:
            java.lang.String r6 = r37.x0()
            r2.f19277h = r6
            goto L_0x02fb
        L_0x0431:
            java.lang.String r6 = r37.x0()
            r2.f19273d = r6
            goto L_0x02fb
        L_0x0439:
            java.lang.String r6 = r37.x0()
            r2.f19278i = r6
            goto L_0x02fb
        L_0x0441:
            java.lang.String r6 = r37.x0()
            r2.f19285q = r6
            goto L_0x02fb
        L_0x0449:
            java.lang.Object r6 = r37.u0()
            java.util.List r6 = (java.util.List) r6
            r2.f19270a = r6
            goto L_0x02fb
        L_0x0453:
            java.lang.String r6 = r37.x0()
            r2.f19284p = r6
            goto L_0x02fb
        L_0x045b:
            java.lang.Integer r6 = r37.n0()
            r2.f19276g = r6
            goto L_0x02fb
        L_0x0463:
            io.sentry.d r6 = new io.sentry.d
            r6.<init>(r4)
            java.lang.Object r6 = r0.v0(r1, r6)
            io.sentry.T1 r6 = (io.sentry.T1) r6
            r2.f19289u = r6
            goto L_0x02fb
        L_0x0472:
            java.lang.String r6 = r37.x0()
            r2.f19283o = r6
            goto L_0x02fb
        L_0x047a:
            java.lang.String r6 = r37.x0()
            r2.f19272c = r6
            goto L_0x02fb
        L_0x0482:
            java.lang.String r6 = r37.x0()
            r2.f19279k = r6
            goto L_0x02fb
        L_0x048a:
            java.lang.String r6 = r37.x0()
            r2.f19286r = r6
            goto L_0x02fb
        L_0x0492:
            java.lang.Boolean r6 = r37.p()
            r2.f19280l = r6
            goto L_0x02fb
        L_0x049a:
            java.lang.String r6 = r37.x0()
            r2.f19274e = r6
            goto L_0x02fb
        L_0x04a2:
            java.lang.Integer r6 = r37.n0()
            r2.f19275f = r6
            goto L_0x02fb
        L_0x04aa:
            java.lang.String r6 = r37.x0()
            r2.f19288t = r6
            goto L_0x02fb
        L_0x04b2:
            java.lang.Boolean r6 = r37.p()
            r2.j = r6
            goto L_0x02fb
        L_0x04ba:
            java.lang.String r6 = r37.x0()
            r2.f19282n = r6
            goto L_0x02fb
        L_0x04c2:
            java.lang.Object r6 = r37.u0()
            java.util.List r6 = (java.util.List) r6
            r2.f19271b = r6
            goto L_0x02fb
        L_0x04cc:
            r2.f19287s = r3
            r37.n()
            return r2
        L_0x04d2:
            r37.e()
            r3 = r22
            r4 = r3
            r9 = r4
            r24 = r9
            r25 = r24
            r26 = r25
            r27 = r26
            r28 = r27
            r29 = r28
            r30 = r29
            r31 = r30
            r32 = r31
            r35 = r32
        L_0x04ed:
            io.sentry.vendor.gson.stream.b r10 = r37.A0()
            io.sentry.vendor.gson.stream.b r11 = io.sentry.vendor.gson.stream.b.NAME
            if (r10 != r11) goto L_0x0641
            java.lang.String r10 = r37.t0()
            r10.getClass()
            int r11 = r10.hashCode()
            switch(r11) {
                case -2011840976: goto L_0x0580;
                case -1757797477: goto L_0x0575;
                case -1724546052: goto L_0x056a;
                case -1526966919: goto L_0x0561;
                case -1008619738: goto L_0x0556;
                case -892481550: goto L_0x054b;
                case -362243017: goto L_0x0540;
                case 3553: goto L_0x0535;
                case 3076010: goto L_0x052b;
                case 3552281: goto L_0x051e;
                case 55126294: goto L_0x0513;
                case 1270300245: goto L_0x0506;
                default: goto L_0x0503;
            }
        L_0x0503:
            r11 = -1
            goto L_0x058b
        L_0x0506:
            java.lang.String r11 = "trace_id"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x050f
            goto L_0x0503
        L_0x050f:
            r11 = 11
            goto L_0x058b
        L_0x0513:
            boolean r11 = r10.equals(r13)
            if (r11 != 0) goto L_0x051a
            goto L_0x0503
        L_0x051a:
            r11 = 10
            goto L_0x058b
        L_0x051e:
            java.lang.String r11 = "tags"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x0527
            goto L_0x0503
        L_0x0527:
            r11 = 9
            goto L_0x058b
        L_0x052b:
            boolean r11 = r10.equals(r2)
            if (r11 != 0) goto L_0x0532
            goto L_0x0503
        L_0x0532:
            r11 = 8
            goto L_0x058b
        L_0x0535:
            java.lang.String r11 = "op"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x053e
            goto L_0x0503
        L_0x053e:
            r11 = 7
            goto L_0x058b
        L_0x0540:
            java.lang.String r11 = "measurements"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x0549
            goto L_0x0503
        L_0x0549:
            r11 = 6
            goto L_0x058b
        L_0x054b:
            java.lang.String r11 = "status"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x0554
            goto L_0x0503
        L_0x0554:
            r11 = 5
            goto L_0x058b
        L_0x0556:
            java.lang.String r11 = "origin"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x055f
            goto L_0x0503
        L_0x055f:
            r11 = 4
            goto L_0x058b
        L_0x0561:
            boolean r11 = r10.equals(r6)
            if (r11 != 0) goto L_0x0568
            goto L_0x0503
        L_0x0568:
            r11 = 3
            goto L_0x058b
        L_0x056a:
            java.lang.String r11 = "description"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x0573
            goto L_0x0503
        L_0x0573:
            r11 = 2
            goto L_0x058b
        L_0x0575:
            java.lang.String r11 = "parent_span_id"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x057e
            goto L_0x0503
        L_0x057e:
            r11 = 1
            goto L_0x058b
        L_0x0580:
            java.lang.String r11 = "span_id"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x058a
            goto L_0x0503
        L_0x058a:
            r11 = 0
        L_0x058b:
            switch(r11) {
                case 0: goto L_0x0634;
                case 1: goto L_0x0623;
                case 2: goto L_0x061d;
                case 3: goto L_0x05ff;
                case 4: goto L_0x05f9;
                case 5: goto L_0x05e8;
                case 6: goto L_0x05dd;
                case 7: goto L_0x05d7;
                case 8: goto L_0x05cd;
                case 9: goto L_0x05c5;
                case 10: goto L_0x05a7;
                case 11: goto L_0x059a;
                default: goto L_0x058e;
            }
        L_0x058e:
            if (r3 != 0) goto L_0x0595
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x0595:
            r0.y0(r1, r3, r10)
            goto L_0x04ed
        L_0x059a:
            io.sentry.protocol.t r10 = new io.sentry.protocol.t
            java.lang.String r11 = r37.w0()
            r10.<init>(r11)
            r26 = r10
            goto L_0x04ed
        L_0x05a7:
            java.lang.Double r25 = r37.u()     // Catch:{ NumberFormatException -> 0x05ad }
            goto L_0x04ed
        L_0x05ad:
            java.util.Date r10 = r37.r(r38)
            if (r10 == 0) goto L_0x05c1
            long r10 = r10.getTime()
            double r10 = (double) r10
            double r10 = r10 / r7
            java.lang.Double r10 = java.lang.Double.valueOf(r10)
            r25 = r10
            goto L_0x04ed
        L_0x05c1:
            r25 = r22
            goto L_0x04ed
        L_0x05c5:
            java.lang.Object r4 = r37.u0()
            java.util.Map r4 = (java.util.Map) r4
            goto L_0x04ed
        L_0x05cd:
            java.lang.Object r10 = r37.u0()
            r35 = r10
            java.util.Map r35 = (java.util.Map) r35
            goto L_0x04ed
        L_0x05d7:
            java.lang.String r29 = r37.x0()
            goto L_0x04ed
        L_0x05dd:
            io.sentry.clientreport.a r9 = new io.sentry.clientreport.a
            r9.<init>(r5)
            java.util.HashMap r9 = r0.s0(r1, r9)
            goto L_0x04ed
        L_0x05e8:
            io.sentry.d r10 = new io.sentry.d
            r11 = 22
            r10.<init>(r11)
            java.lang.Object r10 = r0.v0(r1, r10)
            r31 = r10
            io.sentry.A2 r31 = (io.sentry.A2) r31
            goto L_0x04ed
        L_0x05f9:
            java.lang.String r32 = r37.x0()
            goto L_0x04ed
        L_0x05ff:
            java.lang.Double r24 = r37.u()     // Catch:{ NumberFormatException -> 0x0605 }
            goto L_0x04ed
        L_0x0605:
            java.util.Date r10 = r37.r(r38)
            if (r10 == 0) goto L_0x0619
            long r10 = r10.getTime()
            double r10 = (double) r10
            double r10 = r10 / r7
            java.lang.Double r10 = java.lang.Double.valueOf(r10)
            r24 = r10
            goto L_0x04ed
        L_0x0619:
            r24 = r22
            goto L_0x04ed
        L_0x061d:
            java.lang.String r30 = r37.x0()
            goto L_0x04ed
        L_0x0623:
            io.sentry.d r10 = new io.sentry.d
            r11 = 21
            r10.<init>(r11)
            java.lang.Object r10 = r0.v0(r1, r10)
            r28 = r10
            io.sentry.z2 r28 = (io.sentry.z2) r28
            goto L_0x04ed
        L_0x0634:
            io.sentry.z2 r10 = new io.sentry.z2
            java.lang.String r11 = r37.w0()
            r10.<init>(r11)
            r27 = r10
            goto L_0x04ed
        L_0x0641:
            if (r24 == 0) goto L_0x0683
            if (r26 == 0) goto L_0x067c
            if (r27 == 0) goto L_0x0675
            if (r29 == 0) goto L_0x066e
            if (r4 != 0) goto L_0x0653
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r33 = r1
            goto L_0x0655
        L_0x0653:
            r33 = r4
        L_0x0655:
            if (r9 != 0) goto L_0x065f
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r34 = r1
            goto L_0x0661
        L_0x065f:
            r34 = r9
        L_0x0661:
            io.sentry.protocol.w r1 = new io.sentry.protocol.w
            r23 = r1
            r23.<init>(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r1.f19269m = r3
            r37.n()
            return r1
        L_0x066e:
            java.lang.String r0 = "op"
            java.lang.IllegalStateException r0 = j(r0, r1)
            throw r0
        L_0x0675:
            java.lang.String r0 = "span_id"
            java.lang.IllegalStateException r0 = j(r0, r1)
            throw r0
        L_0x067c:
            java.lang.String r0 = "trace_id"
            java.lang.IllegalStateException r0 = j(r0, r1)
            throw r0
        L_0x0683:
            java.lang.IllegalStateException r0 = j(r6, r1)
            throw r0
        L_0x0688:
            r37.e()
            io.sentry.protocol.v r2 = new io.sentry.protocol.v
            r2.<init>()
            r3 = r22
        L_0x0692:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x06e9
            java.lang.String r4 = r37.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case -339173787: goto L_0x06bc;
                case 3373707: goto L_0x06b3;
                case 351608024: goto L_0x06aa;
                default: goto L_0x06a8;
            }
        L_0x06a8:
            r5 = -1
            goto L_0x06c6
        L_0x06aa:
            boolean r5 = r4.equals(r9)
            if (r5 != 0) goto L_0x06b1
            goto L_0x06a8
        L_0x06b1:
            r5 = 2
            goto L_0x06c6
        L_0x06b3:
            boolean r5 = r4.equals(r12)
            if (r5 != 0) goto L_0x06ba
            goto L_0x06a8
        L_0x06ba:
            r5 = 1
            goto L_0x06c6
        L_0x06bc:
            java.lang.String r5 = "raw_description"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x06c5
            goto L_0x06a8
        L_0x06c5:
            r5 = 0
        L_0x06c6:
            switch(r5) {
                case 0: goto L_0x06e2;
                case 1: goto L_0x06db;
                case 2: goto L_0x06d4;
                default: goto L_0x06c9;
            }
        L_0x06c9:
            if (r3 != 0) goto L_0x06d0
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x06d0:
            r0.y0(r1, r3, r4)
            goto L_0x0692
        L_0x06d4:
            java.lang.String r4 = r37.x0()
            r2.f19255b = r4
            goto L_0x0692
        L_0x06db:
            java.lang.String r4 = r37.x0()
            r2.f19254a = r4
            goto L_0x0692
        L_0x06e2:
            java.lang.String r4 = r37.x0()
            r2.f19256c = r4
            goto L_0x0692
        L_0x06e9:
            r2.f19257d = r3
            r37.n()
            return r2
        L_0x06ef:
            r37.e()
            r2 = r22
            r3 = r2
            r4 = r3
        L_0x06f6:
            io.sentry.vendor.gson.stream.b r5 = r37.A0()
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NAME
            if (r5 != r6) goto L_0x0726
            java.lang.String r5 = r37.t0()
            r5.getClass()
            boolean r6 = r5.equals(r12)
            if (r6 != 0) goto L_0x0721
            boolean r6 = r5.equals(r9)
            if (r6 != 0) goto L_0x071c
            if (r4 != 0) goto L_0x0718
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
        L_0x0718:
            r0.y0(r1, r4, r5)
            goto L_0x06f6
        L_0x071c:
            java.lang.String r3 = r37.w0()
            goto L_0x06f6
        L_0x0721:
            java.lang.String r2 = r37.w0()
            goto L_0x06f6
        L_0x0726:
            r37.n()
            if (r2 == 0) goto L_0x0742
            if (r3 == 0) goto L_0x0735
            io.sentry.protocol.u r0 = new io.sentry.protocol.u
            r0.<init>(r2, r3)
            r0.f19253c = r4
            return r0
        L_0x0735:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"version\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x0742:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"name\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x074f:
            io.sentry.protocol.t r1 = new io.sentry.protocol.t
            java.lang.String r0 = r37.w0()
            r1.<init>(r0)
            return r1
        L_0x0759:
            io.sentry.protocol.s r2 = new io.sentry.protocol.s
            r2.<init>()
            r37.e()
            r3 = r22
        L_0x0763:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0809
            java.lang.String r4 = r37.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case -1562235024: goto L_0x07b0;
                case -1068784020: goto L_0x07a5;
                case 3575610: goto L_0x079c;
                case 111972721: goto L_0x0791;
                case 1225089881: goto L_0x0786;
                case 2055832509: goto L_0x077b;
                default: goto L_0x0779;
            }
        L_0x0779:
            r5 = -1
            goto L_0x07ba
        L_0x077b:
            java.lang.String r5 = "stacktrace"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0784
            goto L_0x0779
        L_0x0784:
            r5 = 5
            goto L_0x07ba
        L_0x0786:
            java.lang.String r5 = "mechanism"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x078f
            goto L_0x0779
        L_0x078f:
            r5 = 4
            goto L_0x07ba
        L_0x0791:
            java.lang.String r5 = "value"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x079a
            goto L_0x0779
        L_0x079a:
            r5 = 3
            goto L_0x07ba
        L_0x079c:
            boolean r5 = r4.equals(r10)
            if (r5 != 0) goto L_0x07a3
            goto L_0x0779
        L_0x07a3:
            r5 = 2
            goto L_0x07ba
        L_0x07a5:
            java.lang.String r5 = "module"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x07ae
            goto L_0x0779
        L_0x07ae:
            r5 = 1
            goto L_0x07ba
        L_0x07b0:
            java.lang.String r5 = "thread_id"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x07b9
            goto L_0x0779
        L_0x07b9:
            r5 = 0
        L_0x07ba:
            switch(r5) {
                case 0: goto L_0x0801;
                case 1: goto L_0x07f9;
                case 2: goto L_0x07f1;
                case 3: goto L_0x07e9;
                case 4: goto L_0x07d8;
                case 5: goto L_0x07c8;
                default: goto L_0x07bd;
            }
        L_0x07bd:
            if (r3 != 0) goto L_0x07c4
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L_0x07c4:
            r0.y0(r1, r3, r4)
            goto L_0x0763
        L_0x07c8:
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r5 = 27
            r4.<init>(r5)
            java.lang.Object r4 = r0.v0(r1, r4)
            io.sentry.protocol.y r4 = (io.sentry.protocol.y) r4
            r2.f19246e = r4
            goto L_0x0763
        L_0x07d8:
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r5 = 15
            r4.<init>(r5)
            java.lang.Object r4 = r0.v0(r1, r4)
            io.sentry.protocol.k r4 = (io.sentry.protocol.k) r4
            r2.f19247f = r4
            goto L_0x0763
        L_0x07e9:
            java.lang.String r4 = r37.x0()
            r2.f19243b = r4
            goto L_0x0763
        L_0x07f1:
            java.lang.String r4 = r37.x0()
            r2.f19242a = r4
            goto L_0x0763
        L_0x07f9:
            java.lang.String r4 = r37.x0()
            r2.f19244c = r4
            goto L_0x0763
        L_0x0801:
            java.lang.Long r4 = r37.r0()
            r2.f19245d = r4
            goto L_0x0763
        L_0x0809:
            r37.n()
            r2.f19248g = r3
            return r2
        L_0x080f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r37.e()
            r4 = r22
            r5 = r4
            r6 = r5
        L_0x0820:
            io.sentry.vendor.gson.stream.b r7 = r37.A0()
            io.sentry.vendor.gson.stream.b r8 = io.sentry.vendor.gson.stream.b.NAME
            if (r7 != r8) goto L_0x0894
            java.lang.String r7 = r37.t0()
            r7.getClass()
            int r8 = r7.hashCode()
            switch(r8) {
                case 3373707: goto L_0x0857;
                case 351608024: goto L_0x084e;
                case 750867693: goto L_0x0843;
                case 1487029535: goto L_0x0838;
                default: goto L_0x0836;
            }
        L_0x0836:
            r8 = -1
            goto L_0x085f
        L_0x0838:
            java.lang.String r8 = "integrations"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L_0x0841
            goto L_0x0836
        L_0x0841:
            r8 = 3
            goto L_0x085f
        L_0x0843:
            java.lang.String r8 = "packages"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L_0x084c
            goto L_0x0836
        L_0x084c:
            r8 = 2
            goto L_0x085f
        L_0x084e:
            boolean r8 = r7.equals(r9)
            if (r8 != 0) goto L_0x0855
            goto L_0x0836
        L_0x0855:
            r8 = 1
            goto L_0x085f
        L_0x0857:
            boolean r8 = r7.equals(r12)
            if (r8 != 0) goto L_0x085e
            goto L_0x0836
        L_0x085e:
            r8 = 0
        L_0x085f:
            switch(r8) {
                case 0: goto L_0x088f;
                case 1: goto L_0x088a;
                case 2: goto L_0x0879;
                case 3: goto L_0x086d;
                default: goto L_0x0862;
            }
        L_0x0862:
            if (r6 != 0) goto L_0x0869
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
        L_0x0869:
            r0.y0(r1, r6, r7)
            goto L_0x0820
        L_0x086d:
            java.lang.Object r7 = r37.u0()
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L_0x0820
            r3.addAll(r7)
            goto L_0x0820
        L_0x0879:
            io.sentry.clientreport.a r7 = new io.sentry.clientreport.a
            r8 = 23
            r7.<init>(r8)
            java.util.ArrayList r7 = r0.p0(r1, r7)
            if (r7 == 0) goto L_0x0820
            r2.addAll(r7)
            goto L_0x0820
        L_0x088a:
            java.lang.String r5 = r37.w0()
            goto L_0x0820
        L_0x088f:
            java.lang.String r4 = r37.w0()
            goto L_0x0820
        L_0x0894:
            r37.n()
            if (r4 == 0) goto L_0x08be
            if (r5 == 0) goto L_0x08b1
            io.sentry.protocol.r r0 = new io.sentry.protocol.r
            r0.<init>(r4, r5)
            java.util.concurrent.CopyOnWriteArraySet r1 = new java.util.concurrent.CopyOnWriteArraySet
            r1.<init>(r2)
            r0.f19239c = r1
            java.util.concurrent.CopyOnWriteArraySet r1 = new java.util.concurrent.CopyOnWriteArraySet
            r1.<init>(r3)
            r0.f19240d = r1
            r0.f19241e = r6
            return r0
        L_0x08b1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"version\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x08be:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"name\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x08cb:
            io.sentry.protocol.q r2 = new io.sentry.protocol.q
            r2.<init>()
            r37.e()
            r3 = r22
        L_0x08d5:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0942
            java.lang.String r4 = r37.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case 270207856: goto L_0x090e;
                case 696101379: goto L_0x0903;
                case 1111241618: goto L_0x08f8;
                case 1111483790: goto L_0x08ed;
                default: goto L_0x08eb;
            }
        L_0x08eb:
            r5 = -1
            goto L_0x0918
        L_0x08ed:
            java.lang.String r5 = "version_minor"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x08f6
            goto L_0x08eb
        L_0x08f6:
            r5 = 3
            goto L_0x0918
        L_0x08f8:
            java.lang.String r5 = "version_major"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0901
            goto L_0x08eb
        L_0x0901:
            r5 = 2
            goto L_0x0918
        L_0x0903:
            java.lang.String r5 = "version_patchlevel"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x090c
            goto L_0x08eb
        L_0x090c:
            r5 = 1
            goto L_0x0918
        L_0x090e:
            java.lang.String r5 = "sdk_name"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0917
            goto L_0x08eb
        L_0x0917:
            r5 = 0
        L_0x0918:
            switch(r5) {
                case 0: goto L_0x093b;
                case 1: goto L_0x0934;
                case 2: goto L_0x092d;
                case 3: goto L_0x0926;
                default: goto L_0x091b;
            }
        L_0x091b:
            if (r3 != 0) goto L_0x0922
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L_0x0922:
            r0.y0(r1, r3, r4)
            goto L_0x08d5
        L_0x0926:
            java.lang.Integer r4 = r37.n0()
            r2.f19234c = r4
            goto L_0x08d5
        L_0x092d:
            java.lang.Integer r4 = r37.n0()
            r2.f19233b = r4
            goto L_0x08d5
        L_0x0934:
            java.lang.Integer r4 = r37.n0()
            r2.f19235d = r4
            goto L_0x08d5
        L_0x093b:
            java.lang.String r4 = r37.x0()
            r2.f19232a = r4
            goto L_0x08d5
        L_0x0942:
            r37.n()
            r2.f19236e = r3
            return r2
        L_0x0948:
            r37.e()
            io.sentry.protocol.n r3 = new io.sentry.protocol.n
            r3.<init>()
            r4 = r22
        L_0x0952:
            io.sentry.vendor.gson.stream.b r5 = r37.A0()
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NAME
            if (r5 != r6) goto L_0x0a65
            java.lang.String r5 = r37.t0()
            r5.getClass()
            int r6 = r5.hashCode()
            switch(r6) {
                case -1650269616: goto L_0x09dc;
                case -1077554975: goto L_0x09d1;
                case 100589: goto L_0x09c6;
                case 116079: goto L_0x09bb;
                case 3076010: goto L_0x09b2;
                case 106069776: goto L_0x09a7;
                case 795307910: goto L_0x099c;
                case 952189583: goto L_0x0991;
                case 1252988030: goto L_0x0985;
                case 1595298664: goto L_0x0978;
                case 1980646230: goto L_0x096b;
                default: goto L_0x0968;
            }
        L_0x0968:
            r6 = -1
            goto L_0x09e6
        L_0x096b:
            java.lang.String r6 = "api_target"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0974
            goto L_0x0968
        L_0x0974:
            r6 = 10
            goto L_0x09e6
        L_0x0978:
            java.lang.String r6 = "query_string"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0981
            goto L_0x0968
        L_0x0981:
            r6 = 9
            goto L_0x09e6
        L_0x0985:
            java.lang.String r6 = "body_size"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x098e
            goto L_0x0968
        L_0x098e:
            r6 = 8
            goto L_0x09e6
        L_0x0991:
            java.lang.String r6 = "cookies"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x099a
            goto L_0x0968
        L_0x099a:
            r6 = 7
            goto L_0x09e6
        L_0x099c:
            java.lang.String r6 = "headers"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x09a5
            goto L_0x0968
        L_0x09a5:
            r6 = 6
            goto L_0x09e6
        L_0x09a7:
            java.lang.String r6 = "other"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x09b0
            goto L_0x0968
        L_0x09b0:
            r6 = 5
            goto L_0x09e6
        L_0x09b2:
            boolean r6 = r5.equals(r2)
            if (r6 != 0) goto L_0x09b9
            goto L_0x0968
        L_0x09b9:
            r6 = 4
            goto L_0x09e6
        L_0x09bb:
            java.lang.String r6 = "url"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x09c4
            goto L_0x0968
        L_0x09c4:
            r6 = 3
            goto L_0x09e6
        L_0x09c6:
            java.lang.String r6 = "env"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x09cf
            goto L_0x0968
        L_0x09cf:
            r6 = 2
            goto L_0x09e6
        L_0x09d1:
            java.lang.String r6 = "method"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x09da
            goto L_0x0968
        L_0x09da:
            r6 = 1
            goto L_0x09e6
        L_0x09dc:
            java.lang.String r6 = "fragment"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x09e5
            goto L_0x0968
        L_0x09e5:
            r6 = 0
        L_0x09e6:
            switch(r6) {
                case 0: goto L_0x0a5d;
                case 1: goto L_0x0a55;
                case 2: goto L_0x0a45;
                case 3: goto L_0x0a3d;
                case 4: goto L_0x0a35;
                case 5: goto L_0x0a25;
                case 6: goto L_0x0a15;
                case 7: goto L_0x0a0d;
                case 8: goto L_0x0a05;
                case 9: goto L_0x09fd;
                case 10: goto L_0x09f5;
                default: goto L_0x09e9;
            }
        L_0x09e9:
            if (r4 != 0) goto L_0x09f0
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
        L_0x09f0:
            r0.y0(r1, r4, r5)
            goto L_0x0952
        L_0x09f5:
            java.lang.String r5 = r37.x0()
            r3.f19224k = r5
            goto L_0x0952
        L_0x09fd:
            java.lang.String r5 = r37.x0()
            r3.f19217c = r5
            goto L_0x0952
        L_0x0a05:
            java.lang.Long r5 = r37.r0()
            r3.f19222h = r5
            goto L_0x0952
        L_0x0a0d:
            java.lang.String r5 = r37.x0()
            r3.f19219e = r5
            goto L_0x0952
        L_0x0a15:
            java.lang.Object r5 = r37.u0()
            java.util.Map r5 = (java.util.Map) r5
            if (r5 == 0) goto L_0x0952
            java.util.concurrent.ConcurrentHashMap r5 = c1.K.s(r5)
            r3.f19220f = r5
            goto L_0x0952
        L_0x0a25:
            java.lang.Object r5 = r37.u0()
            java.util.Map r5 = (java.util.Map) r5
            if (r5 == 0) goto L_0x0952
            java.util.concurrent.ConcurrentHashMap r5 = c1.K.s(r5)
            r3.f19223i = r5
            goto L_0x0952
        L_0x0a35:
            java.lang.Object r5 = r37.u0()
            r3.f19218d = r5
            goto L_0x0952
        L_0x0a3d:
            java.lang.String r5 = r37.x0()
            r3.f19215a = r5
            goto L_0x0952
        L_0x0a45:
            java.lang.Object r5 = r37.u0()
            java.util.Map r5 = (java.util.Map) r5
            if (r5 == 0) goto L_0x0952
            java.util.concurrent.ConcurrentHashMap r5 = c1.K.s(r5)
            r3.f19221g = r5
            goto L_0x0952
        L_0x0a55:
            java.lang.String r5 = r37.x0()
            r3.f19216b = r5
            goto L_0x0952
        L_0x0a5d:
            java.lang.String r5 = r37.x0()
            r3.j = r5
            goto L_0x0952
        L_0x0a65:
            r3.f19225l = r4
            r37.n()
            return r3
        L_0x0a6b:
            io.sentry.protocol.m r0 = g(r37, r38)
            return r0
        L_0x0a70:
            r37.e()
            io.sentry.protocol.l r2 = new io.sentry.protocol.l
            r2.<init>()
            r3 = r22
        L_0x0a7a:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0ad9
            java.lang.String r4 = r37.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case -995427962: goto L_0x0aa8;
                case 954925063: goto L_0x0a9d;
                case 1811591356: goto L_0x0a92;
                default: goto L_0x0a90;
            }
        L_0x0a90:
            r5 = -1
            goto L_0x0ab2
        L_0x0a92:
            java.lang.String r5 = "formatted"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0a9b
            goto L_0x0a90
        L_0x0a9b:
            r5 = 2
            goto L_0x0ab2
        L_0x0a9d:
            java.lang.String r5 = "message"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0aa6
            goto L_0x0a90
        L_0x0aa6:
            r5 = 1
            goto L_0x0ab2
        L_0x0aa8:
            java.lang.String r5 = "params"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0ab1
            goto L_0x0a90
        L_0x0ab1:
            r5 = 0
        L_0x0ab2:
            switch(r5) {
                case 0: goto L_0x0ace;
                case 1: goto L_0x0ac7;
                case 2: goto L_0x0ac0;
                default: goto L_0x0ab5;
            }
        L_0x0ab5:
            if (r3 != 0) goto L_0x0abc
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x0abc:
            r0.y0(r1, r3, r4)
            goto L_0x0a7a
        L_0x0ac0:
            java.lang.String r4 = r37.x0()
            r2.f19204a = r4
            goto L_0x0a7a
        L_0x0ac7:
            java.lang.String r4 = r37.x0()
            r2.f19205b = r4
            goto L_0x0a7a
        L_0x0ace:
            java.lang.Object r4 = r37.u0()
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L_0x0a7a
            r2.f19206c = r4
            goto L_0x0a7a
        L_0x0ad9:
            r2.f19207d = r3
            r37.n()
            return r2
        L_0x0adf:
            io.sentry.protocol.k r3 = new io.sentry.protocol.k
            r3.<init>()
            r37.e()
            r4 = r22
        L_0x0ae9:
            io.sentry.vendor.gson.stream.b r5 = r37.A0()
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NAME
            if (r5 != r6) goto L_0x0bd9
            java.lang.String r5 = r37.t0()
            r5.getClass()
            int r6 = r5.hashCode()
            switch(r6) {
                case -1724546052: goto L_0x0b64;
                case -268203253: goto L_0x0b59;
                case 3076010: goto L_0x0b50;
                case 3347973: goto L_0x0b45;
                case 3575610: goto L_0x0b3c;
                case 692803388: goto L_0x0b31;
                case 989128517: goto L_0x0b26;
                case 1032012154: goto L_0x0b1b;
                case 1297152568: goto L_0x0b0f;
                case 2070327504: goto L_0x0b02;
                default: goto L_0x0aff;
            }
        L_0x0aff:
            r6 = -1
            goto L_0x0b6e
        L_0x0b02:
            java.lang.String r6 = "parent_id"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0b0b
            goto L_0x0aff
        L_0x0b0b:
            r6 = 9
            goto L_0x0b6e
        L_0x0b0f:
            java.lang.String r6 = "help_link"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0b18
            goto L_0x0aff
        L_0x0b18:
            r6 = 8
            goto L_0x0b6e
        L_0x0b1b:
            java.lang.String r6 = "is_exception_group"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0b24
            goto L_0x0aff
        L_0x0b24:
            r6 = 7
            goto L_0x0b6e
        L_0x0b26:
            java.lang.String r6 = "synthetic"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0b2f
            goto L_0x0aff
        L_0x0b2f:
            r6 = 6
            goto L_0x0b6e
        L_0x0b31:
            java.lang.String r6 = "handled"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0b3a
            goto L_0x0aff
        L_0x0b3a:
            r6 = 5
            goto L_0x0b6e
        L_0x0b3c:
            boolean r6 = r5.equals(r10)
            if (r6 != 0) goto L_0x0b43
            goto L_0x0aff
        L_0x0b43:
            r6 = 4
            goto L_0x0b6e
        L_0x0b45:
            java.lang.String r6 = "meta"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0b4e
            goto L_0x0aff
        L_0x0b4e:
            r6 = 3
            goto L_0x0b6e
        L_0x0b50:
            boolean r6 = r5.equals(r2)
            if (r6 != 0) goto L_0x0b57
            goto L_0x0aff
        L_0x0b57:
            r6 = 2
            goto L_0x0b6e
        L_0x0b59:
            java.lang.String r6 = "exception_id"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0b62
            goto L_0x0aff
        L_0x0b62:
            r6 = 1
            goto L_0x0b6e
        L_0x0b64:
            java.lang.String r6 = "description"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0b6d
            goto L_0x0aff
        L_0x0b6d:
            r6 = 0
        L_0x0b6e:
            switch(r6) {
                case 0: goto L_0x0bd1;
                case 1: goto L_0x0bc9;
                case 2: goto L_0x0bbb;
                case 3: goto L_0x0bad;
                case 4: goto L_0x0ba5;
                case 5: goto L_0x0b9d;
                case 6: goto L_0x0b95;
                case 7: goto L_0x0b8d;
                case 8: goto L_0x0b85;
                case 9: goto L_0x0b7d;
                default: goto L_0x0b71;
            }
        L_0x0b71:
            if (r4 != 0) goto L_0x0b78
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
        L_0x0b78:
            r0.y0(r1, r4, r5)
            goto L_0x0ae9
        L_0x0b7d:
            java.lang.Integer r5 = r37.n0()
            r3.f19202i = r5
            goto L_0x0ae9
        L_0x0b85:
            java.lang.String r5 = r37.x0()
            r3.f19196c = r5
            goto L_0x0ae9
        L_0x0b8d:
            java.lang.Boolean r5 = r37.p()
            r3.j = r5
            goto L_0x0ae9
        L_0x0b95:
            java.lang.Boolean r5 = r37.p()
            r3.f19200g = r5
            goto L_0x0ae9
        L_0x0b9d:
            java.lang.Boolean r5 = r37.p()
            r3.f19197d = r5
            goto L_0x0ae9
        L_0x0ba5:
            java.lang.String r5 = r37.x0()
            r3.f19194a = r5
            goto L_0x0ae9
        L_0x0bad:
            java.lang.Object r5 = r37.u0()
            java.util.Map r5 = (java.util.Map) r5
            java.util.concurrent.ConcurrentHashMap r5 = c1.K.s(r5)
            r3.f19198e = r5
            goto L_0x0ae9
        L_0x0bbb:
            java.lang.Object r5 = r37.u0()
            java.util.Map r5 = (java.util.Map) r5
            java.util.concurrent.ConcurrentHashMap r5 = c1.K.s(r5)
            r3.f19199f = r5
            goto L_0x0ae9
        L_0x0bc9:
            java.lang.Integer r5 = r37.n0()
            r3.f19201h = r5
            goto L_0x0ae9
        L_0x0bd1:
            java.lang.String r5 = r37.x0()
            r3.f19195b = r5
            goto L_0x0ae9
        L_0x0bd9:
            r37.n()
            r3.f19203k = r4
            return r3
        L_0x0bdf:
            r37.e()
            r2 = r22
            r3 = r2
            r4 = r3
        L_0x0be6:
            io.sentry.vendor.gson.stream.b r5 = r37.A0()
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NAME
            if (r5 != r6) goto L_0x0c1c
            java.lang.String r5 = r37.t0()
            r5.getClass()
            java.lang.String r6 = "unit"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0c17
            java.lang.String r6 = "value"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0c10
            if (r4 != 0) goto L_0x0c0c
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
        L_0x0c0c:
            r0.y0(r1, r4, r5)
            goto L_0x0be6
        L_0x0c10:
            java.lang.Object r2 = r37.u0()
            java.lang.Number r2 = (java.lang.Number) r2
            goto L_0x0be6
        L_0x0c17:
            java.lang.String r3 = r37.x0()
            goto L_0x0be6
        L_0x0c1c:
            r37.n()
            if (r2 == 0) goto L_0x0c29
            io.sentry.protocol.j r0 = new io.sentry.protocol.j
            r0.<init>(r3, r2)
            r0.f19193d = r4
            return r0
        L_0x0c29:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required field \"value\""
            r0.<init>(r2)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r1.q(r3, r2, r0)
            throw r0
        L_0x0c36:
            io.sentry.protocol.i r0 = f(r37, r38)
            return r0
        L_0x0c3b:
            r37.e()
            io.sentry.protocol.h r2 = new io.sentry.protocol.h
            r2.<init>()
            r3 = r22
        L_0x0c45:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0ca0
            java.lang.String r4 = r37.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case -934795532: goto L_0x0c73;
                case 3053931: goto L_0x0c68;
                case 1481071862: goto L_0x0c5d;
                default: goto L_0x0c5b;
            }
        L_0x0c5b:
            r5 = -1
            goto L_0x0c7d
        L_0x0c5d:
            java.lang.String r5 = "country_code"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0c66
            goto L_0x0c5b
        L_0x0c66:
            r5 = 2
            goto L_0x0c7d
        L_0x0c68:
            java.lang.String r5 = "city"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0c71
            goto L_0x0c5b
        L_0x0c71:
            r5 = 1
            goto L_0x0c7d
        L_0x0c73:
            java.lang.String r5 = "region"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0c7c
            goto L_0x0c5b
        L_0x0c7c:
            r5 = 0
        L_0x0c7d:
            switch(r5) {
                case 0: goto L_0x0c99;
                case 1: goto L_0x0c92;
                case 2: goto L_0x0c8b;
                default: goto L_0x0c80;
            }
        L_0x0c80:
            if (r3 != 0) goto L_0x0c87
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x0c87:
            r0.y0(r1, r3, r4)
            goto L_0x0c45
        L_0x0c8b:
            java.lang.String r4 = r37.x0()
            r2.f19178b = r4
            goto L_0x0c45
        L_0x0c92:
            java.lang.String r4 = r37.x0()
            r2.f19177a = r4
            goto L_0x0c45
        L_0x0c99:
            java.lang.String r4 = r37.x0()
            r2.f19179c = r4
            goto L_0x0c45
        L_0x0ca0:
            r2.f19180d = r3
            r37.n()
            return r2
        L_0x0ca6:
            io.sentry.protocol.g r0 = e(r37, r38)
            return r0
        L_0x0cab:
            java.lang.String r0 = r37.w0()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            io.sentry.protocol.e r0 = io.sentry.protocol.C1242e.valueOf(r0)
            return r0
        L_0x0cba:
            io.sentry.protocol.f r0 = d(r37, r38)
            return r0
        L_0x0cbf:
            io.sentry.protocol.d r2 = new io.sentry.protocol.d
            r2.<init>()
            r37.e()
            r3 = r22
        L_0x0cc9:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0d0f
            java.lang.String r4 = r37.t0()
            r4.getClass()
            java.lang.String r5 = "images"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0d03
            java.lang.String r5 = "sdk_info"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0cf3
            if (r3 != 0) goto L_0x0cef
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L_0x0cef:
            r0.y0(r1, r3, r4)
            goto L_0x0cc9
        L_0x0cf3:
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r5 = 19
            r4.<init>(r5)
            java.lang.Object r4 = r0.v0(r1, r4)
            io.sentry.protocol.q r4 = (io.sentry.protocol.q) r4
            r2.f19134a = r4
            goto L_0x0cc9
        L_0x0d03:
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r4.<init>(r15)
            java.util.ArrayList r4 = r0.p0(r1, r4)
            r2.f19135b = r4
            goto L_0x0cc9
        L_0x0d0f:
            r37.n()
            r2.f19136c = r3
            return r2
        L_0x0d15:
            io.sentry.protocol.DebugImage r2 = new io.sentry.protocol.DebugImage
            r2.<init>()
            r37.e()
            r3 = r22
        L_0x0d1f:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0df9
            java.lang.String r4 = r37.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case -1840639000: goto L_0x0d8f;
                case -1443345323: goto L_0x0d84;
                case -1442803611: goto L_0x0d79;
                case -1127437170: goto L_0x0d6e;
                case 3002454: goto L_0x0d63;
                case 3575610: goto L_0x0d5a;
                case 3601339: goto L_0x0d4f;
                case 547804807: goto L_0x0d44;
                case 941842605: goto L_0x0d38;
                default: goto L_0x0d35;
            }
        L_0x0d35:
            r5 = -1
            goto L_0x0d99
        L_0x0d38:
            java.lang.String r5 = "code_id"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0d41
            goto L_0x0d35
        L_0x0d41:
            r5 = 8
            goto L_0x0d99
        L_0x0d44:
            java.lang.String r5 = "debug_id"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0d4d
            goto L_0x0d35
        L_0x0d4d:
            r5 = 7
            goto L_0x0d99
        L_0x0d4f:
            java.lang.String r5 = "uuid"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0d58
            goto L_0x0d35
        L_0x0d58:
            r5 = 6
            goto L_0x0d99
        L_0x0d5a:
            boolean r5 = r4.equals(r10)
            if (r5 != 0) goto L_0x0d61
            goto L_0x0d35
        L_0x0d61:
            r5 = 5
            goto L_0x0d99
        L_0x0d63:
            java.lang.String r5 = "arch"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0d6c
            goto L_0x0d35
        L_0x0d6c:
            r5 = 4
            goto L_0x0d99
        L_0x0d6e:
            java.lang.String r5 = "code_file"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0d77
            goto L_0x0d35
        L_0x0d77:
            r5 = 3
            goto L_0x0d99
        L_0x0d79:
            java.lang.String r5 = "image_size"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0d82
            goto L_0x0d35
        L_0x0d82:
            r5 = 2
            goto L_0x0d99
        L_0x0d84:
            java.lang.String r5 = "image_addr"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0d8d
            goto L_0x0d35
        L_0x0d8d:
            r5 = 1
            goto L_0x0d99
        L_0x0d8f:
            java.lang.String r5 = "debug_file"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0d98
            goto L_0x0d35
        L_0x0d98:
            r5 = 0
        L_0x0d99:
            switch(r5) {
                case 0: goto L_0x0df0;
                case 1: goto L_0x0de7;
                case 2: goto L_0x0dde;
                case 3: goto L_0x0dd5;
                case 4: goto L_0x0dcc;
                case 5: goto L_0x0dc3;
                case 6: goto L_0x0dba;
                case 7: goto L_0x0db1;
                case 8: goto L_0x0da8;
                default: goto L_0x0d9c;
            }
        L_0x0d9c:
            if (r3 != 0) goto L_0x0da3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L_0x0da3:
            r0.y0(r1, r3, r4)
            goto L_0x0d1f
        L_0x0da8:
            java.lang.String r4 = r37.x0()
            java.lang.String unused = r2.codeId = r4
            goto L_0x0d1f
        L_0x0db1:
            java.lang.String r4 = r37.x0()
            java.lang.String unused = r2.debugId = r4
            goto L_0x0d1f
        L_0x0dba:
            java.lang.String r4 = r37.x0()
            java.lang.String unused = r2.uuid = r4
            goto L_0x0d1f
        L_0x0dc3:
            java.lang.String r4 = r37.x0()
            java.lang.String unused = r2.type = r4
            goto L_0x0d1f
        L_0x0dcc:
            java.lang.String r4 = r37.x0()
            java.lang.String unused = r2.arch = r4
            goto L_0x0d1f
        L_0x0dd5:
            java.lang.String r4 = r37.x0()
            java.lang.String unused = r2.codeFile = r4
            goto L_0x0d1f
        L_0x0dde:
            java.lang.Long r4 = r37.r0()
            java.lang.Long unused = r2.imageSize = r4
            goto L_0x0d1f
        L_0x0de7:
            java.lang.String r4 = r37.x0()
            java.lang.String unused = r2.imageAddr = r4
            goto L_0x0d1f
        L_0x0df0:
            java.lang.String r4 = r37.x0()
            java.lang.String unused = r2.debugFile = r4
            goto L_0x0d1f
        L_0x0df9:
            r37.n()
            r2.setUnknown(r3)
            return r2
        L_0x0e00:
            io.sentry.protocol.c r0 = c(r37, r38)
            return r0
        L_0x0e05:
            r37.e()
            io.sentry.protocol.b r2 = new io.sentry.protocol.b
            r2.<init>()
            r3 = r22
        L_0x0e0f:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0e43
            java.lang.String r4 = r37.t0()
            r4.getClass()
            boolean r5 = r4.equals(r12)
            if (r5 != 0) goto L_0x0e3c
            boolean r5 = r4.equals(r9)
            if (r5 != 0) goto L_0x0e35
            if (r3 != 0) goto L_0x0e31
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x0e31:
            r0.y0(r1, r3, r4)
            goto L_0x0e0f
        L_0x0e35:
            java.lang.String r4 = r37.x0()
            r2.f19130b = r4
            goto L_0x0e0f
        L_0x0e3c:
            java.lang.String r4 = r37.x0()
            r2.f19129a = r4
            goto L_0x0e0f
        L_0x0e43:
            r2.f19131c = r3
            r37.n()
            return r2
        L_0x0e49:
            io.sentry.protocol.a r0 = b(r37, r38)
            return r0
        L_0x0e4e:
            r37.e()
            io.sentry.profilemeasurements.b r2 = new io.sentry.profilemeasurements.b
            r3 = 0
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r21)
            io.sentry.Y1 r9 = new io.sentry.Y1
            java.util.Date r10 = new java.util.Date
            r10.<init>(r3)
            r9.<init>(r10, r3)
            r2.<init>(r5, r6, r9)
            r3 = r22
        L_0x0e6c:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0ee3
            java.lang.String r4 = r37.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case -1709412534: goto L_0x0e98;
                case 55126294: goto L_0x0e8f;
                case 111972721: goto L_0x0e84;
                default: goto L_0x0e82;
            }
        L_0x0e82:
            r5 = -1
            goto L_0x0ea2
        L_0x0e84:
            java.lang.String r5 = "value"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0e8d
            goto L_0x0e82
        L_0x0e8d:
            r5 = 2
            goto L_0x0ea2
        L_0x0e8f:
            boolean r5 = r4.equals(r13)
            if (r5 != 0) goto L_0x0e96
            goto L_0x0e82
        L_0x0e96:
            r5 = 1
            goto L_0x0ea2
        L_0x0e98:
            java.lang.String r5 = "elapsed_since_start_ns"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0ea1
            goto L_0x0e82
        L_0x0ea1:
            r5 = 0
        L_0x0ea2:
            switch(r5) {
                case 0: goto L_0x0eda;
                case 1: goto L_0x0ebd;
                case 2: goto L_0x0eb0;
                default: goto L_0x0ea5;
            }
        L_0x0ea5:
            if (r3 != 0) goto L_0x0eac
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x0eac:
            r0.y0(r1, r3, r4)
            goto L_0x0e6c
        L_0x0eb0:
            java.lang.Double r4 = r37.u()
            if (r4 == 0) goto L_0x0e6c
            double r4 = r4.doubleValue()
            r2.f19083d = r4
            goto L_0x0e6c
        L_0x0ebd:
            java.lang.Double r4 = r37.u()     // Catch:{ NumberFormatException -> 0x0ec2 }
            goto L_0x0ed5
        L_0x0ec2:
            java.util.Date r4 = r37.r(r38)
            if (r4 == 0) goto L_0x0ed3
            long r4 = r4.getTime()
            double r4 = (double) r4
            double r4 = r4 / r7
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            goto L_0x0ed5
        L_0x0ed3:
            r4 = r22
        L_0x0ed5:
            if (r4 == 0) goto L_0x0e6c
            r2.f19081b = r4
            goto L_0x0e6c
        L_0x0eda:
            java.lang.String r4 = r37.x0()
            if (r4 == 0) goto L_0x0e6c
            r2.f19082c = r4
            goto L_0x0e6c
        L_0x0ee3:
            r2.f19080a = r3
            r37.n()
            return r2
        L_0x0ee9:
            r37.e()
            io.sentry.profilemeasurements.a r2 = new io.sentry.profilemeasurements.a
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r4 = "unknown"
            r2.<init>(r4, r3)
            r3 = r22
        L_0x0efa:
            io.sentry.vendor.gson.stream.b r4 = r37.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0f3d
            java.lang.String r4 = r37.t0()
            r4.getClass()
            java.lang.String r5 = "values"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0f2e
            java.lang.String r5 = "unit"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0f24
            if (r3 != 0) goto L_0x0f20
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
        L_0x0f20:
            r0.y0(r1, r3, r4)
            goto L_0x0f2c
        L_0x0f24:
            java.lang.String r4 = r37.x0()
            if (r4 == 0) goto L_0x0f2c
            r2.f19078b = r4
        L_0x0f2c:
            r5 = 3
            goto L_0x0efa
        L_0x0f2e:
            io.sentry.clientreport.a r4 = new io.sentry.clientreport.a
            r5 = 3
            r4.<init>(r5)
            java.util.ArrayList r4 = r0.p0(r1, r4)
            if (r4 == 0) goto L_0x0efa
            r2.f19079c = r4
            goto L_0x0efa
        L_0x0f3d:
            r2.f19077a = r3
            r37.n()
            return r2
        L_0x0f43:
            r37.e()
            r2 = r22
            r3 = r2
            r4 = r3
            r5 = r4
        L_0x0f4b:
            io.sentry.vendor.gson.stream.b r6 = r37.A0()
            io.sentry.vendor.gson.stream.b r7 = io.sentry.vendor.gson.stream.b.NAME
            if (r6 != r7) goto L_0x0fa0
            java.lang.String r6 = r37.t0()
            r6.getClass()
            int r7 = r6.hashCode()
            switch(r7) {
                case -1285004149: goto L_0x0f79;
                case -934964668: goto L_0x0f6e;
                case 50511102: goto L_0x0f63;
                default: goto L_0x0f61;
            }
        L_0x0f61:
            r7 = -1
            goto L_0x0f83
        L_0x0f63:
            java.lang.String r7 = "category"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0f6c
            goto L_0x0f61
        L_0x0f6c:
            r7 = 2
            goto L_0x0f83
        L_0x0f6e:
            java.lang.String r7 = "reason"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0f77
            goto L_0x0f61
        L_0x0f77:
            r7 = 1
            goto L_0x0f83
        L_0x0f79:
            java.lang.String r7 = "quantity"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L_0x0f82
            goto L_0x0f61
        L_0x0f82:
            r7 = 0
        L_0x0f83:
            switch(r7) {
                case 0: goto L_0x0f9b;
                case 1: goto L_0x0f96;
                case 2: goto L_0x0f91;
                default: goto L_0x0f86;
            }
        L_0x0f86:
            if (r5 != 0) goto L_0x0f8d
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L_0x0f8d:
            r0.y0(r1, r5, r6)
            goto L_0x0f4b
        L_0x0f91:
            java.lang.String r3 = r37.x0()
            goto L_0x0f4b
        L_0x0f96:
            java.lang.String r2 = r37.x0()
            goto L_0x0f4b
        L_0x0f9b:
            java.lang.Long r4 = r37.r0()
            goto L_0x0f4b
        L_0x0fa0:
            r37.n()
            if (r2 == 0) goto L_0x0fbf
            if (r3 == 0) goto L_0x0fb8
            if (r4 == 0) goto L_0x0fb1
            io.sentry.clientreport.e r0 = new io.sentry.clientreport.e
            r0.<init>(r2, r3, r4)
            r0.f18896d = r5
            return r0
        L_0x0fb1:
            java.lang.String r0 = "quantity"
            java.lang.IllegalStateException r0 = i(r0, r1)
            throw r0
        L_0x0fb8:
            java.lang.String r0 = "category"
            java.lang.IllegalStateException r0 = i(r0, r1)
            throw r0
        L_0x0fbf:
            java.lang.String r0 = "reason"
            java.lang.IllegalStateException r0 = i(r0, r1)
            throw r0
        L_0x0fc6:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r37.e()
            r3 = r22
            r4 = r3
        L_0x0fd1:
            io.sentry.vendor.gson.stream.b r5 = r37.A0()
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NAME
            if (r5 != r6) goto L_0x100d
            java.lang.String r5 = r37.t0()
            r5.getClass()
            java.lang.String r6 = "discarded_events"
            boolean r6 = r5.equals(r6)
            if (r6 != 0) goto L_0x0fff
            boolean r6 = r5.equals(r13)
            if (r6 != 0) goto L_0x0ffa
            if (r4 != 0) goto L_0x0ff5
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
        L_0x0ff5:
            r0.y0(r1, r4, r5)
        L_0x0ff8:
            r6 = 1
            goto L_0x0fd1
        L_0x0ffa:
            java.util.Date r3 = r37.r(r38)
            goto L_0x0ff8
        L_0x0fff:
            io.sentry.clientreport.a r5 = new io.sentry.clientreport.a
            r6 = 1
            r5.<init>(r6)
            java.util.ArrayList r5 = r0.p0(r1, r5)
            r2.addAll(r5)
            goto L_0x0fd1
        L_0x100d:
            r37.n()
            if (r3 == 0) goto L_0x1027
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L_0x1020
            io.sentry.clientreport.b r0 = new io.sentry.clientreport.b
            r0.<init>(r3, r2)
            r0.f18890c = r4
            return r0
        L_0x1020:
            java.lang.String r0 = "discarded_events"
            java.lang.IllegalStateException r0 = h(r0, r1)
            throw r0
        L_0x1027:
            java.lang.IllegalStateException r0 = h(r13, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.clientreport.a.a(io.sentry.x0, io.sentry.ILogger):java.lang.Object");
    }
}
