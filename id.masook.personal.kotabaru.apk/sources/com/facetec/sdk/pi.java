package com.facetec.sdk;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.facetec.sdk.ob;
import com.facetec.sdk.pe;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;

public final class pi {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ boolean f12477i = true;

    /* renamed from: q  reason: collision with root package name */
    private static boolean f12478q;

    /* renamed from: r  reason: collision with root package name */
    private static boolean f12479r;

    /* renamed from: s  reason: collision with root package name */
    private static int f12480s;

    /* renamed from: t  reason: collision with root package name */
    private static char[] f12481t;

    /* renamed from: a  reason: collision with root package name */
    public final nr f12482a;

    /* renamed from: b  reason: collision with root package name */
    public final no f12483b;

    /* renamed from: c  reason: collision with root package name */
    public pc f12484c;

    /* renamed from: d  reason: collision with root package name */
    public final nz f12485d;

    /* renamed from: e  reason: collision with root package name */
    public ol f12486e;

    /* renamed from: f  reason: collision with root package name */
    private pe.c f12487f;

    /* renamed from: g  reason: collision with root package name */
    public pg f12488g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f12489h;
    private nm j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12490k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f12491l;

    /* renamed from: m  reason: collision with root package name */
    private int f12492m;

    /* renamed from: n  reason: collision with root package name */
    private final pe f12493n;

    /* renamed from: o  reason: collision with root package name */
    private final Object f12494o;

    public static final class c extends WeakReference<pi> {

        /* renamed from: a  reason: collision with root package name */
        public static int f12495a;

        /* renamed from: c  reason: collision with root package name */
        public static int f12496c;

        /* renamed from: b  reason: collision with root package name */
        public final Object f12497b;

        public c(pi piVar, Object obj) {
            super(piVar);
            this.f12497b = obj;
        }

        public static int d() {
            int i6 = f12495a;
            int i9 = i6 % 8977510;
            f12495a = i6 + 1;
            if (i9 != 0) {
                return f12496c;
            }
            int activeCount = Thread.activeCount();
            f12496c = activeCount;
            return activeCount;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(int r7, byte r8, short r9) {
        /*
            int r9 = r9 + 4
            int r7 = r7 * 4
            int r7 = r7 + 1
            byte[] r0 = $$a
            int r8 = r8 * 7
            int r8 = r8 + 66
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0016
            r4 = 0
            r8 = r7
            r3 = r0
            r0 = r9
            goto L_0x002c
        L_0x0016:
            r3 = 0
        L_0x0017:
            int r9 = r9 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L_0x0026
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L_0x0026:
            byte r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L_0x002c:
            int r9 = -r9
            int r8 = r8 + r9
            r9 = r0
            r0 = r3
            r3 = r4
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pi.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        i();
    }

    public pi(nr nrVar, nm nmVar, no noVar, nz nzVar, Object obj) {
        this.f12482a = nrVar;
        this.j = nmVar;
        this.f12483b = noVar;
        this.f12485d = nzVar;
        this.f12493n = new pe(nmVar, f(), noVar, nzVar);
        this.f12494o = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001a, code lost:
        if (r0.c(r9) != false) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0020, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.facetec.sdk.pc d(int r4, int r5, int r6, int r7, boolean r8, boolean r9) {
        /*
            r3 = this;
        L_0x0000:
            com.facetec.sdk.pc r0 = r3.d(r4, r5, r6, r7, r8)
            com.facetec.sdk.nr r1 = r3.f12482a
            monitor-enter(r1)
            int r2 = r0.f12452o     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0015
            boolean r2 = r0.e()     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0015
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            return r0
        L_0x0013:
            r4 = move-exception
            goto L_0x0021
        L_0x0015:
            monitor-exit(r1)
            boolean r1 = r0.c(r9)
            if (r1 != 0) goto L_0x0020
            r3.d()
            goto L_0x0000
        L_0x0020:
            return r0
        L_0x0021:
            monitor-exit(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pi.d(int, int, int, int, boolean, boolean):com.facetec.sdk.pc");
    }

    private pd f() {
        return op.f12332d.b(this.f12482a);
    }

    public static void i() {
        f12481t = new char[]{2968, 2961, 2948, 3036, 2974, 2972, 2971, 2983, 2953, 2951, 2950, 2965, 2973, 2947, 2982, 2969};
        f12480s = 11144178;
        f12479r = true;
        f12478q = true;
    }

    public static void init$0() {
        $$a = new byte[]{67, 81, -116, -39};
        $$b = 189;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void p(java.lang.String r22, int[] r23, int r24, java.lang.String r25, java.lang.Object[] r26) {
        /*
            r0 = r23
            r1 = r25
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x000e
            java.lang.String r5 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r5)
        L_0x000e:
            byte[] r1 = (byte[]) r1
            if (r22 == 0) goto L_0x0017
            char[] r5 = r22.toCharArray()
            goto L_0x0019
        L_0x0017:
            r5 = r22
        L_0x0019:
            char[] r5 = (char[]) r5
            com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
            r6.<init>()
            char[] r7 = f12481t
            java.lang.String r8 = ""
            if (r7 == 0) goto L_0x0093
            int r10 = r7.length
            char[] r11 = new char[r10]
            r12 = 0
        L_0x002a:
            if (r12 >= r10) goto L_0x0091
            char r13 = r7[r12]
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x0078 }
            java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch:{ all -> 0x0078 }
            r14[r3] = r13     // Catch:{ all -> 0x0078 }
            r13 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
            java.lang.Object r13 = com.facetec.sdk.jf.c((int) r13)     // Catch:{ all -> 0x0078 }
            if (r13 != 0) goto L_0x007b
            int r13 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0078 }
            int r13 = r13 >> 16
            int r15 = 23 - r13
            int r13 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0078 }
            int r13 = r13 >> 16
            int r13 = 7054 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x0078 }
            int r2 = android.view.MotionEvent.axisFromString(r8)     // Catch:{ all -> 0x0078 }
            int r2 = 1709 - r2
            byte r9 = (byte) r3     // Catch:{ all -> 0x0078 }
            byte r3 = (byte) r9     // Catch:{ all -> 0x0078 }
            r25 = r7
            int r7 = r3 + -1
            byte r7 = (byte) r7     // Catch:{ all -> 0x0078 }
            java.lang.String r20 = $$c(r9, r3, r7)     // Catch:{ all -> 0x0078 }
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x0078 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0078 }
            r9 = 0
            r3[r9] = r7     // Catch:{ all -> 0x0078 }
            r18 = 327672258(0x1387e1c2, float:3.4301405E-27)
            r19 = 0
            r16 = r13
            r17 = r2
            r21 = r3
            java.lang.Object r13 = com.facetec.sdk.jf.c(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x0078 }
            goto L_0x007d
        L_0x0078:
            r0 = move-exception
            goto L_0x01ed
        L_0x007b:
            r25 = r7
        L_0x007d:
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13     // Catch:{ all -> 0x0078 }
            r2 = 0
            java.lang.Object r3 = r13.invoke(r2, r14)     // Catch:{ all -> 0x0078 }
            java.lang.Character r3 = (java.lang.Character) r3     // Catch:{ all -> 0x0078 }
            char r2 = r3.charValue()     // Catch:{ all -> 0x0078 }
            r11[r12] = r2
            int r12 = r12 + r4
            r7 = r25
            r3 = 0
            goto L_0x002a
        L_0x0091:
            r7 = r11
            goto L_0x0095
        L_0x0093:
            r25 = r7
        L_0x0095:
            int r2 = f12480s
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0078 }
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x0078 }
            r9 = 0
            r3[r9] = r2     // Catch:{ all -> 0x0078 }
            r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0078 }
            r9 = 0
            if (r2 != 0) goto L_0x00d5
            float r2 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0078 }
            r11 = 0
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            int r11 = 24 - r2
            r2 = 0
            int r12 = android.text.TextUtils.getOffsetAfter(r8, r2)     // Catch:{ all -> 0x0078 }
            int r12 = r12 + 10665
            char r12 = (char) r12     // Catch:{ all -> 0x0078 }
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r9)     // Catch:{ all -> 0x0078 }
            int r13 = 237 - r2
            java.lang.String r16 = "D"
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x0078 }
            java.lang.Class r14 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0078 }
            r15 = 0
            r2[r15] = r14     // Catch:{ all -> 0x0078 }
            r14 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
            r15 = 0
            r17 = r2
            java.lang.Object r2 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0078 }
        L_0x00d5:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0078 }
            r11 = 0
            java.lang.Object r2 = r2.invoke(r11, r3)     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0078 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0078 }
            boolean r3 = f12478q
            r11 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            if (r3 == 0) goto L_0x0156
            int r0 = r1.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r3 = 0
            r6.f11811a = r3
        L_0x00f3:
            int r3 = r6.f11811a
            int r5 = r6.f11812c
            if (r3 >= r5) goto L_0x014d
            int r5 = r5 - r4
            int r5 = r5 - r3
            byte r5 = r1[r5]
            int r5 = r5 + r24
            char r5 = r7[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r0[r3] = r5
            r3 = 2
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x0078 }
            r5[r4] = r6     // Catch:{ all -> 0x0078 }
            r3 = 0
            r5[r3] = r6     // Catch:{ all -> 0x0078 }
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x0078 }
            if (r8 != 0) goto L_0x0144
            long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0078 }
            int r8 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            int r13 = 25 - r8
            int r8 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x0078 }
            char r14 = (char) r8     // Catch:{ all -> 0x0078 }
            int r8 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0078 }
            int r8 = r8 >> 16
            int r15 = r8 + 1489
            byte r8 = (byte) r3     // Catch:{ all -> 0x0078 }
            int r9 = r8 + 1
            byte r9 = (byte) r9     // Catch:{ all -> 0x0078 }
            int r10 = -r9
            byte r10 = (byte) r10     // Catch:{ all -> 0x0078 }
            java.lang.String r18 = $$c(r8, r9, r10)     // Catch:{ all -> 0x0078 }
            r8 = 2
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x0078 }
            r9[r3] = r12     // Catch:{ all -> 0x0078 }
            r9[r4] = r12     // Catch:{ all -> 0x0078 }
            r16 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r17 = 0
            r19 = r9
            java.lang.Object r8 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0078 }
        L_0x0144:
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0078 }
            r3 = 0
            r8.invoke(r3, r5)     // Catch:{ all -> 0x0078 }
            r9 = 0
            goto L_0x00f3
        L_0x014d:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r3 = 0
            r26[r3] = r1
            return
        L_0x0156:
            r3 = 0
            boolean r1 = f12479r
            if (r1 == 0) goto L_0x01c9
            int r0 = r5.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r3
        L_0x0162:
            int r1 = r6.f11811a
            int r3 = r6.f11812c
            if (r1 >= r3) goto L_0x01c0
            int r3 = r3 - r4
            int r3 = r3 - r1
            char r3 = r5[r3]
            int r3 = r3 - r24
            char r3 = r7[r3]
            int r3 = r3 - r2
            char r3 = (char) r3
            r0[r1] = r3
            r1 = 2
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0078 }
            r3[r4] = r6     // Catch:{ all -> 0x0078 }
            r1 = 0
            r3[r1] = r6     // Catch:{ all -> 0x0078 }
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x0078 }
            if (r1 != 0) goto L_0x01b5
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0078 }
            int r1 = r1 >> 16
            int r13 = 24 - r1
            int r1 = android.view.KeyEvent.keyCodeFromString(r8)     // Catch:{ all -> 0x0078 }
            char r14 = (char) r1     // Catch:{ all -> 0x0078 }
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0078 }
            int r1 = r1 >> 16
            int r15 = 1489 - r1
            r1 = 0
            byte r9 = (byte) r1     // Catch:{ all -> 0x0078 }
            int r10 = r9 + 1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0078 }
            int r11 = -r10
            byte r11 = (byte) r11     // Catch:{ all -> 0x0078 }
            java.lang.String r18 = $$c(r9, r10, r11)     // Catch:{ all -> 0x0078 }
            r9 = 2
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0078 }
            r10[r1] = r12     // Catch:{ all -> 0x0078 }
            r10[r4] = r12     // Catch:{ all -> 0x0078 }
            r16 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r17 = 0
            r19 = r10
            java.lang.Object r1 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0078 }
            goto L_0x01b6
        L_0x01b5:
            r9 = 2
        L_0x01b6:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0078 }
            r10 = 0
            r1.invoke(r10, r3)     // Catch:{ all -> 0x0078 }
            r11 = 2077780618(0x7bd86a8a, float:2.247394E36)
            goto L_0x0162
        L_0x01c0:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r3 = 0
            r26[r3] = r1
            return
        L_0x01c9:
            int r1 = r0.length
            r6.f11812c = r1
            char[] r1 = new char[r1]
        L_0x01ce:
            r6.f11811a = r3
            int r3 = r6.f11811a
            int r5 = r6.f11812c
            if (r3 >= r5) goto L_0x01e4
            int r5 = r5 - r4
            int r5 = r5 - r3
            r5 = r0[r5]
            int r5 = r5 - r24
            char r5 = r7[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r1[r3] = r5
            int r3 = r3 + r4
            goto L_0x01ce
        L_0x01e4:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r26[r1] = r0
            return
        L_0x01ed:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01f4
            throw r1
        L_0x01f4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pi.p(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
    }

    public final void a() {
        pc pcVar;
        Socket e9;
        synchronized (this.f12482a) {
            pcVar = this.f12484c;
            e9 = e(false, true, false);
            if (this.f12484c != null) {
                pcVar = null;
            }
        }
        or.b(e9);
        if (pcVar != null) {
            op.f12332d.c(this.f12483b, (IOException) null);
        }
    }

    public final pg b(of ofVar, ob.b bVar, boolean z9) {
        pg pgVar;
        try {
            pc d9 = d(bVar.e(), bVar.a(), bVar.d(), ofVar.f12176n, ofVar.o(), z9);
            if (d9.j != null) {
                pgVar = new pz(ofVar, bVar, this, d9.j);
            } else {
                d9.f12444e.setSoTimeout(bVar.a());
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                d9.f12446g.d().d((long) bVar.a(), timeUnit);
                d9.f12447h.d().d((long) bVar.d(), timeUnit);
                pgVar = new ps(ofVar, this, d9.f12446g, d9.f12447h);
            }
            synchronized (this.f12482a) {
                this.f12488g = pgVar;
            }
            return pgVar;
        } catch (IOException e9) {
            throw new pb(e9);
        }
    }

    public final pg c() {
        pg pgVar;
        synchronized (this.f12482a) {
            pgVar = this.f12488g;
        }
        return pgVar;
    }

    public final Socket e(boolean z9, boolean z10, boolean z11) {
        Socket socket;
        if (f12477i || Thread.holdsLock(this.f12482a)) {
            if (z11) {
                this.f12488g = null;
            }
            if (z10) {
                this.f12491l = true;
            }
            pc pcVar = this.f12484c;
            if (pcVar == null) {
                return null;
            }
            if (z9) {
                pcVar.f12445f = true;
            }
            if (this.f12488g != null) {
                return null;
            }
            if (!this.f12491l && !pcVar.f12445f) {
                return null;
            }
            b(pcVar);
            if (this.f12484c.f12450l.isEmpty()) {
                pc pcVar2 = this.f12484c;
                try {
                    Object[] objArr = new Object[1];
                    p((String) null, (int[]) null, 127 - TextUtils.getOffsetBefore("", 0), "", objArr);
                    Class<?> cls = Class.forName((String) objArr[0]);
                    Object[] objArr2 = new Object[1];
                    p((String) null, (int[]) null, (ViewConfiguration.getTapTimeout() >> 16) + 127, "", objArr2);
                    pcVar2.f12449k = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue();
                    if (op.f12332d.b(this.f12482a, this.f12484c)) {
                        socket = this.f12484c.d();
                        this.f12484c = null;
                        return socket;
                    }
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            socket = null;
            this.f12484c = null;
            return socket;
        }
        throw new AssertionError();
    }

    public final String toString() {
        pc b9 = b();
        if (b9 != null) {
            return b9.toString();
        }
        return this.j.toString();
    }

    /* JADX WARNING: type inference failed for: r7v9, types: [java.net.Socket] */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x0451, code lost:
        throw new java.io.IOException("TLS tunnel buffered too many bytes!");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x0614, code lost:
        r9.f12443d.d();
        r9.f12443d.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x0624, code lost:
        if (r9.f12443d.b() == false) goto L_0x0638;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x0628, code lost:
        if (r9.f12440a == null) goto L_0x062b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x0637, code lost:
        throw new com.facetec.sdk.pb(new java.net.ProtocolException("Too many tunnel connections attempted: 21"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x063a, code lost:
        if (r9.j == null) goto L_0x064c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x063c, code lost:
        r2 = r9.f12441b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x063e, code lost:
        monitor-enter(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:?, code lost:
        r9.f12451m = r9.j.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x0647, code lost:
        monitor-exit(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x064c, code lost:
        f().c(r9.b());
        r2 = r1.f12482a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x0659, code lost:
        monitor-enter(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:?, code lost:
        r1.f12490k = true;
        com.facetec.sdk.op.f12332d.d(r1.f12482a, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x0668, code lost:
        if (r9.e() == false) goto L_0x0679;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x066a, code lost:
        r8 = com.facetec.sdk.op.f12332d.d(r1.f12482a, r1.j, r1);
        r9 = r1.f12484c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x0677, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x0679, code lost:
        r8 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x067a, code lost:
        monitor-exit(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:0x067b, code lost:
        com.facetec.sdk.or.b(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x067e, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x0680, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:355:0x02f5, code lost:
        continue;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x06bf A[Catch:{ all -> 0x058f }] */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x06c5 A[Catch:{ all -> 0x058f }] */
    /* JADX WARNING: Removed duplicated region for block: B:281:0x06c8 A[SYNTHETIC, Splitter:B:281:0x06c8] */
    /* JADX WARNING: Removed duplicated region for block: B:287:0x06f8  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x06fe  */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x0707  */
    /* JADX WARNING: Removed duplicated region for block: B:340:0x0732 A[EDGE_INSN: B:340:0x0732->B:307:0x0732 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:352:0x06cf A[EDGE_INSN: B:352:0x06cf->B:283:0x06cf ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.facetec.sdk.pc d(int r21, int r22, int r23, int r24, boolean r25) {
        /*
            r20 = this;
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r24
            com.facetec.sdk.nr r5 = r1.f12482a
            monitor-enter(r5)
            boolean r0 = r1.f12491l     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x0762
            com.facetec.sdk.pg r0 = r1.f12488g     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x075a
            boolean r0 = r1.f12489h     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x0752
            boolean r0 = f12477i     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x002d
            com.facetec.sdk.nr r0 = r1.f12482a     // Catch:{ all -> 0x002a }
            boolean r0 = java.lang.Thread.holdsLock(r0)     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0024
            goto L_0x002d
        L_0x0024:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch:{ all -> 0x002a }
            r0.<init>()     // Catch:{ all -> 0x002a }
            throw r0     // Catch:{ all -> 0x002a }
        L_0x002a:
            r0 = move-exception
            goto L_0x076a
        L_0x002d:
            com.facetec.sdk.pc r0 = r1.f12484c     // Catch:{ all -> 0x002a }
            r6 = 1
            r7 = 0
            r8 = 0
            if (r0 == 0) goto L_0x003d
            boolean r0 = r0.f12445f     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x003d
            java.net.Socket r0 = r1.e(r7, r7, r6)     // Catch:{ all -> 0x002a }
            goto L_0x003e
        L_0x003d:
            r0 = r8
        L_0x003e:
            com.facetec.sdk.pc r9 = r1.f12484c     // Catch:{ all -> 0x002a }
            if (r9 == 0) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r9 = r8
        L_0x0044:
            if (r9 != 0) goto L_0x005b
            com.facetec.sdk.op r10 = com.facetec.sdk.op.f12332d     // Catch:{ all -> 0x002a }
            com.facetec.sdk.nr r11 = r1.f12482a     // Catch:{ all -> 0x002a }
            com.facetec.sdk.nm r12 = r1.j     // Catch:{ all -> 0x002a }
            r10.e(r11, r12, r1, r8)     // Catch:{ all -> 0x002a }
            com.facetec.sdk.pc r10 = r1.f12484c     // Catch:{ all -> 0x002a }
            if (r10 == 0) goto L_0x0057
            r9 = r10
            r11 = 1
            r10 = r8
            goto L_0x005d
        L_0x0057:
            com.facetec.sdk.ol r10 = r1.f12486e     // Catch:{ all -> 0x002a }
        L_0x0059:
            r11 = 0
            goto L_0x005d
        L_0x005b:
            r10 = r8
            goto L_0x0059
        L_0x005d:
            monitor-exit(r5)     // Catch:{ all -> 0x002a }
            com.facetec.sdk.or.b((java.net.Socket) r0)
            if (r9 == 0) goto L_0x006c
            com.facetec.sdk.pc r0 = r1.f12484c
            com.facetec.sdk.ol r0 = r0.b()
            r1.f12486e = r0
            return r9
        L_0x006c:
            if (r10 != 0) goto L_0x020c
            com.facetec.sdk.pe$c r0 = r1.f12487f
            if (r0 == 0) goto L_0x0078
            boolean r0 = r0.d()
            if (r0 != 0) goto L_0x020c
        L_0x0078:
            com.facetec.sdk.pe r0 = r1.f12493n
            boolean r5 = r0.c()
            if (r5 == 0) goto L_0x0206
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x0085:
            boolean r12 = r0.d()
            if (r12 == 0) goto L_0x01ed
            boolean r12 = r0.d()
            if (r12 == 0) goto L_0x01c5
            java.util.List<java.net.Proxy> r12 = r0.f12458a
            int r13 = r0.f12463g
            int r14 = r13 + 1
            r0.f12463g = r14
            java.lang.Object r12 = r12.get(r13)
            java.net.Proxy r12 = (java.net.Proxy) r12
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r0.j = r13
            java.net.Proxy$Type r13 = r12.type()
            java.net.Proxy$Type r14 = java.net.Proxy.Type.DIRECT
            if (r13 == r14) goto L_0x00ed
            java.net.Proxy$Type r13 = r12.type()
            java.net.Proxy$Type r14 = java.net.Proxy.Type.SOCKS
            if (r13 != r14) goto L_0x00b7
            goto L_0x00ed
        L_0x00b7:
            java.net.SocketAddress r13 = r12.address()
            boolean r14 = r13 instanceof java.net.InetSocketAddress
            if (r14 == 0) goto L_0x00d5
            java.net.InetSocketAddress r13 = (java.net.InetSocketAddress) r13
            java.net.InetAddress r14 = r13.getAddress()
            if (r14 != 0) goto L_0x00cc
            java.lang.String r14 = r13.getHostName()
            goto L_0x00d0
        L_0x00cc:
            java.lang.String r14 = r14.getHostAddress()
        L_0x00d0:
            int r13 = r13.getPort()
            goto L_0x0101
        L_0x00d5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Proxy.address() is not an InetSocketAddress: "
            r2.<init>(r3)
            java.lang.Class r3 = r13.getClass()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x00ed:
            com.facetec.sdk.nm r13 = r0.f12459b
            com.facetec.sdk.oc r13 = r13.d()
            java.lang.String r14 = r13.i()
            com.facetec.sdk.nm r13 = r0.f12459b
            com.facetec.sdk.oc r13 = r13.d()
            int r13 = r13.h()
        L_0x0101:
            if (r13 <= 0) goto L_0x01a4
            r15 = 65535(0xffff, float:9.1834E-41)
            if (r13 > r15) goto L_0x01a4
            java.net.Proxy$Type r15 = r12.type()
            java.net.Proxy$Type r6 = java.net.Proxy.Type.SOCKS
            if (r15 != r6) goto L_0x011a
            java.util.List<java.net.InetSocketAddress> r6 = r0.j
            java.net.InetSocketAddress r13 = java.net.InetSocketAddress.createUnresolved(r14, r13)
            r6.add(r13)
            goto L_0x014c
        L_0x011a:
            com.facetec.sdk.nm r6 = r0.f12459b
            com.facetec.sdk.nx r6 = r6.c()
            java.util.List r6 = r6.e(r14)
            boolean r15 = r6.isEmpty()
            if (r15 != 0) goto L_0x0184
            int r14 = r6.size()
            r15 = 0
        L_0x012f:
            if (r15 >= r14) goto L_0x014c
            java.lang.Object r16 = r6.get(r15)
            r8 = r16
            java.net.InetAddress r8 = (java.net.InetAddress) r8
            java.util.List<java.net.InetSocketAddress> r7 = r0.j
            r17 = r6
            java.net.InetSocketAddress r6 = new java.net.InetSocketAddress
            r6.<init>(r8, r13)
            r7.add(r6)
            int r15 = r15 + 1
            r6 = r17
            r7 = 0
            r8 = 0
            goto L_0x012f
        L_0x014c:
            java.util.List<java.net.InetSocketAddress> r6 = r0.j
            int r6 = r6.size()
            r7 = 0
        L_0x0153:
            if (r7 >= r6) goto L_0x0178
            com.facetec.sdk.ol r8 = new com.facetec.sdk.ol
            com.facetec.sdk.nm r13 = r0.f12459b
            java.util.List<java.net.InetSocketAddress> r14 = r0.j
            java.lang.Object r14 = r14.get(r7)
            java.net.InetSocketAddress r14 = (java.net.InetSocketAddress) r14
            r8.<init>(r13, r12, r14)
            com.facetec.sdk.pd r13 = r0.f12462e
            boolean r13 = r13.e(r8)
            if (r13 == 0) goto L_0x0172
            java.util.List<com.facetec.sdk.ol> r13 = r0.f12464h
            r13.add(r8)
            goto L_0x0175
        L_0x0172:
            r5.add(r8)
        L_0x0175:
            int r7 = r7 + 1
            goto L_0x0153
        L_0x0178:
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x017f
            goto L_0x01ed
        L_0x017f:
            r6 = 1
            r7 = 0
            r8 = 0
            goto L_0x0085
        L_0x0184:
            java.net.UnknownHostException r2 = new java.net.UnknownHostException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            com.facetec.sdk.nm r0 = r0.f12459b
            com.facetec.sdk.nx r0 = r0.c()
            r3.append(r0)
            java.lang.String r0 = " returned no addresses for "
            r3.append(r0)
            r3.append(r14)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x01a4:
            java.net.SocketException r0 = new java.net.SocketException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "No route to "
            r2.<init>(r3)
            r2.append(r14)
            java.lang.String r3 = ":"
            r2.append(r3)
            r2.append(r13)
            java.lang.String r3 = "; port is out of range"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x01c5:
            java.net.SocketException r2 = new java.net.SocketException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "No route to "
            r3.<init>(r4)
            com.facetec.sdk.nm r4 = r0.f12459b
            com.facetec.sdk.oc r4 = r4.d()
            java.lang.String r4 = r4.i()
            r3.append(r4)
            java.lang.String r4 = "; exhausted proxy configurations: "
            r3.append(r4)
            java.util.List<java.net.Proxy> r0 = r0.f12458a
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x01ed:
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L_0x01fd
            java.util.List<com.facetec.sdk.ol> r6 = r0.f12464h
            r5.addAll(r6)
            java.util.List<com.facetec.sdk.ol> r0 = r0.f12464h
            r0.clear()
        L_0x01fd:
            com.facetec.sdk.pe$c r0 = new com.facetec.sdk.pe$c
            r0.<init>(r5)
            r1.f12487f = r0
            r0 = 1
            goto L_0x020d
        L_0x0206:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L_0x020c:
            r0 = 0
        L_0x020d:
            com.facetec.sdk.nr r5 = r1.f12482a
            monitor-enter(r5)
            boolean r6 = r1.f12489h     // Catch:{ all -> 0x023e }
            if (r6 != 0) goto L_0x0748
            if (r0 == 0) goto L_0x0244
            com.facetec.sdk.pe$c r0 = r1.f12487f     // Catch:{ all -> 0x023e }
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x023e }
            java.util.List<com.facetec.sdk.ol> r0 = r0.f12467c     // Catch:{ all -> 0x023e }
            r6.<init>(r0)     // Catch:{ all -> 0x023e }
            int r0 = r6.size()     // Catch:{ all -> 0x023e }
            r7 = 0
        L_0x0224:
            if (r7 >= r0) goto L_0x0244
            java.lang.Object r8 = r6.get(r7)     // Catch:{ all -> 0x023e }
            com.facetec.sdk.ol r8 = (com.facetec.sdk.ol) r8     // Catch:{ all -> 0x023e }
            com.facetec.sdk.op r12 = com.facetec.sdk.op.f12332d     // Catch:{ all -> 0x023e }
            com.facetec.sdk.nr r13 = r1.f12482a     // Catch:{ all -> 0x023e }
            com.facetec.sdk.nm r14 = r1.j     // Catch:{ all -> 0x023e }
            r12.e(r13, r14, r1, r8)     // Catch:{ all -> 0x023e }
            com.facetec.sdk.pc r12 = r1.f12484c     // Catch:{ all -> 0x023e }
            if (r12 == 0) goto L_0x0241
            r1.f12486e = r8     // Catch:{ all -> 0x023e }
            r9 = r12
            r11 = 1
            goto L_0x0244
        L_0x023e:
            r0 = move-exception
            goto L_0x0750
        L_0x0241:
            int r7 = r7 + 1
            goto L_0x0224
        L_0x0244:
            if (r11 != 0) goto L_0x0275
            if (r10 != 0) goto L_0x0266
            com.facetec.sdk.pe$c r0 = r1.f12487f     // Catch:{ all -> 0x023e }
            boolean r6 = r0.d()     // Catch:{ all -> 0x023e }
            if (r6 == 0) goto L_0x0260
            java.util.List<com.facetec.sdk.ol> r6 = r0.f12467c     // Catch:{ all -> 0x023e }
            int r7 = r0.f12468d     // Catch:{ all -> 0x023e }
            int r8 = r7 + 1
            r0.f12468d = r8     // Catch:{ all -> 0x023e }
            java.lang.Object r0 = r6.get(r7)     // Catch:{ all -> 0x023e }
            r10 = r0
            com.facetec.sdk.ol r10 = (com.facetec.sdk.ol) r10     // Catch:{ all -> 0x023e }
            goto L_0x0266
        L_0x0260:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException     // Catch:{ all -> 0x023e }
            r0.<init>()     // Catch:{ all -> 0x023e }
            throw r0     // Catch:{ all -> 0x023e }
        L_0x0266:
            r1.f12486e = r10     // Catch:{ all -> 0x023e }
            r6 = 0
            r1.f12492m = r6     // Catch:{ all -> 0x023e }
            com.facetec.sdk.pc r9 = new com.facetec.sdk.pc     // Catch:{ all -> 0x023e }
            com.facetec.sdk.nr r0 = r1.f12482a     // Catch:{ all -> 0x023e }
            r9.<init>(r0, r10)     // Catch:{ all -> 0x023e }
            r1.e(r9, r6)     // Catch:{ all -> 0x023e }
        L_0x0275:
            monitor-exit(r5)     // Catch:{ all -> 0x023e }
            if (r11 == 0) goto L_0x0279
            return r9
        L_0x0279:
            com.facetec.sdk.oh r0 = r9.f12448i
            if (r0 != 0) goto L_0x0740
            com.facetec.sdk.ol r0 = r9.f12443d
            com.facetec.sdk.nm r0 = r0.e()
            java.util.List<com.facetec.sdk.ns> r0 = r0.f11994a
            com.facetec.sdk.pa r5 = new com.facetec.sdk.pa
            r5.<init>(r0)
            com.facetec.sdk.ol r6 = r9.f12443d
            com.facetec.sdk.nm r6 = r6.e()
            javax.net.ssl.SSLSocketFactory r6 = r6.h()
            if (r6 != 0) goto L_0x02e2
            com.facetec.sdk.ns r6 = com.facetec.sdk.ns.f12048b
            boolean r0 = r0.contains(r6)
            if (r0 == 0) goto L_0x02d5
            com.facetec.sdk.ol r0 = r9.f12443d
            com.facetec.sdk.nm r0 = r0.e()
            com.facetec.sdk.oc r0 = r0.d()
            java.lang.String r0 = r0.i()
            com.facetec.sdk.qp r6 = com.facetec.sdk.qp.f()
            boolean r6 = r6.c((java.lang.String) r0)
            if (r6 == 0) goto L_0x02b7
            goto L_0x02f4
        L_0x02b7:
            com.facetec.sdk.pb r2 = new com.facetec.sdk.pb
            java.net.UnknownServiceException r3 = new java.net.UnknownServiceException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "CLEARTEXT communication to "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = " not permitted by network security policy"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r3.<init>(r0)
            r2.<init>(r3)
            throw r2
        L_0x02d5:
            com.facetec.sdk.pb r0 = new com.facetec.sdk.pb
            java.net.UnknownServiceException r2 = new java.net.UnknownServiceException
            java.lang.String r3 = "CLEARTEXT communication not enabled for client"
            r2.<init>(r3)
            r0.<init>(r2)
            throw r0
        L_0x02e2:
            com.facetec.sdk.ol r0 = r9.f12443d
            com.facetec.sdk.nm r0 = r0.e()
            java.util.List r0 = r0.e()
            com.facetec.sdk.oh r6 = com.facetec.sdk.oh.H2_PRIOR_KNOWLEDGE
            boolean r0 = r0.contains(r6)
            if (r0 != 0) goto L_0x0733
        L_0x02f4:
            r6 = 0
        L_0x02f5:
            com.facetec.sdk.ol r0 = r9.f12443d     // Catch:{ IOException -> 0x0452 }
            boolean r0 = r0.b()     // Catch:{ IOException -> 0x0452 }
            if (r0 == 0) goto L_0x0456
            com.facetec.sdk.on$c r0 = new com.facetec.sdk.on$c     // Catch:{ IOException -> 0x0452 }
            r0.<init>()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.ol r7 = r9.f12443d     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.nm r7 = r7.e()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.oc r7 = r7.d()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.on$c r0 = r0.a(r7)     // Catch:{ IOException -> 0x0452 }
            java.lang.String r7 = "CONNECT"
            r8 = 0
            com.facetec.sdk.on$c r0 = r0.b((java.lang.String) r7, (com.facetec.sdk.om) r8)     // Catch:{ IOException -> 0x0452 }
            java.lang.String r7 = "Host"
            com.facetec.sdk.ol r8 = r9.f12443d     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.nm r8 = r8.e()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.oc r8 = r8.d()     // Catch:{ IOException -> 0x0452 }
            r10 = 1
            java.lang.String r8 = com.facetec.sdk.or.c((com.facetec.sdk.oc) r8, (boolean) r10)     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.on$c r0 = r0.a(r7, r8)     // Catch:{ IOException -> 0x0452 }
            java.lang.String r7 = "Proxy-Connection"
            java.lang.String r8 = "Keep-Alive"
            com.facetec.sdk.on$c r0 = r0.a(r7, r8)     // Catch:{ IOException -> 0x0452 }
            java.lang.String r7 = "User-Agent"
            java.lang.String r8 = com.facetec.sdk.os.b()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.on$c r0 = r0.a(r7, r8)     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.on r0 = r0.a()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.oo$e r7 = new com.facetec.sdk.oo$e     // Catch:{ IOException -> 0x0452 }
            r7.<init>()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.oo$e r7 = r7.d((com.facetec.sdk.on) r0)     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.oh r8 = com.facetec.sdk.oh.HTTP_1_1     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.oo$e r7 = r7.e((com.facetec.sdk.oh) r8)     // Catch:{ IOException -> 0x0452 }
            r8 = 407(0x197, float:5.7E-43)
            com.facetec.sdk.oo$e r7 = r7.c((int) r8)     // Catch:{ IOException -> 0x0452 }
            java.lang.String r10 = "Preemptive Authenticate"
            com.facetec.sdk.oo$e r7 = r7.c((java.lang.String) r10)     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.ok r10 = com.facetec.sdk.or.f12341e     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.oo$e r7 = r7.a((com.facetec.sdk.ok) r10)     // Catch:{ IOException -> 0x0452 }
            r10 = -1
            com.facetec.sdk.oo$e r7 = r7.a((long) r10)     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.oo$e r7 = r7.e((long) r10)     // Catch:{ IOException -> 0x0452 }
            java.lang.String r12 = "Proxy-Authenticate"
            java.lang.String r13 = "OkHttp-Preemptive"
            com.facetec.sdk.od$d r14 = r7.j     // Catch:{ IOException -> 0x0452 }
            r14.c(r12, r13)     // Catch:{ IOException -> 0x0452 }
            r7.c()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.ol r7 = r9.f12443d     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.nm r7 = r7.e()     // Catch:{ IOException -> 0x0452 }
            r7.a()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.oc r7 = r0.e()     // Catch:{ IOException -> 0x0452 }
            r9.e(r2, r3)     // Catch:{ IOException -> 0x0452 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0452 }
            java.lang.String r13 = "CONNECT "
            r12.<init>(r13)     // Catch:{ IOException -> 0x0452 }
            r13 = 1
            java.lang.String r7 = com.facetec.sdk.or.c((com.facetec.sdk.oc) r7, (boolean) r13)     // Catch:{ IOException -> 0x0452 }
            r12.append(r7)     // Catch:{ IOException -> 0x0452 }
            java.lang.String r7 = " HTTP/1.1"
            r12.append(r7)     // Catch:{ IOException -> 0x0452 }
            java.lang.String r7 = r12.toString()     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.ps r12 = new com.facetec.sdk.ps     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.qy r13 = r9.f12446g     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.ra r14 = r9.f12447h     // Catch:{ IOException -> 0x0452 }
            r15 = 0
            r12.<init>(r15, r15, r13, r14)     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.qy r13 = r9.f12446g     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.rn r13 = r13.d()     // Catch:{ IOException -> 0x0452 }
            long r14 = (long) r3     // Catch:{ IOException -> 0x0452 }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ IOException -> 0x0452 }
            r13.d(r14, r8)     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.ra r13 = r9.f12447h     // Catch:{ IOException -> 0x0452 }
            com.facetec.sdk.rn r13 = r13.d()     // Catch:{ IOException -> 0x0452 }
            r14 = r23
            long r10 = (long) r14
            r13.d(r10, r8)     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.od r10 = r0.a()     // Catch:{ IOException -> 0x0417 }
            r12.e(r10, r7)     // Catch:{ IOException -> 0x0417 }
            r12.c()     // Catch:{ IOException -> 0x0417 }
            r7 = 0
            com.facetec.sdk.oo$e r10 = r12.a((boolean) r7)     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.oo$e r0 = r10.d((com.facetec.sdk.on) r0)     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.oo r0 = r0.c()     // Catch:{ IOException -> 0x0417 }
            long r10 = com.facetec.sdk.pm.d((com.facetec.sdk.oo) r0)     // Catch:{ IOException -> 0x0417 }
            r18 = -1
            int r7 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r7 != 0) goto L_0x03e6
            r10 = 0
        L_0x03e6:
            com.facetec.sdk.rq r7 = r12.d(r10)     // Catch:{ IOException -> 0x0417 }
            r10 = 2147483647(0x7fffffff, float:NaN)
            com.facetec.sdk.or.e((com.facetec.sdk.rq) r7, (int) r10, (java.util.concurrent.TimeUnit) r8)     // Catch:{ IOException -> 0x0417 }
            r7.close()     // Catch:{ IOException -> 0x0417 }
            int r7 = r0.b()     // Catch:{ IOException -> 0x0417 }
            r8 = 200(0xc8, float:2.8E-43)
            if (r7 == r8) goto L_0x042c
            r8 = 407(0x197, float:5.7E-43)
            if (r7 == r8) goto L_0x041b
            java.io.IOException r7 = new java.io.IOException     // Catch:{ IOException -> 0x0417 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0417 }
            java.lang.String r10 = "Unexpected response code for CONNECT: "
            r8.<init>(r10)     // Catch:{ IOException -> 0x0417 }
            int r0 = r0.b()     // Catch:{ IOException -> 0x0417 }
            r8.append(r0)     // Catch:{ IOException -> 0x0417 }
            java.lang.String r0 = r8.toString()     // Catch:{ IOException -> 0x0417 }
            r7.<init>(r0)     // Catch:{ IOException -> 0x0417 }
            throw r7     // Catch:{ IOException -> 0x0417 }
        L_0x0417:
            r0 = move-exception
        L_0x0418:
            r12 = 0
            goto L_0x06d3
        L_0x041b:
            com.facetec.sdk.ol r0 = r9.f12443d     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.nm r0 = r0.e()     // Catch:{ IOException -> 0x0417 }
            r0.a()     // Catch:{ IOException -> 0x0417 }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0417 }
            java.lang.String r7 = "Failed to authenticate with proxy"
            r0.<init>(r7)     // Catch:{ IOException -> 0x0417 }
            throw r0     // Catch:{ IOException -> 0x0417 }
        L_0x042c:
            com.facetec.sdk.qy r0 = r9.f12446g     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.qx r0 = r0.c()     // Catch:{ IOException -> 0x0417 }
            boolean r0 = r0.a()     // Catch:{ IOException -> 0x0417 }
            if (r0 == 0) goto L_0x044a
            com.facetec.sdk.ra r0 = r9.f12447h     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.qx r0 = r0.c()     // Catch:{ IOException -> 0x0417 }
            boolean r0 = r0.a()     // Catch:{ IOException -> 0x0417 }
            if (r0 == 0) goto L_0x044a
            java.net.Socket r0 = r9.f12440a     // Catch:{ IOException -> 0x0417 }
            if (r0 != 0) goto L_0x045b
            goto L_0x061e
        L_0x044a:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0417 }
            java.lang.String r7 = "TLS tunnel buffered too many bytes!"
            r0.<init>(r7)     // Catch:{ IOException -> 0x0417 }
            throw r0     // Catch:{ IOException -> 0x0417 }
        L_0x0452:
            r0 = move-exception
            r14 = r23
            goto L_0x0418
        L_0x0456:
            r14 = r23
            r9.e(r2, r3)     // Catch:{ IOException -> 0x0417 }
        L_0x045b:
            com.facetec.sdk.ol r0 = r9.f12443d     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.nm r0 = r0.e()     // Catch:{ IOException -> 0x0417 }
            javax.net.ssl.SSLSocketFactory r0 = r0.h()     // Catch:{ IOException -> 0x0417 }
            if (r0 != 0) goto L_0x048e
            com.facetec.sdk.ol r0 = r9.f12443d     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.nm r0 = r0.e()     // Catch:{ IOException -> 0x0417 }
            java.util.List r0 = r0.e()     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.oh r7 = com.facetec.sdk.oh.H2_PRIOR_KNOWLEDGE     // Catch:{ IOException -> 0x0417 }
            boolean r0 = r0.contains(r7)     // Catch:{ IOException -> 0x0417 }
            if (r0 == 0) goto L_0x0485
            java.net.Socket r0 = r9.f12440a     // Catch:{ IOException -> 0x0417 }
            r9.f12444e = r0     // Catch:{ IOException -> 0x0417 }
            r9.f12448i = r7     // Catch:{ IOException -> 0x0417 }
            r9.e((int) r4)     // Catch:{ IOException -> 0x0417 }
        L_0x0482:
            r12 = 0
            goto L_0x0614
        L_0x0485:
            java.net.Socket r0 = r9.f12440a     // Catch:{ IOException -> 0x0417 }
            r9.f12444e = r0     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.oh r0 = com.facetec.sdk.oh.HTTP_1_1     // Catch:{ IOException -> 0x0417 }
            r9.f12448i = r0     // Catch:{ IOException -> 0x0417 }
            goto L_0x0482
        L_0x048e:
            com.facetec.sdk.ol r0 = r9.f12443d     // Catch:{ IOException -> 0x0417 }
            com.facetec.sdk.nm r0 = r0.e()     // Catch:{ IOException -> 0x0417 }
            javax.net.ssl.SSLSocketFactory r7 = r0.h()     // Catch:{ IOException -> 0x0417 }
            java.net.Socket r8 = r9.f12440a     // Catch:{ AssertionError -> 0x06b6, all -> 0x06b2 }
            com.facetec.sdk.oc r10 = r0.d()     // Catch:{ AssertionError -> 0x06b6, all -> 0x06b2 }
            java.lang.String r10 = r10.i()     // Catch:{ AssertionError -> 0x06b6, all -> 0x06b2 }
            com.facetec.sdk.oc r11 = r0.d()     // Catch:{ AssertionError -> 0x06b6, all -> 0x06b2 }
            int r11 = r11.h()     // Catch:{ AssertionError -> 0x06b6, all -> 0x06b2 }
            r12 = 1
            java.net.Socket r7 = r7.createSocket(r8, r10, r11, r12)     // Catch:{ AssertionError -> 0x06b6, all -> 0x06b2 }
            r8 = r7
            javax.net.ssl.SSLSocket r8 = (javax.net.ssl.SSLSocket) r8     // Catch:{ AssertionError -> 0x06b6, all -> 0x06b2 }
            int r7 = r5.f12432b     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            java.util.List<com.facetec.sdk.ns> r10 = r5.f12431a     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            int r10 = r10.size()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
        L_0x04ba:
            if (r7 >= r10) goto L_0x04da
            java.util.List<com.facetec.sdk.ns> r11 = r5.f12431a     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            java.lang.Object r11 = r11.get(r7)     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            com.facetec.sdk.ns r11 = (com.facetec.sdk.ns) r11     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            boolean r12 = r11.b(r8)     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            if (r12 == 0) goto L_0x04d7
            int r7 = r7 + 1
            r5.f12432b = r7     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            goto L_0x04db
        L_0x04cf:
            r0 = move-exception
            r12 = 0
            goto L_0x06c6
        L_0x04d3:
            r0 = move-exception
            r12 = 0
            goto L_0x06b9
        L_0x04d7:
            int r7 = r7 + 1
            goto L_0x04ba
        L_0x04da:
            r11 = 0
        L_0x04db:
            if (r11 == 0) goto L_0x0681
            int r7 = r5.f12432b     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
        L_0x04df:
            java.util.List<com.facetec.sdk.ns> r10 = r5.f12431a     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            int r10 = r10.size()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            if (r7 >= r10) goto L_0x04fa
            java.util.List<com.facetec.sdk.ns> r10 = r5.f12431a     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            java.lang.Object r10 = r10.get(r7)     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            com.facetec.sdk.ns r10 = (com.facetec.sdk.ns) r10     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            boolean r10 = r10.b(r8)     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            if (r10 == 0) goto L_0x04f7
            r7 = 1
            goto L_0x04fb
        L_0x04f7:
            int r7 = r7 + 1
            goto L_0x04df
        L_0x04fa:
            r7 = 0
        L_0x04fb:
            r5.f12433c = r7     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            com.facetec.sdk.op r7 = com.facetec.sdk.op.f12332d     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            boolean r10 = r5.f12434e     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            r7.d((com.facetec.sdk.ns) r11, (javax.net.ssl.SSLSocket) r8, (boolean) r10)     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            boolean r7 = r11.d()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            if (r7 == 0) goto L_0x051d
            com.facetec.sdk.qp r7 = com.facetec.sdk.qp.f()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            com.facetec.sdk.oc r10 = r0.d()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            java.lang.String r10 = r10.i()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            java.util.List r12 = r0.e()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            r7.b((javax.net.ssl.SSLSocket) r8, (java.lang.String) r10, (java.util.List<com.facetec.sdk.oh>) r12)     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
        L_0x051d:
            r8.startHandshake()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            javax.net.ssl.SSLSession r7 = r8.getSession()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            com.facetec.sdk.oe r10 = com.facetec.sdk.oe.d(r7)     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            javax.net.ssl.HostnameVerifier r12 = r0.f()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            com.facetec.sdk.oc r13 = r0.d()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            java.lang.String r13 = r13.i()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            boolean r7 = r12.verify(r13, r7)     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            if (r7 != 0) goto L_0x05b7
            java.util.List r7 = r10.c()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            boolean r10 = r7.isEmpty()     // Catch:{ AssertionError -> 0x04d3, all -> 0x04cf }
            if (r10 != 0) goto L_0x0595
            r12 = 0
            java.lang.Object r7 = r7.get(r12)     // Catch:{ AssertionError -> 0x0592 }
            java.security.cert.X509Certificate r7 = (java.security.cert.X509Certificate) r7     // Catch:{ AssertionError -> 0x0592 }
            javax.net.ssl.SSLPeerUnverifiedException r10 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ AssertionError -> 0x0592 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r13 = "Hostname "
            r11.<init>(r13)     // Catch:{ AssertionError -> 0x0592 }
            com.facetec.sdk.oc r0 = r0.d()     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = r0.i()     // Catch:{ AssertionError -> 0x0592 }
            r11.append(r0)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = " not verified:\n    certificate: "
            r11.append(r0)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = com.facetec.sdk.nq.c(r7)     // Catch:{ AssertionError -> 0x0592 }
            r11.append(r0)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = "\n    DN: "
            r11.append(r0)     // Catch:{ AssertionError -> 0x0592 }
            java.security.Principal r0 = r7.getSubjectDN()     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = r0.getName()     // Catch:{ AssertionError -> 0x0592 }
            r11.append(r0)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = "\n    subjectAltNames: "
            r11.append(r0)     // Catch:{ AssertionError -> 0x0592 }
            java.util.List r0 = com.facetec.sdk.qs.b(r7)     // Catch:{ AssertionError -> 0x0592 }
            r11.append(r0)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = r11.toString()     // Catch:{ AssertionError -> 0x0592 }
            r10.<init>(r0)     // Catch:{ AssertionError -> 0x0592 }
            throw r10     // Catch:{ AssertionError -> 0x0592 }
        L_0x058f:
            r0 = move-exception
            goto L_0x06c6
        L_0x0592:
            r0 = move-exception
            goto L_0x06b9
        L_0x0595:
            r12 = 0
            javax.net.ssl.SSLPeerUnverifiedException r7 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ AssertionError -> 0x0592 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r11 = "Hostname "
            r10.<init>(r11)     // Catch:{ AssertionError -> 0x0592 }
            com.facetec.sdk.oc r0 = r0.d()     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = r0.i()     // Catch:{ AssertionError -> 0x0592 }
            r10.append(r0)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = " not verified (no certificates)"
            r10.append(r0)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = r10.toString()     // Catch:{ AssertionError -> 0x0592 }
            r7.<init>(r0)     // Catch:{ AssertionError -> 0x0592 }
            throw r7     // Catch:{ AssertionError -> 0x0592 }
        L_0x05b7:
            r12 = 0
            com.facetec.sdk.nq r7 = r0.j()     // Catch:{ AssertionError -> 0x0592 }
            com.facetec.sdk.oc r0 = r0.d()     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = r0.i()     // Catch:{ AssertionError -> 0x0592 }
            java.util.List r13 = r10.c()     // Catch:{ AssertionError -> 0x0592 }
            r7.b(r0, r13)     // Catch:{ AssertionError -> 0x0592 }
            boolean r0 = r11.d()     // Catch:{ AssertionError -> 0x0592 }
            if (r0 == 0) goto L_0x05da
            com.facetec.sdk.qp r0 = com.facetec.sdk.qp.f()     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r0 = r0.a((javax.net.ssl.SSLSocket) r8)     // Catch:{ AssertionError -> 0x0592 }
            goto L_0x05db
        L_0x05da:
            r0 = 0
        L_0x05db:
            r9.f12444e = r8     // Catch:{ AssertionError -> 0x0592 }
            com.facetec.sdk.rq r7 = com.facetec.sdk.rl.a((java.net.Socket) r8)     // Catch:{ AssertionError -> 0x0592 }
            com.facetec.sdk.qy r7 = com.facetec.sdk.rl.c((com.facetec.sdk.rq) r7)     // Catch:{ AssertionError -> 0x0592 }
            r9.f12446g = r7     // Catch:{ AssertionError -> 0x0592 }
            java.net.Socket r7 = r9.f12444e     // Catch:{ AssertionError -> 0x0592 }
            com.facetec.sdk.ro r7 = com.facetec.sdk.rl.b((java.net.Socket) r7)     // Catch:{ AssertionError -> 0x0592 }
            com.facetec.sdk.ra r7 = com.facetec.sdk.rl.a((com.facetec.sdk.ro) r7)     // Catch:{ AssertionError -> 0x0592 }
            r9.f12447h = r7     // Catch:{ AssertionError -> 0x0592 }
            r9.f12442c = r10     // Catch:{ AssertionError -> 0x0592 }
            if (r0 == 0) goto L_0x05fc
            com.facetec.sdk.oh r0 = com.facetec.sdk.oh.a(r0)     // Catch:{ AssertionError -> 0x0592 }
            goto L_0x05fe
        L_0x05fc:
            com.facetec.sdk.oh r0 = com.facetec.sdk.oh.HTTP_1_1     // Catch:{ AssertionError -> 0x0592 }
        L_0x05fe:
            r9.f12448i = r0     // Catch:{ AssertionError -> 0x0592 }
            com.facetec.sdk.qp r0 = com.facetec.sdk.qp.f()     // Catch:{ IOException -> 0x0611 }
            r0.b((javax.net.ssl.SSLSocket) r8)     // Catch:{ IOException -> 0x0611 }
            com.facetec.sdk.oh r0 = r9.f12448i     // Catch:{ IOException -> 0x0611 }
            com.facetec.sdk.oh r7 = com.facetec.sdk.oh.HTTP_2     // Catch:{ IOException -> 0x0611 }
            if (r0 != r7) goto L_0x0614
            r9.e((int) r4)     // Catch:{ IOException -> 0x0611 }
            goto L_0x0614
        L_0x0611:
            r0 = move-exception
            goto L_0x06d3
        L_0x0614:
            com.facetec.sdk.ol r0 = r9.f12443d     // Catch:{ IOException -> 0x0611 }
            r0.d()     // Catch:{ IOException -> 0x0611 }
            com.facetec.sdk.ol r0 = r9.f12443d     // Catch:{ IOException -> 0x0611 }
            r0.c()     // Catch:{ IOException -> 0x0611 }
        L_0x061e:
            com.facetec.sdk.ol r0 = r9.f12443d
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0638
            java.net.Socket r0 = r9.f12440a
            if (r0 == 0) goto L_0x062b
            goto L_0x0638
        L_0x062b:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r2 = "Too many tunnel connections attempted: 21"
            r0.<init>(r2)
            com.facetec.sdk.pb r2 = new com.facetec.sdk.pb
            r2.<init>(r0)
            throw r2
        L_0x0638:
            com.facetec.sdk.qc r0 = r9.j
            if (r0 == 0) goto L_0x064c
            com.facetec.sdk.nr r2 = r9.f12441b
            monitor-enter(r2)
            com.facetec.sdk.qc r0 = r9.j     // Catch:{ all -> 0x0649 }
            int r0 = r0.c()     // Catch:{ all -> 0x0649 }
            r9.f12451m = r0     // Catch:{ all -> 0x0649 }
            monitor-exit(r2)     // Catch:{ all -> 0x0649 }
            goto L_0x064c
        L_0x0649:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L_0x064c:
            com.facetec.sdk.pd r0 = r20.f()
            com.facetec.sdk.ol r2 = r9.b()
            r0.c(r2)
            com.facetec.sdk.nr r2 = r1.f12482a
            monitor-enter(r2)
            r3 = 1
            r1.f12490k = r3     // Catch:{ all -> 0x0677 }
            com.facetec.sdk.op r0 = com.facetec.sdk.op.f12332d     // Catch:{ all -> 0x0677 }
            com.facetec.sdk.nr r3 = r1.f12482a     // Catch:{ all -> 0x0677 }
            r0.d(r3, r9)     // Catch:{ all -> 0x0677 }
            boolean r0 = r9.e()     // Catch:{ all -> 0x0677 }
            if (r0 == 0) goto L_0x0679
            com.facetec.sdk.op r0 = com.facetec.sdk.op.f12332d     // Catch:{ all -> 0x0677 }
            com.facetec.sdk.nr r3 = r1.f12482a     // Catch:{ all -> 0x0677 }
            com.facetec.sdk.nm r4 = r1.j     // Catch:{ all -> 0x0677 }
            java.net.Socket r8 = r0.d((com.facetec.sdk.nr) r3, (com.facetec.sdk.nm) r4, (com.facetec.sdk.pi) r1)     // Catch:{ all -> 0x0677 }
            com.facetec.sdk.pc r9 = r1.f12484c     // Catch:{ all -> 0x0677 }
            goto L_0x067a
        L_0x0677:
            r0 = move-exception
            goto L_0x067f
        L_0x0679:
            r8 = 0
        L_0x067a:
            monitor-exit(r2)     // Catch:{ all -> 0x0677 }
            com.facetec.sdk.or.b((java.net.Socket) r8)
            return r9
        L_0x067f:
            monitor-exit(r2)
            throw r0
        L_0x0681:
            r12 = 0
            java.net.UnknownServiceException r0 = new java.net.UnknownServiceException     // Catch:{ AssertionError -> 0x0592 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r10 = "Unable to find acceptable protocols. isFallback="
            r7.<init>(r10)     // Catch:{ AssertionError -> 0x0592 }
            boolean r10 = r5.f12434e     // Catch:{ AssertionError -> 0x0592 }
            r7.append(r10)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r10 = ", modes="
            r7.append(r10)     // Catch:{ AssertionError -> 0x0592 }
            java.util.List<com.facetec.sdk.ns> r10 = r5.f12431a     // Catch:{ AssertionError -> 0x0592 }
            r7.append(r10)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r10 = ", supported protocols="
            r7.append(r10)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String[] r10 = r8.getEnabledProtocols()     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r10 = java.util.Arrays.toString(r10)     // Catch:{ AssertionError -> 0x0592 }
            r7.append(r10)     // Catch:{ AssertionError -> 0x0592 }
            java.lang.String r7 = r7.toString()     // Catch:{ AssertionError -> 0x0592 }
            r0.<init>(r7)     // Catch:{ AssertionError -> 0x0592 }
            throw r0     // Catch:{ AssertionError -> 0x0592 }
        L_0x06b2:
            r0 = move-exception
            r12 = 0
            r8 = 0
            goto L_0x06c6
        L_0x06b6:
            r0 = move-exception
            r12 = 0
            r8 = 0
        L_0x06b9:
            boolean r7 = com.facetec.sdk.or.b((java.lang.AssertionError) r0)     // Catch:{ all -> 0x058f }
            if (r7 == 0) goto L_0x06c5
            java.io.IOException r7 = new java.io.IOException     // Catch:{ all -> 0x058f }
            r7.<init>(r0)     // Catch:{ all -> 0x058f }
            throw r7     // Catch:{ all -> 0x058f }
        L_0x06c5:
            throw r0     // Catch:{ all -> 0x058f }
        L_0x06c6:
            if (r8 == 0) goto L_0x06cf
            com.facetec.sdk.qp r7 = com.facetec.sdk.qp.f()     // Catch:{ IOException -> 0x0611 }
            r7.b((javax.net.ssl.SSLSocket) r8)     // Catch:{ IOException -> 0x0611 }
        L_0x06cf:
            com.facetec.sdk.or.b((java.net.Socket) r8)     // Catch:{ IOException -> 0x0611 }
            throw r0     // Catch:{ IOException -> 0x0611 }
        L_0x06d3:
            java.net.Socket r7 = r9.f12444e
            com.facetec.sdk.or.b((java.net.Socket) r7)
            java.net.Socket r7 = r9.f12440a
            com.facetec.sdk.or.b((java.net.Socket) r7)
            r7 = 0
            r9.f12444e = r7
            r9.f12440a = r7
            r9.f12446g = r7
            r9.f12447h = r7
            r9.f12442c = r7
            r9.f12448i = r7
            r9.j = r7
            com.facetec.sdk.ol r8 = r9.f12443d
            r8.d()
            com.facetec.sdk.ol r8 = r9.f12443d
            r8.c()
            if (r6 != 0) goto L_0x06fe
            com.facetec.sdk.pb r6 = new com.facetec.sdk.pb
            r6.<init>(r0)
            goto L_0x0705
        L_0x06fe:
            java.io.IOException r8 = r6.f12438c
            com.facetec.sdk.or.d(r8, r0)
            r6.f12437a = r0
        L_0x0705:
            if (r25 == 0) goto L_0x0732
            r8 = 1
            r5.f12434e = r8
            boolean r10 = r5.f12433c
            if (r10 == 0) goto L_0x0732
            boolean r10 = r0 instanceof java.net.ProtocolException
            if (r10 != 0) goto L_0x0732
            boolean r10 = r0 instanceof java.io.InterruptedIOException
            if (r10 != 0) goto L_0x0732
            boolean r10 = r0 instanceof javax.net.ssl.SSLHandshakeException
            if (r10 == 0) goto L_0x0722
            java.lang.Throwable r11 = r0.getCause()
            boolean r11 = r11 instanceof java.security.cert.CertificateException
            if (r11 != 0) goto L_0x0732
        L_0x0722:
            boolean r11 = r0 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r11 != 0) goto L_0x0732
            if (r10 != 0) goto L_0x02f5
            boolean r10 = r0 instanceof javax.net.ssl.SSLProtocolException
            if (r10 != 0) goto L_0x02f5
            boolean r0 = r0 instanceof javax.net.ssl.SSLException
            if (r0 == 0) goto L_0x0732
            goto L_0x02f5
        L_0x0732:
            throw r6
        L_0x0733:
            com.facetec.sdk.pb r0 = new com.facetec.sdk.pb
            java.net.UnknownServiceException r2 = new java.net.UnknownServiceException
            java.lang.String r3 = "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"
            r2.<init>(r3)
            r0.<init>(r2)
            throw r0
        L_0x0740:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "already connected"
            r0.<init>(r2)
            throw r0
        L_0x0748:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x023e }
            java.lang.String r2 = "Canceled"
            r0.<init>(r2)     // Catch:{ all -> 0x023e }
            throw r0     // Catch:{ all -> 0x023e }
        L_0x0750:
            monitor-exit(r5)
            throw r0
        L_0x0752:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "Canceled"
            r0.<init>(r2)     // Catch:{ all -> 0x002a }
            throw r0     // Catch:{ all -> 0x002a }
        L_0x075a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "codec != null"
            r0.<init>(r2)     // Catch:{ all -> 0x002a }
            throw r0     // Catch:{ all -> 0x002a }
        L_0x0762:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "released"
            r0.<init>(r2)     // Catch:{ all -> 0x002a }
            throw r0     // Catch:{ all -> 0x002a }
        L_0x076a:
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pi.d(int, int, int, int, boolean):com.facetec.sdk.pc");
    }

    public final void e(pc pcVar, boolean z9) {
        if (!f12477i && !Thread.holdsLock(this.f12482a)) {
            throw new AssertionError();
        } else if (this.f12484c == null) {
            this.f12484c = pcVar;
            this.f12490k = z9;
            pcVar.f12450l.add(new c(this, this.f12494o));
        } else {
            throw new IllegalStateException();
        }
    }

    public final void b(boolean z9, pg pgVar, IOException iOException) {
        Socket e9;
        boolean z10;
        synchronized (this.f12482a) {
            if (pgVar != null) {
                try {
                    if (pgVar == this.f12488g) {
                        if (!z9) {
                            this.f12484c.f12452o++;
                        }
                        e9 = e(z9, false, true);
                        z10 = this.f12491l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            StringBuilder sb = new StringBuilder("expected ");
            sb.append(this.f12488g);
            sb.append(" but was ");
            sb.append(pgVar);
            throw new IllegalStateException(sb.toString());
        }
        or.b(e9);
        no noVar = this.f12483b;
        if (iOException != null) {
            op.f12332d.c(noVar, iOException);
        } else if (z10) {
            op.f12332d.c(noVar, (IOException) null);
        }
    }

    public final boolean e() {
        if (this.f12486e != null) {
            return true;
        }
        pe.c cVar = this.f12487f;
        return (cVar != null && cVar.d()) || this.f12493n.c();
    }

    public final synchronized pc b() {
        return this.f12484c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0080 A[Catch:{ all -> 0x001a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.io.IOException r10) {
        /*
            r9 = this;
            com.facetec.sdk.nr r0 = r9.f12482a
            monitor-enter(r0)
            boolean r1 = r10 instanceof com.facetec.sdk.qg     // Catch:{ all -> 0x001a }
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0023
            com.facetec.sdk.qg r10 = (com.facetec.sdk.qg) r10     // Catch:{ all -> 0x001a }
            com.facetec.sdk.pv r10 = r10.f12841d     // Catch:{ all -> 0x001a }
            com.facetec.sdk.pv r1 = com.facetec.sdk.pv.REFUSED_STREAM     // Catch:{ all -> 0x001a }
            if (r10 != r1) goto L_0x001c
            int r10 = r9.f12492m     // Catch:{ all -> 0x001a }
            int r10 = r10 + r3
            r9.f12492m = r10     // Catch:{ all -> 0x001a }
            if (r10 <= r3) goto L_0x0077
            goto L_0x0073
        L_0x001a:
            r10 = move-exception
            goto L_0x0087
        L_0x001c:
            com.facetec.sdk.pv r1 = com.facetec.sdk.pv.CANCEL     // Catch:{ all -> 0x001a }
            if (r10 == r1) goto L_0x0077
            r9.f12486e = r2     // Catch:{ all -> 0x001a }
            goto L_0x0075
        L_0x0023:
            com.facetec.sdk.pc r1 = r9.f12484c     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x0077
            boolean r1 = r1.e()     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x0031
            boolean r1 = r10 instanceof com.facetec.sdk.pu     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x0077
        L_0x0031:
            com.facetec.sdk.pc r1 = r9.f12484c     // Catch:{ all -> 0x001a }
            int r1 = r1.f12452o     // Catch:{ all -> 0x001a }
            if (r1 != 0) goto L_0x0075
            com.facetec.sdk.ol r1 = r9.f12486e     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x0073
            if (r10 == 0) goto L_0x0073
            com.facetec.sdk.pe r5 = r9.f12493n     // Catch:{ all -> 0x001a }
            java.net.Proxy r6 = r1.c()     // Catch:{ all -> 0x001a }
            java.net.Proxy$Type r6 = r6.type()     // Catch:{ all -> 0x001a }
            java.net.Proxy$Type r7 = java.net.Proxy.Type.DIRECT     // Catch:{ all -> 0x001a }
            if (r6 == r7) goto L_0x006e
            com.facetec.sdk.nm r6 = r5.f12459b     // Catch:{ all -> 0x001a }
            java.net.ProxySelector r6 = r6.b()     // Catch:{ all -> 0x001a }
            if (r6 == 0) goto L_0x006e
            com.facetec.sdk.nm r6 = r5.f12459b     // Catch:{ all -> 0x001a }
            java.net.ProxySelector r6 = r6.b()     // Catch:{ all -> 0x001a }
            com.facetec.sdk.nm r7 = r5.f12459b     // Catch:{ all -> 0x001a }
            com.facetec.sdk.oc r7 = r7.d()     // Catch:{ all -> 0x001a }
            java.net.URI r7 = r7.d()     // Catch:{ all -> 0x001a }
            java.net.Proxy r8 = r1.c()     // Catch:{ all -> 0x001a }
            java.net.SocketAddress r8 = r8.address()     // Catch:{ all -> 0x001a }
            r6.connectFailed(r7, r8, r10)     // Catch:{ all -> 0x001a }
        L_0x006e:
            com.facetec.sdk.pd r10 = r5.f12462e     // Catch:{ all -> 0x001a }
            r10.b(r1)     // Catch:{ all -> 0x001a }
        L_0x0073:
            r9.f12486e = r2     // Catch:{ all -> 0x001a }
        L_0x0075:
            r10 = 1
            goto L_0x0078
        L_0x0077:
            r10 = 0
        L_0x0078:
            java.net.Socket r10 = r9.e(r10, r4, r3)     // Catch:{ all -> 0x001a }
            com.facetec.sdk.pc r1 = r9.f12484c     // Catch:{ all -> 0x001a }
            if (r1 != 0) goto L_0x0082
            boolean r1 = r9.f12490k     // Catch:{ all -> 0x001a }
        L_0x0082:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            com.facetec.sdk.or.b((java.net.Socket) r10)
            return
        L_0x0087:
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pi.b(java.io.IOException):void");
    }

    private void b(pc pcVar) {
        int size = pcVar.f12450l.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (pcVar.f12450l.get(i6).get() == this) {
                pcVar.f12450l.remove(i6);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public final void d() {
        Socket e9;
        synchronized (this.f12482a) {
            e9 = e(true, false, false);
        }
        or.b(e9);
    }
}
