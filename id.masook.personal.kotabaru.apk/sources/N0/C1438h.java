package n0;

import H2.i;
import android.os.Handler;
import android.os.Looper;
import b3.C0334A;
import c1.K;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import u.f;

/* renamed from: n0.h  reason: case insensitive filesystem */
public final class C1438h {
    public static final Object j = new Object();

    /* renamed from: k  reason: collision with root package name */
    public static volatile C1438h f20740k;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantReadWriteLock f20741a;

    /* renamed from: b  reason: collision with root package name */
    public final f f20742b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f20743c = 3;

    /* renamed from: d  reason: collision with root package name */
    public final Handler f20744d;

    /* renamed from: e  reason: collision with root package name */
    public final i f20745e;

    /* renamed from: f  reason: collision with root package name */
    public final C1437g f20746f;

    /* renamed from: g  reason: collision with root package name */
    public final C0334A f20747g;

    /* renamed from: h  reason: collision with root package name */
    public final int f20748h;

    /* renamed from: i  reason: collision with root package name */
    public final C1434d f20749i;

    public C1438h(o oVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f20741a = reentrantReadWriteLock;
        C1437g gVar = (C1437g) oVar.f1571b;
        this.f20746f = gVar;
        int i6 = oVar.f1570a;
        this.f20748h = i6;
        this.f20749i = (C1434d) oVar.f1572c;
        this.f20744d = new Handler(Looper.getMainLooper());
        this.f20742b = new f(0);
        this.f20747g = new C0334A(25);
        i iVar = new i(this);
        this.f20745e = iVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i6 == 0) {
            try {
                this.f20743c = 0;
            } catch (Throwable th) {
                this.f20741a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                gVar.a(new C1435e(iVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static C1438h a() {
        C1438h hVar;
        boolean z9;
        synchronized (j) {
            try {
                hVar = f20740k;
                if (hVar != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public final int b() {
        this.f20741a.readLock().lock();
        try {
            return this.f20743c;
        } finally {
            this.f20741a.readLock().unlock();
        }
    }

    public final void c() {
        boolean z9;
        if (this.f20748h == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        } else if (b() != 1) {
            this.f20741a.writeLock().lock();
            try {
                if (this.f20743c != 0) {
                    this.f20743c = 0;
                    this.f20741a.writeLock().unlock();
                    i iVar = this.f20745e;
                    C1438h hVar = (C1438h) iVar.f1923c;
                    try {
                        hVar.f20746f.a(new C1435e(iVar));
                    } catch (Throwable th) {
                        hVar.d(th);
                    }
                }
            } finally {
                this.f20741a.writeLock().unlock();
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f20741a.writeLock().lock();
        try {
            this.f20743c = 2;
            arrayList.addAll(this.f20742b);
            this.f20742b.clear();
            this.f20741a.writeLock().unlock();
            this.f20744d.post(new A3.f((List) arrayList, this.f20743c, th));
        } catch (Throwable th2) {
            this.f20741a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [n0.v, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x009e A[Catch:{ all -> 0x0081 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c0 A[Catch:{ all -> 0x0081 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.CharSequence e(java.lang.CharSequence r11, int r12, int r13) {
        /*
            r10 = this;
            int r0 = r10.b()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L_0x000a
            r0 = 1
            goto L_0x000b
        L_0x000a:
            r0 = 0
        L_0x000b:
            if (r0 == 0) goto L_0x0111
            if (r12 < 0) goto L_0x0109
            if (r13 < 0) goto L_0x0101
            if (r12 > r13) goto L_0x0015
            r0 = 1
            goto L_0x0016
        L_0x0015:
            r0 = 0
        L_0x0016:
            java.lang.String r3 = "start should be <= than end"
            c1.K.b(r3, r0)
            r0 = 0
            if (r11 != 0) goto L_0x001f
            return r0
        L_0x001f:
            int r3 = r11.length()
            if (r12 > r3) goto L_0x0027
            r3 = 1
            goto L_0x0028
        L_0x0027:
            r3 = 0
        L_0x0028:
            java.lang.String r4 = "start should be < than charSequence length"
            c1.K.b(r4, r3)
            int r3 = r11.length()
            if (r13 > r3) goto L_0x0034
            goto L_0x0035
        L_0x0034:
            r2 = 0
        L_0x0035:
            java.lang.String r3 = "end should be < than charSequence length"
            c1.K.b(r3, r2)
            int r2 = r11.length()
            if (r2 == 0) goto L_0x0100
            if (r12 != r13) goto L_0x0044
            goto L_0x0100
        L_0x0044:
            H2.i r2 = r10.f20745e
            java.lang.Object r2 = r2.f1921a
            r3 = r2
            g6.V r3 = (g6.V) r3
            r3.getClass()
            boolean r2 = r11 instanceof n0.r
            if (r2 == 0) goto L_0x0058
            r4 = r11
            n0.r r4 = (n0.r) r4
            r4.a()
        L_0x0058:
            java.lang.Class<n0.t> r4 = n0.t.class
            if (r2 != 0) goto L_0x0084
            boolean r5 = r11 instanceof android.text.Spannable     // Catch:{ all -> 0x0081 }
            if (r5 == 0) goto L_0x0061
            goto L_0x0084
        L_0x0061:
            boolean r5 = r11 instanceof android.text.Spanned     // Catch:{ all -> 0x0081 }
            if (r5 == 0) goto L_0x008c
            r5 = r11
            android.text.Spanned r5 = (android.text.Spanned) r5     // Catch:{ all -> 0x0081 }
            int r6 = r12 + -1
            int r7 = r13 + 1
            int r5 = r5.nextSpanTransition(r6, r7, r4)     // Catch:{ all -> 0x0081 }
            if (r5 > r13) goto L_0x008c
            n0.v r0 = new n0.v     // Catch:{ all -> 0x0081 }
            r0.<init>()     // Catch:{ all -> 0x0081 }
            r0.f20784a = r1     // Catch:{ all -> 0x0081 }
            android.text.SpannableString r5 = new android.text.SpannableString     // Catch:{ all -> 0x0081 }
            r5.<init>(r11)     // Catch:{ all -> 0x0081 }
            r0.f20785b = r5     // Catch:{ all -> 0x0081 }
            goto L_0x008c
        L_0x0081:
            r12 = move-exception
            goto L_0x00f8
        L_0x0084:
            n0.v r0 = new n0.v     // Catch:{ all -> 0x0081 }
            r5 = r11
            android.text.Spannable r5 = (android.text.Spannable) r5     // Catch:{ all -> 0x0081 }
            r0.<init>(r5)     // Catch:{ all -> 0x0081 }
        L_0x008c:
            if (r0 == 0) goto L_0x00bc
            android.text.Spannable r5 = r0.f20785b     // Catch:{ all -> 0x0081 }
            java.lang.Object[] r4 = r5.getSpans(r12, r13, r4)     // Catch:{ all -> 0x0081 }
            n0.t[] r4 = (n0.t[]) r4     // Catch:{ all -> 0x0081 }
            if (r4 == 0) goto L_0x00bc
            int r5 = r4.length     // Catch:{ all -> 0x0081 }
            if (r5 <= 0) goto L_0x00bc
            int r5 = r4.length     // Catch:{ all -> 0x0081 }
        L_0x009c:
            if (r1 >= r5) goto L_0x00bc
            r6 = r4[r1]     // Catch:{ all -> 0x0081 }
            android.text.Spannable r7 = r0.f20785b     // Catch:{ all -> 0x0081 }
            int r7 = r7.getSpanStart(r6)     // Catch:{ all -> 0x0081 }
            android.text.Spannable r8 = r0.f20785b     // Catch:{ all -> 0x0081 }
            int r8 = r8.getSpanEnd(r6)     // Catch:{ all -> 0x0081 }
            if (r7 == r13) goto L_0x00b1
            r0.removeSpan(r6)     // Catch:{ all -> 0x0081 }
        L_0x00b1:
            int r12 = java.lang.Math.min(r7, r12)     // Catch:{ all -> 0x0081 }
            int r13 = java.lang.Math.max(r8, r13)     // Catch:{ all -> 0x0081 }
            int r1 = r1 + 1
            goto L_0x009c
        L_0x00bc:
            r5 = r12
            r6 = r13
            if (r5 == r6) goto L_0x00f4
            int r12 = r11.length()     // Catch:{ all -> 0x0081 }
            if (r5 < r12) goto L_0x00c7
            goto L_0x00f4
        L_0x00c7:
            io.sentry.j1 r9 = new io.sentry.j1     // Catch:{ all -> 0x0081 }
            java.lang.Object r12 = r3.f16482b     // Catch:{ all -> 0x0081 }
            b3.A r12 = (b3.C0334A) r12     // Catch:{ all -> 0x0081 }
            r13 = 12
            r1 = 0
            r9.<init>(r13, r0, r12, r1)     // Catch:{ all -> 0x0081 }
            r8 = 0
            r7 = 2147483647(0x7fffffff, float:NaN)
            r4 = r11
            java.lang.Object r12 = r3.Y(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0081 }
            n0.v r12 = (n0.v) r12     // Catch:{ all -> 0x0081 }
            if (r12 == 0) goto L_0x00eb
            android.text.Spannable r12 = r12.f20785b     // Catch:{ all -> 0x0081 }
            if (r2 == 0) goto L_0x00e9
            n0.r r11 = (n0.r) r11
            r11.b()
        L_0x00e9:
            r11 = r12
            goto L_0x00f7
        L_0x00eb:
            if (r2 == 0) goto L_0x00f7
        L_0x00ed:
            r12 = r11
            n0.r r12 = (n0.r) r12
            r12.b()
            goto L_0x00f7
        L_0x00f4:
            if (r2 == 0) goto L_0x00f7
            goto L_0x00ed
        L_0x00f7:
            return r11
        L_0x00f8:
            if (r2 == 0) goto L_0x00ff
            n0.r r11 = (n0.r) r11
            r11.b()
        L_0x00ff:
            throw r12
        L_0x0100:
            return r11
        L_0x0101:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "end cannot be negative"
            r11.<init>(r12)
            throw r11
        L_0x0109:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "start cannot be negative"
            r11.<init>(r12)
            throw r11
        L_0x0111:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Not initialized yet"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.C1438h.e(java.lang.CharSequence, int, int):java.lang.CharSequence");
    }

    public final void f(C1436f fVar) {
        K.d(fVar, "initCallback cannot be null");
        this.f20741a.writeLock().lock();
        try {
            if (this.f20743c != 1) {
                if (this.f20743c != 2) {
                    this.f20742b.add(fVar);
                }
            }
            this.f20744d.post(new A3.f(Arrays.asList(new C1436f[]{fVar}), this.f20743c, (Throwable) null));
        } finally {
            this.f20741a.writeLock().unlock();
        }
    }
}
