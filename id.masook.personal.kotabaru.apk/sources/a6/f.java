package A6;

import V7.a;

public final /* synthetic */ class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f140a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f141b;

    public /* synthetic */ f(Object obj, int i6) {
        this.f140a = i6;
        this.f141b = obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:230:0x052c A[Catch:{ all -> 0x051e, all -> 0x0524, all -> 0x052e }] */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x05aa A[Catch:{ all -> 0x05c8, all -> 0x0543, all -> 0x054e }] */
    /* JADX WARNING: Removed duplicated region for block: B:287:0x05c7 A[SYNTHETIC, Splitter:B:287:0x05c7] */
    /* JADX WARNING: Removed duplicated region for block: B:384:0x052d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r33 = this;
            r1 = r33
            r0 = 15
            r2 = 23
            H7.r r3 = H7.r.f2055a
            r4 = 0
            java.lang.Class<v6.o> r5 = v6.o.class
            java.lang.String r6 = "viewModelFactory"
            java.lang.String r7 = "Local and anonymous classes can not be ViewModels"
            java.lang.String r8 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            r9 = 0
            java.lang.Object r10 = r1.f141b
            int r11 = r1.f140a
            switch(r11) {
                case 0: goto L_0x072d;
                case 1: goto L_0x06fa;
                case 2: goto L_0x06c7;
                case 3: goto L_0x0692;
                case 4: goto L_0x065f;
                case 5: goto L_0x062a;
                case 6: goto L_0x0624;
                case 7: goto L_0x061d;
                case 8: goto L_0x0616;
                case 9: goto L_0x0342;
                case 10: goto L_0x0339;
                case 11: goto L_0x0305;
                case 12: goto L_0x02f6;
                case 13: goto L_0x02c2;
                case 14: goto L_0x026c;
                case 15: goto L_0x0238;
                case 16: goto L_0x0231;
                case 17: goto L_0x0228;
                case 18: goto L_0x01d1;
                case 19: goto L_0x019d;
                case 20: goto L_0x0169;
                case 21: goto L_0x0135;
                case 22: goto L_0x0129;
                case 23: goto L_0x0126;
                case 24: goto L_0x00f4;
                case 25: goto L_0x00c2;
                case 26: goto L_0x0090;
                case 27: goto L_0x007d;
                case 28: goto L_0x004b;
                default: goto L_0x0019;
            }
        L_0x0019:
            id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity r10 = (id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity) r10
            androidx.lifecycle.Z r0 = r10.f17729C
            if (r0 == 0) goto L_0x0047
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r5)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x0041
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            v6.o r0 = (v6.o) r0
            return r0
        L_0x0041:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x0047:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x004b:
            id.masook.masookpersonal.ui.cuti.formPembatalan.PembatalanCutiActivity r10 = (id.masook.masookpersonal.ui.cuti.formPembatalan.PembatalanCutiActivity) r10
            androidx.lifecycle.Z r0 = r10.f17722C
            if (r0 == 0) goto L_0x0079
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r5)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x0073
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            v6.o r0 = (v6.o) r0
            return r0
        L_0x0073:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x0079:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x007d:
            x8.q r10 = (x8.q) r10
            r10.getClass()
            x8.z r0 = r10.f24284w     // Catch:{ IOException -> 0x0089 }
            r2 = 2
            r0.n(r2, r4, r4)     // Catch:{ IOException -> 0x0089 }
            goto L_0x008f
        L_0x0089:
            r0 = move-exception
            x8.b r2 = x8.C1846b.PROTOCOL_ERROR
            r10.a(r2, r2, r0)
        L_0x008f:
            return r3
        L_0x0090:
            id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity r10 = (id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity) r10
            androidx.lifecycle.Z r0 = r10.f17706C
            if (r0 == 0) goto L_0x00be
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r5)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x00b8
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            v6.o r0 = (v6.o) r0
            return r0
        L_0x00b8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x00be:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x00c2:
            id.masook.masookpersonal.ui.cuti.daftarAjuan.ListDaftarAjuanActivity r10 = (id.masook.masookpersonal.ui.cuti.daftarAjuan.ListDaftarAjuanActivity) r10
            androidx.lifecycle.Z r0 = r10.f17697D
            if (r0 == 0) goto L_0x00f0
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r5)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x00ea
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            v6.o r0 = (v6.o) r0
            return r0
        L_0x00ea:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x00f0:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x00f4:
            v6.c r10 = (v6.C1802c) r10
            androidx.lifecycle.Z r0 = r10.v0
            if (r0 == 0) goto L_0x0122
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r5)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x011c
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            v6.o r0 = (v6.o) r0
            return r0
        L_0x011c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x0122:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x0126:
            java.util.List r10 = (java.util.List) r10
            return r10
        L_0x0129:
            V7.a r10 = (V7.a) r10
            java.lang.Object r0 = r10.invoke()     // Catch:{ SSLPeerUnverifiedException -> 0x0132 }
            java.util.List r0 = (java.util.List) r0     // Catch:{ SSLPeerUnverifiedException -> 0x0132 }
            goto L_0x0134
        L_0x0132:
            I7.s r0 = I7.s.f2836a
        L_0x0134:
            return r0
        L_0x0135:
            p6.c r10 = (p6.C1591c) r10
            androidx.lifecycle.Z r0 = r10.f22209D0
            if (r0 == 0) goto L_0x0165
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            java.lang.Class<p6.h> r0 = p6.C1596h.class
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r0)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x015f
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            p6.h r0 = (p6.C1596h) r0
            return r0
        L_0x015f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x0165:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x0169:
            o6.e r10 = (o6.C1508e) r10
            androidx.lifecycle.Z r0 = r10.f21321E0
            if (r0 == 0) goto L_0x0199
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            java.lang.Class<l6.i> r0 = l6.i.class
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r0)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x0193
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            l6.i r0 = (l6.i) r0
            return r0
        L_0x0193:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x0199:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x019d:
            n6.y r10 = (n6.y) r10
            androidx.lifecycle.Z r0 = r10.f20954D0
            if (r0 == 0) goto L_0x01cd
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            java.lang.Class<I6.y> r0 = I6.y.class
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r0)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x01c7
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            I6.y r0 = (I6.y) r0
            return r0
        L_0x01c7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x01cd:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x01d1:
            int r0 = android.os.Build.VERSION.SDK_INT
            d1.r r10 = (d1.r) r10
            if (r0 < r2) goto L_0x0215
            r10.getClass()
            int r2 = g1.d.f16298f
            android.content.Context r2 = r10.f15633c
            r4 = 34
            if (r0 < r4) goto L_0x01e9
            android.app.job.JobScheduler r0 = g1.C0971a.a(r2)
            r0.cancelAll()
        L_0x01e9:
            java.lang.String r0 = "jobscheduler"
            java.lang.Object r0 = r2.getSystemService(r0)
            android.app.job.JobScheduler r0 = (android.app.job.JobScheduler) r0
            java.util.ArrayList r2 = g1.d.f(r2, r0)
            if (r2 == 0) goto L_0x0215
            boolean r4 = r2.isEmpty()
            if (r4 != 0) goto L_0x0215
            java.util.Iterator r2 = r2.iterator()
        L_0x0201:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0215
            java.lang.Object r4 = r2.next()
            android.app.job.JobInfo r4 = (android.app.job.JobInfo) r4
            int r4 = r4.getId()
            g1.d.a(r0, r4)
            goto L_0x0201
        L_0x0215:
            androidx.work.impl.WorkDatabase r0 = r10.f15635e
            l1.r r2 = r0.A()
            g6.j r2 = (g6.C0994j) r2
            r2.resetScheduledState()
            c1.b r2 = r10.f15634d
            java.util.List r4 = r10.f15637g
            d1.h.b(r2, r0, r4)
            return r3
        L_0x0228:
            d1.n r10 = (d1.n) r10
            r10.getClass()
            m1.C1403b.a(r10)
            return r3
        L_0x0231:
            androidx.lifecycle.b0 r10 = (androidx.lifecycle.b0) r10
            androidx.lifecycle.T r0 = androidx.lifecycle.Q.f(r10)
            return r0
        L_0x0238:
            id.masook.masookpersonal.ui.splashscreen.SplashScreenActivity r10 = (id.masook.masookpersonal.ui.splashscreen.SplashScreenActivity) r10
            androidx.lifecycle.Z r0 = r10.f17932D
            if (r0 == 0) goto L_0x0268
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            java.lang.Class<T6.d> r0 = T6.d.class
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r0)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x0262
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            T6.d r0 = (T6.d) r0
            return r0
        L_0x0262:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x0268:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x026c:
            int r3 = android.os.Build.VERSION.SDK_INT
            T0.h r10 = (T0.h) r10
            if (r3 < r2) goto L_0x02a9
            java.lang.String r2 = r10.f5441b
            if (r2 == 0) goto L_0x02a9
            boolean r2 = r10.f5443d
            if (r2 == 0) goto L_0x02a9
            java.io.File r2 = new java.io.File
            android.content.Context r3 = r10.f5440a
            java.lang.String r5 = "context"
            kotlin.jvm.internal.k.f(r3, r5)
            java.io.File r3 = r3.getNoBackupFilesDir()
            java.lang.String r5 = "getNoBackupFilesDir(...)"
            kotlin.jvm.internal.k.e(r3, r5)
            java.lang.String r5 = r10.f5441b
            r2.<init>(r3, r5)
            T0.g r3 = new T0.g
            java.lang.String r13 = r2.getAbsolutePath()
            L8.h r14 = new L8.h
            r14.<init>((byte) r4, (int) r0)
            S0.b r15 = r10.f5442c
            boolean r0 = r10.f5444e
            android.content.Context r12 = r10.f5440a
            r11 = r3
            r16 = r0
            r11.<init>(r12, r13, r14, r15, r16)
            goto L_0x02bc
        L_0x02a9:
            T0.g r3 = new T0.g
            android.content.Context r5 = r10.f5440a
            L8.h r7 = new L8.h
            r7.<init>((byte) r4, (int) r0)
            S0.b r8 = r10.f5442c
            boolean r9 = r10.f5444e
            java.lang.String r6 = r10.f5441b
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9)
        L_0x02bc:
            boolean r0 = r10.f5446g
            r3.setWriteAheadLoggingEnabled(r0)
            return r3
        L_0x02c2:
            id.masook.masookpersonal.ui.presensi.selectLocation.SelectLocActivity r10 = (id.masook.masookpersonal.ui.presensi.selectLocation.SelectLocActivity) r10
            androidx.lifecycle.Z r0 = r10.f17920D
            if (r0 == 0) goto L_0x02f2
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            java.lang.Class<R6.i> r0 = R6.i.class
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r0)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x02ec
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            R6.i r0 = (R6.i) r0
            return r0
        L_0x02ec:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x02f2:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x02f6:
            P0.e r10 = (P0.e) r10
            androidx.lifecycle.x r0 = r10.h()
            P0.b r2 = new P0.b
            r2.<init>(r10, r4)
            r0.a(r2)
            return r3
        L_0x0305:
            N6.s r10 = (N6.s) r10
            androidx.lifecycle.Z r0 = r10.f4359D0
            if (r0 == 0) goto L_0x0335
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            java.lang.Class<N6.h> r0 = N6.h.class
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r0)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x032f
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            N6.h r0 = (N6.h) r0
            return r0
        L_0x032f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x0335:
            kotlin.jvm.internal.k.m(r6)
            throw r9
        L_0x0339:
            io.sentry.internal.debugmeta.c r10 = (io.sentry.internal.debugmeta.c) r10
            java.lang.String r0 = ":memory:"
            R0.a r0 = r10.a(r0)
            return r0
        L_0x0342:
            J8.d r10 = (J8.d) r10
            java.lang.ClassLoader r0 = r10.f3231b
            java.lang.String r2 = ""
            java.util.Enumeration r2 = r0.getResources(r2)
            java.lang.String r3 = "getResources(...)"
            kotlin.jvm.internal.k.e(r2, r3)
            java.util.ArrayList r2 = java.util.Collections.list(r2)
            java.lang.String r5 = "list(...)"
            kotlin.jvm.internal.k.e(r2, r5)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0363:
            boolean r7 = r2.hasNext()
            I8.o r8 = r10.f3232c
            if (r7 == 0) goto L_0x039c
            java.lang.Object r7 = r2.next()
            java.net.URL r7 = (java.net.URL) r7
            kotlin.jvm.internal.k.c(r7)
            java.lang.String r11 = r7.getProtocol()
            java.lang.String r12 = "file"
            boolean r11 = kotlin.jvm.internal.k.a(r11, r12)
            if (r11 != 0) goto L_0x0382
            r11 = r9
            goto L_0x0396
        L_0x0382:
            java.lang.String r11 = I8.y.f2924b
            java.io.File r11 = new java.io.File
            java.net.URI r7 = r7.toURI()
            r11.<init>(r7)
            I8.y r7 = z4.d.h(r11)
            H7.g r11 = new H7.g
            r11.<init>(r8, r7)
        L_0x0396:
            if (r11 == 0) goto L_0x0363
            r6.add(r11)
            goto L_0x0363
        L_0x039c:
            java.lang.String r2 = "META-INF/MANIFEST.MF"
            java.util.Enumeration r0 = r0.getResources(r2)
            kotlin.jvm.internal.k.e(r0, r3)
            java.util.ArrayList r0 = java.util.Collections.list(r0)
            kotlin.jvm.internal.k.e(r0, r5)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r0.iterator()
        L_0x03b5:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x0611
            java.lang.Object r0 = r3.next()
            java.net.URL r0 = (java.net.URL) r0
            kotlin.jvm.internal.k.c(r0)
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.k.e(r0, r5)
            java.lang.String r5 = "jar:file:"
            boolean r5 = d8.s.A(r0, r5, r4)
            if (r5 != 0) goto L_0x03d7
            goto L_0x05be
        L_0x03d7:
            r5 = 6
            java.lang.String r7 = "!"
            int r5 = d8.l.P(r5, r0, r7)
            r7 = -1
            if (r5 != r7) goto L_0x03e3
            goto L_0x05be
        L_0x03e3:
            java.lang.String r7 = I8.y.f2924b
            java.io.File r7 = new java.io.File
            r10 = 4
            java.lang.String r0 = r0.substring(r10, r5)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.k.e(r0, r5)
            java.net.URI r0 = java.net.URI.create(r0)
            r7.<init>(r0)
            I8.y r5 = z4.d.h(r7)
            java.lang.String r0 = "not a zip: size="
            I8.u r7 = r8.o(r5)
            long r10 = r7.b()     // Catch:{ all -> 0x054e }
            r12 = 22
            long r12 = (long) r12     // Catch:{ all -> 0x054e }
            long r10 = r10 - r12
            r12 = 0
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 < 0) goto L_0x05ef
            r14 = 65536(0x10000, double:3.2379E-319)
            long r14 = r10 - r14
            long r14 = java.lang.Math.max(r14, r12)     // Catch:{ all -> 0x054e }
        L_0x0419:
            I8.n r0 = r7.e(r10)     // Catch:{ all -> 0x054e }
            I8.B r4 = com.bumptech.glide.d.b(r0)     // Catch:{ all -> 0x054e }
            int r0 = r4.r()     // Catch:{ all -> 0x05c8 }
            r9 = 101010256(0x6054b50, float:2.506985E-35)
            if (r0 != r9) goto L_0x05d0
            short r0 = r4.w()     // Catch:{ all -> 0x05c8 }
            r9 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r9
            short r14 = r4.w()     // Catch:{ all -> 0x05c8 }
            r14 = r14 & r9
            short r15 = r4.w()     // Catch:{ all -> 0x05c8 }
            r15 = r15 & r9
            long r12 = (long) r15     // Catch:{ all -> 0x05c8 }
            short r15 = r4.w()     // Catch:{ all -> 0x05c8 }
            r15 = r15 & r9
            r25 = r10
            long r9 = (long) r15
            java.lang.String r15 = "unsupported zip: spanned"
            int r17 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r17 != 0) goto L_0x05ca
            if (r0 != 0) goto L_0x05ca
            if (r14 != 0) goto L_0x05ca
            r9 = 4
            r4.p0(r9)     // Catch:{ all -> 0x05c8 }
            int r0 = r4.r()     // Catch:{ all -> 0x05c8 }
            long r9 = (long) r0     // Catch:{ all -> 0x05c8 }
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r21 = r9 & r17
            short r0 = r4.w()     // Catch:{ all -> 0x05c8 }
            r9 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r9
            A0.e r9 = new A0.e     // Catch:{ all -> 0x05c8 }
            r17 = r9
            r18 = r0
            r19 = r12
            r17.<init>(r18, r19, r21)     // Catch:{ all -> 0x05c8 }
            long r10 = (long) r0     // Catch:{ all -> 0x05c8 }
            r4.x(r10)     // Catch:{ all -> 0x05c8 }
            r4.close()     // Catch:{ all -> 0x054e }
            r4 = 20
            long r10 = (long) r4     // Catch:{ all -> 0x054e }
            long r10 = r25 - r10
            r12 = 0
            int r4 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r4 <= 0) goto L_0x0552
            I8.n r4 = r7.e(r10)     // Catch:{ all -> 0x054e }
            I8.B r4 = com.bumptech.glide.d.b(r4)     // Catch:{ all -> 0x054e }
            int r10 = r4.r()     // Catch:{ all -> 0x052e }
            r11 = 117853008(0x7064b50, float:1.0103172E-34)
            if (r10 != r11) goto L_0x0538
            int r10 = r4.r()     // Catch:{ all -> 0x052e }
            long r12 = r4.t()     // Catch:{ all -> 0x052e }
            int r11 = r4.r()     // Catch:{ all -> 0x052e }
            r14 = 1
            if (r11 != r14) goto L_0x0532
            if (r10 != 0) goto L_0x0532
            I8.n r10 = r7.e(r12)     // Catch:{ all -> 0x052e }
            I8.B r10 = com.bumptech.glide.d.b(r10)     // Catch:{ all -> 0x052e }
            int r11 = r10.r()     // Catch:{ all -> 0x051e }
            r12 = 101075792(0x6064b50, float:2.525793E-35)
            if (r11 != r12) goto L_0x04f7
            r11 = 12
            r10.p0(r11)     // Catch:{ all -> 0x051e }
            int r11 = r10.r()     // Catch:{ all -> 0x051e }
            int r12 = r10.r()     // Catch:{ all -> 0x051e }
            long r29 = r10.t()     // Catch:{ all -> 0x051e }
            long r13 = r10.t()     // Catch:{ all -> 0x051e }
            int r17 = (r29 > r13 ? 1 : (r29 == r13 ? 0 : -1))
            if (r17 != 0) goto L_0x04ef
            if (r11 != 0) goto L_0x04ef
            if (r12 != 0) goto L_0x04ef
            r11 = 8
            r10.p0(r11)     // Catch:{ all -> 0x051e }
            long r31 = r10.t()     // Catch:{ all -> 0x051e }
            A0.e r11 = new A0.e     // Catch:{ all -> 0x051e }
            r27 = r11
            r28 = r0
            r27.<init>(r28, r29, r31)     // Catch:{ all -> 0x051e }
            r10.close()     // Catch:{ all -> 0x04ec }
            r0 = 0
            goto L_0x04ed
        L_0x04ec:
            r0 = move-exception
        L_0x04ed:
            r9 = r11
            goto L_0x052a
        L_0x04ef:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x051e }
            r0.<init>(r15)     // Catch:{ all -> 0x051e }
            throw r0     // Catch:{ all -> 0x051e }
        L_0x04f5:
            r11 = r0
            goto L_0x0520
        L_0x04f7:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x051e }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x051e }
            r13.<init>()     // Catch:{ all -> 0x051e }
            java.lang.String r14 = "bad zip: expected "
            r13.append(r14)     // Catch:{ all -> 0x051e }
            java.lang.String r12 = J8.b.c(r12)     // Catch:{ all -> 0x051e }
            r13.append(r12)     // Catch:{ all -> 0x051e }
            java.lang.String r12 = " but was "
            r13.append(r12)     // Catch:{ all -> 0x051e }
            java.lang.String r11 = J8.b.c(r11)     // Catch:{ all -> 0x051e }
            r13.append(r11)     // Catch:{ all -> 0x051e }
            java.lang.String r11 = r13.toString()     // Catch:{ all -> 0x051e }
            r0.<init>(r11)     // Catch:{ all -> 0x051e }
            throw r0     // Catch:{ all -> 0x051e }
        L_0x051e:
            r0 = move-exception
            goto L_0x04f5
        L_0x0520:
            r10.close()     // Catch:{ all -> 0x0524 }
            goto L_0x0529
        L_0x0524:
            r0 = move-exception
            r10 = r0
            android.support.v4.media.session.i.a(r11, r10)     // Catch:{ all -> 0x052e }
        L_0x0529:
            r0 = r11
        L_0x052a:
            if (r0 != 0) goto L_0x052d
            goto L_0x0538
        L_0x052d:
            throw r0     // Catch:{ all -> 0x052e }
        L_0x052e:
            r0 = move-exception
            r10 = r9
            r9 = r0
            goto L_0x053f
        L_0x0532:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x052e }
            r0.<init>(r15)     // Catch:{ all -> 0x052e }
            throw r0     // Catch:{ all -> 0x052e }
        L_0x0538:
            r4.close()     // Catch:{ all -> 0x053d }
            r0 = 0
            goto L_0x054a
        L_0x053d:
            r0 = move-exception
            goto L_0x054a
        L_0x053f:
            r4.close()     // Catch:{ all -> 0x0543 }
            goto L_0x0548
        L_0x0543:
            r0 = move-exception
            r4 = r0
            android.support.v4.media.session.i.a(r9, r4)     // Catch:{ all -> 0x054e }
        L_0x0548:
            r0 = r9
            r9 = r10
        L_0x054a:
            if (r0 != 0) goto L_0x054d
            goto L_0x0552
        L_0x054d:
            throw r0     // Catch:{ all -> 0x054e }
        L_0x054e:
            r0 = move-exception
            r2 = r0
            goto L_0x0605
        L_0x0552:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x054e }
            r4.<init>()     // Catch:{ all -> 0x054e }
            long r10 = r9.f12b     // Catch:{ all -> 0x054e }
            I8.n r0 = r7.e(r10)     // Catch:{ all -> 0x054e }
            I8.B r10 = com.bumptech.glide.d.b(r0)     // Catch:{ all -> 0x054e }
            long r11 = r9.f11a     // Catch:{ all -> 0x0585 }
            r23 = 0
        L_0x0565:
            int r0 = (r23 > r11 ? 1 : (r23 == r11 ? 0 : -1))
            if (r0 >= 0) goto L_0x0597
            J8.f r0 = J8.b.d(r10)     // Catch:{ all -> 0x0585 }
            long r13 = r0.f3242h     // Catch:{ all -> 0x0585 }
            r17 = r11
            long r11 = r9.f12b     // Catch:{ all -> 0x0585 }
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 >= 0) goto L_0x058f
            I8.y r11 = J8.d.f3230e     // Catch:{ all -> 0x0585 }
            I8.y r11 = r0.f3235a     // Catch:{ all -> 0x0585 }
            boolean r11 = io.sentry.hints.i.r(r11)     // Catch:{ all -> 0x0585 }
            if (r11 == 0) goto L_0x0588
            r4.add(r0)     // Catch:{ all -> 0x0585 }
            goto L_0x0588
        L_0x0585:
            r0 = move-exception
            r9 = r0
            goto L_0x059e
        L_0x0588:
            r11 = 1
            long r23 = r23 + r11
            r11 = r17
            goto L_0x0565
        L_0x058f:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0585 }
            java.lang.String r9 = "bad zip: local file header offset >= central directory offset"
            r0.<init>(r9)     // Catch:{ all -> 0x0585 }
            throw r0     // Catch:{ all -> 0x0585 }
        L_0x0597:
            r10.close()     // Catch:{ all -> 0x059c }
            r0 = 0
            goto L_0x05a8
        L_0x059c:
            r0 = move-exception
            goto L_0x05a8
        L_0x059e:
            r10.close()     // Catch:{ all -> 0x05a2 }
            goto L_0x05a7
        L_0x05a2:
            r0 = move-exception
            r10 = r0
            android.support.v4.media.session.i.a(r9, r10)     // Catch:{ all -> 0x054e }
        L_0x05a7:
            r0 = r9
        L_0x05a8:
            if (r0 != 0) goto L_0x05c7
            java.util.LinkedHashMap r0 = J8.b.b(r4)     // Catch:{ all -> 0x054e }
            I8.J r4 = new I8.J     // Catch:{ all -> 0x054e }
            r4.<init>(r5, r8, r0)     // Catch:{ all -> 0x054e }
            r7.close()     // Catch:{ all -> 0x05b6 }
        L_0x05b6:
            H7.g r0 = new H7.g
            I8.y r5 = J8.d.f3230e
            r0.<init>(r4, r5)
            r9 = r0
        L_0x05be:
            if (r9 == 0) goto L_0x05c3
            r2.add(r9)
        L_0x05c3:
            r4 = 0
            r9 = 0
            goto L_0x03b5
        L_0x05c7:
            throw r0     // Catch:{ all -> 0x054e }
        L_0x05c8:
            r0 = move-exception
            goto L_0x05eb
        L_0x05ca:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x05c8 }
            r0.<init>(r15)     // Catch:{ all -> 0x05c8 }
            throw r0     // Catch:{ all -> 0x05c8 }
        L_0x05d0:
            r25 = r10
            r4.close()     // Catch:{ all -> 0x054e }
            r9 = -1
            long r10 = r25 + r9
            int r0 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r0 < 0) goto L_0x05e3
            r4 = 0
            r9 = 0
            r12 = 0
            goto L_0x0419
        L_0x05e3:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x054e }
            java.lang.String r2 = "not a zip: end of central directory signature not found"
            r0.<init>(r2)     // Catch:{ all -> 0x054e }
            throw r0     // Catch:{ all -> 0x054e }
        L_0x05eb:
            r4.close()     // Catch:{ all -> 0x054e }
            throw r0     // Catch:{ all -> 0x054e }
        L_0x05ef:
            java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x054e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x054e }
            r3.<init>(r0)     // Catch:{ all -> 0x054e }
            long r4 = r7.b()     // Catch:{ all -> 0x054e }
            r3.append(r4)     // Catch:{ all -> 0x054e }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x054e }
            r2.<init>(r0)     // Catch:{ all -> 0x054e }
            throw r2     // Catch:{ all -> 0x054e }
        L_0x0605:
            if (r7 == 0) goto L_0x0610
            r7.close()     // Catch:{ all -> 0x060b }
            goto L_0x0610
        L_0x060b:
            r0 = move-exception
            r3 = r0
            android.support.v4.media.session.i.a(r2, r3)
        L_0x0610:
            throw r2
        L_0x0611:
            java.util.ArrayList r0 = I7.n.g0(r6, r2)
            return r0
        L_0x0616:
            I0.W r10 = (I0.W) r10
            S0.h r0 = r10.d()
            return r0
        L_0x061d:
            java.util.concurrent.Callable r10 = (java.util.concurrent.Callable) r10
            java.lang.Object r0 = r10.call()
            return r0
        L_0x0624:
            java.lang.Runnable r10 = (java.lang.Runnable) r10
            r10.run()
            return r3
        L_0x062a:
            id.masook.masookpersonal.ui.enrollUser.EnrollUserActivity r10 = (id.masook.masookpersonal.ui.enrollUser.EnrollUserActivity) r10
            androidx.lifecycle.Z r0 = r10.f17809C
            if (r0 == 0) goto L_0x065a
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            java.lang.Class<P6.l> r0 = P6.l.class
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r0)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x0654
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            P6.l r0 = (P6.l) r0
            return r0
        L_0x0654:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x065a:
            kotlin.jvm.internal.k.m(r6)
            r2 = 0
            throw r2
        L_0x065f:
            id.masook.masookpersonal.ui.cuti.saldo.SaldoCutiActivity r10 = (id.masook.masookpersonal.ui.cuti.saldo.SaldoCutiActivity) r10
            androidx.lifecycle.Z r0 = r10.f17779E
            if (r0 == 0) goto L_0x068d
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r5)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x0687
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            v6.o r0 = (v6.o) r0
            return r0
        L_0x0687:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x068d:
            kotlin.jvm.internal.k.m(r6)
            r2 = 0
            throw r2
        L_0x0692:
            F6.e r10 = (F6.e) r10
            androidx.lifecycle.Z r0 = r10.f1343D0
            if (r0 == 0) goto L_0x06c2
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            java.lang.Class<F6.g> r0 = F6.g.class
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r0)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x06bc
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            F6.g r0 = (F6.g) r0
            return r0
        L_0x06bc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x06c2:
            kotlin.jvm.internal.k.m(r6)
            r2 = 0
            throw r2
        L_0x06c7:
            D6.c r10 = (D6.c) r10
            androidx.lifecycle.Z r0 = r10.f652D0
            if (r0 == 0) goto L_0x06f5
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r5)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x06ef
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            v6.o r0 = (v6.o) r0
            return r0
        L_0x06ef:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x06f5:
            kotlin.jvm.internal.k.m(r6)
            r2 = 0
            throw r2
        L_0x06fa:
            id.masook.masookpersonal.ui.cuti.riwayat.cuti.RiwayatCutiActivity r10 = (id.masook.masookpersonal.ui.cuti.riwayat.cuti.RiwayatCutiActivity) r10
            androidx.lifecycle.Z r0 = r10.f17773K
            if (r0 == 0) goto L_0x0728
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r5)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x0722
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            v6.o r0 = (v6.o) r0
            return r0
        L_0x0722:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x0728:
            kotlin.jvm.internal.k.m(r6)
            r2 = 0
            throw r2
        L_0x072d:
            id.masook.masookpersonal.ui.cuti.riwayat.approval.RiwayatApprovalActivity r10 = (id.masook.masookpersonal.ui.cuti.riwayat.approval.RiwayatApprovalActivity) r10
            androidx.lifecycle.Z r0 = r10.f17757F
            if (r0 == 0) goto L_0x075b
            androidx.lifecycle.a0 r2 = r10.f()
            w0.c r3 = r10.e()
            q4.b r4 = new q4.b
            r4.<init>(r2, r0, r3)
            kotlin.jvm.internal.d r0 = kotlin.jvm.internal.u.a(r5)
            java.lang.String r2 = r0.c()
            if (r2 == 0) goto L_0x0755
            java.lang.String r2 = r8.concat(r2)
            androidx.lifecycle.X r0 = r4.m(r0, r2)
            v6.o r0 = (v6.o) r0
            return r0
        L_0x0755:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x075b:
            kotlin.jvm.internal.k.m(r6)
            r2 = 0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: A6.f.invoke():java.lang.Object");
    }
}
