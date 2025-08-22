package b3;

import java.util.Objects;

public final class J0 extends C0380p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f8217e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ R0 f8218f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public J0(R0 r02, A0 a02, int i6) {
        super(a02);
        this.f8217e = i6;
        switch (i6) {
            case 1:
                Objects.requireNonNull(r02);
                this.f8218f = r02;
                super(a02);
                return;
            case 2:
                Objects.requireNonNull(r02);
                this.f8218f = r02;
                super(a02);
                return;
            case 3:
                Objects.requireNonNull(r02);
                this.f8218f = r02;
                super(a02);
                return;
            default:
                Objects.requireNonNull(r02);
                this.f8218f = r02;
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0122, code lost:
        if (r0.T() >= 234200) goto L_0x0124;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x030a  */
    /* JADX WARNING: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x02cb  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02e8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r17 = this;
            r1 = r17
            int r0 = r1.f8217e
            switch(r0) {
                case 0: goto L_0x031e;
                case 1: goto L_0x0318;
                case 2: goto L_0x0312;
                default: goto L_0x0007;
            }
        L_0x0007:
            b3.R0 r2 = r1.f8218f
            java.lang.Object r0 = r2.f2148b
            r3 = r0
            b3.s0 r3 = (b3.C0389s0) r3
            b3.p0 r0 = r3.f8738g
            b3.C0389s0.l(r0)
            r0.m()
            b3.U0 r5 = r3.f8745o
            b3.C0389s0.l(r5)
            b3.C0389s0.l(r5)
            b3.P r0 = r3.q()
            java.lang.String r6 = r0.s()
            java.lang.String r0 = "google_analytics_adid_collection_enabled"
            b3.g r4 = r3.f8735d
            java.lang.Boolean r0 = r4.y(r0)
            r11 = 0
            r4 = 1
            if (r0 == 0) goto L_0x003b
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0039
            goto L_0x003b
        L_0x0039:
            r0 = 0
            goto L_0x003c
        L_0x003b:
            r0 = 1
        L_0x003c:
            b3.Y r7 = r3.f8737f
            if (r0 == 0) goto L_0x02fe
            b3.h0 r8 = r3.f8736e
            b3.C0389s0.j(r8)
            r8.m()
            b3.E0 r0 = r8.t()
            b3.D0 r9 = b3.D0.AD_STORAGE
            boolean r0 = r0.i(r9)
            java.lang.String r9 = ""
            if (r0 == 0) goto L_0x00b8
            java.lang.Object r0 = r8.f2148b
            r10 = r0
            b3.s0 r10 = (b3.C0389s0) r10
            M2.a r0 = r10.f8741k
            r0.getClass()
            long r12 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r0 = r8.f8589i
            if (r0 == 0) goto L_0x007b
            long r14 = r8.f8590k
            int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r16 < 0) goto L_0x006f
            goto L_0x007b
        L_0x006f:
            android.util.Pair r9 = new android.util.Pair
            boolean r10 = r8.j
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r9.<init>(r0, r10)
            goto L_0x00c0
        L_0x007b:
            b3.G r0 = b3.H.f8151b
            b3.g r14 = r10.f8735d
            long r14 = r14.t(r6, r0)
            long r14 = r14 + r12
            r8.f8590k = r14
            android.content.Context r0 = r10.f8732a     // Catch:{ Exception -> 0x0095 }
            B2.a r0 = B2.b.a(r0)     // Catch:{ Exception -> 0x0095 }
            r8.f8589i = r9     // Catch:{ Exception -> 0x0095 }
            java.lang.String r12 = r0.f396c     // Catch:{ Exception -> 0x0095 }
            if (r12 == 0) goto L_0x0097
            r8.f8589i = r12     // Catch:{ Exception -> 0x0095 }
            goto L_0x0097
        L_0x0095:
            r0 = move-exception
            goto L_0x009c
        L_0x0097:
            boolean r0 = r0.f395b     // Catch:{ Exception -> 0x0095 }
            r8.j = r0     // Catch:{ Exception -> 0x0095 }
            goto L_0x00aa
        L_0x009c:
            b3.Y r10 = r10.f8737f
            b3.C0389s0.l(r10)
            java.lang.String r12 = "Unable to get advertising id"
            b3.W r10 = r10.f8427n
            r10.b(r0, r12)
            r8.f8589i = r9
        L_0x00aa:
            android.util.Pair r9 = new android.util.Pair
            java.lang.String r0 = r8.f8589i
            boolean r10 = r8.j
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r9.<init>(r0, r10)
            goto L_0x00c0
        L_0x00b8:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r0.<init>(r9, r10)
            r9 = r0
        L_0x00c0:
            java.lang.Object r0 = r9.second
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x02f3
            java.lang.Object r0 = r9.first
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x00d6
            goto L_0x02f3
        L_0x00d6:
            b3.C0389s0.l(r5)
            r5.o()
            java.lang.Object r0 = r5.f2148b
            r10 = r0
            b3.s0 r10 = (b3.C0389s0) r10
            android.content.Context r0 = r10.f8732a
            java.lang.String r12 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r12)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            if (r0 == 0) goto L_0x00f3
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch:{ SecurityException -> 0x00f2 }
            goto L_0x00f4
        L_0x00f2:
        L_0x00f3:
            r0 = 0
        L_0x00f4:
            if (r0 == 0) goto L_0x02e8
            boolean r0 = r0.isConnected()
            if (r0 == 0) goto L_0x02e8
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            b3.n1 r0 = r3.o()
            r0.m()
            r0.n()
            boolean r14 = r0.t()
            if (r14 != 0) goto L_0x0112
            goto L_0x0124
        L_0x0112:
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.P1 r0 = r0.f8740i
            b3.C0389s0.j(r0)
            int r0 = r0.T()
            r14 = 234200(0x392d8, float:3.28184E-40)
            if (r0 < r14) goto L_0x021b
        L_0x0124:
            b3.R0 r0 = r3.f8743m
            b3.C0389s0.k(r0)
            r0.m()
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            b3.K r14 = r0.f8662e
            java.lang.Object r15 = r0.f2148b
            b3.s0 r15 = (b3.C0389s0) r15
            if (r14 != 0) goto L_0x0153
            r0.s()
            b3.Y r0 = r15.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r14 = "Failed to get consents; not connected to service yet."
            b3.W r0 = r0.f8427n
            r0.a(r14)
        L_0x0151:
            r12 = 0
            goto L_0x016d
        L_0x0153:
            b3.R1 r12 = r0.C(r11)
            b3.i r12 = r14.n(r12)     // Catch:{ RemoteException -> 0x015f }
            r0.z()     // Catch:{ RemoteException -> 0x015f }
            goto L_0x016d
        L_0x015f:
            r0 = move-exception
            b3.Y r12 = r15.f8737f
            b3.C0389s0.l(r12)
            java.lang.String r14 = "Failed to get consents; remote exception"
            b3.W r12 = r12.f8421g
            r12.b(r0, r14)
            goto L_0x0151
        L_0x016d:
            if (r12 == 0) goto L_0x0172
            android.os.Bundle r0 = r12.f8608a
            goto L_0x0173
        L_0x0172:
            r0 = 0
        L_0x0173:
            if (r0 != 0) goto L_0x01b3
            int r0 = r3.f8729B
            int r5 = r0 + 1
            r3.f8729B = r5
            r5 = 10
            if (r0 >= r5) goto L_0x0180
            r11 = 1
        L_0x0180:
            b3.C0389s0.l(r7)
            if (r0 >= r5) goto L_0x0188
            java.lang.String r0 = "Retrying."
            goto L_0x018a
        L_0x0188:
            java.lang.String r0 = "Skipping."
        L_0x018a:
            int r4 = r0.length()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r4 = r4 + 60
            r5.<init>(r4)
            java.lang.String r4 = "Failed to retrieve DMA consent from the service, "
            r5.append(r4)
            r5.append(r0)
            java.lang.String r0 = " retryCount"
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            int r3 = r3.f8729B
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            b3.W r4 = r7.f8427n
            r4.b(r3, r0)
            goto L_0x0308
        L_0x01b3:
            r12 = 100
            b3.E0 r14 = b3.E0.b(r12, r0)
            java.lang.String r15 = "&gcs="
            r13.append(r15)
            java.lang.String r14 = r14.f()
            r13.append(r14)
            b3.q r12 = b3.C0383q.c(r12, r0)
            java.lang.String r14 = "&dma="
            r13.append(r14)
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            java.lang.Boolean r15 = r12.f8708c
            boolean r15 = java.util.Objects.equals(r15, r14)
            r15 = r15 ^ r4
            r13.append(r15)
            java.lang.String r12 = r12.f8709d
            boolean r15 = android.text.TextUtils.isEmpty(r12)
            if (r15 != 0) goto L_0x01ea
            java.lang.String r15 = "&dma_cps="
            r13.append(r15)
            r13.append(r12)
        L_0x01ea:
            java.lang.String r12 = "ad_personalization"
            java.lang.String r0 = r0.getString(r12)
            b3.B0 r0 = b3.E0.d(r0)
            int r0 = r0.ordinal()
            r12 = 2
            if (r0 == r12) goto L_0x0202
            r12 = 3
            if (r0 == r12) goto L_0x0200
            r14 = 0
            goto L_0x0202
        L_0x0200:
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
        L_0x0202:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = java.util.Objects.equals(r14, r0)
            r0 = r0 ^ r4
            java.lang.String r4 = "&npa="
            r13.append(r4)
            r13.append(r0)
            b3.C0389s0.l(r7)
            java.lang.String r0 = "Consent query parameters to Bow"
            b3.W r4 = r7.f8428o
            r4.b(r13, r0)
        L_0x021b:
            b3.P1 r0 = r3.f8740i
            b3.C0389s0.j(r0)
            b3.P r4 = r3.q()
            java.lang.Object r4 = r4.f2148b
            b3.s0 r4 = (b3.C0389s0) r4
            b3.g r4 = r4.f8735d
            r4.r()
            java.lang.Object r4 = r9.first
            java.lang.String r4 = (java.lang.String) r4
            b3.g0 r7 = r8.f8601v
            long r7 = r7.a()
            r14 = -1
            long r7 = r7 + r14
            java.lang.String r9 = r13.toString()
            java.lang.Object r12 = r0.f2148b
            b3.s0 r12 = (b3.C0389s0) r12
            java.lang.String r13 = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version="
            java.lang.String r14 = "v130000."
            I2.D.d(r4)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            I2.D.d(r6)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            int r0 = r0.T()     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r15.<init>(r14)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r15.append(r0)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            java.lang.String r0 = r15.toString()     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r14.<init>(r13)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r14.append(r0)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            java.lang.String r0 = "&rdid="
            r14.append(r0)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r14.append(r4)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            java.lang.String r0 = "&bundleid="
            r14.append(r0)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r14.append(r6)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            java.lang.String r0 = "&retry="
            r14.append(r0)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r14.append(r7)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            java.lang.String r0 = r14.toString()     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            b3.g r4 = r12.f8735d     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            java.lang.String r7 = "debug.deferred.deeplink"
            java.lang.String r4 = r4.q(r7)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            boolean r4 = r6.equals(r4)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            if (r4 == 0) goto L_0x0299
            java.lang.String r4 = "&ddl_test=1"
            java.lang.String r0 = r0.concat(r4)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            goto L_0x0299
        L_0x0295:
            r0 = move-exception
            goto L_0x02b8
        L_0x0297:
            r0 = move-exception
            goto L_0x02b8
        L_0x0299:
            boolean r4 = r9.isEmpty()     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            if (r4 != 0) goto L_0x02b1
            char r4 = r9.charAt(r11)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r7 = 38
            if (r4 == r7) goto L_0x02ad
            java.lang.String r4 = "&"
            java.lang.String r0 = r0.concat(r4)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
        L_0x02ad:
            java.lang.String r0 = r0.concat(r9)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
        L_0x02b1:
            java.net.URL r4 = new java.net.URL     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r4.<init>(r0)     // Catch:{ MalformedURLException -> 0x0297, IllegalArgumentException -> 0x0295 }
            r7 = r4
            goto L_0x02c9
        L_0x02b8:
            b3.Y r4 = r12.f8737f
            b3.C0389s0.l(r4)
            java.lang.String r0 = r0.getMessage()
            b3.W r4 = r4.f8421g
            java.lang.String r7 = "Failed to create BOW URL for Deferred Deep Link. exception"
            r4.b(r0, r7)
            r7 = 0
        L_0x02c9:
            if (r7 == 0) goto L_0x0308
            b3.C0389s0.l(r5)
            b3.r0 r0 = new b3.r0
            r0.<init>(r3)
            r5.o()
            b3.p0 r3 = r10.f8738g
            b3.C0389s0.l(r3)
            b3.b0 r12 = new b3.b0
            r8 = 0
            r9 = 0
            r4 = r12
            r10 = r0
            r4.<init>((b3.U0) r5, (java.lang.String) r6, (java.net.URL) r7, (byte[]) r8, (java.util.HashMap) r9, (b3.T0) r10)
            r3.y(r12)
            goto L_0x0308
        L_0x02e8:
            b3.C0389s0.l(r7)
            java.lang.String r0 = "Network is not available for Deferred Deep Link request. Skipping"
            b3.W r3 = r7.j
            r3.a(r0)
            goto L_0x0308
        L_0x02f3:
            b3.C0389s0.l(r7)
            java.lang.String r0 = "ADID unavailable to retrieve Deferred Deep Link. Skipping"
            b3.W r3 = r7.f8428o
            r3.a(r0)
            goto L_0x0308
        L_0x02fe:
            b3.C0389s0.l(r7)
            java.lang.String r0 = "ADID collection is disabled from Manifest. Skipping"
            b3.W r3 = r7.f8428o
            r3.a(r0)
        L_0x0308:
            if (r11 == 0) goto L_0x0311
            b3.J0 r0 = r2.f8344u
            r2 = 2000(0x7d0, double:9.88E-321)
            r0.b(r2)
        L_0x0311:
            return
        L_0x0312:
            b3.R0 r0 = r1.f8218f
            r0.s()
            return
        L_0x0318:
            b3.R0 r0 = r1.f8218f
            r0.K()
            return
        L_0x031e:
            java.lang.Thread r0 = new java.lang.Thread
            b3.R0 r2 = r1.f8218f
            java.lang.Object r2 = r2.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.R0 r2 = r2.f8743m
            b3.C0389s0.k(r2)
            b3.I0 r3 = new b3.I0
            r4 = 0
            r3.<init>(r2, r4)
            r0.<init>(r3)
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.J0.a():void");
    }
}
