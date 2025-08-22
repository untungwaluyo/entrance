package S;

import H0.w0;
import J1.C0112b;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final w0 f5247a = new w0(16);

    /* renamed from: b  reason: collision with root package name */
    public static final ThreadPoolExecutor f5248b;

    /* renamed from: c  reason: collision with root package name */
    public static final Object f5249c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final u.i f5250d = new u.i(0);

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, (long) 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new C0112b(1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f5248b = threadPoolExecutor;
    }

    public static String a(int i6, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < list.size(); i9++) {
            sb.append(((e) list.get(i9)).f5237e);
            sb.append("-");
            sb.append(i6);
            if (i9 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0080, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0084, code lost:
        throw r8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0056 A[Catch:{ all -> 0x00b6, all -> 0x0080, all -> 0x001d }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x005f A[SYNTHETIC, Splitter:B:37:0x005f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static S.h b(java.lang.String r8, android.content.Context r9, java.util.List r10, int r11) {
        /*
            r0 = 1
            java.lang.String r1 = "getFontSync"
            java.lang.String r1 = B8.g.y(r1)
            android.os.Trace.beginSection(r1)
            H0.w0 r1 = f5247a
            java.lang.Object r2 = r1.g(r8)     // Catch:{ all -> 0x001d }
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2     // Catch:{ all -> 0x001d }
            if (r2 == 0) goto L_0x0020
            S.h r8 = new S.h     // Catch:{ all -> 0x001d }
            r8.<init>((android.graphics.Typeface) r2)     // Catch:{ all -> 0x001d }
            android.os.Trace.endSection()
            return r8
        L_0x001d:
            r8 = move-exception
            goto L_0x00c5
        L_0x0020:
            B1.j r10 = S.d.a(r9, r10)     // Catch:{ NameNotFoundException -> 0x00bb }
            int r2 = r10.f359a     // Catch:{ all -> 0x001d }
            r3 = 0
            java.lang.Object r10 = r10.f360b
            java.util.List r10 = (java.util.List) r10
            r4 = -3
            if (r2 == 0) goto L_0x0034
            if (r2 == r0) goto L_0x0032
        L_0x0030:
            r2 = -3
            goto L_0x0054
        L_0x0032:
            r2 = -2
            goto L_0x0054
        L_0x0034:
            java.lang.Object r2 = r10.get(r3)     // Catch:{ all -> 0x001d }
            S.j[] r2 = (S.j[]) r2     // Catch:{ all -> 0x001d }
            if (r2 == 0) goto L_0x0053
            int r5 = r2.length     // Catch:{ all -> 0x001d }
            if (r5 != 0) goto L_0x0040
            goto L_0x0053
        L_0x0040:
            int r5 = r2.length     // Catch:{ all -> 0x001d }
            r6 = 0
        L_0x0042:
            if (r6 >= r5) goto L_0x0051
            r7 = r2[r6]     // Catch:{ all -> 0x001d }
            int r7 = r7.f5255e     // Catch:{ all -> 0x001d }
            if (r7 == 0) goto L_0x004f
            if (r7 >= 0) goto L_0x004d
            goto L_0x0030
        L_0x004d:
            r2 = r7
            goto L_0x0054
        L_0x004f:
            int r6 = r6 + r0
            goto L_0x0042
        L_0x0051:
            r2 = 0
            goto L_0x0054
        L_0x0053:
            r2 = 1
        L_0x0054:
            if (r2 == 0) goto L_0x005f
            S.h r8 = new S.h     // Catch:{ all -> 0x001d }
            r8.<init>((int) r2)     // Catch:{ all -> 0x001d }
            android.os.Trace.endSection()
            return r8
        L_0x005f:
            int r2 = r10.size()     // Catch:{ all -> 0x001d }
            if (r2 <= r0) goto L_0x0085
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x001d }
            r2 = 29
            if (r0 < r2) goto L_0x0085
            a.a r0 = M.f.f3884a     // Catch:{ all -> 0x001d }
            java.lang.String r0 = "TypefaceCompat.createFromFontInfoWithFallback"
            java.lang.String r0 = B8.g.y(r0)     // Catch:{ all -> 0x001d }
            android.os.Trace.beginSection(r0)     // Catch:{ all -> 0x001d }
            a.a r0 = M.f.f3884a     // Catch:{ all -> 0x0080 }
            android.graphics.Typeface r9 = r0.l(r9, r10, r11)     // Catch:{ all -> 0x0080 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x001d }
            goto L_0x009f
        L_0x0080:
            r8 = move-exception
            android.os.Trace.endSection()     // Catch:{ all -> 0x001d }
            throw r8     // Catch:{ all -> 0x001d }
        L_0x0085:
            java.lang.Object r10 = r10.get(r3)     // Catch:{ all -> 0x001d }
            S.j[] r10 = (S.j[]) r10     // Catch:{ all -> 0x001d }
            a.a r0 = M.f.f3884a     // Catch:{ all -> 0x001d }
            java.lang.String r0 = "TypefaceCompat.createFromFontInfo"
            java.lang.String r0 = B8.g.y(r0)     // Catch:{ all -> 0x001d }
            android.os.Trace.beginSection(r0)     // Catch:{ all -> 0x001d }
            a.a r0 = M.f.f3884a     // Catch:{ all -> 0x00b6 }
            android.graphics.Typeface r9 = r0.k(r9, r10, r11)     // Catch:{ all -> 0x00b6 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x001d }
        L_0x009f:
            if (r9 == 0) goto L_0x00ad
            r1.k(r8, r9)     // Catch:{ all -> 0x001d }
            S.h r8 = new S.h     // Catch:{ all -> 0x001d }
            r8.<init>((android.graphics.Typeface) r9)     // Catch:{ all -> 0x001d }
            android.os.Trace.endSection()
            return r8
        L_0x00ad:
            S.h r8 = new S.h     // Catch:{ all -> 0x001d }
            r8.<init>((int) r4)     // Catch:{ all -> 0x001d }
            android.os.Trace.endSection()
            return r8
        L_0x00b6:
            r8 = move-exception
            android.os.Trace.endSection()     // Catch:{ all -> 0x001d }
            throw r8     // Catch:{ all -> 0x001d }
        L_0x00bb:
            S.h r8 = new S.h     // Catch:{ all -> 0x001d }
            r9 = -1
            r8.<init>((int) r9)     // Catch:{ all -> 0x001d }
            android.os.Trace.endSection()
            return r8
        L_0x00c5:
            android.os.Trace.endSection()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: S.i.b(java.lang.String, android.content.Context, java.util.List, int):S.h");
    }
}
