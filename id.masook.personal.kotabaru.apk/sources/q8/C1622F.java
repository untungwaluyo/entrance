package q8;

import java.io.File;

/* renamed from: q8.F  reason: case insensitive filesystem */
public final class C1622F extends C1625I {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1659y f22456b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ File f22457c;

    public C1622F(C1659y yVar, File file) {
        this.f22456b = yVar;
        this.f22457c = file;
    }

    public final long a() {
        return this.f22457c.length();
    }

    public final C1659y b() {
        return this.f22456b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001e, code lost:
        w.C1807a.d(r0, r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(I8.C0110j r4) {
        /*
            r3 = this;
            java.lang.String r0 = "<this>"
            java.io.File r1 = r3.f22457c
            kotlin.jvm.internal.k.f(r1, r0)
            I8.d r0 = new I8.d
            java.io.FileInputStream r2 = new java.io.FileInputStream
            r2.<init>(r1)
            I8.H r1 = I8.I.f2865d
            r0.<init>((java.io.InputStream) r2, (I8.I) r1)
            r4.O(r0)     // Catch:{ all -> 0x001b }
            r4 = 0
            w.C1807a.d(r0, r4)
            return
        L_0x001b:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x001d }
        L_0x001d:
            r1 = move-exception
            w.C1807a.d(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.C1622F.d(I8.j):void");
    }
}
