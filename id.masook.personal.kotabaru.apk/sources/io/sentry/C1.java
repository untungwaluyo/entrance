package io.sentry;

import I4.C0093g;
import I4.C0095i;
import I8.F;
import V2.n;
import android.support.v4.media.session.h;
import com.google.android.gms.internal.measurement.A1;
import io.sentry.clientreport.d;
import io.sentry.logger.a;
import io.sentry.logger.b;
import io.sentry.logger.c;
import io.sentry.protocol.A;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.C1241d;
import io.sentry.protocol.r;
import io.sentry.protocol.t;
import io.sentry.transport.f;
import io.sentry.transport.o;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import k4.u0;
import q8.C1639e;
import q8.C1640f;
import r8.C1681c;

public final class C1 implements Z {

    /* renamed from: a  reason: collision with root package name */
    public boolean f18016a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f18017b;

    /* renamed from: c  reason: collision with root package name */
    public final Closeable f18018c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f18019d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f18020e;

    /* JADX WARNING: type inference failed for: r0v8, types: [io.sentry.i0, java.lang.Object] */
    public C1(m2 m2Var) {
        this.f18019d = new Object();
        this.f18017b = m2Var;
        this.f18016a = true;
        C1215i0 transportFactory = m2Var.getTransportFactory();
        boolean z9 = transportFactory instanceof T0;
        C1215i0 i0Var = transportFactory;
        if (z9) {
            ? obj = new Object();
            m2Var.setTransportFactory(obj);
            i0Var = obj;
        }
        C1265x retrieveParsedDsn = m2Var.retrieveParsedDsn();
        String sentryClientName = m2Var.getSentryClientName();
        URI uri = retrieveParsedDsn.f19532c;
        String uri2 = uri.resolve(uri.getPath() + "/envelope/").toString();
        StringBuilder s3 = h.s("Sentry sentry_version=7,sentry_client=", sentryClientName, ",sentry_key=");
        s3.append(retrieveParsedDsn.f19531b);
        String str = retrieveParsedDsn.f19530a;
        s3.append((str == null || str.length() <= 0) ? "" : ",sentry_secret=".concat(str));
        String sb = s3.toString();
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", sentryClientName);
        hashMap.put("X-Sentry-Auth", sb);
        this.f18018c = i0Var.d(m2Var, new n(uri2, hashMap));
        if (m2Var.getLogs().f18966a) {
            this.f18020e = new b(m2Var, this);
        } else {
            this.f18020e = c.f19029a;
        }
    }

    public static ArrayList m(F f9) {
        ArrayList arrayList = new ArrayList(f9.f18046b);
        C1156a aVar = f9.f18048d;
        if (aVar != null) {
            arrayList.add(aVar);
        }
        C1156a aVar2 = f9.f18049e;
        if (aVar2 != null) {
            arrayList.add(aVar2);
        }
        C1156a aVar3 = f9.f18050f;
        if (aVar3 != null) {
            arrayList.add(aVar3);
        }
        return arrayList;
    }

    public o A() {
        return ((f) this.f18018c).A();
    }

    public boolean D() {
        return ((f) this.f18018c).D();
    }

    public t E(C1219j1 j1Var, F f9) {
        try {
            f9.a();
            return q(j1Var, f9);
        } catch (IOException e9) {
            ((m2) this.f18017b).getLogger().q(S1.ERROR, "Failed to capture envelope.", e9);
            return t.f19249b;
        }
    }

    public t F(C1158a1 a1Var) {
        u0.y(a1Var, "profileChunk is required.");
        m2 m2Var = (m2) this.f18017b;
        m2Var.getLogger().h(S1.DEBUG, "Capturing profile chunk: %s", a1Var.f18201c);
        t tVar = a1Var.f18201c;
        C1241d a3 = C1241d.a(a1Var.f18199a, m2Var);
        if (a3 != null) {
            a1Var.f18199a = a3;
        }
        try {
            return q(new C1219j1(new G1(tVar, m2Var.getSdkVersion(), (C2) null), Collections.singletonList(K1.c(a1Var, m2Var.getSerializer()))), (F) null);
        } catch (io.sentry.exception.b | IOException e9) {
            m2Var.getLogger().m(S1.WARNING, e9, "Capturing profile chunk %s failed.", tVar);
            return t.f19249b;
        }
    }

    public void a(v2 v2Var, F f9) {
        u0.y(v2Var, "Session is required.");
        m2 m2Var = (m2) this.f18017b;
        String str = v2Var.f19488m;
        if (str == null || str.isEmpty()) {
            m2Var.getLogger().h(S1.WARNING, "Sessions can't be captured without setting a release.", new Object[0]);
            return;
        }
        try {
            C1191c0 serializer = m2Var.getSerializer();
            r sdkVersion = m2Var.getSdkVersion();
            u0.y(serializer, "Serializer is required.");
            E(new C1219j1((t) null, sdkVersion, K1.d(serializer, v2Var)), f9);
        } catch (IOException e9) {
            m2Var.getLogger().q(S1.ERROR, "Failed to capture session.", e9);
        }
    }

    public t b(o2 o2Var, V v9, F f9) {
        if (r(o2Var, f9)) {
            if (o2Var.f17966d == null) {
                o2Var.f17966d = v9.f();
            }
            if (o2Var.f17971i == null) {
                o2Var.f17971i = v9.w();
            }
            if (o2Var.f17967e == null) {
                o2Var.f17967e = new HashMap(new HashMap(v9.G()));
            } else {
                for (Map.Entry entry : v9.G().entrySet()) {
                    if (!o2Var.f17967e.containsKey(entry.getKey())) {
                        o2Var.f17967e.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            C1240c cVar = o2Var.f17964b;
            for (Map.Entry entry2 : new C1240c(v9.l()).f19132a.entrySet()) {
                if (!cVar.a(entry2.getKey())) {
                    cVar.j(entry2.getValue(), (String) entry2.getKey());
                }
            }
            C1199e0 o5 = v9.o();
            if (cVar.h() == null) {
                if (o5 == null) {
                    cVar.t(E2.b(v9.z()));
                } else {
                    cVar.t(o5.k());
                }
            }
        }
        m2 m2Var = (m2) this.f18017b;
        m2Var.getLogger().h(S1.DEBUG, "Capturing session replay: %s", o2Var.f17963a);
        t tVar = t.f19249b;
        t tVar2 = o2Var.f17963a;
        if (tVar2 != null) {
            tVar = tVar2;
        }
        Iterator<A> it = m2Var.getEventProcessors().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            A next = it.next();
            try {
                o2Var = next.a(o2Var, f9);
                continue;
            } catch (Throwable th) {
                m2Var.getLogger().m(S1.ERROR, th, "An exception occurred while processing replay event by processor: %s", next.getClass().getName());
                continue;
            }
            if (o2Var == null) {
                m2Var.getLogger().h(S1.DEBUG, "Replay event was dropped by a processor: %s", next.getClass().getName());
                m2Var.getClientReportRecorder().d(d.EVENT_PROCESSOR, C1226m.Replay);
                break;
            }
        }
        if (o2Var != null) {
            m2Var.getBeforeSendReplay();
        }
        if (o2Var == null) {
            return t.f19249b;
        }
        try {
            C1219j1 l5 = l(o2Var, f9.f18051g, n(v9, f9, o2Var, (String) null), io.sentry.hints.b.class.isInstance(A1.m(f9)));
            f9.a();
            ((f) this.f18018c).s(l5, f9);
            return tVar;
        } catch (IOException e9) {
            m2Var.getLogger().m(S1.WARNING, e9, "Capturing event %s failed.", tVar);
            return t.f19249b;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0080, code lost:
        r11.getLogger().h(io.sentry.S1.DEBUG, "Transaction was dropped as transaction name %s is ignored", r0.f19084p);
        r1 = r11.getClientReportRecorder();
        r2 = io.sentry.clientreport.d.EVENT_PROCESSOR;
        r1.d(r2, io.sentry.C1226m.Transaction);
        r11.getClientReportRecorder().g(r2, io.sentry.C1226m.Span, (long) (r0.f19087s.size() + 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00af, code lost:
        return io.sentry.protocol.t.f19249b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.sentry.protocol.t c(io.sentry.protocol.A r14, io.sentry.C2 r15, io.sentry.V r16, io.sentry.F r17, io.sentry.C1196d1 r18) {
        /*
            r13 = this;
            r7 = r13
            r0 = r14
            r8 = 0
            r9 = 1
            if (r17 != 0) goto L_0x000d
            io.sentry.F r1 = new io.sentry.F
            r1.<init>()
            r10 = r1
            goto L_0x000f
        L_0x000d:
            r10 = r17
        L_0x000f:
            boolean r1 = r13.r(r14, r10)
            if (r1 == 0) goto L_0x001e
            java.util.concurrent.CopyOnWriteArrayList r1 = r16.j()
            java.util.ArrayList r2 = r10.f18046b
            r2.addAll(r1)
        L_0x001e:
            java.lang.Object r1 = r7.f18017b
            r11 = r1
            io.sentry.m2 r11 = (io.sentry.m2) r11
            io.sentry.ILogger r1 = r11.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.DEBUG
            io.sentry.protocol.t r3 = r0.f17963a
            java.lang.Object[] r4 = new java.lang.Object[r9]
            r4[r8] = r3
            java.lang.String r3 = "Capturing transaction: %s"
            r1.h(r2, r3, r4)
            java.util.List r1 = r11.getIgnoredTransactions()
            java.lang.String r2 = r0.f19084p
            if (r2 != 0) goto L_0x003e
            goto L_0x00b2
        L_0x003e:
            if (r1 == 0) goto L_0x00b2
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L_0x0047
            goto L_0x00b2
        L_0x0047:
            java.util.Iterator r3 = r1.iterator()
        L_0x004b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0060
            java.lang.Object r4 = r3.next()
            io.sentry.D r4 = (io.sentry.D) r4
            java.lang.String r4 = r4.f18031a
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x004b
            goto L_0x0080
        L_0x0060:
            java.util.Iterator r1 = r1.iterator()
        L_0x0064:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x00b2
            java.lang.Object r3 = r1.next()
            io.sentry.D r3 = (io.sentry.D) r3
            java.util.regex.Pattern r3 = r3.f18032b     // Catch:{ all -> 0x00b0 }
            if (r3 != 0) goto L_0x0076
            r3 = 0
            goto L_0x007e
        L_0x0076:
            java.util.regex.Matcher r3 = r3.matcher(r2)     // Catch:{ all -> 0x00b0 }
            boolean r3 = r3.matches()     // Catch:{ all -> 0x00b0 }
        L_0x007e:
            if (r3 == 0) goto L_0x0064
        L_0x0080:
            io.sentry.ILogger r1 = r11.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.DEBUG
            java.lang.String r3 = r0.f19084p
            java.lang.Object[] r4 = new java.lang.Object[r9]
            r4[r8] = r3
            java.lang.String r3 = "Transaction was dropped as transaction name %s is ignored"
            r1.h(r2, r3, r4)
            io.sentry.clientreport.f r1 = r11.getClientReportRecorder()
            io.sentry.clientreport.d r2 = io.sentry.clientreport.d.EVENT_PROCESSOR
            io.sentry.m r3 = io.sentry.C1226m.Transaction
            r1.d(r2, r3)
            io.sentry.clientreport.f r1 = r11.getClientReportRecorder()
            io.sentry.m r3 = io.sentry.C1226m.Span
            java.util.ArrayList r0 = r0.f19087s
            int r0 = r0.size()
            int r0 = r0 + r9
            long r4 = (long) r0
            r1.g(r2, r3, r4)
            io.sentry.protocol.t r0 = io.sentry.protocol.t.f19249b
            return r0
        L_0x00b0:
            goto L_0x0064
        L_0x00b2:
            io.sentry.protocol.t r1 = io.sentry.protocol.t.f19249b
            io.sentry.protocol.t r2 = r0.f17963a
            if (r2 == 0) goto L_0x00ba
            r12 = r2
            goto L_0x00bb
        L_0x00ba:
            r12 = r1
        L_0x00bb:
            boolean r2 = r13.r(r14, r10)
            if (r2 == 0) goto L_0x00dd
            r2 = r16
            r13.h(r14, r2)
            java.util.concurrent.CopyOnWriteArrayList r2 = r16.C()
            io.sentry.protocol.A r0 = r13.p(r14, r10, r2)
            if (r0 != 0) goto L_0x00dd
            io.sentry.ILogger r2 = r11.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.DEBUG
            java.lang.String r4 = "Transaction was dropped by applyScope"
            java.lang.Object[] r5 = new java.lang.Object[r8]
            r2.h(r3, r4, r5)
        L_0x00dd:
            if (r0 == 0) goto L_0x00e7
            java.util.List r2 = r11.getEventProcessors()
            io.sentry.protocol.A r0 = r13.p(r0, r10, r2)
        L_0x00e7:
            r2 = r0
            if (r2 != 0) goto L_0x00f8
            io.sentry.ILogger r0 = r11.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.DEBUG
            java.lang.String r3 = "Transaction was dropped by Event processors."
            java.lang.Object[] r4 = new java.lang.Object[r8]
            r0.h(r2, r3, r4)
            return r1
        L_0x00f8:
            java.util.ArrayList r0 = r2.f19087s
            int r1 = r0.size()
            r11.getBeforeSendTransaction()
            int r0 = r0.size()
            if (r0 >= r1) goto L_0x0127
            int r1 = r1 - r0
            io.sentry.ILogger r0 = r11.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.DEBUG
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r5 = new java.lang.Object[r9]
            r5[r8] = r4
            java.lang.String r4 = "%d spans were dropped by beforeSendTransaction."
            r0.h(r3, r4, r5)
            io.sentry.clientreport.f r0 = r11.getClientReportRecorder()
            io.sentry.clientreport.d r3 = io.sentry.clientreport.d.BEFORE_SEND
            io.sentry.m r4 = io.sentry.C1226m.Span
            long r5 = (long) r1
            r0.g(r3, r4, r5)
        L_0x0127:
            java.util.ArrayList r0 = m(r10)     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            r3.<init>()     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
        L_0x0134:
            boolean r1 = r0.hasNext()     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            if (r1 == 0) goto L_0x0144
            java.lang.Object r1 = r0.next()     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            io.sentry.a r1 = (io.sentry.C1156a) r1     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            r1.getClass()     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            goto L_0x0134
        L_0x0144:
            r4 = 0
            r1 = r13
            r5 = r15
            r6 = r18
            io.sentry.j1 r0 = r1.i(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            r10.a()     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            if (r0 == 0) goto L_0x016b
            io.sentry.protocol.t r12 = r13.q(r0, r10)     // Catch:{ IOException -> 0x0159, b -> 0x0157 }
            goto L_0x016b
        L_0x0157:
            r0 = move-exception
            goto L_0x015a
        L_0x0159:
            r0 = move-exception
        L_0x015a:
            io.sentry.ILogger r1 = r11.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.WARNING
            java.lang.String r3 = "Capturing transaction %s failed."
            java.lang.Object[] r4 = new java.lang.Object[r9]
            r4[r8] = r12
            r1.m(r2, r0, r3, r4)
            io.sentry.protocol.t r12 = io.sentry.protocol.t.f19249b
        L_0x016b:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1.c(io.sentry.protocol.A, io.sentry.C2, io.sentry.V, io.sentry.F, io.sentry.d1):io.sentry.protocol.t");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, io.sentry.protocol.l] */
    public t d(String str, S1 s12, V v9) {
        M1 m12 = new M1();
        ? obj = new Object();
        obj.f19204a = str;
        m12.f18120q = obj;
        m12.f18124u = s12;
        return e(m12, v9, (F) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:141:0x027e, code lost:
        if (r3 != false) goto L_0x0280;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00dd, code lost:
        r2.getLogger().h(io.sentry.S1.DEBUG, "Event was dropped as it matched a string/pattern in ignoredErrors", r13.f18120q);
        r2.getClientReportRecorder().d(io.sentry.clientreport.d.EVENT_PROCESSOR, io.sentry.C1226m.Error);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00fb, code lost:
        return io.sentry.protocol.t.f19249b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01d1 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0207 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0229 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x025a  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0275  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x028a  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x028c  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x0296 A[SYNTHETIC, Splitter:B:148:0x0296] */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0299 A[Catch:{ IOException -> 0x02a8, b -> 0x02a6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x02a0 A[Catch:{ IOException -> 0x02a8, b -> 0x02a6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x02aa A[Catch:{ IOException -> 0x02a8, b -> 0x02a6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x02b6 A[Catch:{ IOException -> 0x02a8, b -> 0x02a6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x02e0  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01c7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.sentry.protocol.t e(io.sentry.M1 r13, io.sentry.V r14, io.sentry.F r15) {
        /*
            r12 = this;
            r0 = 0
            r1 = 1
            if (r15 != 0) goto L_0x0009
            io.sentry.F r15 = new io.sentry.F
            r15.<init>()
        L_0x0009:
            boolean r2 = r12.r(r13, r15)
            if (r2 == 0) goto L_0x001a
            if (r14 == 0) goto L_0x001a
            java.util.concurrent.CopyOnWriteArrayList r2 = r14.j()
            java.util.ArrayList r3 = r15.f18046b
            r3.addAll(r2)
        L_0x001a:
            java.lang.Object r2 = r12.f18017b
            io.sentry.m2 r2 = (io.sentry.m2) r2
            io.sentry.ILogger r3 = r2.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.DEBUG
            io.sentry.protocol.t r5 = r13.f17963a
            java.lang.Object[] r6 = new java.lang.Object[r1]
            r6[r0] = r5
            java.lang.String r5 = "Capturing event: %s"
            r3.h(r4, r5, r6)
            java.lang.Throwable r3 = r13.a()
            if (r3 == 0) goto L_0x0062
            java.util.Set r5 = r2.getIgnoredExceptionsForType()
            java.lang.Class r6 = r3.getClass()
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L_0x0062
            io.sentry.ILogger r13 = r2.getLogger()
            java.lang.Class r14 = r3.getClass()
            java.lang.Object[] r15 = new java.lang.Object[r1]
            r15[r0] = r14
            java.lang.String r14 = "Event was dropped as the exception %s is ignored"
            r13.h(r4, r14, r15)
            io.sentry.clientreport.f r13 = r2.getClientReportRecorder()
            io.sentry.clientreport.d r14 = io.sentry.clientreport.d.EVENT_PROCESSOR
            io.sentry.m r15 = io.sentry.C1226m.Error
            r13.d(r14, r15)
            io.sentry.protocol.t r13 = io.sentry.protocol.t.f19249b
            return r13
        L_0x0062:
            java.util.List r3 = r2.getIgnoredErrors()
            if (r3 == 0) goto L_0x00fc
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x0070
            goto L_0x00fc
        L_0x0070:
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            io.sentry.protocol.l r5 = r13.f18120q
            if (r5 == 0) goto L_0x0087
            java.lang.String r6 = r5.f19205b
            if (r6 == 0) goto L_0x0080
            r4.add(r6)
        L_0x0080:
            java.lang.String r5 = r5.f19204a
            if (r5 == 0) goto L_0x0087
            r4.add(r5)
        L_0x0087:
            java.lang.Throwable r5 = r13.a()
            if (r5 == 0) goto L_0x0094
            java.lang.String r5 = r5.toString()
            r4.add(r5)
        L_0x0094:
            java.util.Iterator r5 = r3.iterator()
        L_0x0098:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x00ad
            java.lang.Object r6 = r5.next()
            io.sentry.D r6 = (io.sentry.D) r6
            java.lang.String r6 = r6.f18031a
            boolean r6 = r4.contains(r6)
            if (r6 == 0) goto L_0x0098
            goto L_0x00dd
        L_0x00ad:
            java.util.Iterator r3 = r3.iterator()
        L_0x00b1:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x00fc
            java.lang.Object r5 = r3.next()
            io.sentry.D r5 = (io.sentry.D) r5
            java.util.Iterator r6 = r4.iterator()
        L_0x00c1:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x00b1
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.util.regex.Pattern r8 = r5.f18032b
            if (r8 != 0) goto L_0x00d3
            r7 = 0
            goto L_0x00db
        L_0x00d3:
            java.util.regex.Matcher r7 = r8.matcher(r7)
            boolean r7 = r7.matches()
        L_0x00db:
            if (r7 == 0) goto L_0x00c1
        L_0x00dd:
            io.sentry.ILogger r14 = r2.getLogger()
            io.sentry.S1 r15 = io.sentry.S1.DEBUG
            io.sentry.protocol.l r13 = r13.f18120q
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r13
            java.lang.String r13 = "Event was dropped as it matched a string/pattern in ignoredErrors"
            r14.h(r15, r13, r1)
            io.sentry.clientreport.f r13 = r2.getClientReportRecorder()
            io.sentry.clientreport.d r14 = io.sentry.clientreport.d.EVENT_PROCESSOR
            io.sentry.m r15 = io.sentry.C1226m.Error
            r13.d(r14, r15)
            io.sentry.protocol.t r13 = io.sentry.protocol.t.f19249b
            return r13
        L_0x00fc:
            boolean r3 = r12.r(r13, r15)
            r4 = 0
            if (r3 == 0) goto L_0x016c
            if (r14 == 0) goto L_0x015a
            r12.h(r13, r14)
            java.lang.String r3 = r13.f18125v
            if (r3 != 0) goto L_0x0112
            java.lang.String r3 = r14.E()
            r13.f18125v = r3
        L_0x0112:
            java.util.List r3 = r13.f18126w
            if (r3 != 0) goto L_0x0125
            java.util.List r3 = r14.t()
            if (r3 == 0) goto L_0x0122
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r3)
            goto L_0x0123
        L_0x0122:
            r5 = r4
        L_0x0123:
            r13.f18126w = r5
        L_0x0125:
            io.sentry.S1 r3 = r14.x()
            if (r3 == 0) goto L_0x0131
            io.sentry.S1 r3 = r14.x()
            r13.f18124u = r3
        L_0x0131:
            io.sentry.e0 r3 = r14.o()
            io.sentry.protocol.c r5 = r13.f17964b
            io.sentry.x2 r6 = r5.h()
            if (r6 != 0) goto L_0x0152
            if (r3 != 0) goto L_0x014b
            g6.V r3 = r14.z()
            io.sentry.E2 r3 = io.sentry.E2.b(r3)
            r5.t(r3)
            goto L_0x0152
        L_0x014b:
            io.sentry.x2 r3 = r3.k()
            r5.t(r3)
        L_0x0152:
            java.util.concurrent.CopyOnWriteArrayList r3 = r14.C()
            io.sentry.M1 r13 = r12.o(r13, r15, r3)
        L_0x015a:
            if (r13 != 0) goto L_0x016c
            io.sentry.ILogger r13 = r2.getLogger()
            io.sentry.S1 r14 = io.sentry.S1.DEBUG
            java.lang.String r15 = "Event was dropped by applyScope"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r13.h(r14, r15, r0)
            io.sentry.protocol.t r13 = io.sentry.protocol.t.f19249b
            return r13
        L_0x016c:
            java.util.List r3 = r2.getEventProcessors()
            io.sentry.M1 r13 = r12.o(r13, r15, r3)
            if (r13 == 0) goto L_0x0179
            r2.getBeforeSend()
        L_0x0179:
            if (r13 != 0) goto L_0x017e
            io.sentry.protocol.t r13 = io.sentry.protocol.t.f19249b
            return r13
        L_0x017e:
            if (r14 == 0) goto L_0x018c
            X0.l r3 = new X0.l
            r5 = 10
            r3.<init>(r5)
            io.sentry.v2 r3 = r14.A(r3)
            goto L_0x018d
        L_0x018c:
            r3 = r4
        L_0x018d:
            if (r3 == 0) goto L_0x019d
            io.sentry.u2 r5 = r3.f19483g
            io.sentry.u2 r6 = io.sentry.u2.Ok
            if (r5 == r6) goto L_0x0197
            r5 = 1
            goto L_0x0198
        L_0x0197:
            r5 = 0
        L_0x0198:
            if (r5 != 0) goto L_0x019b
            goto L_0x019d
        L_0x019b:
            r9 = r4
            goto L_0x01bf
        L_0x019d:
            boolean r5 = com.google.android.gms.internal.measurement.A1.E(r15)
            if (r5 == 0) goto L_0x01bd
            if (r14 == 0) goto L_0x01b0
            I4.p r5 = new I4.p
            r6 = 3
            r5.<init>(r12, r13, r15, r6)
            io.sentry.v2 r5 = r14.A(r5)
            goto L_0x01be
        L_0x01b0:
            io.sentry.ILogger r5 = r2.getLogger()
            io.sentry.S1 r6 = io.sentry.S1.INFO
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.String r8 = "Scope is null on client.captureEvent"
            r5.h(r6, r8, r7)
        L_0x01bd:
            r5 = r4
        L_0x01be:
            r9 = r5
        L_0x01bf:
            java.lang.Double r5 = r2.getSampleRate()
            if (r5 != 0) goto L_0x01c7
            r5 = r4
            goto L_0x01cb
        L_0x01c7:
            io.sentry.util.g r5 = io.sentry.util.h.a()
        L_0x01cb:
            java.lang.Double r6 = r2.getSampleRate()
            if (r6 == 0) goto L_0x0202
            if (r5 == 0) goto L_0x0202
            java.lang.Double r6 = r2.getSampleRate()
            double r6 = r6.doubleValue()
            double r10 = r5.c()
            int r5 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r5 < 0) goto L_0x01e4
            goto L_0x0202
        L_0x01e4:
            io.sentry.ILogger r5 = r2.getLogger()
            io.sentry.S1 r6 = io.sentry.S1.DEBUG
            io.sentry.protocol.t r13 = r13.f17963a
            java.lang.Object[] r7 = new java.lang.Object[r1]
            r7[r0] = r13
            java.lang.String r13 = "Event %s was dropped due to sampling decision."
            r5.h(r6, r13, r7)
            io.sentry.clientreport.f r13 = r2.getClientReportRecorder()
            io.sentry.clientreport.d r5 = io.sentry.clientreport.d.SAMPLE_RATE
            io.sentry.m r6 = io.sentry.C1226m.Error
            r13.d(r5, r6)
            r7 = r4
            goto L_0x0203
        L_0x0202:
            r7 = r13
        L_0x0203:
            if (r9 != 0) goto L_0x0207
        L_0x0205:
            r13 = 0
            goto L_0x0227
        L_0x0207:
            if (r3 != 0) goto L_0x020b
        L_0x0209:
            r13 = 1
            goto L_0x0227
        L_0x020b:
            io.sentry.u2 r13 = r9.f19483g
            io.sentry.u2 r5 = io.sentry.u2.Crashed
            if (r13 != r5) goto L_0x0216
            io.sentry.u2 r13 = r3.f19483g
            if (r13 == r5) goto L_0x0216
            goto L_0x0209
        L_0x0216:
            java.util.concurrent.atomic.AtomicInteger r13 = r9.f19479c
            int r13 = r13.get()
            if (r13 <= 0) goto L_0x0205
            java.util.concurrent.atomic.AtomicInteger r13 = r3.f19479c
            int r13 = r13.get()
            if (r13 > 0) goto L_0x0205
            goto L_0x0209
        L_0x0227:
            if (r7 != 0) goto L_0x023b
            if (r13 != 0) goto L_0x023b
            io.sentry.ILogger r13 = r2.getLogger()
            io.sentry.S1 r14 = io.sentry.S1.DEBUG
            java.lang.String r15 = "Not sending session update for dropped event as it did not cause the session health to change."
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r13.h(r14, r15, r0)
            io.sentry.protocol.t r13 = io.sentry.protocol.t.f19249b
            return r13
        L_0x023b:
            io.sentry.protocol.t r13 = io.sentry.protocol.t.f19249b
            if (r7 == 0) goto L_0x0244
            io.sentry.protocol.t r3 = r7.f17963a
            if (r3 == 0) goto L_0x0244
            r13 = r3
        L_0x0244:
            java.lang.Object r3 = com.google.android.gms.internal.measurement.A1.m(r15)
            java.lang.Class<io.sentry.hints.b> r5 = io.sentry.hints.b.class
            boolean r3 = r5.isInstance(r3)
            java.lang.Object r5 = com.google.android.gms.internal.measurement.A1.m(r15)
            java.lang.Class<io.sentry.hints.d> r6 = io.sentry.hints.d.class
            boolean r5 = r6.isInstance(r5)
            if (r5 == 0) goto L_0x0268
            java.lang.Object r5 = com.google.android.gms.internal.measurement.A1.m(r15)
            java.lang.Class<io.sentry.android.core.I> r6 = io.sentry.android.core.I.class
            boolean r5 = r6.isInstance(r5)
            if (r5 != 0) goto L_0x0268
            r5 = 1
            goto L_0x0269
        L_0x0268:
            r5 = 0
        L_0x0269:
            if (r7 == 0) goto L_0x0294
            if (r3 != 0) goto L_0x0294
            if (r5 != 0) goto L_0x0294
            boolean r3 = r7.d()
            if (r3 != 0) goto L_0x0280
            io.sentry.protocol.s r3 = r7.c()
            if (r3 == 0) goto L_0x027d
            r3 = 1
            goto L_0x027e
        L_0x027d:
            r3 = 0
        L_0x027e:
            if (r3 == 0) goto L_0x0294
        L_0x0280:
            io.sentry.g1 r3 = r2.getReplayController()
            io.sentry.protocol.s r5 = r7.c()
            if (r5 == 0) goto L_0x028c
            r5 = 1
            goto L_0x028d
        L_0x028c:
            r5 = 0
        L_0x028d:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r3.a(r5)
        L_0x0294:
            if (r7 == 0) goto L_0x0299
            java.lang.String r3 = r7.f18125v     // Catch:{ IOException -> 0x02a8, b -> 0x02a6 }
            goto L_0x029a
        L_0x0299:
            r3 = r4
        L_0x029a:
            io.sentry.C2 r10 = r12.n(r14, r15, r7, r3)     // Catch:{ IOException -> 0x02a8, b -> 0x02a6 }
            if (r7 == 0) goto L_0x02aa
            java.util.ArrayList r3 = m(r15)     // Catch:{ IOException -> 0x02a8, b -> 0x02a6 }
            r8 = r3
            goto L_0x02ab
        L_0x02a6:
            r3 = move-exception
            goto L_0x02bb
        L_0x02a8:
            r3 = move-exception
            goto L_0x02bb
        L_0x02aa:
            r8 = r4
        L_0x02ab:
            r11 = 0
            r6 = r12
            io.sentry.j1 r3 = r6.i(r7, r8, r9, r10, r11)     // Catch:{ IOException -> 0x02a8, b -> 0x02a6 }
            r15.a()     // Catch:{ IOException -> 0x02a8, b -> 0x02a6 }
            if (r3 == 0) goto L_0x02cc
            io.sentry.protocol.t r13 = r12.q(r3, r15)     // Catch:{ IOException -> 0x02a8, b -> 0x02a6 }
            goto L_0x02cc
        L_0x02bb:
            io.sentry.ILogger r2 = r2.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.WARNING
            java.lang.String r6 = "Capturing event %s failed."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r13
            r2.m(r5, r3, r6, r1)
            io.sentry.protocol.t r13 = io.sentry.protocol.t.f19249b
        L_0x02cc:
            if (r14 == 0) goto L_0x02fc
            io.sentry.g0 r14 = r14.b()
            if (r14 == 0) goto L_0x02fc
            java.lang.Object r1 = com.google.android.gms.internal.measurement.A1.m(r15)
            java.lang.Class<io.sentry.hints.k> r2 = io.sentry.hints.k.class
            boolean r1 = r2.isInstance(r1)
            if (r1 == 0) goto L_0x02fc
            java.lang.Object r1 = com.google.android.gms.internal.measurement.A1.m(r15)
            boolean r2 = r1 instanceof io.sentry.hints.c
            if (r2 == 0) goto L_0x02f7
            io.sentry.hints.c r1 = (io.sentry.hints.c) r1
            io.sentry.protocol.t r2 = r14.g()
            r1.g(r2)
            io.sentry.A2 r1 = io.sentry.A2.ABORTED
            r14.h(r1, r0, r15)
            goto L_0x02fc
        L_0x02f7:
            io.sentry.A2 r15 = io.sentry.A2.ABORTED
            r14.h(r15, r0, r4)
        L_0x02fc:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1.e(io.sentry.M1, io.sentry.V, io.sentry.F):io.sentry.protocol.t");
    }

    public void f(boolean z9) {
        long j;
        m2 m2Var = (m2) this.f18017b;
        m2Var.getLogger().h(S1.INFO, "Closing SentryClient.", new Object[0]);
        if (z9) {
            j = 0;
        } else {
            try {
                j = m2Var.getShutdownTimeoutMillis();
            } catch (IOException e9) {
                m2Var.getLogger().q(S1.WARNING, "Failed to close the connection to the Sentry Server.", e9);
            }
        }
        k(j);
        ((a) this.f18020e).f(z9);
        ((f) this.f18018c).f(z9);
        for (A next : m2Var.getEventProcessors()) {
            if (next instanceof Closeable) {
                try {
                    ((Closeable) next).close();
                } catch (IOException e10) {
                    m2Var.getLogger().h(S1.WARNING, "Failed to close the event processor {}.", next, e10);
                }
            }
        }
        this.f18016a = false;
    }

    public void g() {
        synchronized (((C1640f) this.f18020e)) {
            if (!this.f18016a) {
                this.f18016a = true;
                C1681c.b((F) this.f18018c);
                try {
                    ((E1.c) this.f18017b).c();
                } catch (IOException unused) {
                }
            }
        }
    }

    public void h(A1 a12, V v9) {
        if (v9 != null) {
            if (a12.f17966d == null) {
                a12.f17966d = v9.f();
            }
            if (a12.f17971i == null) {
                a12.f17971i = v9.w();
            }
            if (a12.f17967e == null) {
                a12.f17967e = new HashMap(new HashMap(v9.G()));
            } else {
                for (Map.Entry entry : v9.G().entrySet()) {
                    if (!a12.f17967e.containsKey(entry.getKey())) {
                        a12.f17967e.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            if (a12.f17974m == null) {
                a12.f17974m = new ArrayList(new ArrayList(v9.v()));
            } else {
                Queue v10 = v9.v();
                List list = a12.f17974m;
                if (list != null && !v10.isEmpty()) {
                    list.addAll(v10);
                    Collections.sort(list, (B1) this.f18019d);
                }
            }
            if (a12.f17976o == null) {
                a12.f17976o = new HashMap(new HashMap(v9.getExtras()));
            } else {
                for (Map.Entry entry2 : v9.getExtras().entrySet()) {
                    if (!a12.f17976o.containsKey(entry2.getKey())) {
                        a12.f17976o.put((String) entry2.getKey(), entry2.getValue());
                    }
                }
            }
            C1240c cVar = a12.f17964b;
            for (Map.Entry entry3 : new C1240c(v9.l()).f19132a.entrySet()) {
                if (!cVar.a(entry3.getKey())) {
                    cVar.j(entry3.getValue(), (String) entry3.getKey());
                }
            }
        }
    }

    public C1219j1 i(A1 a12, ArrayList arrayList, v2 v2Var, C2 c22, C1196d1 d1Var) {
        t tVar;
        A1 a13 = a12;
        v2 v2Var2 = v2Var;
        C1196d1 d1Var2 = d1Var;
        ArrayList arrayList2 = new ArrayList();
        m2 m2Var = (m2) this.f18017b;
        if (a13 != null) {
            C1191c0 serializer = m2Var.getSerializer();
            Charset charset = K1.f18104d;
            u0.y(serializer, "ISerializer is required.");
            C1219j1 j1Var = new C1219j1((Object) new C0095i(serializer, a13, 3), 3);
            arrayList2.add(new K1(new L1(R1.resolve(a12), new H1(j1Var, 2), "application/json", (String) null, (String) null), (Callable) new H1(j1Var, 3)));
            tVar = a13.f17963a;
        } else {
            tVar = null;
        }
        if (v2Var2 != null) {
            arrayList2.add(K1.d(m2Var.getSerializer(), v2Var2));
        }
        if (d1Var2 != null) {
            long maxTraceFileSize = m2Var.getMaxTraceFileSize();
            C1191c0 serializer2 = m2Var.getSerializer();
            Charset charset2 = K1.f18104d;
            File file = d1Var2.f18904a;
            C1219j1 j1Var2 = new C1219j1((Object) new J1(file, maxTraceFileSize, d1Var, serializer2), 3);
            arrayList2.add(new K1(new L1(R1.Profile, new H1(j1Var2, 0), "application-json", file.getName(), (String) null), (Callable) new H1(j1Var2, 1)));
            if (tVar == null) {
                tVar = new t(d1Var2.f18925w);
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1156a aVar = (C1156a) it.next();
                C1191c0 serializer3 = m2Var.getSerializer();
                ILogger logger = m2Var.getLogger();
                long maxAttachmentSize = m2Var.getMaxAttachmentSize();
                Charset charset3 = K1.f18104d;
                C1219j1 j1Var3 = new C1219j1((Object) new J1(aVar, maxAttachmentSize, serializer3, logger), 3);
                arrayList2.add(new K1(new L1(R1.Attachment, new H1(j1Var3, 14), aVar.f18197e, aVar.f18196d, aVar.f18198f), (Callable) new H1(j1Var3, 15)));
            }
        }
        if (!arrayList2.isEmpty()) {
            return new C1219j1(new G1(tVar, m2Var.getSdkVersion(), c22), (List) arrayList2);
        }
        return null;
    }

    public boolean isEnabled() {
        return this.f18016a;
    }

    public C1219j1 j(V1 v12) {
        ArrayList arrayList = new ArrayList();
        m2 m2Var = (m2) this.f18017b;
        C1191c0 serializer = m2Var.getSerializer();
        Charset charset = K1.f18104d;
        u0.y(serializer, "ISerializer is required.");
        C1219j1 j1Var = new C1219j1((Object) new C0095i(serializer, v12, 5), 3);
        arrayList.add(new K1(new L1(R1.Log, (Callable) new H1(j1Var, 6), "application/vnd.sentry.items.log+json", (String) null, (String) null, (String) null, Integer.valueOf(((List) v12.f18174b).size())), (Callable) new H1(j1Var, 8)));
        return new C1219j1(new G1((t) null, m2Var.getSdkVersion(), (C2) null), (List) arrayList);
    }

    public void k(long j) {
        ((a) this.f18020e).k(j);
        ((f) this.f18018c).k(j);
    }

    public C1219j1 l(o2 o2Var, C1216i1 i1Var, C2 c22, boolean z9) {
        ArrayList arrayList = new ArrayList();
        m2 m2Var = (m2) this.f18017b;
        C1191c0 serializer = m2Var.getSerializer();
        ILogger logger = m2Var.getLogger();
        Charset charset = K1.f18104d;
        C1219j1 j1Var = new C1219j1((Object) new I1(serializer, o2Var, i1Var, o2Var.f19056p, logger, z9), 3);
        arrayList.add(new K1(new L1(R1.ReplayVideo, new H1(j1Var, 9), (String) null, (String) null, (String) null), (Callable) new H1(j1Var, 10)));
        return new C1219j1(new G1(o2Var.f17963a, m2Var.getSessionReplay().f19316k, c22), (List) arrayList);
    }

    public C2 n(V v9, F f9, A1 a12, String str) {
        String str2;
        boolean isInstance = io.sentry.hints.b.class.isInstance(A1.m(f9));
        m2 m2Var = (m2) this.f18017b;
        if (isInstance) {
            if (a12 == null) {
                return null;
            }
            m2Var.getLogger();
            C1190c cVar = new C1190c();
            C1240c cVar2 = a12.f17964b;
            x2 h5 = cVar2.h();
            if (h5 != null) {
                str2 = h5.f19542a.toString();
            } else {
                str2 = null;
            }
            cVar.b("sentry-trace_id", str2);
            cVar.b("sentry-public_key", m2Var.retrieveParsedDsn().f19531b);
            cVar.b("sentry-release", a12.f17968f);
            cVar.b("sentry-environment", a12.f17969g);
            cVar.b("sentry-transaction", str);
            if (cVar.f18851e) {
                cVar.f18849c = null;
            }
            cVar.b("sentry-sampled", (String) null);
            if (cVar.f18851e) {
                cVar.f18850d = null;
            }
            Object c9 = cVar2.c("replay_id");
            if (c9 != null && !c9.toString().equals(t.f19249b.toString())) {
                cVar.b("sentry-replay_id", c9.toString());
                cVar2.f19132a.remove("replay_id");
            }
            cVar.f18851e = false;
            return cVar.d();
        } else if (v9 == null) {
            return null;
        } else {
            C1207g0 b9 = v9.b();
            if (b9 != null) {
                return b9.c();
            }
            return ((C1190c) v9.m(new C0093g((Object) v9, (Object) m2Var, 16)).f16484d).d();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0050 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.sentry.M1 o(io.sentry.M1 r10, io.sentry.F r11, java.util.List r12) {
        /*
            r9 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r9.f18017b
            io.sentry.m2 r2 = (io.sentry.m2) r2
            java.util.Iterator r12 = r12.iterator()
        L_0x000a:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L_0x0072
            java.lang.Object r3 = r12.next()
            io.sentry.A r3 = (io.sentry.A) r3
            boolean r4 = r3 instanceof io.sentry.android.core.C1180v     // Catch:{ all -> 0x0036 }
            java.lang.Class<io.sentry.hints.b> r5 = io.sentry.hints.b.class
            java.lang.Object r6 = com.google.android.gms.internal.measurement.A1.m(r11)     // Catch:{ all -> 0x0036 }
            boolean r5 = r5.isInstance(r6)     // Catch:{ all -> 0x0036 }
            if (r5 == 0) goto L_0x002d
            if (r4 == 0) goto L_0x002d
            r4 = r3
            io.sentry.android.core.v r4 = (io.sentry.android.core.C1180v) r4     // Catch:{ all -> 0x0036 }
            r4.c(r10, r11)     // Catch:{ all -> 0x0036 }
            goto L_0x004e
        L_0x002d:
            if (r5 != 0) goto L_0x004e
            if (r4 != 0) goto L_0x004e
            io.sentry.M1 r10 = r3.c(r10, r11)     // Catch:{ all -> 0x0036 }
            goto L_0x004e
        L_0x0036:
            r4 = move-exception
            io.sentry.ILogger r5 = r2.getLogger()
            io.sentry.S1 r6 = io.sentry.S1.ERROR
            java.lang.Class r7 = r3.getClass()
            java.lang.String r7 = r7.getName()
            java.lang.Object[] r8 = new java.lang.Object[r1]
            r8[r0] = r7
            java.lang.String r7 = "An exception occurred while processing event by processor: %s"
            r5.m(r6, r4, r7, r8)
        L_0x004e:
            if (r10 != 0) goto L_0x000a
            io.sentry.ILogger r11 = r2.getLogger()
            io.sentry.S1 r12 = io.sentry.S1.DEBUG
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r3
            java.lang.String r0 = "Event was dropped by a processor: %s"
            r11.h(r12, r0, r1)
            io.sentry.clientreport.f r11 = r2.getClientReportRecorder()
            io.sentry.clientreport.d r12 = io.sentry.clientreport.d.EVENT_PROCESSOR
            io.sentry.m r0 = io.sentry.C1226m.Error
            r11.d(r12, r0)
        L_0x0072:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1.o(io.sentry.M1, io.sentry.F, java.util.List):io.sentry.M1");
    }

    public A p(A a3, F f9, List list) {
        int i6;
        m2 m2Var = (m2) this.f18017b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            A a7 = (A) it.next();
            int size = a3.f19087s.size();
            try {
                a3 = a7.b(a3, f9);
            } catch (Throwable th) {
                m2Var.getLogger().m(S1.ERROR, th, "An exception occurred while processing transaction by processor: %s", a7.getClass().getName());
            }
            if (a3 == null) {
                i6 = 0;
            } else {
                i6 = a3.f19087s.size();
            }
            if (a3 == null) {
                m2Var.getLogger().h(S1.DEBUG, "Transaction was dropped by a processor: %s", a7.getClass().getName());
                io.sentry.clientreport.f clientReportRecorder = m2Var.getClientReportRecorder();
                d dVar = d.EVENT_PROCESSOR;
                clientReportRecorder.d(dVar, C1226m.Transaction);
                m2Var.getClientReportRecorder().g(dVar, C1226m.Span, (long) (size + 1));
                break;
            } else if (i6 < size) {
                int i9 = size - i6;
                m2Var.getLogger().h(S1.DEBUG, "%d spans were dropped by a processor: %s", Integer.valueOf(i9), a7.getClass().getName());
                m2Var.getClientReportRecorder().g(d.EVENT_PROCESSOR, C1226m.Span, (long) i9);
            }
        }
        return a3;
    }

    public t q(C1219j1 j1Var, F f9) {
        SpotlightIntegration spotlightIntegration;
        m2 m2Var = (m2) this.f18017b;
        C1193c2 beforeEnvelopeCallback = m2Var.getBeforeEnvelopeCallback();
        if (beforeEnvelopeCallback != null) {
            try {
                spotlightIntegration = (SpotlightIntegration) beforeEnvelopeCallback;
                spotlightIntegration.f18153c.submit(new B5.d((Object) spotlightIntegration, (Object) j1Var, 22));
            } catch (RejectedExecutionException e9) {
                spotlightIntegration.f18152b.q(S1.WARNING, "Spotlight envelope submission rejected.", e9);
            } catch (Throwable th) {
                m2Var.getLogger().q(S1.ERROR, "The BeforeEnvelope callback threw an exception.", th);
            }
        }
        Q1.c().b(m2Var.getLogger());
        f fVar = (f) this.f18018c;
        if (f9 == null) {
            fVar.q(j1Var);
        } else {
            fVar.s(j1Var, f9);
        }
        t tVar = ((G1) j1Var.f19015b).f18062a;
        if (tVar != null) {
            return tVar;
        }
        return t.f19249b;
    }

    public boolean r(A1 a12, F f9) {
        if (A1.E(f9)) {
            return true;
        }
        ((m2) this.f18017b).getLogger().h(S1.DEBUG, "Event was cached so not applying scope: %s", a12.f17963a);
        return false;
    }

    public C1(C1640f fVar, E1.c cVar) {
        this.f18020e = fVar;
        this.f18017b = cVar;
        F k2 = cVar.k(1);
        this.f18018c = k2;
        this.f18019d = new C1639e(fVar, this, k2);
    }
}
