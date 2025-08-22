package x8;

import I8.C0109i;
import I8.F;
import I8.I;
import java.util.TimeZone;
import kotlin.jvm.internal.k;
import r8.C1683e;

public final class v implements F {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f24304a;

    /* renamed from: b  reason: collision with root package name */
    public final C0109i f24305b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public boolean f24306c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ y f24307d;

    /* JADX WARNING: type inference failed for: r1v1, types: [I8.i, java.lang.Object] */
    public v(y yVar, boolean z9) {
        this.f24307d = yVar;
        this.f24304a = z9;
    }

    public final I G() {
        return this.f24307d.f24324k;
    }

    public final void U(C0109i iVar, long j) {
        k.f(iVar, "source");
        TimeZone timeZone = C1683e.f22887a;
        C0109i iVar2 = this.f24305b;
        iVar2.U(iVar, j);
        while (iVar2.f2893b >= 16384) {
            a(false);
        }
    }

    /* JADX INFO: finally extract failed */
    public final void a(boolean z9) {
        long min;
        boolean z10;
        y yVar = this.f24307d;
        synchronized (yVar) {
            yVar.f24324k.h();
            while (yVar.f24318d >= yVar.f24319e && !this.f24304a && !this.f24306c && yVar.f() == null) {
                try {
                    yVar.k();
                } catch (Throwable th) {
                    yVar.f24324k.k();
                    throw th;
                }
            }
            yVar.f24324k.k();
            yVar.b();
            min = Math.min(yVar.f24319e - yVar.f24318d, this.f24305b.f2893b);
            yVar.f24318d += min;
            if (!z9 || min != this.f24305b.f2893b) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        this.f24307d.f24324k.h();
        try {
            y yVar2 = this.f24307d;
            yVar2.f24316b.r(yVar2.f24315a, z10, this.f24305b, min);
        } finally {
            this.f24307d.f24324k.k();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0016, code lost:
        r0 = r13.f24307d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001c, code lost:
        if (r0.f24323i.f24304a != false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0026, code lost:
        if (r13.f24305b.f2893b <= 0) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002e, code lost:
        if (r13.f24305b.f2893b <= 0) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0030, code lost:
        a(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0034, code lost:
        if (r1 == false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0036, code lost:
        r0.f24316b.r(r0.f24315a, true, (I8.C0109i) null, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0041, code lost:
        r0 = r13.f24307d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0043, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r13.f24306c = true;
        r0.notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0049, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004a, code lost:
        r13.f24307d.f24316b.flush();
        r13.f24307d.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0056, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void close() {
        /*
            r13 = this;
            x8.y r0 = r13.f24307d
            java.util.TimeZone r1 = r8.C1683e.f22887a
            monitor-enter(r0)
            boolean r1 = r13.f24306c     // Catch:{ all -> 0x005a }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)
            return
        L_0x000b:
            x8.b r1 = r0.f()     // Catch:{ all -> 0x005a }
            r2 = 1
            if (r1 != 0) goto L_0x0014
            r1 = 1
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            monitor-exit(r0)
            x8.y r0 = r13.f24307d
            x8.v r3 = r0.f24323i
            boolean r3 = r3.f24304a
            if (r3 != 0) goto L_0x0041
            I8.i r3 = r13.f24305b
            long r3 = r3.f2893b
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L_0x0034
        L_0x0028:
            I8.i r0 = r13.f24305b
            long r0 = r0.f2893b
            int r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x0041
            r13.a(r2)
            goto L_0x0028
        L_0x0034:
            if (r1 == 0) goto L_0x0041
            x8.q r7 = r0.f24316b
            int r8 = r0.f24315a
            r11 = 0
            r9 = 1
            r10 = 0
            r7.r(r8, r9, r10, r11)
        L_0x0041:
            x8.y r0 = r13.f24307d
            monitor-enter(r0)
            r13.f24306c = r2     // Catch:{ all -> 0x0057 }
            r0.notifyAll()     // Catch:{ all -> 0x0057 }
            monitor-exit(r0)
            x8.y r0 = r13.f24307d
            x8.q r0 = r0.f24316b
            r0.flush()
            x8.y r0 = r13.f24307d
            r0.a()
            return
        L_0x0057:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L_0x005a:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.v.close():void");
    }

    public final void flush() {
        y yVar = this.f24307d;
        TimeZone timeZone = C1683e.f22887a;
        synchronized (yVar) {
            yVar.b();
        }
        while (this.f24305b.f2893b > 0) {
            a(false);
            this.f24307d.f24316b.flush();
        }
    }
}
