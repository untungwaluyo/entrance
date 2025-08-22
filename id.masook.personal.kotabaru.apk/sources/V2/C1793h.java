package v2;

import android.content.Context;
import java.util.concurrent.Executor;
import q2.C1609f;
import w2.d;
import x2.c;
import y2.C1869a;

/* renamed from: v2.h  reason: case insensitive filesystem */
public final class C1793h {

    /* renamed from: a  reason: collision with root package name */
    public final Context f23648a;

    /* renamed from: b  reason: collision with root package name */
    public final C1609f f23649b;

    /* renamed from: c  reason: collision with root package name */
    public final d f23650c;

    /* renamed from: d  reason: collision with root package name */
    public final C1788c f23651d;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f23652e;

    /* renamed from: f  reason: collision with root package name */
    public final c f23653f;

    /* renamed from: g  reason: collision with root package name */
    public final C1869a f23654g;

    /* renamed from: h  reason: collision with root package name */
    public final C1869a f23655h;

    /* renamed from: i  reason: collision with root package name */
    public final w2.c f23656i;

    public C1793h(Context context, C1609f fVar, d dVar, C1788c cVar, Executor executor, c cVar2, C1869a aVar, C1869a aVar2, w2.c cVar3) {
        this.f23648a = context;
        this.f23649b = fVar;
        this.f23650c = dVar;
        this.f23651d = cVar;
        this.f23652e = executor;
        this.f23653f = cVar2;
        this.f23654g = aVar;
        this.f23655h = aVar2;
        this.f23656i = cVar3;
    }

    /* JADX WARNING: type inference failed for: r3v62, types: [java.lang.Object, g6.p] */
    /* JADX WARNING: type inference failed for: r4v25, types: [java.lang.Object, g6.p] */
    /* JADX WARNING: type inference failed for: r9v39, types: [java.lang.Object, g6.a] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x039e A[Catch:{ IOException -> 0x03fb }] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x03b4 A[Catch:{ IOException -> 0x03fd }] */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x042c  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0412 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(p2.i r46, int r47) {
        /*
            r45 = this;
            r6 = r45
            r7 = r46
            r2 = 2
            r3 = 0
            r8 = 1
            q2.f r4 = r6.f23649b
            java.lang.String r5 = r7.f22165a
            q2.h r4 = r4.a(r5)
            r11 = 0
        L_0x0011:
            v2.g r5 = new v2.g
            r5.<init>(r6, r7, r3)
            x2.c r13 = r6.f23653f
            w2.h r13 = (w2.h) r13
            java.lang.Object r5 = r13.o(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x04a2
            v2.g r5 = new v2.g
            r5.<init>(r6, r7, r8)
            java.lang.Object r5 = r13.o(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r14 = r5.iterator()
            boolean r14 = r14.hasNext()
            if (r14 != 0) goto L_0x003c
            return
        L_0x003c:
            r14 = 3
            r9 = -1
            byte[] r15 = r7.f22166b
            if (r4 != 0) goto L_0x0056
            java.lang.String r1 = "Uploader"
            java.lang.String r8 = "Unknown backend for %s, deleting event batch for it..."
            v7.C1806a.d(r7, r1, r8)
            q2.a r1 = new q2.a
            r1.<init>(r14, r9)
            r30 = r4
        L_0x0051:
            r3 = 2
            r8 = 9
            goto L_0x040e
        L_0x0056:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r8 = r5.iterator()
        L_0x005f:
            boolean r16 = r8.hasNext()
            if (r16 == 0) goto L_0x0073
            java.lang.Object r16 = r8.next()
            r0 = r16
            w2.b r0 = (w2.b) r0
            p2.h r0 = r0.f23892c
            r1.add(r0)
            goto L_0x005f
        L_0x0073:
            if (r15 == 0) goto L_0x0077
            r0 = 1
            goto L_0x0078
        L_0x0077:
            r0 = 0
        L_0x0078:
            java.lang.String r8 = "proto"
            if (r0 == 0) goto L_0x00e2
            w2.c r0 = r6.f23656i
            java.util.Objects.requireNonNull(r0)
            l6.d r9 = new l6.d
            r9.<init>(r0, r2)
            java.lang.Object r0 = r13.o(r9)
            s2.a r0 = (s2.C1713a) r0
            g6.a r9 = new g6.a
            r9.<init>()
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            r9.f16521i = r10
            y2.a r10 = r6.f23654g
            long r17 = r10.b()
            java.lang.Long r10 = java.lang.Long.valueOf(r17)
            r9.f16519g = r10
            y2.a r10 = r6.f23655h
            long r17 = r10.b()
            java.lang.Long r10 = java.lang.Long.valueOf(r17)
            r9.f16520h = r10
            java.lang.String r10 = "GDT_CLIENT_METRICS"
            r9.f16517e = r10
            p2.k r10 = new p2.k
            m2.c r2 = new m2.c
            r2.<init>(r8)
            r0.getClass()
            g6.V r14 = p2.n.f22172a
            r14.getClass()
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            r14.N(r0, r3)     // Catch:{ IOException -> 0x00cb }
        L_0x00cb:
            byte[] r0 = r3.toByteArray()
            r10.<init>(r2, r0)
            r9.f16514b = r10
            p2.h r0 = r9.b()
            r2 = r4
            n2.c r2 = (n2.c) r2
            p2.h r0 = r2.a(r0)
            r1.add(r0)
        L_0x00e2:
            r0 = r4
            n2.c r0 = (n2.c) r0
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x00ee:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0118
            java.lang.Object r3 = r1.next()
            p2.h r3 = (p2.h) r3
            java.lang.String r9 = r3.f22156a
            boolean r10 = r2.containsKey(r9)
            if (r10 != 0) goto L_0x010e
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r10.add(r3)
            r2.put(r9, r10)
            goto L_0x00ee
        L_0x010e:
            java.lang.Object r9 = r2.get(r9)
            java.util.List r9 = (java.util.List) r9
            r9.add(r3)
            goto L_0x00ee
        L_0x0118:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0125:
            boolean r3 = r2.hasNext()
            java.lang.String r14 = "CctTransportBackend"
            if (r3 == 0) goto L_0x035d
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r19 = r3.getValue()
            r10 = r19
            java.util.List r10 = (java.util.List) r10
            r9 = 0
            java.lang.Object r10 = r10.get(r9)
            p2.h r10 = (p2.h) r10
            o2.J r18 = o2.J.f21172a
            y2.a r9 = r0.f20800f
            long r21 = r9.b()
            y2.a r9 = r0.f20799e
            long r23 = r9.b()
            java.lang.String r9 = "sdk-version"
            int r9 = r10.b(r9)
            java.lang.Integer r26 = java.lang.Integer.valueOf(r9)
            java.lang.String r9 = "model"
            java.lang.String r27 = r10.a(r9)
            java.lang.String r9 = "hardware"
            java.lang.String r28 = r10.a(r9)
            java.lang.String r9 = "device"
            java.lang.String r29 = r10.a(r9)
            java.lang.String r9 = "product"
            java.lang.String r30 = r10.a(r9)
            java.lang.String r9 = "os-uild"
            java.lang.String r31 = r10.a(r9)
            java.lang.String r9 = "manufacturer"
            java.lang.String r32 = r10.a(r9)
            java.lang.String r9 = "fingerprint"
            java.lang.String r33 = r10.a(r9)
            java.lang.String r9 = "country"
            java.lang.String r35 = r10.a(r9)
            java.lang.String r9 = "locale"
            java.lang.String r34 = r10.a(r9)
            java.lang.String r9 = "mcc_mnc"
            java.lang.String r36 = r10.a(r9)
            java.lang.String r9 = "application_build"
            java.lang.String r37 = r10.a(r9)
            o2.l r9 = new o2.l
            r25 = r9
            r25.<init>(r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            o2.n r10 = new o2.n
            r10.<init>(r9)
            java.lang.Object r9 = r3.getKey()     // Catch:{ NumberFormatException -> 0x01bb }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ NumberFormatException -> 0x01bb }
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x01bb }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ NumberFormatException -> 0x01bb }
            r26 = r9
            r27 = 0
            goto L_0x01c5
        L_0x01bb:
            java.lang.Object r9 = r3.getKey()
            java.lang.String r9 = (java.lang.String) r9
            r27 = r9
            r26 = 0
        L_0x01c5:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x01d4:
            boolean r20 = r3.hasNext()
            if (r20 == 0) goto L_0x033f
            java.lang.Object r20 = r3.next()
            r29 = r2
            r2 = r20
            p2.h r2 = (p2.h) r2
            r20 = r3
            p2.k r3 = r2.f22158c
            r30 = r4
            m2.c r4 = r3.f22168a
            m2.c r7 = new m2.c
            r7.<init>(r8)
            boolean r7 = r4.equals(r7)
            byte[] r3 = r3.f22169b
            if (r7 == 0) goto L_0x0203
            g6.p r4 = new g6.p
            r4.<init>()
            r4.f16684e = r3
            r31 = r8
            goto L_0x0225
        L_0x0203:
            m2.c r7 = new m2.c
            r31 = r8
            java.lang.String r8 = "json"
            r7.<init>(r8)
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L_0x0330
            java.lang.String r4 = new java.lang.String
            java.lang.String r7 = "UTF-8"
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r7)
            r4.<init>(r3, r7)
            g6.p r3 = new g6.p
            r3.<init>()
            r3.f16685f = r4
            r4 = r3
        L_0x0225:
            long r7 = r2.f22159d
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            r4.f16680a = r3
            long r7 = r2.f22160e
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            r4.f16683d = r3
            java.util.HashMap r3 = r2.f22161f
            java.lang.String r7 = "tz-offset"
            java.lang.Object r3 = r3.get(r7)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L_0x0244
            r7 = 0
            goto L_0x024c
        L_0x0244:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            long r7 = r3.longValue()
        L_0x024c:
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            r4.f16686g = r3
            java.lang.String r3 = "net-type"
            int r3 = r2.b(r3)
            android.util.SparseArray r7 = o2.H.f21170a
            java.lang.Object r3 = r7.get(r3)
            o2.H r3 = (o2.H) r3
            java.lang.String r7 = "mobile-subtype"
            int r7 = r2.b(r7)
            android.util.SparseArray r8 = o2.G.f21168a
            java.lang.Object r7 = r8.get(r7)
            o2.G r7 = (o2.G) r7
            o2.v r8 = new o2.v
            r8.<init>(r3, r7)
            r4.f16687h = r8
            java.lang.Integer r3 = r2.f22157b
            if (r3 == 0) goto L_0x027b
            r4.f16681b = r3
        L_0x027b:
            java.lang.Integer r3 = r2.f22162g
            if (r3 == 0) goto L_0x0292
            o2.q r7 = new o2.q
            r7.<init>(r3)
            o2.r r3 = new o2.r
            r3.<init>(r7)
            o2.z r7 = o2.z.f21259a
            o2.o r7 = new o2.o
            r7.<init>(r3)
            r4.f16682c = r7
        L_0x0292:
            byte[] r3 = r2.j
            byte[] r2 = r2.f22164i
            if (r2 != 0) goto L_0x029a
            if (r3 == 0) goto L_0x02a9
        L_0x029a:
            if (r2 == 0) goto L_0x029d
            goto L_0x029e
        L_0x029d:
            r2 = 0
        L_0x029e:
            if (r3 == 0) goto L_0x02a1
            goto L_0x02a2
        L_0x02a1:
            r3 = 0
        L_0x02a2:
            o2.p r7 = new o2.p
            r7.<init>(r2, r3)
            r4.f16688i = r7
        L_0x02a9:
            java.lang.Object r2 = r4.f16680a
            java.lang.Long r2 = (java.lang.Long) r2
            if (r2 != 0) goto L_0x02b2
            java.lang.String r2 = " eventTimeMs"
            goto L_0x02b4
        L_0x02b2:
            java.lang.String r2 = ""
        L_0x02b4:
            java.lang.Object r3 = r4.f16683d
            java.lang.Long r3 = (java.lang.Long) r3
            if (r3 != 0) goto L_0x02c0
            java.lang.String r3 = " eventUptimeMs"
            java.lang.String r2 = r2.concat(r3)
        L_0x02c0:
            java.lang.Object r3 = r4.f16686g
            java.lang.Long r3 = (java.lang.Long) r3
            if (r3 != 0) goto L_0x02cc
            java.lang.String r3 = " timezoneOffsetSeconds"
            java.lang.String r2 = kotlin.jvm.internal.j.f(r2, r3)
        L_0x02cc:
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L_0x0324
            o2.s r2 = new o2.s
            java.lang.Object r3 = r4.f16680a
            java.lang.Long r3 = (java.lang.Long) r3
            long r33 = r3.longValue()
            java.lang.Object r3 = r4.f16681b
            r35 = r3
            java.lang.Integer r35 = (java.lang.Integer) r35
            java.lang.Object r3 = r4.f16682c
            r36 = r3
            o2.o r36 = (o2.o) r36
            java.lang.Object r3 = r4.f16683d
            java.lang.Long r3 = (java.lang.Long) r3
            long r37 = r3.longValue()
            java.lang.Object r3 = r4.f16684e
            r39 = r3
            byte[] r39 = (byte[]) r39
            java.lang.Object r3 = r4.f16685f
            r40 = r3
            java.lang.String r40 = (java.lang.String) r40
            java.lang.Object r3 = r4.f16686g
            java.lang.Long r3 = (java.lang.Long) r3
            long r41 = r3.longValue()
            java.lang.Object r3 = r4.f16687h
            r43 = r3
            o2.v r43 = (o2.v) r43
            java.lang.Object r3 = r4.f16688i
            r44 = r3
            o2.p r44 = (o2.p) r44
            r32 = r2
            r32.<init>(r33, r35, r36, r37, r39, r40, r41, r43, r44)
            r9.add(r2)
        L_0x0318:
            r7 = r46
            r3 = r20
            r2 = r29
            r4 = r30
            r8 = r31
            goto L_0x01d4
        L_0x0324:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing required properties:"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1)
            throw r0
        L_0x0330:
            java.lang.String r2 = v7.C1806a.h(r14)
            r3 = 5
            boolean r2 = android.util.Log.isLoggable(r2, r3)
            if (r2 == 0) goto L_0x0318
            r4.toString()
            goto L_0x0318
        L_0x033f:
            r29 = r2
            r30 = r4
            r31 = r8
            o2.t r2 = new o2.t
            r20 = r2
            r25 = r10
            r28 = r9
            r20.<init>(r21, r23, r25, r26, r27, r28)
            r1.add(r2)
            r7 = r46
            r2 = r29
            r4 = r30
            r8 = r31
            goto L_0x0125
        L_0x035d:
            r30 = r4
            r3 = 5
            o2.m r2 = new o2.m
            r2.<init>(r1)
            java.net.URL r1 = r0.f20798d
            if (r15 == 0) goto L_0x0387
            n2.a r4 = n2.C1440a.a(r15)     // Catch:{ IllegalArgumentException -> 0x037c }
            java.lang.String r7 = r4.f20791b     // Catch:{ IllegalArgumentException -> 0x037c }
            if (r7 == 0) goto L_0x0372
            goto L_0x0373
        L_0x0372:
            r7 = 0
        L_0x0373:
            java.lang.String r4 = r4.f20790a     // Catch:{ IllegalArgumentException -> 0x037c }
            if (r4 == 0) goto L_0x0388
            java.net.URL r1 = n2.c.b(r4)     // Catch:{ IllegalArgumentException -> 0x037c }
            goto L_0x0388
        L_0x037c:
            q2.a r0 = new q2.a
            r1 = 3
            r2 = -1
            r0.<init>(r1, r2)
            r1 = r0
            goto L_0x0051
        L_0x0387:
            r7 = 0
        L_0x0388:
            g6.V r4 = new g6.V     // Catch:{ IOException -> 0x03fb }
            r8 = 9
            r4.<init>((java.lang.Object) r1, (java.lang.Object) r2, (java.lang.Object) r7, (int) r8)     // Catch:{ IOException -> 0x03fd }
            l6.d r1 = new l6.d     // Catch:{ IOException -> 0x03fb }
            r2 = 1
            r1.<init>(r0, r2)     // Catch:{ IOException -> 0x03fb }
            r9 = 5
        L_0x0396:
            n2.b r0 = r1.a(r4)     // Catch:{ IOException -> 0x03fb }
            java.net.URL r2 = r0.f20793b     // Catch:{ IOException -> 0x03fb }
            if (r2 == 0) goto L_0x03b4
            java.lang.String r3 = "Following redirect to: %s"
            v7.C1806a.d(r2, r14, r3)     // Catch:{ IOException -> 0x03fb }
            g6.V r3 = new g6.V     // Catch:{ IOException -> 0x03fb }
            java.lang.Object r7 = r4.f16483c     // Catch:{ IOException -> 0x03fb }
            o2.m r7 = (o2.m) r7     // Catch:{ IOException -> 0x03fb }
            java.lang.Object r4 = r4.f16484d     // Catch:{ IOException -> 0x03fb }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ IOException -> 0x03fb }
            r8 = 9
            r3.<init>((java.lang.Object) r2, (java.lang.Object) r7, (java.lang.Object) r4, (int) r8)     // Catch:{ IOException -> 0x03fd }
            r4 = r3
            goto L_0x03b7
        L_0x03b4:
            r8 = 9
            r4 = 0
        L_0x03b7:
            if (r4 == 0) goto L_0x03be
            int r9 = r9 + -1
            r2 = 1
            if (r9 >= r2) goto L_0x0396
        L_0x03be:
            int r1 = r0.f20792a     // Catch:{ IOException -> 0x03fd }
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L_0x03cf
            long r0 = r0.f20794c     // Catch:{ IOException -> 0x03fd }
            q2.a r2 = new q2.a     // Catch:{ IOException -> 0x03fd }
            r3 = 1
            r2.<init>(r3, r0)     // Catch:{ IOException -> 0x03fd }
            r1 = r2
        L_0x03cd:
            r3 = 2
            goto L_0x040e
        L_0x03cf:
            r0 = 500(0x1f4, float:7.0E-43)
            if (r1 >= r0) goto L_0x03d7
            r0 = 404(0x194, float:5.66E-43)
            if (r1 != r0) goto L_0x03da
        L_0x03d7:
            r1 = -1
            goto L_0x03f4
        L_0x03da:
            r0 = 400(0x190, float:5.6E-43)
            if (r1 != r0) goto L_0x03eb
            q2.a r0 = new q2.a     // Catch:{ IOException -> 0x03e8 }
            r1 = -1
            r3 = 4
            r0.<init>(r3, r1)     // Catch:{ IOException -> 0x03fd }
        L_0x03e6:
            r1 = r0
            goto L_0x03cd
        L_0x03e8:
            r1 = -1
            goto L_0x03fd
        L_0x03eb:
            r1 = -1
            q2.a r0 = new q2.a     // Catch:{ IOException -> 0x03fd }
            r3 = 3
            r0.<init>(r3, r1)     // Catch:{ IOException -> 0x03fd }
            goto L_0x03e6
        L_0x03f4:
            q2.a r0 = new q2.a     // Catch:{ IOException -> 0x03fd }
            r3 = 2
            r0.<init>(r3, r1)     // Catch:{ IOException -> 0x03fd }
            goto L_0x03e6
        L_0x03fb:
            r8 = 9
        L_0x03fd:
            java.lang.String r0 = v7.C1806a.h(r14)
            r1 = 6
            android.util.Log.isLoggable(r0, r1)
            q2.a r0 = new q2.a
            r1 = -1
            r3 = 2
            r0.<init>(r3, r1)
            r1 = r0
        L_0x040e:
            int r0 = r1.f22320a
            if (r0 != r3) goto L_0x042c
            c4.b r7 = new c4.b
            r0 = r7
            r1 = r45
            r2 = r5
            r3 = r46
            r4 = r11
            r0.<init>(r1, r2, r3, r4)
            r13.o(r7)
            r2 = 1
            int r0 = r47 + 1
            v2.c r1 = r6.f23651d
            r4 = r46
            r1.a(r4, r0, r2)
            return
        L_0x042c:
            r4 = r46
            r2 = 1
            I4.g r7 = new I4.g
            r9 = 17
            r7.<init>((java.lang.Object) r6, (java.lang.Object) r5, (int) r9)
            r13.o(r7)
            if (r0 != r2) goto L_0x0450
            long r0 = r1.f22321b
            long r11 = java.lang.Math.max(r11, r0)
            if (r15 == 0) goto L_0x044d
            l6.d r0 = new l6.d
            r1 = 4
            r0.<init>(r6, r1)
            r13.o(r0)
            goto L_0x044e
        L_0x044d:
            r1 = 4
        L_0x044e:
            r7 = 1
            goto L_0x049a
        L_0x0450:
            r1 = 4
            if (r0 != r1) goto L_0x044e
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Iterator r2 = r5.iterator()
        L_0x045c:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x048f
            java.lang.Object r5 = r2.next()
            w2.b r5 = (w2.b) r5
            p2.h r5 = r5.f23892c
            java.lang.String r5 = r5.f22156a
            boolean r7 = r0.containsKey(r5)
            if (r7 != 0) goto L_0x047b
            r7 = 1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            r0.put(r5, r9)
            goto L_0x045c
        L_0x047b:
            r7 = 1
            java.lang.Object r9 = r0.get(r5)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            int r9 = r9 + r7
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r0.put(r5, r9)
            goto L_0x045c
        L_0x048f:
            r7 = 1
            I4.g r2 = new I4.g
            r5 = 18
            r2.<init>((java.lang.Object) r6, (java.lang.Object) r0, (int) r5)
            r13.o(r2)
        L_0x049a:
            r7 = r4
            r4 = r30
            r2 = 2
            r3 = 0
            r8 = 1
            goto L_0x0011
        L_0x04a2:
            r4 = r7
            e4.a r0 = new e4.a
            r0.<init>((long) r11, (java.lang.Object) r6, (java.lang.Object) r4)
            r13.o(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.C1793h.a(p2.i, int):void");
    }
}
