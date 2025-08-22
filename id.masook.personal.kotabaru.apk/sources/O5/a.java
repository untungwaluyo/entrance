package O5;

import E1.c;
import O3.b;
import Y1.e;
import com.facebook.stetho.server.http.HttpHeaders;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.k;
import q8.C1619C;
import q8.C1621E;
import q8.C1625I;
import q8.C1628L;
import q8.C1633Q;
import q8.C1651q;
import q8.C1655u;
import q8.C1656v;
import q8.C1658x;
import r8.C1683e;
import u8.i;
import u8.o;
import u8.p;
import u8.v;
import v8.d;
import x8.C1845a;

public final class a implements C1658x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4505a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4506b;

    public /* synthetic */ a(Object obj, int i6) {
        this.f4505a = i6;
        this.f4506b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: io.sentry.C1} */
    /* JADX WARNING: type inference failed for: r0v3, types: [E1.c] */
    /* JADX WARNING: type inference failed for: r0v13 */
    /* JADX WARNING: type inference failed for: r0v22 */
    /* JADX WARNING: type inference failed for: r0v26 */
    /* JADX WARNING: type inference failed for: r0v60 */
    /* JADX WARNING: type inference failed for: r0v61 */
    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v60 ?
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.collectCodeVars(ProcessVariables.java:122)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:45)
        */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x02aa  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x02b4  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x02bc  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x02c1  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0306  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x030d  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x035e  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x038b  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x039c A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x03e2  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x03fe  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x05bc A[SYNTHETIC, Splitter:B:256:0x05bc] */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x05c2  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x05f6  */
    private final q8.C1628L b(q8.C1657w r34) {
        /*
            r33 = this;
            r1 = r33
            r2 = 0
            r3 = r34
            v8.f r3 = (v8.f) r3
            u8.o r4 = r3.f23790a
            java.lang.Object r5 = r1.f4506b
            q8.f r5 = (q8.C1640f) r5
            if (r5 == 0) goto L_0x00ff
            q8.E r7 = r3.f23794e
            q8.v r8 = r7.f22450a
            java.lang.String r9 = androidx.datastore.preferences.protobuf.i0.p(r8)
            s8.g r5 = r5.f22538a     // Catch:{ IOException -> 0x001f }
            s8.d r5 = r5.e(r9)     // Catch:{ IOException -> 0x001f }
            if (r5 != 0) goto L_0x0024
        L_0x001f:
            r17 = r4
        L_0x0021:
            r0 = 0
            goto L_0x00fd
        L_0x0024:
            q8.d r9 = new q8.d     // Catch:{ IOException -> 0x00f6 }
            java.util.ArrayList r10 = r5.f23293c     // Catch:{ IOException -> 0x00f6 }
            java.lang.Object r10 = r10.get(r2)     // Catch:{ IOException -> 0x00f6 }
            I8.G r10 = (I8.G) r10     // Catch:{ IOException -> 0x00f6 }
            r9.<init>((I8.G) r10)     // Catch:{ IOException -> 0x00f6 }
            java.lang.String r10 = r9.f22529c     // Catch:{ IOException -> 0x00f6 }
            q8.t r11 = r9.f22528b     // Catch:{ IOException -> 0x00f6 }
            q8.v r12 = r9.f22527a     // Catch:{ IOException -> 0x00f6 }
            q8.t r13 = r9.f22533g
            java.lang.String r14 = "Content-Type"
            java.lang.String r14 = r13.a(r14)
            java.lang.String r15 = "Content-Length"
            java.lang.String r15 = r13.a(r15)
            q8.E r0 = new q8.E
            java.lang.String r2 = "url"
            kotlin.jvm.internal.k.f(r12, r2)
            java.lang.String r2 = "headers"
            kotlin.jvm.internal.k.f(r11, r2)
            java.lang.String r2 = "method"
            kotlin.jvm.internal.k.f(r10, r2)
            D8.a r2 = new D8.a
            r6 = 15
            r2.<init>((int) r6)
            r2.f671c = r12
            Y1.e r6 = r11.c()
            r2.f672d = r6
            java.lang.String r6 = "\u0000"
            boolean r6 = r10.equals(r6)
            if (r6 != 0) goto L_0x0072
            r17 = r4
            r6 = r10
        L_0x0070:
            r4 = 0
            goto L_0x0077
        L_0x0072:
            java.lang.String r6 = "GET"
            r17 = r4
            goto L_0x0070
        L_0x0077:
            r2.p(r6, r4)
            r0.<init>(r2)
            q8.K r2 = new q8.K
            r2.<init>()
            r2.f22465a = r0
            q8.D r0 = r9.f22530d
            java.lang.String r4 = "protocol"
            kotlin.jvm.internal.k.f(r0, r4)
            r2.f22466b = r0
            int r0 = r9.f22531e
            r2.f22467c = r0
            java.lang.String r0 = r9.f22532f
            java.lang.String r4 = "message"
            kotlin.jvm.internal.k.f(r0, r4)
            r2.f22468d = r0
            r2.c(r13)
            q8.c r0 = new q8.c
            r0.<init>(r5, r14, r15)
            r2.f22471g = r0
            q8.s r0 = r9.f22534h
            r2.f22469e = r0
            long r4 = r9.f22535i
            r2.f22474k = r4
            long r4 = r9.j
            r2.f22475l = r4
            q8.L r0 = r2.a()
            boolean r2 = r12.equals(r8)
            if (r2 == 0) goto L_0x00ef
            java.lang.String r2 = r7.f22451b
            boolean r2 = r10.equals(r2)
            if (r2 == 0) goto L_0x00ef
            q8.t r2 = r0.f22483f
            java.util.Set r2 = androidx.datastore.preferences.protobuf.i0.z(r2)
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L_0x00cf
            goto L_0x00fd
        L_0x00cf:
            java.util.Iterator r2 = r2.iterator()
        L_0x00d3:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00fd
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            java.util.List r5 = r11.g(r4)
            q8.t r6 = r7.f22452c
            java.util.List r4 = r6.g(r4)
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L_0x00d3
        L_0x00ef:
            q8.P r0 = r0.f22484g
            r8.C1681c.b(r0)
            goto L_0x0021
        L_0x00f6:
            r17 = r4
            r8.C1681c.b(r5)
            goto L_0x0021
        L_0x00fd:
            r4 = r0
            goto L_0x0102
        L_0x00ff:
            r17 = r4
            r4 = 0
        L_0x0102:
            long r5 = java.lang.System.currentTimeMillis()
            q8.E r0 = r3.f23794e
            if (r4 == 0) goto L_0x017c
            long r9 = r4.f22487k
            long r11 = r4.f22488l
            q8.t r13 = r4.f22483f
            int r14 = r13.size()
            r15 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = -1
        L_0x0123:
            if (r15 >= r14) goto L_0x0179
            java.lang.String r7 = r13.b(r15)
            java.lang.String r8 = r13.f(r15)
            java.lang.String r2 = "Date"
            boolean r2 = r7.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x013e
            java.util.Date r2 = v8.b.a(r8)
            r18 = r2
            r23 = r8
            goto L_0x0176
        L_0x013e:
            java.lang.String r2 = "Expires"
            boolean r2 = r7.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x014d
            java.util.Date r2 = v8.b.a(r8)
            r20 = r2
            goto L_0x0176
        L_0x014d:
            java.lang.String r2 = "Last-Modified"
            boolean r2 = r7.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x015e
            java.util.Date r2 = v8.b.a(r8)
            r19 = r2
            r22 = r8
            goto L_0x0176
        L_0x015e:
            java.lang.String r2 = "ETag"
            boolean r2 = r7.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x0169
            r21 = r8
            goto L_0x0176
        L_0x0169:
            java.lang.String r2 = "Age"
            boolean r2 = r7.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x0176
            r2 = -1
            int r24 = r8.C1681c.o(r2, r8)
        L_0x0176:
            int r15 = r15 + 1
            goto L_0x0123
        L_0x0179:
            r2 = r24
            goto L_0x018d
        L_0x017c:
            r2 = -1
            r9 = 0
            r11 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
        L_0x018d:
            if (r4 != 0) goto L_0x019b
            io.sentry.j1 r2 = new io.sentry.j1
            r7 = 0
            r8 = 0
            r13 = 21
            r2.<init>(r13, r0, r7, r8)
        L_0x0198:
            r1 = r0
            goto L_0x0358
        L_0x019b:
            r7 = 0
            r8 = 0
            r13 = 21
            q8.v r14 = r0.f22450a
            boolean r14 = r14.f()
            if (r14 == 0) goto L_0x01b1
            q8.s r14 = r4.f22482e
            if (r14 != 0) goto L_0x01b1
            io.sentry.j1 r2 = new io.sentry.j1
            r2.<init>(r13, r0, r7, r8)
            goto L_0x0198
        L_0x01b1:
            boolean r14 = l1.C1393f.k(r4, r0)
            if (r14 != 0) goto L_0x01bd
            io.sentry.j1 r2 = new io.sentry.j1
            r2.<init>(r13, r0, r7, r8)
            goto L_0x0198
        L_0x01bd:
            q8.g r7 = r0.f22455f
            if (r7 != 0) goto L_0x01cb
            int r7 = q8.C1641g.f22539n
            q8.t r7 = r0.f22452c
            q8.g r7 = O2.a.j(r7)
            r0.f22455f = r7
        L_0x01cb:
            boolean r8 = r7.f22540a
            if (r8 != 0) goto L_0x034e
            java.lang.String r8 = "If-Modified-Since"
            java.lang.String r13 = r0.a(r8)
            if (r13 != 0) goto L_0x034e
            java.lang.String r13 = "If-None-Match"
            java.lang.String r14 = r0.a(r13)
            if (r14 == 0) goto L_0x01e1
            goto L_0x034e
        L_0x01e1:
            q8.g r14 = r4.b()
            if (r18 == 0) goto L_0x01fc
            long r28 = r18.getTime()
            r15 = r0
            long r0 = r11 - r28
            r24 = r13
            r28 = r14
            r13 = 0
            long r25 = java.lang.Math.max(r13, r0)
            r0 = r25
        L_0x01fa:
            r13 = -1
            goto L_0x0205
        L_0x01fc:
            r15 = r0
            r24 = r13
            r28 = r14
            r13 = 0
            r0 = r13
            goto L_0x01fa
        L_0x0205:
            if (r2 == r13) goto L_0x0215
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.SECONDS
            r29 = r15
            long r14 = (long) r2
            long r13 = r13.toMillis(r14)
            long r0 = java.lang.Math.max(r0, r13)
            goto L_0x0217
        L_0x0215:
            r29 = r15
        L_0x0217:
            long r13 = r11 - r9
            r2 = r8
            r30 = r9
            r8 = 0
            long r13 = java.lang.Math.max(r8, r13)
            long r5 = r5 - r11
            long r5 = java.lang.Math.max(r8, r5)
            long r0 = r0 + r13
            long r0 = r0 + r5
            q8.g r5 = r4.b()
            int r5 = r5.f22542c
            r6 = -1
            if (r5 == r6) goto L_0x023c
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS
            long r8 = (long) r5
            long r5 = r6.toMillis(r8)
        L_0x0239:
            r13 = 0
            goto L_0x028c
        L_0x023c:
            if (r20 == 0) goto L_0x0255
            if (r18 == 0) goto L_0x0244
            long r11 = r18.getTime()
        L_0x0244:
            long r5 = r20.getTime()
            long r13 = r5 - r11
            r5 = 0
            int r8 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r8 <= 0) goto L_0x0251
            goto L_0x0253
        L_0x0251:
            r13 = 0
        L_0x0253:
            r5 = r13
            goto L_0x0239
        L_0x0255:
            if (r19 == 0) goto L_0x0289
            q8.E r5 = r4.f22478a
            q8.v r5 = r5.f22450a
            java.util.ArrayList r5 = r5.f22629g
            if (r5 != 0) goto L_0x0261
            r5 = 0
            goto L_0x026d
        L_0x0261:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            q8.C1651q.b(r5, r6)
            java.lang.String r5 = r6.toString()
        L_0x026d:
            if (r5 != 0) goto L_0x0289
            if (r18 == 0) goto L_0x0276
            long r9 = r18.getTime()
            goto L_0x0278
        L_0x0276:
            r9 = r30
        L_0x0278:
            long r5 = r19.getTime()
            long r9 = r9 - r5
            r13 = 0
            int r5 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r5 <= 0) goto L_0x028b
            r5 = 10
            long r5 = (long) r5
            long r5 = r9 / r5
            goto L_0x028c
        L_0x0289:
            r13 = 0
        L_0x028b:
            r5 = r13
        L_0x028c:
            int r8 = r7.f22542c
            r9 = -1
            if (r8 == r9) goto L_0x029c
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS
            long r11 = (long) r8
            long r10 = r10.toMillis(r11)
            long r5 = java.lang.Math.min(r5, r10)
        L_0x029c:
            int r8 = r7.f22548i
            if (r8 == r9) goto L_0x02aa
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS
            long r11 = (long) r8
            long r10 = r10.toMillis(r11)
        L_0x02a7:
            r8 = r28
            goto L_0x02ac
        L_0x02aa:
            r10 = r13
            goto L_0x02a7
        L_0x02ac:
            boolean r12 = r8.f22546g
            if (r12 != 0) goto L_0x02bc
            int r7 = r7.f22547h
            if (r7 == r9) goto L_0x02bc
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            long r12 = (long) r7
            long r12 = r9.toMillis(r12)
            goto L_0x02bd
        L_0x02bc:
            r12 = r13
        L_0x02bd:
            boolean r7 = r8.f22540a
            if (r7 != 0) goto L_0x0304
            long r10 = r10 + r0
            long r12 = r12 + r5
            int r7 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r7 >= 0) goto L_0x0304
            q8.K r2 = r4.e()
            int r7 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r7 < 0) goto L_0x02d8
            java.lang.String r5 = "110 HttpURLConnection \"Response is stale\""
            java.lang.String r6 = "Warning"
            Y1.e r7 = r2.f22470f
            r7.a(r6, r5)
        L_0x02d8:
            r5 = 86400000(0x5265c00, double:4.2687272E-316)
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r7 <= 0) goto L_0x02f3
            q8.g r0 = r4.b()
            int r0 = r0.f22542c
            r1 = -1
            if (r0 != r1) goto L_0x02f3
            if (r20 != 0) goto L_0x02f3
            java.lang.String r0 = "113 HttpURLConnection \"Heuristic expiration\""
            java.lang.String r1 = "Warning"
            Y1.e r5 = r2.f22470f
            r5.a(r1, r0)
        L_0x02f3:
            io.sentry.j1 r0 = new io.sentry.j1
            q8.L r1 = r2.a()
            r2 = 0
            r5 = 0
            r6 = 21
            r0.<init>(r6, r2, r1, r5)
            r2 = r0
            r1 = r29
            goto L_0x0358
        L_0x0304:
            if (r21 == 0) goto L_0x030d
            r0 = r21
            r8 = r24
        L_0x030a:
            r1 = r29
            goto L_0x0319
        L_0x030d:
            if (r19 == 0) goto L_0x0313
            r8 = r2
            r0 = r22
            goto L_0x030a
        L_0x0313:
            if (r18 == 0) goto L_0x0342
            r8 = r2
            r0 = r23
            goto L_0x030a
        L_0x0319:
            q8.t r2 = r1.f22452c
            Y1.e r2 = r2.c()
            kotlin.jvm.internal.k.c(r0)
            r2.c(r8, r0)
            D8.a r0 = r1.b()
            q8.t r2 = r2.e()
            Y1.e r2 = r2.c()
            r0.f672d = r2
            q8.E r2 = new q8.E
            r2.<init>(r0)
            io.sentry.j1 r0 = new io.sentry.j1
            r5 = 0
            r6 = 21
            r0.<init>(r6, r2, r4, r5)
            r2 = r0
            goto L_0x0358
        L_0x0342:
            r1 = r29
            r5 = 0
            r6 = 21
            io.sentry.j1 r2 = new io.sentry.j1
            r0 = 0
            r2.<init>(r6, r1, r0, r5)
            goto L_0x0358
        L_0x034e:
            r1 = r0
            r0 = 0
            r5 = 0
            r6 = 21
            io.sentry.j1 r2 = new io.sentry.j1
            r2.<init>(r6, r1, r0, r5)
        L_0x0358:
            java.lang.Object r0 = r2.f19015b
            q8.E r0 = (q8.C1621E) r0
            if (r0 == 0) goto L_0x037a
            q8.g r0 = r1.f22455f
            if (r0 != 0) goto L_0x036c
            int r0 = q8.C1641g.f22539n
            q8.t r0 = r1.f22452c
            q8.g r0 = O2.a.j(r0)
            r1.f22455f = r0
        L_0x036c:
            boolean r0 = r0.j
            if (r0 == 0) goto L_0x037a
            io.sentry.j1 r2 = new io.sentry.j1
            r0 = 0
            r1 = 0
            r5 = 21
            r2.<init>(r5, r0, r0, r1)
            goto L_0x037b
        L_0x037a:
            r0 = 0
        L_0x037b:
            java.lang.Object r1 = r2.f19015b
            q8.E r1 = (q8.C1621E) r1
            java.lang.Object r2 = r2.f19016c
            q8.L r2 = (q8.C1628L) r2
            r5 = r33
            java.lang.Object r6 = r5.f4506b
            q8.f r6 = (q8.C1640f) r6
            if (r6 == 0) goto L_0x038d
            monitor-enter(r6)
            monitor-exit(r6)
        L_0x038d:
            r6 = r17
            boolean r7 = r6 instanceof u8.o
            if (r4 == 0) goto L_0x039a
            if (r2 != 0) goto L_0x039a
            q8.P r7 = r4.f22484g
            r8.C1681c.b(r7)
        L_0x039a:
            if (r1 != 0) goto L_0x03e0
            if (r2 != 0) goto L_0x03e0
            q8.P r23 = q8.C1632P.EMPTY
            q8.J r32 = q8.C1626J.f22464a
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 20
            r0.<init>(r1)
            q8.E r1 = r3.f23794e
            q8.D r18 = q8.C1620D.HTTP_1_1
            java.lang.String r19 = "Unsatisfiable Request (only-if-cached)"
            long r29 = java.lang.System.currentTimeMillis()
            q8.t r2 = new q8.t
            r3 = 0
            java.lang.String[] r3 = new java.lang.String[r3]
            java.lang.Object[] r0 = r0.toArray(r3)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r2.<init>(r0)
            q8.L r0 = new q8.L
            r16 = r0
            r27 = -1
            r31 = 0
            r20 = 504(0x1f8, float:7.06E-43)
            r21 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r17 = r1
            r22 = r2
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r31, r32)
            java.lang.String r1 = "call"
            kotlin.jvm.internal.k.f(r6, r1)
            return r0
        L_0x03e0:
            if (r1 != 0) goto L_0x03fe
            kotlin.jvm.internal.k.c(r2)
            q8.K r0 = r2.e()
            q8.L r1 = com.google.android.gms.internal.measurement.A1.G(r2)
            java.lang.String r2 = "cacheResponse"
            q8.C1627K.b(r2, r1)
            r0.f22473i = r1
            q8.L r0 = r0.a()
            java.lang.String r1 = "call"
            kotlin.jvm.internal.k.f(r6, r1)
            return r0
        L_0x03fe:
            if (r2 == 0) goto L_0x0406
            java.lang.String r3 = "call"
            kotlin.jvm.internal.k.f(r6, r3)
            goto L_0x0411
        L_0x0406:
            java.lang.Object r3 = r5.f4506b
            q8.f r3 = (q8.C1640f) r3
            if (r3 == 0) goto L_0x0411
            java.lang.String r3 = "call"
            kotlin.jvm.internal.k.f(r6, r3)
        L_0x0411:
            r3 = r34
            v8.f r3 = (v8.f) r3     // Catch:{ all -> 0x060c }
            q8.L r3 = r3.b(r1)     // Catch:{ all -> 0x060c }
            if (r2 == 0) goto L_0x0524
            int r4 = r3.f22481d
            r7 = 304(0x130, float:4.26E-43)
            if (r4 != r7) goto L_0x051f
            q8.K r1 = r2.e()
            q8.t r4 = r2.f22483f
            q8.t r7 = r3.f22483f
            Y1.e r8 = new Y1.e
            r9 = 2
            r8.<init>(r9)
            int r9 = r4.size()
            r10 = 0
        L_0x0434:
            if (r10 >= r9) goto L_0x047c
            java.lang.String r11 = r4.b(r10)
            java.lang.String r12 = r4.f(r10)
            java.lang.String r13 = "Warning"
            boolean r13 = r13.equalsIgnoreCase(r11)
            if (r13 == 0) goto L_0x0450
            java.lang.String r13 = "1"
            r14 = 0
            boolean r13 = d8.s.A(r12, r13, r14)
            if (r13 == 0) goto L_0x0451
            goto L_0x0479
        L_0x0450:
            r14 = 0
        L_0x0451:
            java.lang.String r13 = "Content-Length"
            boolean r13 = r13.equalsIgnoreCase(r11)
            if (r13 != 0) goto L_0x0476
            java.lang.String r13 = "Content-Encoding"
            boolean r13 = r13.equalsIgnoreCase(r11)
            if (r13 != 0) goto L_0x0476
            java.lang.String r13 = "Content-Type"
            boolean r13 = r13.equalsIgnoreCase(r11)
            if (r13 == 0) goto L_0x046a
            goto L_0x0476
        L_0x046a:
            boolean r13 = k4.u0.p(r11)
            if (r13 == 0) goto L_0x0476
            java.lang.String r13 = r7.a(r11)
            if (r13 != 0) goto L_0x0479
        L_0x0476:
            r8.c(r11, r12)
        L_0x0479:
            int r10 = r10 + 1
            goto L_0x0434
        L_0x047c:
            r14 = 0
            int r4 = r7.size()
        L_0x0481:
            if (r14 >= r4) goto L_0x04b0
            java.lang.String r9 = r7.b(r14)
            java.lang.String r10 = "Content-Length"
            boolean r10 = r10.equalsIgnoreCase(r9)
            if (r10 != 0) goto L_0x04ad
            java.lang.String r10 = "Content-Encoding"
            boolean r10 = r10.equalsIgnoreCase(r9)
            if (r10 != 0) goto L_0x04ad
            java.lang.String r10 = "Content-Type"
            boolean r10 = r10.equalsIgnoreCase(r9)
            if (r10 == 0) goto L_0x04a0
            goto L_0x04ad
        L_0x04a0:
            boolean r10 = k4.u0.p(r9)
            if (r10 == 0) goto L_0x04ad
            java.lang.String r10 = r7.f(r14)
            r8.c(r9, r10)
        L_0x04ad:
            int r14 = r14 + 1
            goto L_0x0481
        L_0x04b0:
            q8.t r4 = r8.e()
            r1.c(r4)
            long r7 = r3.f22487k
            r1.f22474k = r7
            long r7 = r3.f22488l
            r1.f22475l = r7
            q8.L r4 = com.google.android.gms.internal.measurement.A1.G(r2)
            java.lang.String r7 = "cacheResponse"
            q8.C1627K.b(r7, r4)
            r1.f22473i = r4
            q8.L r4 = com.google.android.gms.internal.measurement.A1.G(r3)
            java.lang.String r7 = "networkResponse"
            q8.C1627K.b(r7, r4)
            r1.f22472h = r4
            q8.L r1 = r1.a()
            q8.P r3 = r3.f22484g
            r3.close()
            java.lang.Object r3 = r5.f4506b
            q8.f r3 = (q8.C1640f) r3
            kotlin.jvm.internal.k.c(r3)
            r3.b()
            java.lang.Object r3 = r5.f4506b
            q8.f r3 = (q8.C1640f) r3
            r3.getClass()
            q8.d r3 = new q8.d
            r3.<init>((q8.C1628L) r1)
            java.lang.String r4 = "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody"
            q8.P r2 = r2.f22484g
            kotlin.jvm.internal.k.d(r2, r4)
            q8.c r2 = (q8.C1637c) r2
            s8.d r2 = r2.f22521a
            java.lang.String r4 = r2.f23291a     // Catch:{ IOException -> 0x0513 }
            long r7 = r2.f23292b     // Catch:{ IOException -> 0x0513 }
            s8.g r2 = r2.f23294d     // Catch:{ IOException -> 0x0513 }
            E1.c r0 = r2.d(r7, r4)     // Catch:{ IOException -> 0x0513 }
            if (r0 != 0) goto L_0x050c
            goto L_0x0519
        L_0x050c:
            r3.c(r0)     // Catch:{ IOException -> 0x0513 }
            r0.e()     // Catch:{ IOException -> 0x0513 }
            goto L_0x0519
        L_0x0513:
            if (r0 == 0) goto L_0x0519
            r0.c()     // Catch:{ IOException -> 0x0519 }
        L_0x0519:
            java.lang.String r0 = "call"
            kotlin.jvm.internal.k.f(r6, r0)
            return r1
        L_0x051f:
            q8.P r4 = r2.f22484g
            r8.C1681c.b(r4)
        L_0x0524:
            q8.K r4 = r3.e()
            if (r2 == 0) goto L_0x052f
            q8.L r7 = com.google.android.gms.internal.measurement.A1.G(r2)
            goto L_0x0530
        L_0x052f:
            r7 = r0
        L_0x0530:
            java.lang.String r8 = "cacheResponse"
            q8.C1627K.b(r8, r7)
            r4.f22473i = r7
            q8.L r3 = com.google.android.gms.internal.measurement.A1.G(r3)
            java.lang.String r7 = "networkResponse"
            q8.C1627K.b(r7, r3)
            r4.f22472h = r3
            q8.L r3 = r4.a()
            java.lang.Object r4 = r5.f4506b
            q8.f r4 = (q8.C1640f) r4
            if (r4 == 0) goto L_0x060b
            boolean r4 = v8.e.a(r3)
            if (r4 == 0) goto L_0x05fc
            boolean r4 = l1.C1393f.k(r3, r1)
            if (r4 == 0) goto L_0x05fc
            java.lang.Object r4 = r5.f4506b
            q8.f r4 = (q8.C1640f) r4
            q8.K r7 = r3.e()
            r7.f22465a = r1
            q8.L r1 = r7.a()
            r4.getClass()
            q8.E r7 = r1.f22478a
            java.lang.String r8 = r7.f22451b
            boolean r9 = O3.b.o(r8)
            if (r9 == 0) goto L_0x0579
            r4.a(r7)     // Catch:{ IOException -> 0x0577 }
            goto L_0x05bf
        L_0x0577:
            goto L_0x05bf
        L_0x0579:
            java.lang.String r9 = "GET"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x0582
            goto L_0x05bf
        L_0x0582:
            q8.t r8 = r1.f22483f
            java.util.Set r8 = androidx.datastore.preferences.protobuf.i0.z(r8)
            java.lang.String r9 = "*"
            boolean r8 = r8.contains(r9)
            if (r8 == 0) goto L_0x0591
            goto L_0x05bf
        L_0x0591:
            q8.d r8 = new q8.d
            r8.<init>((q8.C1628L) r1)
            s8.g r1 = r4.f22538a     // Catch:{ IOException -> 0x05b8 }
            q8.v r7 = r7.f22450a     // Catch:{ IOException -> 0x05b8 }
            java.lang.String r7 = androidx.datastore.preferences.protobuf.i0.p(r7)     // Catch:{ IOException -> 0x05b8 }
            d8.k r9 = s8.g.f23298t     // Catch:{ IOException -> 0x05b8 }
            r9 = -1
            E1.c r1 = r1.d(r9, r7)     // Catch:{ IOException -> 0x05b8 }
            if (r1 != 0) goto L_0x05a9
            goto L_0x05bf
        L_0x05a9:
            r8.c(r1)     // Catch:{ IOException -> 0x05b3 }
            io.sentry.C1 r7 = new io.sentry.C1     // Catch:{ IOException -> 0x05b3 }
            r7.<init>(r4, r1)     // Catch:{ IOException -> 0x05b3 }
            r0 = r7
            goto L_0x05bf
        L_0x05b3:
            r4 = r1
            goto L_0x05ba
        L_0x05b6:
            r4 = r0
            goto L_0x05ba
        L_0x05b8:
            goto L_0x05b6
        L_0x05ba:
            if (r4 == 0) goto L_0x05bf
            r4.c()     // Catch:{ IOException -> 0x0577 }
        L_0x05bf:
            if (r0 != 0) goto L_0x05c2
            goto L_0x05f4
        L_0x05c2:
            java.lang.Object r1 = r0.f18019d
            q8.e r1 = (q8.C1639e) r1
            q8.P r4 = r3.f22484g
            I8.k r4 = r4.source()
            I8.A r1 = com.bumptech.glide.d.a(r1)
            s8.a r7 = new s8.a
            r7.<init>(r4, r0, r1)
            java.lang.String r0 = "Content-Type"
            java.lang.String r0 = q8.C1628L.c(r0, r3)
            q8.P r1 = r3.f22484g
            long r8 = r1.contentLength()
            q8.K r1 = r3.e()
            v8.g r3 = new v8.g
            I8.B r4 = com.bumptech.glide.d.b(r7)
            r3.<init>(r0, r8, r4)
            r1.f22471g = r3
            q8.L r3 = r1.a()
        L_0x05f4:
            if (r2 == 0) goto L_0x05fb
            java.lang.String r0 = "call"
            kotlin.jvm.internal.k.f(r6, r0)
        L_0x05fb:
            return r3
        L_0x05fc:
            java.lang.String r0 = r1.f22451b
            boolean r0 = O3.b.o(r0)
            if (r0 == 0) goto L_0x060b
            java.lang.Object r0 = r5.f4506b     // Catch:{ IOException -> 0x060b }
            q8.f r0 = (q8.C1640f) r0     // Catch:{ IOException -> 0x060b }
            r0.a(r1)     // Catch:{ IOException -> 0x060b }
        L_0x060b:
            return r3
        L_0x060c:
            r0 = move-exception
            if (r4 == 0) goto L_0x0614
            q8.P r1 = r4.f22484g
            r8.C1681c.b(r1)
        L_0x0614:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: O5.a.b(q8.w):q8.L");
    }

    public static int d(C1628L l5, int i6) {
        String c9 = C1628L.c("Retry-After", l5);
        if (c9 == null) {
            return i6;
        }
        Pattern compile = Pattern.compile("\\d+");
        k.e(compile, "compile(...)");
        if (!compile.matcher(c9).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(c9);
        k.e(valueOf, "valueOf(...)");
        return valueOf.intValue();
    }

    public C1621E a(C1628L l5, c cVar) {
        C1633Q q5;
        String c9;
        C1656v vVar;
        C1625I i6 = null;
        if (cVar != null) {
            q5 = cVar.g().f23563d;
        } else {
            q5 = null;
        }
        int i9 = l5.f22481d;
        C1621E e9 = l5.f22478a;
        String str = e9.f22451b;
        boolean z9 = false;
        if (!(i9 == 307 || i9 == 308)) {
            if (i9 == 401) {
                return ((C1619C) this.f4506b).f22423g.r(q5, l5);
            }
            if (i9 == 421) {
                C1625I i10 = e9.f22453d;
                if ((i10 != null && i10.c()) || cVar == null || k.a(((i) cVar.f906b).d().i().f22518h.f22626d, ((d) cVar.f909e).e().e().f22500a.f22518h.f22626d)) {
                    return null;
                }
                p g5 = cVar.g();
                synchronized (g5) {
                    g5.f23572n = true;
                }
                return l5.f22478a;
            } else if (i9 == 503) {
                C1628L l7 = l5.j;
                if ((l7 == null || l7.f22481d != 503) && d(l5, Integer.MAX_VALUE) == 0) {
                    return l5.f22478a;
                }
                return null;
            } else if (i9 == 407) {
                k.c(q5);
                if (q5.f22501b.type() == Proxy.Type.HTTP) {
                    ((C1619C) this.f4506b).f22429n.getClass();
                    return null;
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            } else if (i9 != 408) {
                switch (i9) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return null;
                }
            } else if (!((C1619C) this.f4506b).f22421e) {
                return null;
            } else {
                C1625I i11 = e9.f22453d;
                if (i11 != null && i11.c()) {
                    return null;
                }
                C1628L l8 = l5.j;
                if ((l8 == null || l8.f22481d != 408) && d(l5, 0) <= 0) {
                    return l5.f22478a;
                }
                return null;
            }
        }
        C1619C c10 = (C1619C) this.f4506b;
        if (!c10.f22424h || (c9 = C1628L.c("Location", l5)) == null) {
            return null;
        }
        C1621E e10 = l5.f22478a;
        C1656v vVar2 = e10.f22450a;
        vVar2.getClass();
        C1655u h5 = vVar2.h(c9);
        if (h5 != null) {
            vVar = h5.a();
        } else {
            vVar = null;
        }
        if (vVar == null) {
            return null;
        }
        if (!k.a(vVar.f22623a, e10.f22450a.f22623a) && !c10.f22425i) {
            return null;
        }
        D8.a b9 = e10.b();
        if (b.q(str)) {
            boolean equals = str.equals("PROPFIND");
            int i12 = l5.f22481d;
            if (equals || i12 == 308 || i12 == 307) {
                z9 = true;
            }
            if (str.equals("PROPFIND") || i12 == 308 || i12 == 307) {
                if (z9) {
                    i6 = e10.f22453d;
                }
                b9.p(str, i6);
            } else {
                b9.p("GET", (C1625I) null);
            }
            if (!z9) {
                ((e) b9.f672d).m("Transfer-Encoding");
                ((e) b9.f672d).m(HttpHeaders.CONTENT_LENGTH);
                ((e) b9.f672d).m(HttpHeaders.CONTENT_TYPE);
            }
        }
        if (!C1683e.a(e10.f22450a, vVar)) {
            ((e) b9.f672d).m("Authorization");
        }
        b9.f671c = vVar;
        return new C1621E(b9);
    }

    public boolean c(IOException iOException, o oVar, C1621E e9) {
        c cVar;
        p pVar;
        C1625I i6;
        boolean z9 = iOException instanceof C1845a;
        if (!((C1619C) this.f4506b).f22421e) {
            return false;
        }
        if ((z9 || (((i6 = e9.f22453d) == null || !i6.c()) && !(iOException instanceof FileNotFoundException))) && !(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) : (iOException instanceof SocketTimeoutException) && z9) && (cVar = oVar.f23559n) != null && cVar.f907c) {
            i iVar = oVar.f23553g;
            k.c(iVar);
            v d9 = iVar.d();
            c cVar2 = oVar.f23559n;
            if (cVar2 != null) {
                pVar = cVar2.g();
            } else {
                pVar = null;
            }
            if (d9.j(pVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0027, code lost:
        if (r0 == false) goto L_0x00cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0029, code lost:
        r0 = r6.f23547a;
        r12 = r0.f22415A;
        r13 = r6.f23549c;
        r14 = r0.x;
        r15 = r0.f22439y;
        r11 = r5.f23795f;
        r2 = r5.f23796g;
        r4 = r0.f22421e;
        r3 = r0.f22422f;
        r16 = r11;
        r11 = r7.f22450a;
        r39 = r8;
        kotlin.jvm.internal.k.f(r11, "url");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004a, code lost:
        if (r11.f() == false) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004c, code lost:
        r8 = r0.f22431p;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004e, code lost:
        if (r8 == null) goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0050, code lost:
        r18 = r0.f22435t;
        r30 = r0.f22436u;
        r28 = r8;
        r29 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0066, code lost:
        throw new java.lang.IllegalStateException("CLEARTEXT-only client");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0067, code lost:
        r28 = null;
        r29 = null;
        r30 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006d, code lost:
        r8 = r0.f22427l;
        r35 = r10;
        r10 = r0.f22429n;
        r1 = r0.f22433r;
        r36 = r9;
        r9 = r0.f22428m;
        r37 = r7;
        r7 = r16;
        r11 = new u8.r(r12, r13, r14, r15, r16, r2, r4, r3, new q8.C1635a(r11.f22626d, r11.f22627e, r8, r0.f22430o, r28, r29, r30, r10, r0.f22434s, r1, r9), r6.f23547a.f22440z, new u8.C1780a(r6, r6.f23549c.f23579a, r5));
        r0 = r6.f23547a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00bd, code lost:
        if (r0.f22422f == false) goto L_0x00c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00bf, code lost:
        r1 = new b3.C0388s(r11, r0.f22415A);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00c7, code lost:
        r1 = new g6.C1006w((java.lang.Object) r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00cc, code lost:
        r6.f23553g = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00cf, code lost:
        r37 = r7;
        r39 = r8;
        r36 = r9;
        r35 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00d9, code lost:
        if (r6.f23558m != false) goto L_0x017f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00db, code lost:
        r1 = r37;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r0 = r5.b(r1).e();
        r0.f22465a = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00e7, code lost:
        if (r36 == null) goto L_0x00f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00e9, code lost:
        r1 = com.google.android.gms.internal.measurement.A1.G(r36);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ee, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ef, code lost:
        r2 = r38;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00f4, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f5, code lost:
        r0.j = r1;
        r9 = r0.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00fd, code lost:
        r2 = r38;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        r7 = a(r9, r6.f23555i);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0103, code lost:
        if (r7 != null) goto L_0x010a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0105, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x010a, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        r0 = r7.f22453d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x010d, code lost:
        if (r0 == null) goto L_0x0119;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0113, code lost:
        if (r0.c() == false) goto L_0x0119;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0117, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0119, code lost:
        r8.C1681c.b(r9.f22484g);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x011e, code lost:
        r10 = r35 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0123, code lost:
        if (r10 > 20) goto L_0x012d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0143, code lost:
        throw new java.net.ProtocolException("Too many follow-up requests: " + r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0144, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0145, code lost:
        r2 = r38;
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x014c, code lost:
        if (c(r3, r6, r1) == false) goto L_0x014e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x014e, code lost:
        r0 = r8.C1681c.f22883a;
        r7 = r39;
        kotlin.jvm.internal.k.f(r7, "suppressed");
        r0 = r7.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x015f, code lost:
        if (r0.hasNext() != false) goto L_0x0161;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0161, code lost:
        android.support.v4.media.session.i.a(r3, (java.lang.Exception) r0.next());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x016b, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x016c, code lost:
        r8 = I7.n.f0(r3, r39);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0172, code lost:
        r6.d(true);
        r7 = r1;
        r1 = r2;
        r10 = r35;
        r9 = r36;
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x017f, code lost:
        r2 = r38;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0188, code lost:
        throw new java.io.IOException("Canceled");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0189, code lost:
        r6.d(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x018c, code lost:
        throw r0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x0305  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final q8.C1628L intercept(q8.C1657w r39) {
        /*
            r38 = this;
            r1 = r38
            int r0 = r1.f4505a
            switch(r0) {
                case 0: goto L_0x02a8;
                case 1: goto L_0x02a2;
                case 2: goto L_0x01af;
                default: goto L_0x0007;
            }
        L_0x0007:
            r5 = r39
            v8.f r5 = (v8.f) r5
            q8.E r0 = r5.f23794e
            u8.o r6 = r5.f23790a
            I7.s r7 = I7.s.f2836a
            r8 = r7
            r9 = 0
            r10 = 0
            r7 = r0
        L_0x0015:
            r0 = 1
        L_0x0016:
            r6.getClass()
            E1.c r11 = r6.f23555i
            if (r11 != 0) goto L_0x01a6
            monitor-enter(r6)
            boolean r11 = r6.f23556k     // Catch:{ all -> 0x0198 }
            if (r11 != 0) goto L_0x019b
            boolean r11 = r6.j     // Catch:{ all -> 0x0198 }
            if (r11 != 0) goto L_0x018d
            monitor-exit(r6)
            if (r0 == 0) goto L_0x00cf
            q8.C r0 = r6.f23547a
            t8.c r12 = r0.f22415A
            u8.q r13 = r6.f23549c
            int r14 = r0.x
            int r15 = r0.f22439y
            int r11 = r5.f23795f
            int r2 = r5.f23796g
            boolean r4 = r0.f22421e
            boolean r3 = r0.f22422f
            r16 = r11
            q8.v r11 = r7.f22450a
            r39 = r8
            java.lang.String r8 = "url"
            kotlin.jvm.internal.k.f(r11, r8)
            boolean r8 = r11.f()
            if (r8 == 0) goto L_0x0067
            javax.net.ssl.SSLSocketFactory r8 = r0.f22431p
            if (r8 == 0) goto L_0x005f
            r17 = r8
            E8.c r8 = r0.f22435t
            r18 = r8
            q8.j r8 = r0.f22436u
            r30 = r8
            r28 = r17
            r29 = r18
            goto L_0x006d
        L_0x005f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "CLEARTEXT-only client"
            r0.<init>(r2)
            throw r0
        L_0x0067:
            r28 = 0
            r29 = 0
            r30 = 0
        L_0x006d:
            q8.a r20 = new q8.a
            q8.q r8 = r0.f22427l
            r35 = r10
            q8.q r10 = r0.f22429n
            java.util.List r1 = r0.f22433r
            r36 = r9
            java.net.ProxySelector r9 = r0.f22428m
            r37 = r7
            java.lang.String r7 = r11.f22626d
            int r11 = r11.f22627e
            r19 = r3
            javax.net.SocketFactory r3 = r0.f22430o
            java.util.List r0 = r0.f22434s
            r23 = r20
            r24 = r7
            r25 = r11
            r26 = r8
            r27 = r3
            r31 = r10
            r32 = r0
            r33 = r1
            r34 = r9
            r23.<init>(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            u8.a r0 = new u8.a
            u8.q r1 = r6.f23549c
            u8.f r1 = r1.f23579a
            r0.<init>(r6, r1, r5)
            q8.C r1 = r6.f23547a
            h0.a r1 = r1.f22440z
            u8.r r3 = new u8.r
            r7 = r16
            r11 = r3
            r17 = r2
            r18 = r4
            r21 = r1
            r22 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            q8.C r0 = r6.f23547a
            boolean r1 = r0.f22422f
            if (r1 == 0) goto L_0x00c7
            b3.s r1 = new b3.s
            t8.c r0 = r0.f22415A
            r1.<init>(r3, r0)
            goto L_0x00cc
        L_0x00c7:
            g6.w r1 = new g6.w
            r1.<init>((java.lang.Object) r3)
        L_0x00cc:
            r6.f23553g = r1
            goto L_0x00d7
        L_0x00cf:
            r37 = r7
            r39 = r8
            r36 = r9
            r35 = r10
        L_0x00d7:
            boolean r0 = r6.f23558m     // Catch:{ all -> 0x00ee }
            if (r0 != 0) goto L_0x017f
            r1 = r37
            q8.L r0 = r5.b(r1)     // Catch:{ IOException -> 0x0144 }
            q8.K r0 = r0.e()     // Catch:{ all -> 0x00ee }
            r0.f22465a = r1     // Catch:{ all -> 0x00ee }
            if (r36 == 0) goto L_0x00f4
            q8.L r1 = com.google.android.gms.internal.measurement.A1.G(r36)     // Catch:{ all -> 0x00ee }
            goto L_0x00f5
        L_0x00ee:
            r0 = move-exception
            r2 = r38
        L_0x00f1:
            r1 = 1
            goto L_0x0189
        L_0x00f4:
            r1 = 0
        L_0x00f5:
            r0.j = r1     // Catch:{ all -> 0x00ee }
            q8.L r9 = r0.a()     // Catch:{ all -> 0x00ee }
            E1.c r0 = r6.f23555i     // Catch:{ all -> 0x00ee }
            r2 = r38
            q8.E r7 = r2.a(r9, r0)     // Catch:{ all -> 0x0117 }
            if (r7 != 0) goto L_0x010a
            r1 = 0
        L_0x0106:
            r6.d(r1)
            goto L_0x0116
        L_0x010a:
            r1 = 0
            q8.I r0 = r7.f22453d     // Catch:{ all -> 0x0117 }
            if (r0 == 0) goto L_0x0119
            boolean r0 = r0.c()     // Catch:{ all -> 0x0117 }
            if (r0 == 0) goto L_0x0119
            goto L_0x0106
        L_0x0116:
            return r9
        L_0x0117:
            r0 = move-exception
            goto L_0x00f1
        L_0x0119:
            q8.P r0 = r9.f22484g     // Catch:{ all -> 0x0117 }
            r8.C1681c.b(r0)     // Catch:{ all -> 0x0117 }
            r1 = 1
            int r10 = r35 + 1
            r0 = 20
            if (r10 > r0) goto L_0x012d
            r6.d(r1)
            r8 = r39
            r1 = r2
            goto L_0x0015
        L_0x012d:
            java.net.ProtocolException r0 = new java.net.ProtocolException     // Catch:{ all -> 0x0117 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0117 }
            r1.<init>()     // Catch:{ all -> 0x0117 }
            java.lang.String r3 = "Too many follow-up requests: "
            r1.append(r3)     // Catch:{ all -> 0x0117 }
            r1.append(r10)     // Catch:{ all -> 0x0117 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0117 }
            r0.<init>(r1)     // Catch:{ all -> 0x0117 }
            throw r0     // Catch:{ all -> 0x0117 }
        L_0x0144:
            r0 = move-exception
            r2 = r38
            r3 = r0
            boolean r0 = r2.c(r3, r6, r1)     // Catch:{ all -> 0x0117 }
            if (r0 != 0) goto L_0x016c
            byte[] r0 = r8.C1681c.f22883a     // Catch:{ all -> 0x0117 }
            java.lang.String r0 = "suppressed"
            r7 = r39
            kotlin.jvm.internal.k.f(r7, r0)     // Catch:{ all -> 0x0117 }
            java.util.Iterator r0 = r7.iterator()     // Catch:{ all -> 0x0117 }
        L_0x015b:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0117 }
            if (r1 == 0) goto L_0x016b
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0117 }
            java.lang.Exception r1 = (java.lang.Exception) r1     // Catch:{ all -> 0x0117 }
            android.support.v4.media.session.i.a(r3, r1)     // Catch:{ all -> 0x0117 }
            goto L_0x015b
        L_0x016b:
            throw r3     // Catch:{ all -> 0x0117 }
        L_0x016c:
            r7 = r39
            java.util.ArrayList r8 = I7.n.f0(r3, r7)     // Catch:{ all -> 0x0117 }
            r3 = 1
            r6.d(r3)
            r7 = r1
            r1 = r2
            r10 = r35
            r9 = r36
            r0 = 0
            goto L_0x0016
        L_0x017f:
            r2 = r38
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0117 }
            java.lang.String r1 = "Canceled"
            r0.<init>(r1)     // Catch:{ all -> 0x0117 }
            throw r0     // Catch:{ all -> 0x0117 }
        L_0x0189:
            r6.d(r1)
            throw r0
        L_0x018d:
            r2 = r1
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0196 }
            java.lang.String r1 = "Check failed."
            r0.<init>(r1)     // Catch:{ all -> 0x0196 }
            throw r0     // Catch:{ all -> 0x0196 }
        L_0x0196:
            r0 = move-exception
            goto L_0x01a4
        L_0x0198:
            r0 = move-exception
            r2 = r1
            goto L_0x01a4
        L_0x019b:
            r2 = r1
            java.lang.String r0 = "cannot make a new request because the previous response is still open: please call response.close()"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0196 }
            r1.<init>(r0)     // Catch:{ all -> 0x0196 }
            throw r1     // Catch:{ all -> 0x0196 }
        L_0x01a4:
            monitor-exit(r6)
            throw r0
        L_0x01a6:
            r2 = r1
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            r0.<init>(r1)
            throw r0
        L_0x01af:
            r2 = r1
            r1 = 1
            r0 = r39
            v8.f r0 = (v8.f) r0
            q8.E r3 = r0.f23794e
            D8.a r4 = r3.b()
            r5 = -1
            java.lang.String r7 = "Content-Type"
            java.lang.String r8 = "Content-Length"
            q8.I r9 = r3.f22453d
            if (r9 == 0) goto L_0x01f5
            q8.y r10 = r9.b()
            if (r10 == 0) goto L_0x01d0
            java.lang.String r10 = r10.f22634a
            r4.l(r7, r10)
        L_0x01d0:
            long r9 = r9.a()
            java.lang.String r11 = "Transfer-Encoding"
            int r12 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r12 == 0) goto L_0x01e9
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r4.l(r8, r9)
            java.lang.Object r9 = r4.f672d
            Y1.e r9 = (Y1.e) r9
            r9.m(r11)
            goto L_0x01f5
        L_0x01e9:
            java.lang.String r9 = "chunked"
            r4.l(r11, r9)
            java.lang.Object r9 = r4.f672d
            Y1.e r9 = (Y1.e) r9
            r9.m(r8)
        L_0x01f5:
            java.lang.String r9 = "Host"
            java.lang.String r10 = r3.a(r9)
            q8.v r11 = r3.f22450a
            if (r10 != 0) goto L_0x0208
            r10 = 0
            java.lang.String r12 = r8.C1683e.j(r11, r10)
            r4.l(r9, r12)
            goto L_0x0209
        L_0x0208:
            r10 = 0
        L_0x0209:
            java.lang.String r9 = "Connection"
            java.lang.String r12 = r3.a(r9)
            if (r12 != 0) goto L_0x0216
            java.lang.String r12 = "Keep-Alive"
            r4.l(r9, r12)
        L_0x0216:
            java.lang.String r9 = "Accept-Encoding"
            java.lang.String r12 = r3.a(r9)
            java.lang.String r13 = "gzip"
            if (r12 != 0) goto L_0x022c
            java.lang.String r12 = "Range"
            java.lang.String r12 = r3.a(r12)
            if (r12 != 0) goto L_0x022c
            r4.l(r9, r13)
            goto L_0x022d
        L_0x022c:
            r1 = 0
        L_0x022d:
            java.lang.Object r9 = r2.f4506b
            q8.q r9 = (q8.C1651q) r9
            r9.getClass()
            java.lang.String r10 = "url"
            kotlin.jvm.internal.k.f(r11, r10)
            java.lang.String r10 = "User-Agent"
            java.lang.String r3 = r3.a(r10)
            if (r3 != 0) goto L_0x0246
            java.lang.String r3 = "okhttp/5.0.0-alpha.17"
            r4.l(r10, r3)
        L_0x0246:
            q8.E r3 = new q8.E
            r3.<init>(r4)
            q8.L r0 = r0.b(r3)
            q8.t r4 = r0.f22483f
            q8.v r10 = r3.f22450a
            v8.e.b(r9, r10, r4)
            q8.K r9 = r0.e()
            r9.f22465a = r3
            if (r1 == 0) goto L_0x029d
            java.lang.String r1 = "Content-Encoding"
            java.lang.String r3 = q8.C1628L.c(r1, r0)
            boolean r3 = r13.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x029d
            boolean r3 = v8.e.a(r0)
            if (r3 == 0) goto L_0x029d
            q8.P r3 = r0.f22484g
            if (r3 == 0) goto L_0x029d
            I8.s r10 = new I8.s
            I8.k r3 = r3.source()
            r10.<init>(r3)
            Y1.e r3 = r4.c()
            r3.m(r1)
            r3.m(r8)
            q8.t r1 = r3.e()
            r9.c(r1)
            java.lang.String r0 = q8.C1628L.c(r7, r0)
            v8.g r1 = new v8.g
            I8.B r3 = com.bumptech.glide.d.b(r10)
            r1.<init>(r0, r5, r3)
            r9.f22471g = r1
        L_0x029d:
            q8.L r0 = r9.a()
            return r0
        L_0x02a2:
            r2 = r1
            q8.L r0 = r38.b(r39)
            return r0
        L_0x02a8:
            r2 = r1
            r0 = r39
            v8.f r0 = (v8.f) r0
            java.lang.Object r1 = r2.f4506b
            C.c r1 = (C.c) r1
            java.lang.Object r3 = r1.f463b
            M5.c r3 = (M5.c) r3
            java.lang.String r3 = r3.a()
            java.lang.Object r1 = r1.f464c
            M5.b r1 = (M5.b) r1
            id.masook.masookpersonal.data.remote.models.User r1 = r1.i()
            if (r1 == 0) goto L_0x02c9
            java.lang.String r1 = r1.getMobileBaseUrl()
            if (r1 != 0) goto L_0x02cb
        L_0x02c9:
            java.lang.String r1 = ""
        L_0x02cb:
            q8.E r4 = r0.f23794e
            D8.a r5 = r4.b()
            if (r3 == 0) goto L_0x02ec
            boolean r6 = d8.l.N(r3)
            if (r6 == 0) goto L_0x02da
            goto L_0x02ec
        L_0x02da:
            java.lang.String r6 = "Bearer "
            java.lang.String r3 = r6.concat(r3)
            java.lang.String r6 = "Authorization"
            r5.g(r6, r3)
            java.lang.String r3 = "Accept"
            java.lang.String r6 = "application/json"
            r5.g(r3, r6)
        L_0x02ec:
            boolean r3 = d8.l.N(r1)
            if (r3 != 0) goto L_0x0320
            q8.u r3 = new q8.u     // Catch:{ IllegalArgumentException -> 0x0300 }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x0300 }
            r6 = 0
            r3.d(r6, r1)     // Catch:{ IllegalArgumentException -> 0x0301 }
            q8.v r1 = r3.a()     // Catch:{ IllegalArgumentException -> 0x0301 }
            goto L_0x0303
        L_0x0300:
            r6 = 0
        L_0x0301:
            r1 = r6
        L_0x0303:
            if (r1 == 0) goto L_0x0320
            q8.v r3 = r4.f22450a
            q8.u r3 = r3.g()
            java.lang.String r4 = r1.f22623a
            r3.f(r4)
            java.lang.String r4 = r1.f22626d
            r3.c(r4)
            int r1 = r1.f22627e
            r3.e(r1)
            q8.v r1 = r3.a()
            r5.f671c = r1
        L_0x0320:
            q8.E r1 = new q8.E
            r1.<init>(r5)
            q8.L r0 = r0.b(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: O5.a.intercept(q8.w):q8.L");
    }

    public a(C1651q qVar) {
        this.f4505a = 2;
        k.f(qVar, "cookieJar");
        this.f4506b = qVar;
    }

    public a(C1619C c9) {
        this.f4505a = 3;
        k.f(c9, "client");
        this.f4506b = c9;
    }
}
