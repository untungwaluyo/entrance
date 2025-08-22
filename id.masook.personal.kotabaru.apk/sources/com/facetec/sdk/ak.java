package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.facebook.stetho.websocket.CloseCodes;
import com.facetec.sdk.ah;
import com.facetec.sdk.bu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

final class ak extends ah implements Camera.AutoFocusCallback, Camera.ErrorCallback, Camera.PreviewCallback {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: J  reason: collision with root package name */
    private static boolean f9676J;

    /* renamed from: K  reason: collision with root package name */
    private static char[] f9677K;

    /* renamed from: L  reason: collision with root package name */
    private static boolean f9678L;

    /* renamed from: M  reason: collision with root package name */
    private static /* synthetic */ boolean f9679M = true;

    /* renamed from: N  reason: collision with root package name */
    private static int f9680N;
    private static int Q = 1;

    /* renamed from: R  reason: collision with root package name */
    private static int f9681R = 0;

    /* renamed from: A  reason: collision with root package name */
    private boolean f9682A = false;

    /* renamed from: B  reason: collision with root package name */
    private boolean f9683B = false;

    /* renamed from: C  reason: collision with root package name */
    private String f9684C = "";

    /* renamed from: D  reason: collision with root package name */
    private final Handler f9685D = new Handler(Looper.getMainLooper());

    /* renamed from: E  reason: collision with root package name */
    private final Camera.AutoFocusMoveCallback f9686E = new I(this);

    /* renamed from: F  reason: collision with root package name */
    private final AtomicBoolean f9687F = new AtomicBoolean(false);

    /* renamed from: G  reason: collision with root package name */
    private long f9688G = -1;

    /* renamed from: H  reason: collision with root package name */
    private boolean f9689H = false;

    /* renamed from: I  reason: collision with root package name */
    private final Camera.AutoFocusCallback f9690I = new J(this);

    /* renamed from: k  reason: collision with root package name */
    al f9691k = null;

    /* renamed from: m  reason: collision with root package name */
    boolean f9692m = false;

    /* renamed from: p  reason: collision with root package name */
    private final Handler f9693p;

    /* renamed from: q  reason: collision with root package name */
    private Camera f9694q = null;

    /* renamed from: r  reason: collision with root package name */
    private boolean f9695r = false;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public final WeakReference<bg> f9696s;

    /* renamed from: t  reason: collision with root package name */
    private b f9697t = new b();
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f9698u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f9699v = false;

    /* renamed from: w  reason: collision with root package name */
    private final C0475f f9700w;
    /* access modifiers changed from: private */
    public SurfaceHolder x;

    /* renamed from: y  reason: collision with root package name */
    private int f9701y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f9702z = false;

    public class b implements SurfaceHolder.Callback {
        public b() {
        }

        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i6, int i9, int i10) {
        }

        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            SurfaceHolder unused = ak.this.x = surfaceHolder;
            ak.this.f9693p.post(new H(ak.this, 0));
        }

        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            ak.this.m();
            bf bfVar = (bf) ak.this.f9696s.get();
            if (bfVar != null && bfVar.f10003F && surfaceHolder != null && surfaceHolder.getSurface() != null) {
                surfaceHolder.removeCallback(this);
                surfaceHolder.getSurface().release();
                boolean unused = ak.this.f9698u = false;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r6, int r7, short r8) {
        /*
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r0 = $$a
            int r7 = r7 * 7
            int r7 = r7 + 66
            int r8 = r8 * 3
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L_0x0019
            r3 = r0
            r4 = 0
            r0 = r8
            goto L_0x002d
        L_0x0019:
            r3 = 0
        L_0x001a:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L_0x0027
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0027:
            byte r3 = r0[r6]
            r5 = r0
            r0 = r7
            r7 = r3
            r3 = r5
        L_0x002d:
            int r6 = r6 + 1
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r3
            r3 = r4
            goto L_0x001a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ak.$$c(byte, int, short):java.lang.String");
    }

    static {
        init$0();
        o();
    }

    private ak(Activity activity) {
        this.f9696s = new WeakReference<>((bg) activity);
        HandlerThread handlerThread = new HandlerThread("CameraHandlerThread");
        handlerThread.start();
        this.f9693p = new Handler(handlerThread.getLooper());
        this.f9700w = new C0475f(activity);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v26, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v27, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void O(java.lang.String r21, int[] r22, int r23, java.lang.String r24, java.lang.Object[] r25) {
        /*
            r0 = r22
            r1 = r24
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x000e
            java.lang.String r5 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r5)
        L_0x000e:
            byte[] r1 = (byte[]) r1
            if (r21 == 0) goto L_0x0017
            char[] r5 = r21.toCharArray()
            goto L_0x0019
        L_0x0017:
            r5 = r21
        L_0x0019:
            char[] r5 = (char[]) r5
            com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
            r6.<init>()
            char[] r7 = f9677K
            if (r7 == 0) goto L_0x008b
            int r9 = r7.length
            char[] r10 = new char[r9]
            r11 = 0
        L_0x0028:
            if (r11 >= r9) goto L_0x008a
            char r12 = r7[r11]
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x0075 }
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x0075 }
            r13[r3] = r12     // Catch:{ all -> 0x0075 }
            r12 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
            java.lang.Object r12 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x0075 }
            if (r12 != 0) goto L_0x0078
            int r12 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x0075 }
            int r14 = r12 + 23
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0075 }
            int r12 = r12 >> 16
            int r12 = r12 + 7054
            char r15 = (char) r12     // Catch:{ all -> 0x0075 }
            r12 = 0
            float r16 = android.util.TypedValue.complexToFraction(r3, r12, r12)     // Catch:{ all -> 0x0075 }
            int r12 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            int r12 = r12 + 1710
            int r16 = $$b     // Catch:{ all -> 0x0075 }
            int r2 = r16 + -4
            byte r2 = (byte) r2     // Catch:{ all -> 0x0075 }
            byte r8 = (byte) r2     // Catch:{ all -> 0x0075 }
            byte r3 = (byte) r8     // Catch:{ all -> 0x0075 }
            java.lang.String r19 = $$c(r2, r8, r3)     // Catch:{ all -> 0x0075 }
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x0075 }
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0075 }
            r8 = 0
            r2[r8] = r3     // Catch:{ all -> 0x0075 }
            r17 = 327672258(0x1387e1c2, float:3.4301405E-27)
            r18 = 0
            r16 = r12
            r20 = r2
            java.lang.Object r12 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x0075 }
            goto L_0x0078
        L_0x0075:
            r0 = move-exception
            goto L_0x01f0
        L_0x0078:
            java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x0075 }
            r2 = 0
            java.lang.Object r3 = r12.invoke(r2, r13)     // Catch:{ all -> 0x0075 }
            java.lang.Character r3 = (java.lang.Character) r3     // Catch:{ all -> 0x0075 }
            char r2 = r3.charValue()     // Catch:{ all -> 0x0075 }
            r10[r11] = r2
            int r11 = r11 + r4
            r3 = 0
            goto L_0x0028
        L_0x008a:
            r7 = r10
        L_0x008b:
            int r2 = f9680N
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0075 }
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x0075 }
            r8 = 0
            r3[r8] = r2     // Catch:{ all -> 0x0075 }
            r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0075 }
            r9 = 0
            if (r2 != 0) goto L_0x00ca
            java.lang.String r2 = ""
            int r2 = android.text.TextUtils.getOffsetAfter(r2, r8)     // Catch:{ all -> 0x0075 }
            int r11 = r2 + 24
            long r12 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0075 }
            int r2 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            int r2 = r2 + 10664
            char r12 = (char) r2     // Catch:{ all -> 0x0075 }
            int r2 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x0075 }
            int r13 = r2 + 237
            java.lang.String r16 = "D"
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x0075 }
            java.lang.Class r14 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0075 }
            r2[r8] = r14     // Catch:{ all -> 0x0075 }
            r14 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
            r15 = 0
            r17 = r2
            java.lang.Object r2 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0075 }
        L_0x00ca:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0075 }
            r8 = 0
            java.lang.Object r2 = r2.invoke(r8, r3)     // Catch:{ all -> 0x0075 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0075 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0075 }
            boolean r3 = f9676J
            r8 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Class<java.lang.Object> r11 = java.lang.Object.class
            if (r3 == 0) goto L_0x014e
            int r0 = r1.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r3 = 0
            r6.f11811a = r3
        L_0x00e8:
            int r3 = r6.f11811a
            int r5 = r6.f11812c
            if (r3 >= r5) goto L_0x0145
            int r5 = r5 - r4
            int r5 = r5 - r3
            byte r5 = r1[r5]
            int r5 = r5 + r23
            char r5 = r7[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r0[r3] = r5
            r3 = 2
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x0075 }
            r5[r4] = r6     // Catch:{ all -> 0x0075 }
            r3 = 0
            r5[r3] = r6     // Catch:{ all -> 0x0075 }
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0075 }
            if (r9 != 0) goto L_0x013e
            int r9 = android.graphics.Color.rgb(r3, r3, r3)     // Catch:{ all -> 0x0075 }
            r10 = 16777240(0x1000018, float:2.3509954E-38)
            int r12 = r9 + r10
            int r9 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x0075 }
            char r13 = (char) r9     // Catch:{ all -> 0x0075 }
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)     // Catch:{ all -> 0x0075 }
            int r14 = r9 + 1489
            int r3 = $$b     // Catch:{ all -> 0x0075 }
            int r3 = r3 + -4
            byte r3 = (byte) r3     // Catch:{ all -> 0x0075 }
            int r9 = r3 + 1
            byte r9 = (byte) r9     // Catch:{ all -> 0x0075 }
            int r10 = r9 + -1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0075 }
            java.lang.String r17 = $$c(r3, r9, r10)     // Catch:{ all -> 0x0075 }
            r3 = 2
            java.lang.Class[] r9 = new java.lang.Class[r3]     // Catch:{ all -> 0x0075 }
            r3 = 0
            r9[r3] = r11     // Catch:{ all -> 0x0075 }
            r9[r4] = r11     // Catch:{ all -> 0x0075 }
            r15 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r16 = 0
            r18 = r9
            java.lang.Object r9 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0075 }
        L_0x013e:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0075 }
            r3 = 0
            r9.invoke(r3, r5)     // Catch:{ all -> 0x0075 }
            goto L_0x00e8
        L_0x0145:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r3 = 0
            r25[r3] = r1
            return
        L_0x014e:
            r3 = 0
            boolean r1 = f9678L
            if (r1 == 0) goto L_0x01cc
            int r0 = r5.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r3
        L_0x015a:
            int r1 = r6.f11811a
            int r3 = r6.f11812c
            if (r1 >= r3) goto L_0x01c3
            int r3 = r3 - r4
            int r3 = r3 - r1
            char r3 = r5[r3]
            int r3 = r3 - r23
            char r3 = r7[r3]
            int r3 = r3 - r2
            char r3 = (char) r3
            r0[r1] = r3
            r1 = 2
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0075 }
            r3[r4] = r6     // Catch:{ all -> 0x0075 }
            r1 = 0
            r3[r1] = r6     // Catch:{ all -> 0x0075 }
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0075 }
            if (r1 != 0) goto L_0x01b8
            long r12 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0075 }
            r14 = -1
            int r1 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r12 = r1 + 23
            long r13 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0075 }
            int r1 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            int r1 = 1 - r1
            char r13 = (char) r1     // Catch:{ all -> 0x0075 }
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0075 }
            int r1 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            int r14 = r1 + 1488
            int r1 = $$b     // Catch:{ all -> 0x0075 }
            int r1 = r1 + -4
            byte r1 = (byte) r1     // Catch:{ all -> 0x0075 }
            int r15 = r1 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x0075 }
            int r8 = r15 + -1
            byte r8 = (byte) r8     // Catch:{ all -> 0x0075 }
            java.lang.String r17 = $$c(r1, r15, r8)     // Catch:{ all -> 0x0075 }
            r8 = 2
            java.lang.Class[] r1 = new java.lang.Class[r8]     // Catch:{ all -> 0x0075 }
            r15 = 0
            r1[r15] = r11     // Catch:{ all -> 0x0075 }
            r1[r4] = r11     // Catch:{ all -> 0x0075 }
            r15 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r16 = 0
            r18 = r1
            java.lang.Object r1 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0075 }
            goto L_0x01b9
        L_0x01b8:
            r8 = 2
        L_0x01b9:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0075 }
            r12 = 0
            r1.invoke(r12, r3)     // Catch:{ all -> 0x0075 }
            r8 = 2077780618(0x7bd86a8a, float:2.247394E36)
            goto L_0x015a
        L_0x01c3:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r3 = 0
            r25[r3] = r1
            return
        L_0x01cc:
            int r1 = r0.length
            r6.f11812c = r1
            char[] r1 = new char[r1]
        L_0x01d1:
            r6.f11811a = r3
            int r3 = r6.f11811a
            int r5 = r6.f11812c
            if (r3 >= r5) goto L_0x01e7
            int r5 = r5 - r4
            int r5 = r5 - r3
            r5 = r0[r5]
            int r5 = r5 - r23
            char r5 = r7[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r1[r3] = r5
            int r3 = r3 + r4
            goto L_0x01d1
        L_0x01e7:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r25[r1] = r0
            return
        L_0x01f0:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01f7
            throw r1
        L_0x01f7:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ak.O(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{35, -112, -86, -7};
        $$b = 4;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() {
        try {
            r();
        } catch (Exception e9) {
            C0493o.d(e9);
            ba.d(e9.getMessage());
            e(e9.getMessage());
        }
    }

    public final void b() {
    }

    public final void c() {
    }

    public final void d() {
        m();
    }

    public final void f() {
        this.f9687F.set(true);
    }

    public final void k() {
        if (!this.f9698u) {
            this.f9700w.getHolder().addCallback(this.f9697t);
            this.f9698u = true;
        }
    }

    public final void onAutoFocus(boolean z9, Camera camera) {
    }

    public final void onError(int i6, Camera camera) {
        if (i6 == 100) {
            try {
                m();
                r();
            } catch (Exception e9) {
                C0493o.d(e9);
                StringBuilder sb = new StringBuilder("Legacy camera error during cleanup and setup camera: ");
                sb.append(e9.getMessage());
                e(sb.toString());
            }
        } else {
            bf bfVar = (bf) this.f9696s.get();
            if (!bfVar.s() || i6 != 2) {
                try {
                    throw new RuntimeException("Legacy camera error: ".concat(String.valueOf(i6)));
                } catch (Exception e10) {
                    C0493o.d(e10);
                    e("Legacy camera error with code: ".concat(String.valueOf(i6)));
                }
            } else {
                C0497q.d((Context) bfVar, C0469c.CAMERA_EVICTED_CONTEXT_SWITCH, (String) null, (Throwable) null);
            }
        }
    }

    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        bn bnVar;
        if (this.j && !ah.f9633a) {
            av.b("CLFFT");
        }
        this.f9649i = true;
        ah.i();
        bf bfVar = (bf) this.f9696s.get();
        if (bfVar != null && bfVar.f10051c != null) {
            if (this.f9687F.getAndSet(false)) {
                db.e(new D(this, Thread.currentThread().getStackTrace(), 2));
            }
            boolean z9 = ah.f9633a;
            if (!z9 || (bnVar = bfVar.f9998A) == null || !bnVar.f10167m) {
                if (!z9) {
                    ch chVar = bfVar.f10051c;
                    al alVar = this.f9691k;
                    chVar.a(bArr, alVar.f9706b, alVar.f9707c, this.f9701y, Boolean.FALSE);
                }
                this.j = false;
                return;
            }
            ch chVar2 = bfVar.f10051c;
            al alVar2 = this.f9691k;
            chVar2.a(bArr, alVar2.f9706b, alVar2.f9707c, this.f9701y, Boolean.FALSE);
        }
    }

    private static int d(int i6) {
        int round = Math.round(150.0f);
        if (Math.abs(i6) + round > 1000) {
            return i6 > 0 ? CloseCodes.NORMAL_CLOSURE - round : round - 1000;
        }
        return i6 - round;
    }

    /* access modifiers changed from: private */
    public synchronized void m() {
        Camera camera = this.f9694q;
        if (camera != null) {
            try {
                camera.cancelAutoFocus();
                b(true);
                this.f9694q.setPreviewCallback((Camera.PreviewCallback) null);
                this.f9694q.release();
            } catch (Exception e9) {
                try {
                    ba.d(e9.getMessage());
                } catch (Throwable th) {
                    this.f9694q = null;
                    throw th;
                }
            }
            this.f9694q = null;
        }
        Handler handler = this.f9693p;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
    }

    public static synchronized al n() {
        al c9;
        synchronized (ak.class) {
            Camera a3 = a(new Camera.CameraInfo());
            c9 = c(a3);
            a3.stopPreview();
            a3.release();
        }
        return c9;
    }

    public static void o() {
        f9677K = new char[]{2986, 2979, 2966, 3054, 2984, 2990, 2981, 2993, 2971, 2961, 2960, 2983, 2991, 2989, 2992, 2987};
        f9680N = 11143708;
        f9678L = true;
        f9676J = true;
    }

    private boolean p() {
        String str = this.f9684C;
        return str == "continuous-picture" || str == "continuous-video";
    }

    private void q() {
        if (this.f9694q != null && !this.f9684C.isEmpty()) {
            try {
                Camera.Parameters parameters = this.f9694q.getParameters();
                parameters.setFocusMode(this.f9684C);
                if (parameters.getMaxNumFocusAreas() > 0) {
                    parameters.setFocusAreas((List) null);
                }
                if (parameters.getMaxNumMeteringAreas() > 0) {
                    parameters.setMeteringAreas((List) null);
                }
                this.f9694q.setParameters(parameters);
                b(false);
            } catch (Exception e9) {
                e9.getMessage();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(42:12|13|(2:15|(1:17)(39:18|22|(7:24|(5:27|(3:(2:35|170)|36|28)|169|37|25)|168|38|(1:(1:41)(2:42|44))|43|44)|45|(2:47|(1:49)(37:50|(1:52)(1:53)|54|(2:56|(2:61|62)(1:60))|64|(30:(1:(2:68|(1:71))(1:72))(1:73)|74|(2:78|(1:80))|81|(1:(1:84)(19:85|86|88|(5:94|(2:95|(2:97|(1:174)(2:176|101))(2:175|102))|103|(1:105)|106)|107|(2:112|(1:114)(2:115|(1:117)(2:118|(1:120)(1:121))))(1:111)|(2:123|(1:127))|128|(1:130)|131|(1:133)|134|(4:136|(4:138|(1:142)|143|(1:147))|148|(1:152))|153|(2:155|156)|157|158|159|160))|87|86|88|90|92|94|(3:95|(0)(0)|174)|103|(0)|106|107|(0)(0)|(0)|128|(0)|131|(0)|134|(0)|153|(0)|157|158|159|160)|70|74|78|(0)|81|(0)|87|86|88|90|92|94|(3:95|(0)(0)|174)|103|(0)|106|107|(0)(0)|(0)|128|(0)|131|(0)|134|(0)|153|(0)|157|158|159|160))|63|64|(0)|70|74|78|(0)|81|(0)|87|86|88|90|92|94|(3:95|(0)(0)|174)|103|(0)|106|107|(0)(0)|(0)|128|(0)|131|(0)|134|(0)|153|(0)|157|158|159|160))|21|22|(0)|45|(0)|63|64|(0)|70|74|78|(0)|81|(0)|87|86|88|90|92|94|(3:95|(0)(0)|174)|103|(0)|106|107|(0)(0)|(0)|128|(0)|131|(0)|134|(0)|153|(0)|157|158|159|160) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:157:0x02c5 */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01c5 A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01fb A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x01fe A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0222 A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x023e A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0247 A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0260 A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x02c0 A[SYNTHETIC, Splitter:B:155:0x02c0] */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x018b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0043 A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x009e A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00ef A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0121 A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0139 A[Catch:{ all -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0172 A[Catch:{ all -> 0x002f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void r() {
        /*
            r12 = this;
            monitor-enter(r12)
            java.lang.ref.WeakReference<com.facetec.sdk.bg> r0 = r12.f9696s     // Catch:{ all -> 0x002f }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x002f }
            com.facetec.sdk.bg r0 = (com.facetec.sdk.bg) r0     // Catch:{ all -> 0x002f }
            if (r0 != 0) goto L_0x000d
            monitor-exit(r12)
            return
        L_0x000d:
            r1 = 0
            r12.f9692m = r1     // Catch:{ all -> 0x002f }
            r12.f9699v = r1     // Catch:{ all -> 0x002f }
            r12.f9695r = r1     // Catch:{ all -> 0x002f }
            android.hardware.Camera r2 = r12.f9694q     // Catch:{ all -> 0x002f }
            if (r2 == 0) goto L_0x001a
            monitor-exit(r12)
            return
        L_0x001a:
            android.hardware.Camera$CameraInfo r2 = new android.hardware.Camera$CameraInfo     // Catch:{ all -> 0x002f }
            r2.<init>()     // Catch:{ all -> 0x002f }
            boolean r3 = com.facetec.sdk.ah.f9634b     // Catch:{ all -> 0x002f }
            if (r3 != 0) goto L_0x0032
            boolean r3 = com.facetec.sdk.bd.f9994h     // Catch:{ all -> 0x002f }
            if (r3 == 0) goto L_0x0028
            goto L_0x0032
        L_0x0028:
            android.hardware.Camera r3 = b((android.content.Context) r0, (android.hardware.Camera.CameraInfo) r2)     // Catch:{ all -> 0x002f }
            r12.f9694q = r3     // Catch:{ all -> 0x002f }
            goto L_0x0038
        L_0x002f:
            r0 = move-exception
            goto L_0x02db
        L_0x0032:
            android.hardware.Camera r3 = a((android.hardware.Camera.CameraInfo) r2)     // Catch:{ all -> 0x002f }
            r12.f9694q = r3     // Catch:{ all -> 0x002f }
        L_0x0038:
            android.hardware.Camera r3 = r12.f9694q     // Catch:{ all -> 0x002f }
            r3.setErrorCallback(r12)     // Catch:{ all -> 0x002f }
            boolean r3 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x002f }
            r4 = 1
            r5 = 2
            if (r3 != 0) goto L_0x009a
            android.hardware.Camera r3 = r12.f9694q     // Catch:{ all -> 0x002f }
            android.hardware.Camera$Parameters r3 = r3.getParameters()     // Catch:{ all -> 0x002f }
            java.util.List r3 = r3.getSupportedPreviewSizes()     // Catch:{ all -> 0x002f }
            r6 = 0
            r7 = 0
        L_0x004f:
            int r8 = r3.size()     // Catch:{ all -> 0x002f }
            if (r6 >= r8) goto L_0x0089
            r8 = 0
        L_0x0056:
            int r9 = r3.size()     // Catch:{ all -> 0x002f }
            if (r8 >= r9) goto L_0x0086
            if (r6 == r8) goto L_0x0083
            java.lang.Object r9 = r3.get(r6)     // Catch:{ all -> 0x002f }
            android.hardware.Camera$Size r9 = (android.hardware.Camera.Size) r9     // Catch:{ all -> 0x002f }
            int r9 = r9.width     // Catch:{ all -> 0x002f }
            java.lang.Object r10 = r3.get(r8)     // Catch:{ all -> 0x002f }
            android.hardware.Camera$Size r10 = (android.hardware.Camera.Size) r10     // Catch:{ all -> 0x002f }
            int r10 = r10.width     // Catch:{ all -> 0x002f }
            if (r9 != r10) goto L_0x0083
            java.lang.Object r9 = r3.get(r6)     // Catch:{ all -> 0x002f }
            android.hardware.Camera$Size r9 = (android.hardware.Camera.Size) r9     // Catch:{ all -> 0x002f }
            int r9 = r9.height     // Catch:{ all -> 0x002f }
            java.lang.Object r10 = r3.get(r8)     // Catch:{ all -> 0x002f }
            android.hardware.Camera$Size r10 = (android.hardware.Camera.Size) r10     // Catch:{ all -> 0x002f }
            int r10 = r10.height     // Catch:{ all -> 0x002f }
            if (r9 != r10) goto L_0x0083
            r7 = 1
        L_0x0083:
            int r8 = r8 + 1
            goto L_0x0056
        L_0x0086:
            int r6 = r6 + 1
            goto L_0x004f
        L_0x0089:
            int r3 = r3.size()     // Catch:{ all -> 0x002f }
            if (r3 < r5) goto L_0x0094
            if (r7 == 0) goto L_0x0092
            goto L_0x0094
        L_0x0092:
            r3 = 0
            goto L_0x0095
        L_0x0094:
            r3 = 1
        L_0x0095:
            com.facetec.sdk.bu$b r6 = com.facetec.sdk.bu.b.InvalidCamera1PreviewSizesDetected     // Catch:{ all -> 0x002f }
            com.facetec.sdk.bu.e(r6, r3)     // Catch:{ all -> 0x002f }
        L_0x009a:
            boolean r3 = com.facetec.sdk.ah.f9634b     // Catch:{ all -> 0x002f }
            if (r3 != 0) goto L_0x00d3
            boolean r3 = com.facetec.sdk.bd.f9994h     // Catch:{ all -> 0x002f }
            if (r3 == 0) goto L_0x00a3
            goto L_0x00d3
        L_0x00a3:
            boolean r3 = com.facetec.sdk.bd.f9988b     // Catch:{ all -> 0x002f }
            if (r3 != 0) goto L_0x00b0
            android.hardware.Camera r3 = r12.f9694q     // Catch:{ all -> 0x002f }
            com.facetec.sdk.al r3 = d((android.hardware.Camera) r3)     // Catch:{ all -> 0x002f }
            r12.f9691k = r3     // Catch:{ all -> 0x002f }
            goto L_0x00b8
        L_0x00b0:
            android.hardware.Camera r3 = r12.f9694q     // Catch:{ all -> 0x002f }
            com.facetec.sdk.al r3 = com.facetec.sdk.bo.a(r3)     // Catch:{ all -> 0x002f }
            r12.f9691k = r3     // Catch:{ all -> 0x002f }
        L_0x00b8:
            boolean r3 = f9679M     // Catch:{ all -> 0x002f }
            if (r3 != 0) goto L_0x00db
            com.facetec.sdk.al r3 = com.facetec.sdk.ah.f9635c     // Catch:{ all -> 0x002f }
            int r6 = r3.f9707c     // Catch:{ all -> 0x002f }
            com.facetec.sdk.al r7 = r12.f9691k     // Catch:{ all -> 0x002f }
            int r8 = r7.f9707c     // Catch:{ all -> 0x002f }
            if (r6 != r8) goto L_0x00cd
            int r3 = r3.f9706b     // Catch:{ all -> 0x002f }
            int r6 = r7.f9706b     // Catch:{ all -> 0x002f }
            if (r3 != r6) goto L_0x00cd
            goto L_0x00db
        L_0x00cd:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch:{ all -> 0x002f }
            r0.<init>()     // Catch:{ all -> 0x002f }
            throw r0     // Catch:{ all -> 0x002f }
        L_0x00d3:
            android.hardware.Camera r3 = r12.f9694q     // Catch:{ all -> 0x002f }
            com.facetec.sdk.al r3 = c((android.hardware.Camera) r3)     // Catch:{ all -> 0x002f }
            r12.f9691k = r3     // Catch:{ all -> 0x002f }
        L_0x00db:
            android.view.WindowManager r3 = r0.getWindowManager()     // Catch:{ all -> 0x002f }
            android.view.Display r3 = r3.getDefaultDisplay()     // Catch:{ all -> 0x002f }
            int r3 = r3.getRotation()     // Catch:{ all -> 0x002f }
            r6 = 90
            r7 = 180(0xb4, float:2.52E-43)
            r8 = 270(0x10e, float:3.78E-43)
            if (r3 == 0) goto L_0x00f6
            if (r3 == r4) goto L_0x00fe
            if (r3 == r5) goto L_0x00fb
            r5 = 3
            if (r3 == r5) goto L_0x00f8
        L_0x00f6:
            r3 = 0
            goto L_0x0100
        L_0x00f8:
            r3 = 270(0x10e, float:3.78E-43)
            goto L_0x0100
        L_0x00fb:
            r3 = 180(0xb4, float:2.52E-43)
            goto L_0x0100
        L_0x00fe:
            r3 = 90
        L_0x0100:
            int r5 = r2.orientation     // Catch:{ all -> 0x002f }
            int r9 = r5 + r3
            int r9 = r9 % 360
            r12.f9701y = r9     // Catch:{ all -> 0x002f }
            int r9 = 360 - r9
            int r9 = r9 % 360
            boolean r10 = com.facetec.sdk.ah.f9634b     // Catch:{ all -> 0x002f }
            if (r10 != 0) goto L_0x0114
            boolean r10 = com.facetec.sdk.bd.f9994h     // Catch:{ all -> 0x002f }
            if (r10 == 0) goto L_0x0128
        L_0x0114:
            int r5 = r5 - r3
            int r5 = r5 + 360
            int r9 = r5 % 360
            java.lang.String[] r3 = com.facetec.sdk.ah.e.C0001e.f9669i     // Catch:{ all -> 0x002f }
            boolean r3 = com.facetec.sdk.ba.c((java.lang.String[]) r3)     // Catch:{ all -> 0x002f }
            if (r3 == 0) goto L_0x0128
            int r3 = r12.f9701y     // Catch:{ all -> 0x002f }
            int r3 = r3 + r7
            int r3 = r3 % 360
            r12.f9701y = r3     // Catch:{ all -> 0x002f }
        L_0x0128:
            int r3 = r12.f9701y     // Catch:{ all -> 0x002f }
            com.facetec.sdk.ah.f9638f = r3     // Catch:{ all -> 0x002f }
            android.hardware.Camera r3 = r12.f9694q     // Catch:{ all -> 0x002f }
            r3.setDisplayOrientation(r9)     // Catch:{ all -> 0x002f }
            android.hardware.Camera r3 = r12.f9694q     // Catch:{ all -> 0x002f }
            android.hardware.Camera$Parameters r3 = r3.getParameters()     // Catch:{ all -> 0x002f }
            if (r9 == r6) goto L_0x0146
            if (r9 != r8) goto L_0x013c
            goto L_0x0146
        L_0x013c:
            com.facetec.sdk.al r5 = r12.f9691k     // Catch:{ all -> 0x002f }
            int r6 = r5.f9707c     // Catch:{ all -> 0x002f }
            float r6 = (float) r6     // Catch:{ all -> 0x002f }
            int r5 = r5.f9706b     // Catch:{ all -> 0x002f }
        L_0x0143:
            float r5 = (float) r5     // Catch:{ all -> 0x002f }
            float r6 = r6 / r5
            goto L_0x014e
        L_0x0146:
            com.facetec.sdk.al r5 = r12.f9691k     // Catch:{ all -> 0x002f }
            int r6 = r5.f9706b     // Catch:{ all -> 0x002f }
            float r6 = (float) r6     // Catch:{ all -> 0x002f }
            int r5 = r5.f9707c     // Catch:{ all -> 0x002f }
            goto L_0x0143
        L_0x014e:
            boolean r5 = com.facetec.sdk.ah.f9634b     // Catch:{ all -> 0x002f }
            r7 = 0
            if (r5 == 0) goto L_0x01d1
            boolean r5 = com.facetec.sdk.bd.f9994h     // Catch:{ all -> 0x002f }
            if (r5 != 0) goto L_0x01d1
            boolean r5 = com.facetec.sdk.bd.j     // Catch:{ all -> 0x002f }
            if (r5 == 0) goto L_0x01d1
            java.util.List r5 = r3.getSupportedPictureSizes()     // Catch:{ all -> 0x002f }
            com.facetec.sdk.E r8 = new com.facetec.sdk.E     // Catch:{ all -> 0x002f }
            r9 = 3
            r8.<init>(r9)     // Catch:{ all -> 0x002f }
            java.util.Collections.sort(r5, r8)     // Catch:{ all -> 0x002f }
            java.util.Iterator r8 = r5.iterator()     // Catch:{ all -> 0x002f }
        L_0x016c:
            boolean r9 = r8.hasNext()     // Catch:{ all -> 0x002f }
            if (r9 == 0) goto L_0x018b
            java.lang.Object r9 = r8.next()     // Catch:{ all -> 0x002f }
            android.hardware.Camera$Size r9 = (android.hardware.Camera.Size) r9     // Catch:{ all -> 0x002f }
            int r10 = r9.width     // Catch:{ all -> 0x002f }
            float r10 = (float) r10     // Catch:{ all -> 0x002f }
            int r11 = r9.height     // Catch:{ all -> 0x002f }
            float r11 = (float) r11     // Catch:{ all -> 0x002f }
            float r11 = r10 / r11
            int r11 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r11 != 0) goto L_0x016c
            r11 = 1166016512(0x45800000, float:4096.0)
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 > 0) goto L_0x016c
            goto L_0x0192
        L_0x018b:
            java.lang.Object r5 = r5.get(r1)     // Catch:{ all -> 0x002f }
            r9 = r5
            android.hardware.Camera$Size r9 = (android.hardware.Camera.Size) r9     // Catch:{ all -> 0x002f }
        L_0x0192:
            com.facetec.sdk.c r5 = com.facetec.sdk.C0469c.ID_SCAN_BACK_CAMERA_TAKEPHOTO_API_RESOLUTION     // Catch:{ all -> 0x002f }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x002f }
            r6.<init>()     // Catch:{ all -> 0x002f }
            int r8 = r9.width     // Catch:{ all -> 0x002f }
            r6.append(r8)     // Catch:{ all -> 0x002f }
            java.lang.String r8 = "x"
            r6.append(r8)     // Catch:{ all -> 0x002f }
            int r8 = r9.height     // Catch:{ all -> 0x002f }
            r6.append(r8)     // Catch:{ all -> 0x002f }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x002f }
            com.facetec.sdk.C0497q.d((android.content.Context) r0, (com.facetec.sdk.C0469c) r5, (java.lang.String) r6, (java.lang.Throwable) r7)     // Catch:{ all -> 0x002f }
            int r5 = r9.width     // Catch:{ all -> 0x002f }
            int r6 = r9.height     // Catch:{ all -> 0x002f }
            r3.setPictureSize(r5, r6)     // Catch:{ all -> 0x002f }
            com.facetec.sdk.al r5 = new com.facetec.sdk.al     // Catch:{ all -> 0x002f }
            int r6 = r9.width     // Catch:{ all -> 0x002f }
            int r8 = r9.height     // Catch:{ all -> 0x002f }
            r5.<init>(r6, r8)     // Catch:{ all -> 0x002f }
            com.facetec.sdk.ah.f9642l = r5     // Catch:{ all -> 0x002f }
            boolean r2 = r2.canDisableShutterSound     // Catch:{ all -> 0x002f }
            if (r2 == 0) goto L_0x01ca
            android.hardware.Camera r2 = r12.f9694q     // Catch:{ all -> 0x002f }
            r2.enableShutterSound(r1)     // Catch:{ all -> 0x002f }
        L_0x01ca:
            int r2 = r9.width     // Catch:{ all -> 0x002f }
            int r5 = r9.height     // Catch:{ all -> 0x002f }
            r3.setPictureSize(r2, r5)     // Catch:{ all -> 0x002f }
        L_0x01d1:
            com.facetec.sdk.al r2 = r12.f9691k     // Catch:{ all -> 0x002f }
            int r5 = r2.f9706b     // Catch:{ all -> 0x002f }
            int r2 = r2.f9707c     // Catch:{ all -> 0x002f }
            r3.setPreviewSize(r5, r2)     // Catch:{ all -> 0x002f }
            r2 = 17
            r3.setPreviewFormat(r2)     // Catch:{ all -> 0x002f }
            r3.setAutoExposureLock(r1)     // Catch:{ all -> 0x002f }
            r3.setAutoWhiteBalanceLock(r1)     // Catch:{ all -> 0x002f }
            android.hardware.Camera r2 = r12.f9694q     // Catch:{ all -> 0x002f }
            android.hardware.Camera$Parameters r2 = r2.getParameters()     // Catch:{ all -> 0x002f }
            java.util.List r2 = r2.getSupportedFocusModes()     // Catch:{ all -> 0x002f }
            boolean r5 = com.facetec.sdk.ah.f9634b     // Catch:{ all -> 0x002f }
            if (r5 == 0) goto L_0x01fe
            java.lang.String r5 = "continuous-picture"
            boolean r5 = r2.contains(r5)     // Catch:{ all -> 0x002f }
            if (r5 == 0) goto L_0x01fe
            java.lang.String r2 = "continuous-picture"
            goto L_0x0220
        L_0x01fe:
            java.lang.String r5 = "continuous-video"
            boolean r5 = r2.contains(r5)     // Catch:{ all -> 0x002f }
            if (r5 == 0) goto L_0x0209
            java.lang.String r2 = "continuous-video"
            goto L_0x0220
        L_0x0209:
            java.lang.String r5 = "auto"
            boolean r5 = r2.contains(r5)     // Catch:{ all -> 0x002f }
            if (r5 == 0) goto L_0x0214
            java.lang.String r2 = "auto"
            goto L_0x0220
        L_0x0214:
            java.lang.String r5 = "macro"
            boolean r2 = r2.contains(r5)     // Catch:{ all -> 0x002f }
            if (r2 == 0) goto L_0x021f
            java.lang.String r2 = "macro"
            goto L_0x0220
        L_0x021f:
            r2 = r7
        L_0x0220:
            if (r2 == 0) goto L_0x0238
            r12.f9684C = r2     // Catch:{ all -> 0x002f }
            r3.setFocusMode(r2)     // Catch:{ all -> 0x002f }
            boolean r2 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x002f }
            if (r2 == 0) goto L_0x0238
            boolean r2 = r12.p()     // Catch:{ all -> 0x002f }
            if (r2 == 0) goto L_0x0238
            android.hardware.Camera r2 = r12.f9694q     // Catch:{ all -> 0x002f }
            android.hardware.Camera$AutoFocusMoveCallback r5 = r12.f9686E     // Catch:{ all -> 0x002f }
            r2.setAutoFocusMoveCallback(r5)     // Catch:{ all -> 0x002f }
        L_0x0238:
            int r2 = r3.getMaxNumFocusAreas()     // Catch:{ all -> 0x002f }
            if (r2 <= 0) goto L_0x0241
            r3.setFocusAreas(r7)     // Catch:{ all -> 0x002f }
        L_0x0241:
            int r2 = r3.getMaxNumMeteringAreas()     // Catch:{ all -> 0x002f }
            if (r2 <= 0) goto L_0x024a
            r3.setMeteringAreas(r7)     // Catch:{ all -> 0x002f }
        L_0x024a:
            com.facetec.sdk.H r2 = new com.facetec.sdk.H     // Catch:{ all -> 0x002f }
            r5 = 2
            r2.<init>(r12, r5)     // Catch:{ all -> 0x002f }
            r0.runOnUiThread(r2)     // Catch:{ all -> 0x002f }
            com.facetec.sdk.al r0 = r12.f9691k     // Catch:{ all -> 0x002f }
            int r0 = r0.f9707c     // Catch:{ all -> 0x002f }
            java.lang.String r0 = "CLCPT"
            com.facetec.sdk.av.c(r0)     // Catch:{ all -> 0x002f }
            boolean r0 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x002f }
            if (r0 != 0) goto L_0x02a0
            java.lang.String[] r0 = com.facetec.sdk.ah.e.C0001e.f9663a     // Catch:{ all -> 0x002f }
            boolean r0 = com.facetec.sdk.ba.c((java.lang.String[]) r0)     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x028e
            java.util.List r0 = r3.getSupportedColorEffects()     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x027b
            java.lang.String r2 = "none"
            boolean r0 = r0.contains(r2)     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x027b
            java.lang.String r0 = "none"
            r3.setColorEffect(r0)     // Catch:{ all -> 0x002f }
        L_0x027b:
            java.util.List r0 = r3.getSupportedSceneModes()     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x028e
            java.lang.String r2 = "steadyphoto"
            boolean r0 = r0.contains(r2)     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x028e
            java.lang.String r0 = "steadyphoto"
            r3.setSceneMode(r0)     // Catch:{ all -> 0x002f }
        L_0x028e:
            boolean r0 = r12.f9689H     // Catch:{ all -> 0x002f }
            if (r0 != 0) goto L_0x02a0
            boolean r0 = com.facetec.sdk.bh.c()     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x02a0
            r12.f9689H = r4     // Catch:{ all -> 0x002f }
            org.json.JSONObject r0 = d((android.hardware.Camera.Parameters) r3)     // Catch:{ all -> 0x002f }
            com.facetec.sdk.C0485k.f11940b = r0     // Catch:{ all -> 0x002f }
        L_0x02a0:
            android.hardware.Camera r0 = r12.f9694q     // Catch:{ all -> 0x002f }
            r0.setParameters(r3)     // Catch:{ all -> 0x002f }
            android.hardware.Camera r0 = r12.f9694q     // Catch:{ all -> 0x002f }
            android.view.SurfaceHolder r2 = r12.x     // Catch:{ all -> 0x002f }
            r0.setPreviewDisplay(r2)     // Catch:{ all -> 0x002f }
            r12.b((boolean) r1)     // Catch:{ all -> 0x002f }
            r12.f9683B = r4     // Catch:{ all -> 0x002f }
            java.lang.String r0 = "CLCPT"
            com.facetec.sdk.av.b(r0)     // Catch:{ all -> 0x002f }
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x002f }
            java.lang.String r1 = "OnePlus"
            boolean r0 = r0.contains(r1)     // Catch:{ all -> 0x002f }
            if (r0 != 0) goto L_0x02c5
            android.hardware.Camera r0 = r12.f9694q     // Catch:{ Exception -> 0x02c5 }
            r0.autoFocus(r12)     // Catch:{ Exception -> 0x02c5 }
        L_0x02c5:
            android.os.Handler r0 = new android.os.Handler     // Catch:{ all -> 0x002f }
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x002f }
            r0.<init>(r1)     // Catch:{ all -> 0x002f }
            com.facetec.sdk.H r1 = new com.facetec.sdk.H     // Catch:{ all -> 0x002f }
            r2 = 3
            r1.<init>(r12, r2)     // Catch:{ all -> 0x002f }
            r2 = 1000(0x3e8, double:4.94E-321)
            r0.postDelayed(r1, r2)     // Catch:{ all -> 0x002f }
            monitor-exit(r12)
            return
        L_0x02db:
            monitor-exit(r12)     // Catch:{ all -> 0x002f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ak.r():void");
    }

    private long s() {
        if (this.f9688G != -1) {
            try {
                Object[] objArr = new Object[1];
                O((String) null, (int[]) null, 127 - (ViewConfiguration.getTouchSlop() >> 8), "", objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                O((String) null, (int[]) null, 127 - View.MeasureSpec.getMode(0), "", objArr2);
                long longValue = (((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() / 1000000) - this.f9688G;
                if (longValue < 8000) {
                    return 8000 - longValue;
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        return 0;
    }

    private void t() {
        this.f9695r = false;
        Camera camera = this.f9694q;
        if (camera != null) {
            try {
                camera.cancelAutoFocus();
            } catch (Exception unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() {
        C0475f fVar = this.f9700w;
        al alVar = this.f9691k;
        fVar.setAspectRatio(alVar.f9707c, alVar.f9706b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.f9682A = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() {
        if (this.f9682A) {
            this.f9692m = true;
            return;
        }
        t();
        q();
        this.f9692m = true;
    }

    public final View a() {
        return this.f9700w;
    }

    public final void e() {
        if (ah.f9633a) {
            b(true);
            b(false);
        }
    }

    public static ak b(Activity activity) {
        ak akVar = new ak(activity);
        akVar.f9700w.getHolder().addCallback(akVar.f9697t);
        akVar.f9698u = true;
        return akVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(ViewGroup viewGroup) {
        if (s() <= 0) {
            a(viewGroup);
        }
    }

    public final void a(boolean z9) {
        Camera camera = this.f9694q;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            List<String> supportedFlashModes = parameters.getSupportedFlashModes();
            if (supportedFlashModes != null && supportedFlashModes.size() > 0) {
                if (z9 && supportedFlashModes.contains("torch")) {
                    parameters.setFlashMode("torch");
                } else if (!z9 && supportedFlashModes.contains("off")) {
                    parameters.setFlashMode("off");
                }
            }
            this.f9694q.setParameters(parameters);
            b(false);
        }
    }

    private static synchronized al d(Camera camera) {
        Camera.Size preferredPreviewSizeForVideo;
        synchronized (ak.class) {
            if (!ba.c(ah.e.C0001e.f9665c) || (preferredPreviewSizeForVideo = camera.getParameters().getPreferredPreviewSizeForVideo()) == null) {
                float[] fArr = {1.7f, 1.6f, 1.5f, 1.4f, 1.3f};
                ArrayList arrayList = new ArrayList();
                List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
                Collections.sort(supportedPreviewSizes, new E(4));
                StringBuilder sb = new StringBuilder();
                sb.append(supportedPreviewSizes.get(0).width);
                sb.append("x");
                sb.append(supportedPreviewSizes.get(0).height);
                ah.f9636d = sb.toString();
                C0485k.d(supportedPreviewSizes);
                for (int i6 = 0; i6 < 5; i6++) {
                    float f9 = fArr[i6];
                    for (Camera.Size next : supportedPreviewSizes) {
                        float f10 = (float) next.width;
                        float f11 = f10 / ((float) next.height);
                        if (f11 >= f9 && f11 <= 1.9f && f10 >= 640.0f && f10 <= 1920.0f) {
                            arrayList.add(next);
                        }
                    }
                    if (arrayList.size() > 0) {
                        break;
                    }
                }
                Camera.Size size = (Camera.Size) arrayList.get(0);
                List<Camera.Size> supportedVideoSizes = camera.getParameters().getSupportedVideoSizes();
                if (supportedVideoSizes != null && !supportedVideoSizes.contains(size)) {
                    C0485k.f11945g = true;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(((Camera.Size) arrayList.get(0)).width);
                sb2.append("x");
                sb2.append(((Camera.Size) arrayList.get(0)).height);
                C0485k.f11944f = sb2.toString();
                al alVar = new al(((Camera.Size) arrayList.get(0)).width, ((Camera.Size) arrayList.get(0)).height);
                return alVar;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(preferredPreviewSizeForVideo.width);
            sb3.append("x");
            sb3.append(preferredPreviewSizeForVideo.height);
            C0485k.f11944f = sb3.toString();
            al alVar2 = new al(preferredPreviewSizeForVideo.width, preferredPreviewSizeForVideo.height);
            return alVar2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(StackTraceElement[] stackTraceElementArr) {
        a(stackTraceElementArr);
    }

    public final void e(boolean z9, ViewGroup viewGroup) {
        if (z9) {
            this.f9699v = true;
        }
        if (!this.f9682A) {
            if (this.f9702z) {
                new Handler(Looper.getMainLooper()).postDelayed(new D(this, viewGroup, 1), s());
                return;
            }
            a(viewGroup);
        }
    }

    private static synchronized al c(Camera camera) {
        al alVar;
        synchronized (ak.class) {
            try {
                ArrayList arrayList = new ArrayList();
                List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
                float g5 = ah.g();
                Collections.sort(supportedPreviewSizes, new E(2));
                StringBuilder sb = new StringBuilder();
                sb.append(supportedPreviewSizes.get(0).width);
                sb.append("x");
                sb.append(supportedPreviewSizes.get(0).height);
                ah.f9636d = sb.toString();
                for (Camera.Size next : supportedPreviewSizes) {
                    float f9 = (float) next.width;
                    if (f9 / ((float) next.height) == g5 && f9 <= 1920.0f) {
                        arrayList.add(next);
                    }
                }
                alVar = new al(((Camera.Size) arrayList.get(0)).width, ((Camera.Size) arrayList.get(0)).height);
            } finally {
                while (true) {
                }
            }
        }
        return alVar;
    }

    public final void b(boolean z9) {
        Camera camera = this.f9694q;
        if (camera != null && this.f9683B != (!z9)) {
            if (z9) {
                camera.stopPreview();
                this.f9683B = false;
                this.f9650n = false;
                return;
            }
            try {
                camera.setPreviewCallback(this);
                this.f9694q.startPreview();
                this.f9683B = true;
                this.f9650n = true;
            } catch (Exception e9) {
                C0469c cVar = C0469c.STARTPREVIEW_EXCEPTION;
                StringBuilder sb = new StringBuilder("EXCEPTION: startPreview failed -- ");
                sb.append(e9.getMessage());
                C0497q.d((Context) this.f9696s.get(), cVar, sb.toString(), (Throwable) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(Rect rect) {
        try {
            t();
            b(rect);
        } catch (Exception unused) {
            t();
        }
    }

    private void a(ViewGroup viewGroup) {
        if (this.f9694q != null && !this.f9695r) {
            b(b(ah.f9640h, ah.f9639g, viewGroup));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(boolean z9, Camera camera) {
        this.f9702z = z9;
        try {
            Object[] objArr = new Object[1];
            O((String) null, (int[]) null, 127 - TextUtils.indexOf("", "", 0, 0), "", objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            O((String) null, (int[]) null, 127 - KeyEvent.keyCodeFromString(""), "", objArr2);
            this.f9688G = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() / 1000000;
            t();
            if (p()) {
                q();
            }
            if (this.f9699v && z9) {
                cp.n(true);
                this.f9699v = false;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static void a(StackTraceElement[] stackTraceElementArr) {
        int i6 = f9681R;
        boolean z9 = true;
        int i9 = (i6 ^ 71) + ((i6 & 71) << 1);
        int i10 = i9 % 128;
        Q = i10;
        if (i9 % 2 != 0 ? stackTraceElementArr.length >= 4 : stackTraceElementArr.length >= 5) {
            if (!(!stackTraceElementArr[3].getClassName().startsWith("android."))) {
                int i11 = f9681R;
                Q = (((i11 | 105) << 1) - (i11 ^ 105)) % 128;
                z9 = false;
            } else {
                f9681R = (Q + 39) % 128;
            }
            bu.e(bu.b.Camera1SuspiciousFrameCallerDetected, z9);
            int i12 = Q + 105;
            f9681R = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 68 / 0;
                return;
            }
            return;
        }
        int i14 = (i10 ^ 73) + ((i10 & 73) << 1);
        f9681R = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 62 / 0;
        }
    }

    public final void b(ViewGroup viewGroup) {
        if (this.f9696s.get() != null && this.f9694q != null && this.f9683B) {
            this.f9682A = true;
            this.f9685D.removeCallbacksAndMessages((Object) null);
            this.f9685D.postDelayed(new H(this, 1), 6000);
            this.f9693p.post(new D(this, b(ah.f9640h, ah.f9639g, viewGroup), 3));
        }
    }

    private void b(Rect rect) {
        if (!this.f9695r && this.f9694q != null && this.f9683B) {
            this.f9695r = true;
            try {
                Object[] objArr = new Object[1];
                O((String) null, (int[]) null, TextUtils.lastIndexOf("", '0', 0) + 128, "", objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                O((String) null, (int[]) null, 127 - TextUtils.getTrimmedLength(""), "", objArr2);
                this.f9688G = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() / 1000000;
                try {
                    this.f9694q.cancelAutoFocus();
                    Camera.Parameters parameters = this.f9694q.getParameters();
                    if (parameters.getSupportedFocusModes().contains("auto")) {
                        parameters.setFocusMode("auto");
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Camera.Area(rect, CloseCodes.NORMAL_CLOSURE));
                    if (parameters.getMaxNumFocusAreas() > 0) {
                        parameters.setFocusAreas(arrayList);
                    }
                    this.f9694q.setParameters(parameters);
                    b(false);
                    this.f9694q.autoFocus(this.f9690I);
                } catch (Exception e9) {
                    e9.getMessage();
                    t();
                    q();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int e(Camera.Size size, Camera.Size size2) {
        return (size2.width * size2.height) - (size.width * size.height);
    }

    public final void a(Camera.PictureCallback pictureCallback) {
        b(false);
        this.f9650n = false;
        this.f9694q.takePicture((Camera.ShutterCallback) null, (Camera.PictureCallback) null, pictureCallback);
    }

    private void e(String str) {
        bg bgVar = this.f9696s.get();
        if (bgVar != null) {
            C0497q.d((Context) bgVar, C0469c.CAMERA_LEGACY_ERROR, "CameraLegacy error: ".concat(String.valueOf(str)), (Throwable) null);
            bgVar.b(str);
        }
    }

    private static JSONObject d(Camera.Parameters parameters) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("SupportedVideoSizes", a(parameters.getSupportedVideoSizes()));
            jSONObject.put("SupportedPreviewSizes", a(parameters.getSupportedPreviewSizes()));
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private static Camera a(Camera.CameraInfo cameraInfo) {
        int i6 = 0;
        try {
            Camera.getCameraInfo(0, cameraInfo);
        } catch (RuntimeException unused) {
            i6 = 1;
        }
        return Camera.open(i6);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int a(Camera.Size size, Camera.Size size2) {
        return (size2.width * size2.height) - (size.width * size.height);
    }

    private static String a(List<Camera.Size> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Camera.Size next : list) {
            sb.append(next.width);
            sb.append("x");
            sb.append(next.height);
            sb.append(",");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private static Rect b(float f9, float f10, ViewGroup viewGroup) {
        int d9 = d(Float.valueOf(((f9 / ((float) viewGroup.getWidth())) * 2000.0f) - 1000.0f).intValue());
        int d10 = d(Float.valueOf(((f10 / ((float) viewGroup.getHeight())) * 2000.0f) - 1000.0f).intValue());
        return new Rect(d9, d10, d9 + 300, d10 + 300);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(boolean z9, Camera camera) {
        this.f9702z = !z9;
        this.f9695r = z9;
        try {
            Object[] objArr = new Object[1];
            O((String) null, (int[]) null, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 127, "", objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            O((String) null, (int[]) null, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 127, "", objArr2);
            this.f9688G = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() / 1000000;
            boolean z10 = this.f9702z;
            if (this.f9699v && z10) {
                cp.n(true);
                this.f9699v = false;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static Camera b(Context context, Camera.CameraInfo cameraInfo) {
        int i6;
        try {
            Camera.getCameraInfo(1, cameraInfo);
            i6 = 1;
        } catch (RuntimeException unused) {
            i6 = 0;
            Camera.getCameraInfo(0, cameraInfo);
        }
        av.c("CLOT");
        av.c("CLFFT");
        if (cameraInfo.facing == 1) {
            C0497q.d(context, C0469c.OPEN_FRONT_CAMERA1, (String) null, (Throwable) null);
            Camera open = Camera.open(i6);
            av.b("CLOT");
            return open;
        }
        throw new at("Front facing camera not available");
    }

    public static synchronized al b(Context context) {
        al d9;
        synchronized (ak.class) {
            Camera b9 = b(context, new Camera.CameraInfo());
            d9 = d(b9);
            b9.stopPreview();
            b9.release();
        }
        return d9;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int b(Camera.Size size, Camera.Size size2) {
        return (size2.width * size2.height) - (size.width * size.height);
    }
}
