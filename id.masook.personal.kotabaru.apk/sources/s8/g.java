package s8;

import A1.c;
import I8.A;
import I8.C0103c;
import I8.I;
import I8.v;
import I8.y;
import com.bumptech.glide.d;
import d8.k;
import d8.l;
import d8.s;
import java.io.Closeable;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import r8.C1681c;
import r8.C1683e;
import t8.C1744b;
import t8.C1745c;

public final class g implements Closeable, Flushable {

    /* renamed from: t  reason: collision with root package name */
    public static final k f23298t = new k("[a-z0-9_-]{1,120}");

    /* renamed from: u  reason: collision with root package name */
    public static final String f23299u = "CLEAN";

    /* renamed from: v  reason: collision with root package name */
    public static final String f23300v = "DIRTY";

    /* renamed from: w  reason: collision with root package name */
    public static final String f23301w = "REMOVE";
    public static final String x = "READ";

    /* renamed from: a  reason: collision with root package name */
    public final y f23302a;

    /* renamed from: b  reason: collision with root package name */
    public final f f23303b;

    /* renamed from: c  reason: collision with root package name */
    public final long f23304c = 5191680;

    /* renamed from: d  reason: collision with root package name */
    public final y f23305d;

    /* renamed from: e  reason: collision with root package name */
    public final y f23306e;

    /* renamed from: f  reason: collision with root package name */
    public final y f23307f;

    /* renamed from: g  reason: collision with root package name */
    public long f23308g;

    /* renamed from: h  reason: collision with root package name */
    public A f23309h;

    /* renamed from: i  reason: collision with root package name */
    public final LinkedHashMap f23310i = new LinkedHashMap(0, 0.75f, true);
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f23311k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f23312l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f23313m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f23314n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f23315o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f23316p;

    /* renamed from: q  reason: collision with root package name */
    public long f23317q;

    /* renamed from: r  reason: collision with root package name */
    public final C1744b f23318r;

    /* renamed from: s  reason: collision with root package name */
    public final e f23319s;

    public g(v vVar, y yVar, C1745c cVar) {
        kotlin.jvm.internal.k.f(vVar, "fileSystem");
        kotlin.jvm.internal.k.f(cVar, "taskRunner");
        this.f23302a = yVar;
        this.f23303b = new f(vVar);
        this.f23318r = cVar.d();
        this.f23319s = new e(this, c.n(new StringBuilder(), C1683e.f22888b, " Cache"), 0);
        this.f23305d = yVar.e("journal");
        this.f23306e = yVar.e("journal.tmp");
        this.f23307f = yVar.e("journal.bkp");
    }

    public static void p0(String str) {
        k kVar = f23298t;
        kVar.getClass();
        kotlin.jvm.internal.k.f(str, "input");
        if (!kVar.f15803a.matcher(str).matches()) {
            throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
        }
    }

    public final synchronized void b() {
        if (this.f23314n) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:61:0x012d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c(E1.c r10, boolean r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            java.lang.String r0 = "editor"
            kotlin.jvm.internal.k.f(r10, r0)     // Catch:{ all -> 0x003d }
            java.lang.Object r0 = r10.f908d     // Catch:{ all -> 0x003d }
            s8.c r0 = (s8.c) r0     // Catch:{ all -> 0x003d }
            E1.c r1 = r0.f23288g     // Catch:{ all -> 0x003d }
            boolean r1 = kotlin.jvm.internal.k.a(r1, r10)     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x012e
            r1 = 0
            r2 = 2
            if (r11 == 0) goto L_0x005d
            boolean r3 = r0.f23286e     // Catch:{ all -> 0x003d }
            if (r3 != 0) goto L_0x005d
            r3 = 0
        L_0x001b:
            if (r3 >= r2) goto L_0x005d
            java.lang.Object r4 = r10.f906b     // Catch:{ all -> 0x003d }
            boolean[] r4 = (boolean[]) r4     // Catch:{ all -> 0x003d }
            kotlin.jvm.internal.k.c(r4)     // Catch:{ all -> 0x003d }
            boolean r4 = r4[r3]     // Catch:{ all -> 0x003d }
            if (r4 == 0) goto L_0x0043
            s8.f r4 = r9.f23303b     // Catch:{ all -> 0x003d }
            java.util.ArrayList r5 = r0.f23285d     // Catch:{ all -> 0x003d }
            java.lang.Object r5 = r5.get(r3)     // Catch:{ all -> 0x003d }
            I8.y r5 = (I8.y) r5     // Catch:{ all -> 0x003d }
            boolean r4 = r4.d(r5)     // Catch:{ all -> 0x003d }
            if (r4 != 0) goto L_0x0040
            r10.c()     // Catch:{ all -> 0x003d }
            monitor-exit(r9)
            return
        L_0x003d:
            r10 = move-exception
            goto L_0x0136
        L_0x0040:
            int r3 = r3 + 1
            goto L_0x001b
        L_0x0043:
            r10.c()     // Catch:{ all -> 0x003d }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x003d }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x003d }
            r11.<init>()     // Catch:{ all -> 0x003d }
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.append(r0)     // Catch:{ all -> 0x003d }
            r11.append(r3)     // Catch:{ all -> 0x003d }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x003d }
            r10.<init>(r11)     // Catch:{ all -> 0x003d }
            throw r10     // Catch:{ all -> 0x003d }
        L_0x005d:
            r10 = 0
        L_0x005e:
            if (r10 >= r2) goto L_0x00ad
            java.util.ArrayList r3 = r0.f23285d     // Catch:{ all -> 0x003d }
            java.lang.Object r3 = r3.get(r10)     // Catch:{ all -> 0x003d }
            I8.y r3 = (I8.y) r3     // Catch:{ all -> 0x003d }
            if (r11 == 0) goto L_0x00a5
            boolean r4 = r0.f23287f     // Catch:{ all -> 0x003d }
            if (r4 != 0) goto L_0x00a5
            s8.f r4 = r9.f23303b     // Catch:{ all -> 0x003d }
            boolean r4 = r4.d(r3)     // Catch:{ all -> 0x003d }
            if (r4 == 0) goto L_0x00aa
            java.util.ArrayList r4 = r0.f23284c     // Catch:{ all -> 0x003d }
            java.lang.Object r4 = r4.get(r10)     // Catch:{ all -> 0x003d }
            I8.y r4 = (I8.y) r4     // Catch:{ all -> 0x003d }
            s8.f r5 = r9.f23303b     // Catch:{ all -> 0x003d }
            r5.p(r3, r4)     // Catch:{ all -> 0x003d }
            long[] r3 = r0.f23283b     // Catch:{ all -> 0x003d }
            r5 = r3[r10]     // Catch:{ all -> 0x003d }
            s8.f r3 = r9.f23303b     // Catch:{ all -> 0x003d }
            C.f r3 = r3.e(r4)     // Catch:{ all -> 0x003d }
            java.lang.Object r3 = r3.f472e     // Catch:{ all -> 0x003d }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x003d }
            if (r3 == 0) goto L_0x0098
            long r3 = r3.longValue()     // Catch:{ all -> 0x003d }
            goto L_0x009a
        L_0x0098:
            r3 = 0
        L_0x009a:
            long[] r7 = r0.f23283b     // Catch:{ all -> 0x003d }
            r7[r10] = r3     // Catch:{ all -> 0x003d }
            long r7 = r9.f23308g     // Catch:{ all -> 0x003d }
            long r7 = r7 - r5
            long r7 = r7 + r3
            r9.f23308g = r7     // Catch:{ all -> 0x003d }
            goto L_0x00aa
        L_0x00a5:
            s8.f r4 = r9.f23303b     // Catch:{ all -> 0x003d }
            r8.C1681c.d(r4, r3)     // Catch:{ all -> 0x003d }
        L_0x00aa:
            int r10 = r10 + 1
            goto L_0x005e
        L_0x00ad:
            r10 = 0
            r0.f23288g = r10     // Catch:{ all -> 0x003d }
            boolean r10 = r0.f23287f     // Catch:{ all -> 0x003d }
            if (r10 == 0) goto L_0x00b9
            r9.y(r0)     // Catch:{ all -> 0x003d }
            monitor-exit(r9)
            return
        L_0x00b9:
            int r10 = r9.j     // Catch:{ all -> 0x003d }
            r2 = 1
            int r10 = r10 + r2
            r9.j = r10     // Catch:{ all -> 0x003d }
            I8.A r10 = r9.f23309h     // Catch:{ all -> 0x003d }
            kotlin.jvm.internal.k.c(r10)     // Catch:{ all -> 0x003d }
            boolean r3 = r0.f23286e     // Catch:{ all -> 0x003d }
            r4 = 32
            r5 = 10
            if (r3 != 0) goto L_0x00e7
            if (r11 == 0) goto L_0x00cf
            goto L_0x00e7
        L_0x00cf:
            java.util.LinkedHashMap r11 = r9.f23310i     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r0.f23282a     // Catch:{ all -> 0x003d }
            r11.remove(r1)     // Catch:{ all -> 0x003d }
            java.lang.String r11 = f23301w     // Catch:{ all -> 0x003d }
            r10.f0(r11)     // Catch:{ all -> 0x003d }
            r10.S(r4)     // Catch:{ all -> 0x003d }
            java.lang.String r11 = r0.f23282a     // Catch:{ all -> 0x003d }
            r10.f0(r11)     // Catch:{ all -> 0x003d }
            r10.S(r5)     // Catch:{ all -> 0x003d }
            goto L_0x0114
        L_0x00e7:
            r0.f23286e = r2     // Catch:{ all -> 0x003d }
            java.lang.String r2 = f23299u     // Catch:{ all -> 0x003d }
            r10.f0(r2)     // Catch:{ all -> 0x003d }
            r10.S(r4)     // Catch:{ all -> 0x003d }
            java.lang.String r2 = r0.f23282a     // Catch:{ all -> 0x003d }
            r10.f0(r2)     // Catch:{ all -> 0x003d }
            long[] r2 = r0.f23283b     // Catch:{ all -> 0x003d }
            int r3 = r2.length     // Catch:{ all -> 0x003d }
        L_0x00f9:
            if (r1 >= r3) goto L_0x0106
            r6 = r2[r1]     // Catch:{ all -> 0x003d }
            r10.S(r4)     // Catch:{ all -> 0x003d }
            r10.h0(r6)     // Catch:{ all -> 0x003d }
            int r1 = r1 + 1
            goto L_0x00f9
        L_0x0106:
            r10.S(r5)     // Catch:{ all -> 0x003d }
            if (r11 == 0) goto L_0x0114
            long r1 = r9.f23317q     // Catch:{ all -> 0x003d }
            r3 = 1
            long r3 = r3 + r1
            r9.f23317q = r3     // Catch:{ all -> 0x003d }
            r0.f23290i = r1     // Catch:{ all -> 0x003d }
        L_0x0114:
            r10.flush()     // Catch:{ all -> 0x003d }
            long r10 = r9.f23308g     // Catch:{ all -> 0x003d }
            long r0 = r9.f23304c     // Catch:{ all -> 0x003d }
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 > 0) goto L_0x0125
            boolean r10 = r9.p()     // Catch:{ all -> 0x003d }
            if (r10 == 0) goto L_0x012c
        L_0x0125:
            t8.b r10 = r9.f23318r     // Catch:{ all -> 0x003d }
            s8.e r11 = r9.f23319s     // Catch:{ all -> 0x003d }
            r10.d(r11, 0)     // Catch:{ all -> 0x003d }
        L_0x012c:
            monitor-exit(r9)
            return
        L_0x012e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x003d }
            java.lang.String r11 = "Check failed."
            r10.<init>(r11)     // Catch:{ all -> 0x003d }
            throw r10     // Catch:{ all -> 0x003d }
        L_0x0136:
            monitor-exit(r9)     // Catch:{ all -> 0x003d }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.g.c(E1.c, boolean):void");
    }

    public final synchronized void close() {
        try {
            if (this.f23313m) {
                if (!this.f23314n) {
                    Collection values = this.f23310i.values();
                    kotlin.jvm.internal.k.e(values, "<get-values>(...)");
                    for (c cVar : (c[]) values.toArray(new c[0])) {
                        kotlin.jvm.internal.k.c(cVar);
                        E1.c cVar2 = cVar.f23288g;
                        if (cVar2 != null) {
                            cVar2.f();
                        }
                    }
                    n0();
                    A a3 = this.f23309h;
                    if (a3 != null) {
                        C1681c.b(a3);
                    }
                    this.f23309h = null;
                    this.f23314n = true;
                    return;
                }
            }
            this.f23314n = true;
        } finally {
            while (true) {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0027, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized E1.c d(long r6, java.lang.String r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.k.f(r8, r0)     // Catch:{ all -> 0x0070 }
            r5.n()     // Catch:{ all -> 0x0070 }
            r5.b()     // Catch:{ all -> 0x0070 }
            p0(r8)     // Catch:{ all -> 0x0070 }
            java.util.LinkedHashMap r0 = r5.f23310i     // Catch:{ all -> 0x0070 }
            java.lang.Object r0 = r0.get(r8)     // Catch:{ all -> 0x0070 }
            s8.c r0 = (s8.c) r0     // Catch:{ all -> 0x0070 }
            r1 = -1
            r3 = 0
            int r4 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r4 == 0) goto L_0x0028
            if (r0 == 0) goto L_0x0026
            long r1 = r0.f23290i     // Catch:{ all -> 0x0070 }
            int r4 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x0028
        L_0x0026:
            monitor-exit(r5)
            return r3
        L_0x0028:
            if (r0 == 0) goto L_0x002d
            E1.c r6 = r0.f23288g     // Catch:{ all -> 0x0070 }
            goto L_0x002e
        L_0x002d:
            r6 = r3
        L_0x002e:
            if (r6 == 0) goto L_0x0032
            monitor-exit(r5)
            return r3
        L_0x0032:
            if (r0 == 0) goto L_0x003a
            int r6 = r0.f23289h     // Catch:{ all -> 0x0070 }
            if (r6 == 0) goto L_0x003a
            monitor-exit(r5)
            return r3
        L_0x003a:
            boolean r6 = r5.f23315o     // Catch:{ all -> 0x0070 }
            if (r6 != 0) goto L_0x007b
            boolean r6 = r5.f23316p     // Catch:{ all -> 0x0070 }
            if (r6 == 0) goto L_0x0043
            goto L_0x007b
        L_0x0043:
            I8.A r6 = r5.f23309h     // Catch:{ all -> 0x0070 }
            kotlin.jvm.internal.k.c(r6)     // Catch:{ all -> 0x0070 }
            java.lang.String r7 = f23300v     // Catch:{ all -> 0x0070 }
            r6.f0(r7)     // Catch:{ all -> 0x0070 }
            r7 = 32
            r6.S(r7)     // Catch:{ all -> 0x0070 }
            r6.f0(r8)     // Catch:{ all -> 0x0070 }
            r7 = 10
            r6.S(r7)     // Catch:{ all -> 0x0070 }
            r6.flush()     // Catch:{ all -> 0x0070 }
            boolean r6 = r5.f23311k     // Catch:{ all -> 0x0070 }
            if (r6 == 0) goto L_0x0063
            monitor-exit(r5)
            return r3
        L_0x0063:
            if (r0 != 0) goto L_0x0072
            s8.c r0 = new s8.c     // Catch:{ all -> 0x0070 }
            r0.<init>(r5, r8)     // Catch:{ all -> 0x0070 }
            java.util.LinkedHashMap r6 = r5.f23310i     // Catch:{ all -> 0x0070 }
            r6.put(r8, r0)     // Catch:{ all -> 0x0070 }
            goto L_0x0072
        L_0x0070:
            r6 = move-exception
            goto L_0x0084
        L_0x0072:
            E1.c r6 = new E1.c     // Catch:{ all -> 0x0070 }
            r6.<init>((s8.g) r5, (s8.c) r0)     // Catch:{ all -> 0x0070 }
            r0.f23288g = r6     // Catch:{ all -> 0x0070 }
            monitor-exit(r5)
            return r6
        L_0x007b:
            t8.b r6 = r5.f23318r     // Catch:{ all -> 0x0070 }
            s8.e r7 = r5.f23319s     // Catch:{ all -> 0x0070 }
            r6.d(r7, 0)     // Catch:{ all -> 0x0070 }
            monitor-exit(r5)
            return r3
        L_0x0084:
            monitor-exit(r5)     // Catch:{ all -> 0x0070 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.g.d(long, java.lang.String):E1.c");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0052, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized s8.d e(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.k.f(r4, r0)     // Catch:{ all -> 0x004f }
            r3.n()     // Catch:{ all -> 0x004f }
            r3.b()     // Catch:{ all -> 0x004f }
            p0(r4)     // Catch:{ all -> 0x004f }
            java.util.LinkedHashMap r0 = r3.f23310i     // Catch:{ all -> 0x004f }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x004f }
            s8.c r0 = (s8.c) r0     // Catch:{ all -> 0x004f }
            r1 = 0
            if (r0 != 0) goto L_0x001c
            monitor-exit(r3)
            return r1
        L_0x001c:
            s8.d r0 = r0.a()     // Catch:{ all -> 0x004f }
            if (r0 != 0) goto L_0x0024
            monitor-exit(r3)
            return r1
        L_0x0024:
            int r1 = r3.j     // Catch:{ all -> 0x004f }
            int r1 = r1 + 1
            r3.j = r1     // Catch:{ all -> 0x004f }
            I8.A r1 = r3.f23309h     // Catch:{ all -> 0x004f }
            kotlin.jvm.internal.k.c(r1)     // Catch:{ all -> 0x004f }
            java.lang.String r2 = x     // Catch:{ all -> 0x004f }
            r1.f0(r2)     // Catch:{ all -> 0x004f }
            r2 = 32
            r1.S(r2)     // Catch:{ all -> 0x004f }
            r1.f0(r4)     // Catch:{ all -> 0x004f }
            r4 = 10
            r1.S(r4)     // Catch:{ all -> 0x004f }
            boolean r4 = r3.p()     // Catch:{ all -> 0x004f }
            if (r4 == 0) goto L_0x0051
            t8.b r4 = r3.f23318r     // Catch:{ all -> 0x004f }
            s8.e r1 = r3.f23319s     // Catch:{ all -> 0x004f }
            r4.d(r1, 0)     // Catch:{ all -> 0x004f }
            goto L_0x0051
        L_0x004f:
            r4 = move-exception
            goto L_0x0053
        L_0x0051:
            monitor-exit(r3)
            return r0
        L_0x0053:
            monitor-exit(r3)     // Catch:{ all -> 0x004f }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.g.e(java.lang.String):s8.d");
    }

    public final synchronized void flush() {
        if (this.f23313m) {
            b();
            n0();
            A a3 = this.f23309h;
            kotlin.jvm.internal.k.c(a3);
            a3.flush();
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x0067 */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0083 A[SYNTHETIC, Splitter:B:40:0x0083] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void n() {
        /*
            r7 = this;
            java.lang.String r0 = "DiskLruCache "
            monitor-enter(r7)
            java.util.TimeZone r1 = r8.C1683e.f22887a     // Catch:{ all -> 0x002f }
            boolean r1 = r7.f23313m     // Catch:{ all -> 0x002f }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r7)
            return
        L_0x000b:
            s8.f r1 = r7.f23303b     // Catch:{ all -> 0x002f }
            I8.y r2 = r7.f23307f     // Catch:{ all -> 0x002f }
            boolean r1 = r1.d(r2)     // Catch:{ all -> 0x002f }
            if (r1 == 0) goto L_0x003b
            s8.f r1 = r7.f23303b     // Catch:{ all -> 0x002f }
            I8.y r2 = r7.f23305d     // Catch:{ all -> 0x002f }
            boolean r1 = r1.d(r2)     // Catch:{ all -> 0x002f }
            if (r1 == 0) goto L_0x0032
            s8.f r1 = r7.f23303b     // Catch:{ all -> 0x002f }
            I8.y r2 = r7.f23307f     // Catch:{ all -> 0x002f }
            r1.getClass()     // Catch:{ all -> 0x002f }
            java.lang.String r3 = "path"
            kotlin.jvm.internal.k.f(r2, r3)     // Catch:{ all -> 0x002f }
            r1.c(r2)     // Catch:{ all -> 0x002f }
            goto L_0x003b
        L_0x002f:
            r0 = move-exception
            goto L_0x00ce
        L_0x0032:
            s8.f r1 = r7.f23303b     // Catch:{ all -> 0x002f }
            I8.y r2 = r7.f23307f     // Catch:{ all -> 0x002f }
            I8.y r3 = r7.f23305d     // Catch:{ all -> 0x002f }
            r1.p(r2, r3)     // Catch:{ all -> 0x002f }
        L_0x003b:
            s8.f r1 = r7.f23303b     // Catch:{ all -> 0x002f }
            I8.y r2 = r7.f23307f     // Catch:{ all -> 0x002f }
            byte[] r3 = r8.C1681c.f22883a     // Catch:{ all -> 0x002f }
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.k.f(r1, r3)     // Catch:{ all -> 0x002f }
            java.lang.String r3 = "file"
            kotlin.jvm.internal.k.f(r2, r3)     // Catch:{ all -> 0x002f }
            I8.F r3 = r1.t(r2)     // Catch:{ all -> 0x002f }
            r4 = 0
            r5 = 1
            r1.c(r2)     // Catch:{ IOException -> 0x0067, all -> 0x005b }
            I8.c r3 = (I8.C0103c) r3     // Catch:{ all -> 0x0059 }
            r3.close()     // Catch:{ all -> 0x0059 }
        L_0x0059:
            r1 = 1
            goto L_0x0077
        L_0x005b:
            r6 = move-exception
            I8.c r3 = (I8.C0103c) r3     // Catch:{ all -> 0x0062 }
            r3.close()     // Catch:{ all -> 0x0062 }
            goto L_0x0071
        L_0x0062:
            r3 = move-exception
            android.support.v4.media.session.i.a(r6, r3)     // Catch:{ all -> 0x002f }
            goto L_0x0071
        L_0x0067:
            I8.c r3 = (I8.C0103c) r3     // Catch:{ all -> 0x006f }
            r3.close()     // Catch:{ all -> 0x006f }
            r3 = 0
        L_0x006d:
            r6 = r3
            goto L_0x0071
        L_0x006f:
            r3 = move-exception
            goto L_0x006d
        L_0x0071:
            if (r6 != 0) goto L_0x00cd
            r1.c(r2)     // Catch:{ all -> 0x002f }
            r1 = 0
        L_0x0077:
            r7.f23312l = r1     // Catch:{ all -> 0x002f }
            s8.f r1 = r7.f23303b     // Catch:{ all -> 0x002f }
            I8.y r2 = r7.f23305d     // Catch:{ all -> 0x002f }
            boolean r1 = r1.d(r2)     // Catch:{ all -> 0x002f }
            if (r1 == 0) goto L_0x00c6
            r7.u()     // Catch:{ IOException -> 0x008d }
            r7.t()     // Catch:{ IOException -> 0x008d }
            r7.f23313m = r5     // Catch:{ IOException -> 0x008d }
            monitor-exit(r7)
            return
        L_0x008d:
            r1 = move-exception
            A8.h r2 = A8.h.f160a     // Catch:{ all -> 0x002f }
            A8.h r2 = A8.h.f160a     // Catch:{ all -> 0x002f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x002f }
            r3.<init>(r0)     // Catch:{ all -> 0x002f }
            I8.y r0 = r7.f23302a     // Catch:{ all -> 0x002f }
            r3.append(r0)     // Catch:{ all -> 0x002f }
            java.lang.String r0 = " is corrupt: "
            r3.append(r0)     // Catch:{ all -> 0x002f }
            java.lang.String r0 = r1.getMessage()     // Catch:{ all -> 0x002f }
            r3.append(r0)     // Catch:{ all -> 0x002f }
            java.lang.String r0 = ", removing"
            r3.append(r0)     // Catch:{ all -> 0x002f }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x002f }
            r3 = 5
            r2.j(r3, r0, r1)     // Catch:{ all -> 0x002f }
            r7.close()     // Catch:{ all -> 0x00c2 }
            s8.f r0 = r7.f23303b     // Catch:{ all -> 0x00c2 }
            I8.y r1 = r7.f23302a     // Catch:{ all -> 0x00c2 }
            r8.C1681c.c(r0, r1)     // Catch:{ all -> 0x00c2 }
            r7.f23314n = r4     // Catch:{ all -> 0x002f }
            goto L_0x00c6
        L_0x00c2:
            r0 = move-exception
            r7.f23314n = r4     // Catch:{ all -> 0x002f }
            throw r0     // Catch:{ all -> 0x002f }
        L_0x00c6:
            r7.x()     // Catch:{ all -> 0x002f }
            r7.f23313m = r5     // Catch:{ all -> 0x002f }
            monitor-exit(r7)
            return
        L_0x00cd:
            throw r6     // Catch:{ all -> 0x002f }
        L_0x00ce:
            monitor-exit(r7)     // Catch:{ all -> 0x002f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.g.n():void");
    }

    public final void n0() {
        while (this.f23308g > this.f23304c) {
            for (Object next : this.f23310i.values()) {
                kotlin.jvm.internal.k.e(next, "next(...)");
                c cVar = (c) next;
                if (!cVar.f23287f) {
                    y(cVar);
                }
            }
            return;
        }
        this.f23315o = false;
    }

    public final boolean p() {
        int i6 = this.j;
        if (i6 < 2000 || i6 < this.f23310i.size()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [I8.I, java.lang.Object] */
    public final A r() {
        f fVar = this.f23303b;
        fVar.getClass();
        y yVar = this.f23305d;
        kotlin.jvm.internal.k.f(yVar, "file");
        fVar.getClass();
        kotlin.jvm.internal.k.f(yVar, "file");
        fVar.f23297b.getClass();
        kotlin.jvm.internal.k.f(yVar, "file");
        return d.a(new h(new C0103c((OutputStream) new FileOutputStream(yVar.f(), true), (I) new Object()), new G6.c(this, 12)));
    }

    public final void t() {
        y yVar = this.f23306e;
        f fVar = this.f23303b;
        C1681c.d(fVar, yVar);
        Iterator it = this.f23310i.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.k.e(next, "next(...)");
            c cVar = (c) next;
            int i6 = 0;
            if (cVar.f23288g == null) {
                while (i6 < 2) {
                    this.f23308g += cVar.f23283b[i6];
                    i6++;
                }
            } else {
                cVar.f23288g = null;
                while (i6 < 2) {
                    C1681c.d(fVar, (y) cVar.f23284c.get(i6));
                    C1681c.d(fVar, (y) cVar.f23285d.get(i6));
                    i6++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:17|18|(1:20)(3:21|(1:23)|24)|25|26|27) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r11.j = r0 - r11.f23310i.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0071, code lost:
        if (r2.b() == false) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0073, code lost:
        x();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0077, code lost:
        r0 = r11.f23309h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0079, code lost:
        if (r0 != null) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007b, code lost:
        r8.C1681c.b(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007e, code lost:
        r11.f23309h = r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0087, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0089, code lost:
        r0 = th;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0064 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:17:0x0064=Splitter:B:17:0x0064, B:29:0x008b=Splitter:B:29:0x008b} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u() {
        /*
            r11 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            s8.f r2 = r11.f23303b
            I8.y r3 = r11.f23305d
            I8.G r2 = r2.u(r3)
            I8.B r2 = com.bumptech.glide.d.b(r2)
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r5 = r2.y(r3)     // Catch:{ all -> 0x0062 }
            java.lang.String r6 = r2.y(r3)     // Catch:{ all -> 0x0062 }
            java.lang.String r7 = r2.y(r3)     // Catch:{ all -> 0x0062 }
            java.lang.String r8 = r2.y(r3)     // Catch:{ all -> 0x0062 }
            java.lang.String r9 = r2.y(r3)     // Catch:{ all -> 0x0062 }
            java.lang.String r10 = "libcore.io.DiskLruCache"
            boolean r10 = r10.equals(r5)     // Catch:{ all -> 0x0062 }
            if (r10 == 0) goto L_0x008b
            java.lang.String r10 = "1"
            boolean r10 = r10.equals(r6)     // Catch:{ all -> 0x0062 }
            if (r10 == 0) goto L_0x008b
            r10 = 201105(0x31191, float:2.81808E-40)
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch:{ all -> 0x0062 }
            boolean r7 = kotlin.jvm.internal.k.a(r10, r7)     // Catch:{ all -> 0x0062 }
            if (r7 == 0) goto L_0x008b
            r7 = 2
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ all -> 0x0062 }
            boolean r7 = kotlin.jvm.internal.k.a(r7, r8)     // Catch:{ all -> 0x0062 }
            if (r7 == 0) goto L_0x008b
            int r7 = r9.length()     // Catch:{ all -> 0x0062 }
            if (r7 > 0) goto L_0x008b
            r0 = 0
        L_0x0058:
            java.lang.String r1 = r2.y(r3)     // Catch:{ EOFException -> 0x0064 }
            r11.w(r1)     // Catch:{ EOFException -> 0x0064 }
            int r0 = r0 + 1
            goto L_0x0058
        L_0x0062:
            r0 = move-exception
            goto L_0x00b4
        L_0x0064:
            java.util.LinkedHashMap r1 = r11.f23310i     // Catch:{ all -> 0x0062 }
            int r1 = r1.size()     // Catch:{ all -> 0x0062 }
            int r0 = r0 - r1
            r11.j = r0     // Catch:{ all -> 0x0062 }
            boolean r0 = r2.b()     // Catch:{ all -> 0x0062 }
            if (r0 != 0) goto L_0x0077
            r11.x()     // Catch:{ all -> 0x0062 }
            goto L_0x0084
        L_0x0077:
            I8.A r0 = r11.f23309h     // Catch:{ all -> 0x0062 }
            if (r0 == 0) goto L_0x007e
            r8.C1681c.b(r0)     // Catch:{ all -> 0x0062 }
        L_0x007e:
            I8.A r0 = r11.r()     // Catch:{ all -> 0x0062 }
            r11.f23309h = r0     // Catch:{ all -> 0x0062 }
        L_0x0084:
            r2.close()     // Catch:{ all -> 0x0089 }
            r0 = 0
            goto L_0x00bc
        L_0x0089:
            r0 = move-exception
            goto L_0x00bc
        L_0x008b:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ all -> 0x0062 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0062 }
            r4.<init>(r1)     // Catch:{ all -> 0x0062 }
            r4.append(r5)     // Catch:{ all -> 0x0062 }
            r4.append(r0)     // Catch:{ all -> 0x0062 }
            r4.append(r6)     // Catch:{ all -> 0x0062 }
            r4.append(r0)     // Catch:{ all -> 0x0062 }
            r4.append(r8)     // Catch:{ all -> 0x0062 }
            r4.append(r0)     // Catch:{ all -> 0x0062 }
            r4.append(r9)     // Catch:{ all -> 0x0062 }
            r0 = 93
            r4.append(r0)     // Catch:{ all -> 0x0062 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0062 }
            r3.<init>(r0)     // Catch:{ all -> 0x0062 }
            throw r3     // Catch:{ all -> 0x0062 }
        L_0x00b4:
            r2.close()     // Catch:{ all -> 0x00b8 }
            goto L_0x00bc
        L_0x00b8:
            r1 = move-exception
            android.support.v4.media.session.i.a(r0, r1)
        L_0x00bc:
            if (r0 != 0) goto L_0x00bf
            return
        L_0x00bf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.g.u():void");
    }

    public final void w(String str) {
        String str2;
        int K9 = l.K(str, ' ', 0, 6);
        if (K9 != -1) {
            int i6 = K9 + 1;
            int K10 = l.K(str, ' ', i6, 4);
            LinkedHashMap linkedHashMap = this.f23310i;
            if (K10 == -1) {
                str2 = str.substring(i6);
                kotlin.jvm.internal.k.e(str2, "substring(...)");
                String str3 = f23301w;
                if (K9 == str3.length() && s.A(str, str3, false)) {
                    linkedHashMap.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i6, K10);
                kotlin.jvm.internal.k.e(str2, "substring(...)");
            }
            c cVar = (c) linkedHashMap.get(str2);
            if (cVar == null) {
                cVar = new c(this, str2);
                linkedHashMap.put(str2, cVar);
            }
            if (K10 != -1) {
                String str4 = f23299u;
                if (K9 == str4.length() && s.A(str, str4, false)) {
                    String substring = str.substring(K10 + 1);
                    kotlin.jvm.internal.k.e(substring, "substring(...)");
                    List Y8 = l.Y(substring, new char[]{' '});
                    cVar.f23286e = true;
                    cVar.f23288g = null;
                    int size = Y8.size();
                    cVar.j.getClass();
                    if (size == 2) {
                        try {
                            int size2 = Y8.size();
                            for (int i9 = 0; i9 < size2; i9++) {
                                cVar.f23283b[i9] = Long.parseLong((String) Y8.get(i9));
                            }
                            return;
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Y8);
                        }
                    } else {
                        throw new IOException("unexpected journal line: " + Y8);
                    }
                }
            }
            if (K10 == -1) {
                String str5 = f23300v;
                if (K9 == str5.length() && s.A(str, str5, false)) {
                    cVar.f23288g = new E1.c(this, cVar);
                    return;
                }
            }
            if (K10 == -1) {
                String str6 = x;
                if (K9 == str6.length() && s.A(str, str6, false)) {
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(str));
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a8 A[Catch:{ all -> 0x0072, all -> 0x00a1, all -> 0x0009 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00e8 A[SYNTHETIC, Splitter:B:43:0x00e8] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void x() {
        /*
            r10 = this;
            monitor-enter(r10)
            I8.A r0 = r10.f23309h     // Catch:{ all -> 0x0009 }
            if (r0 == 0) goto L_0x000c
            r0.close()     // Catch:{ all -> 0x0009 }
            goto L_0x000c
        L_0x0009:
            r0 = move-exception
            goto L_0x00e9
        L_0x000c:
            s8.f r0 = r10.f23303b     // Catch:{ all -> 0x0009 }
            I8.y r1 = r10.f23306e     // Catch:{ all -> 0x0009 }
            I8.F r0 = r0.t(r1)     // Catch:{ all -> 0x0009 }
            I8.A r0 = com.bumptech.glide.d.a(r0)     // Catch:{ all -> 0x0009 }
            r1 = 0
            java.lang.String r2 = "libcore.io.DiskLruCache"
            r0.f0(r2)     // Catch:{ all -> 0x0072 }
            r2 = 10
            r0.S(r2)     // Catch:{ all -> 0x0072 }
            java.lang.String r3 = "1"
            r0.f0(r3)     // Catch:{ all -> 0x0072 }
            r0.S(r2)     // Catch:{ all -> 0x0072 }
            r3 = 201105(0x31191, float:2.81808E-40)
            long r3 = (long) r3     // Catch:{ all -> 0x0072 }
            r0.h0(r3)     // Catch:{ all -> 0x0072 }
            r0.S(r2)     // Catch:{ all -> 0x0072 }
            r3 = 2
            long r3 = (long) r3     // Catch:{ all -> 0x0072 }
            r0.h0(r3)     // Catch:{ all -> 0x0072 }
            r0.S(r2)     // Catch:{ all -> 0x0072 }
            r0.S(r2)     // Catch:{ all -> 0x0072 }
            java.util.LinkedHashMap r3 = r10.f23310i     // Catch:{ all -> 0x0072 }
            java.util.Collection r3 = r3.values()     // Catch:{ all -> 0x0072 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0072 }
        L_0x004a:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x0072 }
            if (r4 == 0) goto L_0x0096
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x0072 }
            java.lang.String r5 = "next(...)"
            kotlin.jvm.internal.k.e(r4, r5)     // Catch:{ all -> 0x0072 }
            s8.c r4 = (s8.c) r4     // Catch:{ all -> 0x0072 }
            E1.c r5 = r4.f23288g     // Catch:{ all -> 0x0072 }
            r6 = 32
            if (r5 == 0) goto L_0x0074
            java.lang.String r5 = f23300v     // Catch:{ all -> 0x0072 }
            r0.f0(r5)     // Catch:{ all -> 0x0072 }
            r0.S(r6)     // Catch:{ all -> 0x0072 }
            java.lang.String r4 = r4.f23282a     // Catch:{ all -> 0x0072 }
            r0.f0(r4)     // Catch:{ all -> 0x0072 }
            r0.S(r2)     // Catch:{ all -> 0x0072 }
            goto L_0x004a
        L_0x0072:
            r2 = move-exception
            goto L_0x009d
        L_0x0074:
            java.lang.String r5 = f23299u     // Catch:{ all -> 0x0072 }
            r0.f0(r5)     // Catch:{ all -> 0x0072 }
            r0.S(r6)     // Catch:{ all -> 0x0072 }
            java.lang.String r5 = r4.f23282a     // Catch:{ all -> 0x0072 }
            r0.f0(r5)     // Catch:{ all -> 0x0072 }
            long[] r4 = r4.f23283b     // Catch:{ all -> 0x0072 }
            int r5 = r4.length     // Catch:{ all -> 0x0072 }
            r7 = 0
        L_0x0085:
            if (r7 >= r5) goto L_0x0092
            r8 = r4[r7]     // Catch:{ all -> 0x0072 }
            r0.S(r6)     // Catch:{ all -> 0x0072 }
            r0.h0(r8)     // Catch:{ all -> 0x0072 }
            int r7 = r7 + 1
            goto L_0x0085
        L_0x0092:
            r0.S(r2)     // Catch:{ all -> 0x0072 }
            goto L_0x004a
        L_0x0096:
            r0.close()     // Catch:{ all -> 0x009b }
            r0 = 0
            goto L_0x00a6
        L_0x009b:
            r0 = move-exception
            goto L_0x00a6
        L_0x009d:
            r0.close()     // Catch:{ all -> 0x00a1 }
            goto L_0x00a5
        L_0x00a1:
            r0 = move-exception
            android.support.v4.media.session.i.a(r2, r0)     // Catch:{ all -> 0x0009 }
        L_0x00a5:
            r0 = r2
        L_0x00a6:
            if (r0 != 0) goto L_0x00e8
            s8.f r0 = r10.f23303b     // Catch:{ all -> 0x0009 }
            I8.y r2 = r10.f23305d     // Catch:{ all -> 0x0009 }
            boolean r0 = r0.d(r2)     // Catch:{ all -> 0x0009 }
            if (r0 == 0) goto L_0x00cc
            s8.f r0 = r10.f23303b     // Catch:{ all -> 0x0009 }
            I8.y r2 = r10.f23305d     // Catch:{ all -> 0x0009 }
            I8.y r3 = r10.f23307f     // Catch:{ all -> 0x0009 }
            r0.p(r2, r3)     // Catch:{ all -> 0x0009 }
            s8.f r0 = r10.f23303b     // Catch:{ all -> 0x0009 }
            I8.y r2 = r10.f23306e     // Catch:{ all -> 0x0009 }
            I8.y r3 = r10.f23305d     // Catch:{ all -> 0x0009 }
            r0.p(r2, r3)     // Catch:{ all -> 0x0009 }
            s8.f r0 = r10.f23303b     // Catch:{ all -> 0x0009 }
            I8.y r2 = r10.f23307f     // Catch:{ all -> 0x0009 }
            r8.C1681c.d(r0, r2)     // Catch:{ all -> 0x0009 }
            goto L_0x00d5
        L_0x00cc:
            s8.f r0 = r10.f23303b     // Catch:{ all -> 0x0009 }
            I8.y r2 = r10.f23306e     // Catch:{ all -> 0x0009 }
            I8.y r3 = r10.f23305d     // Catch:{ all -> 0x0009 }
            r0.p(r2, r3)     // Catch:{ all -> 0x0009 }
        L_0x00d5:
            I8.A r0 = r10.f23309h     // Catch:{ all -> 0x0009 }
            if (r0 == 0) goto L_0x00dc
            r8.C1681c.b(r0)     // Catch:{ all -> 0x0009 }
        L_0x00dc:
            I8.A r0 = r10.r()     // Catch:{ all -> 0x0009 }
            r10.f23309h = r0     // Catch:{ all -> 0x0009 }
            r10.f23311k = r1     // Catch:{ all -> 0x0009 }
            r10.f23316p = r1     // Catch:{ all -> 0x0009 }
            monitor-exit(r10)
            return
        L_0x00e8:
            throw r0     // Catch:{ all -> 0x0009 }
        L_0x00e9:
            monitor-exit(r10)     // Catch:{ all -> 0x0009 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.g.x():void");
    }

    public final void y(c cVar) {
        A a3;
        kotlin.jvm.internal.k.f(cVar, "entry");
        boolean z9 = this.f23312l;
        String str = cVar.f23282a;
        if (!z9) {
            if (cVar.f23289h > 0 && (a3 = this.f23309h) != null) {
                a3.f0(f23300v);
                a3.S(32);
                a3.f0(str);
                a3.S(10);
                a3.flush();
            }
            if (cVar.f23289h > 0 || cVar.f23288g != null) {
                cVar.f23287f = true;
                return;
            }
        }
        E1.c cVar2 = cVar.f23288g;
        if (cVar2 != null) {
            cVar2.f();
        }
        for (int i6 = 0; i6 < 2; i6++) {
            C1681c.d(this.f23303b, (y) cVar.f23284c.get(i6));
            long j5 = this.f23308g;
            long[] jArr = cVar.f23283b;
            this.f23308g = j5 - jArr[i6];
            jArr[i6] = 0;
        }
        this.j++;
        A a7 = this.f23309h;
        if (a7 != null) {
            a7.f0(f23301w);
            a7.S(32);
            a7.f0(str);
            a7.S(10);
        }
        this.f23310i.remove(str);
        if (p()) {
            this.f23318r.d(this.f23319s, 0);
        }
    }
}
