package p1;

import B1.d;
import B1.e;
import B1.g;
import B1.m;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Choreographer;
import android.view.View;
import g6.C1006w;
import h0.C1015a;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import q1.C1603a;
import t1.a;
import u1.C1755e;
import u1.C1756f;
import u1.C1758h;
import v1.C1782a;
import v1.C1783b;
import v1.C1785d;
import x1.c;
import z1.q;

public final class u extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: S  reason: collision with root package name */
    public static final boolean f22047S;

    /* renamed from: T  reason: collision with root package name */
    public static final List f22048T = Arrays.asList(new String[]{"reduced motion", "reduced_motion", "reduced-motion", "reducedmotion"});

    /* renamed from: U  reason: collision with root package name */
    public static final ThreadPoolExecutor f22049U = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new d());

    /* renamed from: A  reason: collision with root package name */
    public Rect f22050A;

    /* renamed from: B  reason: collision with root package name */
    public RectF f22051B;

    /* renamed from: C  reason: collision with root package name */
    public C1603a f22052C;

    /* renamed from: D  reason: collision with root package name */
    public Rect f22053D;

    /* renamed from: E  reason: collision with root package name */
    public Rect f22054E;

    /* renamed from: F  reason: collision with root package name */
    public RectF f22055F;

    /* renamed from: G  reason: collision with root package name */
    public RectF f22056G;

    /* renamed from: H  reason: collision with root package name */
    public Matrix f22057H;

    /* renamed from: I  reason: collision with root package name */
    public final float[] f22058I = new float[9];

    /* renamed from: J  reason: collision with root package name */
    public Matrix f22059J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f22060K = false;

    /* renamed from: L  reason: collision with root package name */
    public C1572a f22061L;

    /* renamed from: M  reason: collision with root package name */
    public final Semaphore f22062M;

    /* renamed from: N  reason: collision with root package name */
    public Handler f22063N;

    /* renamed from: O  reason: collision with root package name */
    public r f22064O;

    /* renamed from: P  reason: collision with root package name */
    public final r f22065P;
    public float Q;

    /* renamed from: R  reason: collision with root package name */
    public int f22066R = 1;

    /* renamed from: a  reason: collision with root package name */
    public h f22067a;

    /* renamed from: b  reason: collision with root package name */
    public final e f22068b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f22069c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f22070d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f22071e = false;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f22072f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public a f22073g;

    /* renamed from: h  reason: collision with root package name */
    public String f22074h;

    /* renamed from: i  reason: collision with root package name */
    public D8.a f22075i;
    public Map j;

    /* renamed from: k  reason: collision with root package name */
    public String f22076k;

    /* renamed from: l  reason: collision with root package name */
    public final C1006w f22077l = new C1006w(11, false);

    /* renamed from: m  reason: collision with root package name */
    public boolean f22078m = false;

    /* renamed from: n  reason: collision with root package name */
    public boolean f22079n = true;

    /* renamed from: o  reason: collision with root package name */
    public c f22080o;

    /* renamed from: p  reason: collision with root package name */
    public int f22081p = 255;

    /* renamed from: q  reason: collision with root package name */
    public boolean f22082q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f22083r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f22084s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f22085t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f22086u = false;

    /* renamed from: v  reason: collision with root package name */
    public E f22087v = E.f21974a;

    /* renamed from: w  reason: collision with root package name */
    public boolean f22088w = false;
    public final Matrix x = new Matrix();

    /* renamed from: y  reason: collision with root package name */
    public Bitmap f22089y;

    /* renamed from: z  reason: collision with root package name */
    public Canvas f22090z;

    static {
        boolean z9;
        if (Build.VERSION.SDK_INT <= 25) {
            z9 = true;
        } else {
            z9 = false;
        }
        f22047S = z9;
    }

    public u() {
        e eVar = new e();
        this.f22068b = eVar;
        A3.a aVar = new A3.a((Object) this, 3);
        this.f22062M = new Semaphore(1);
        this.f22065P = new r(this, 1);
        this.Q = -3.4028235E38f;
        eVar.addUpdateListener(aVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor((double) rectF.left), (int) Math.floor((double) rectF.top), (int) Math.ceil((double) rectF.right), (int) Math.ceil((double) rectF.bottom));
    }

    public final void a(C1755e eVar, ColorFilter colorFilter, io.sentry.internal.debugmeta.c cVar) {
        c cVar2 = this.f22080o;
        if (cVar2 == null) {
            this.f22072f.add(new o(this, eVar, colorFilter, cVar));
            return;
        }
        boolean z9 = true;
        if (eVar == C1755e.f23441c) {
            cVar2.f(colorFilter, cVar);
        } else {
            C1756f fVar = eVar.f23443b;
            if (fVar != null) {
                fVar.f(colorFilter, cVar);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f22080o.h(eVar, 0, arrayList, new C1755e(new String[0]));
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    ((C1755e) arrayList.get(i6)).f23443b.f(colorFilter, cVar);
                }
                z9 = true ^ arrayList.isEmpty();
            }
        }
        if (z9) {
            invalidateSelf();
            if (colorFilter == y.f22133z) {
                s(this.f22068b.a());
            }
        }
    }

    public final boolean b(Context context) {
        if (this.f22070d) {
            return true;
        }
        if (this.f22069c) {
            if (context == null) {
                return true;
            }
            Matrix matrix = m.f388a;
            if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f) {
                return true;
            }
        }
        return false;
    }

    public final void c() {
        h hVar = this.f22067a;
        if (hVar != null) {
            io.sentry.internal.debugmeta.c cVar = q.f24637a;
            Rect rect = hVar.f22006k;
            List emptyList = Collections.emptyList();
            List emptyList2 = Collections.emptyList();
            C1785d dVar = r5;
            C1785d dVar2 = new C1785d();
            x1.e eVar = r1;
            x1.e eVar2 = new x1.e(emptyList, hVar, "__container", -1, 1, -1, (String) null, emptyList2, dVar, 0, 0, 0, 0.0f, 0.0f, (float) rect.width(), (float) rect.height(), (C1782a) null, (C1219j1) null, Collections.emptyList(), 1, (C1783b) null, false, (C1015a) null, (D8.a) null, 1);
            h hVar2 = hVar;
            c cVar2 = new c(this, eVar, hVar2.j, hVar2);
            this.f22080o = cVar2;
            if (this.f22083r) {
                cVar2.q(true);
            }
            this.f22080o.f23995L = this.f22079n;
        }
    }

    public final void d() {
        e eVar = this.f22068b;
        if (eVar.f355m) {
            eVar.cancel();
            if (!isVisible()) {
                this.f22066R = 1;
            }
        }
        this.f22067a = null;
        this.f22080o = null;
        this.f22073g = null;
        this.Q = -3.4028235E38f;
        eVar.f354l = null;
        eVar.j = -2.14748365E9f;
        eVar.f353k = 2.14748365E9f;
        invalidateSelf();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:32|33) */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        B1.c.f339a.getClass();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x005e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void draw(android.graphics.Canvas r11) {
        /*
            r10 = this;
            x1.c r0 = r10.f22080o
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            p1.a r1 = r10.f22061L
            if (r1 == 0) goto L_0x000a
            goto L_0x000c
        L_0x000a:
            p1.a r1 = p1.C1572a.f21978a
        L_0x000c:
            p1.a r2 = p1.C1572a.f21979b
            r3 = 0
            if (r1 != r2) goto L_0x0013
            r1 = 1
            goto L_0x0014
        L_0x0013:
            r1 = 0
        L_0x0014:
            java.util.concurrent.ThreadPoolExecutor r2 = f22049U
            java.util.concurrent.Semaphore r4 = r10.f22062M
            p1.r r5 = r10.f22065P
            B1.e r6 = r10.f22068b
            if (r1 == 0) goto L_0x0027
            r4.acquire()     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            goto L_0x0027
        L_0x0022:
            r11 = move-exception
            goto L_0x0084
        L_0x0024:
            goto L_0x0097
        L_0x0027:
            if (r1 == 0) goto L_0x004e
            p1.h r7 = r10.f22067a     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            if (r7 != 0) goto L_0x002e
            goto L_0x004e
        L_0x002e:
            float r8 = r10.Q     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            float r9 = r6.a()     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            r10.Q = r9     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            float r7 = r7.b()     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            float r9 = r9 - r8
            float r8 = java.lang.Math.abs(r9)     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            float r8 = r8 * r7
            r7 = 1112014848(0x42480000, float:50.0)
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 < 0) goto L_0x004e
            float r7 = r6.a()     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            r10.s(r7)     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
        L_0x004e:
            boolean r7 = r10.f22071e     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            if (r7 == 0) goto L_0x0064
            boolean r7 = r10.f22088w     // Catch:{ all -> 0x005e }
            if (r7 == 0) goto L_0x005a
            r10.k(r11, r0)     // Catch:{ all -> 0x005e }
            goto L_0x006f
        L_0x005a:
            r10.g(r11)     // Catch:{ all -> 0x005e }
            goto L_0x006f
        L_0x005e:
            B1.b r11 = B1.c.f339a     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            r11.getClass()     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            goto L_0x006f
        L_0x0064:
            boolean r7 = r10.f22088w     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            if (r7 == 0) goto L_0x006c
            r10.k(r11, r0)     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            goto L_0x006f
        L_0x006c:
            r10.g(r11)     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
        L_0x006f:
            r10.f22060K = r3     // Catch:{ InterruptedException -> 0x0024, all -> 0x0022 }
            if (r1 == 0) goto L_0x00a7
            r4.release()
            float r11 = r0.f23994K
            float r0 = r6.a()
            int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r11 == 0) goto L_0x00a7
        L_0x0080:
            r2.execute(r5)
            goto L_0x00a7
        L_0x0084:
            if (r1 == 0) goto L_0x0096
            r4.release()
            float r0 = r0.f23994K
            float r1 = r6.a()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L_0x0096
            r2.execute(r5)
        L_0x0096:
            throw r11
        L_0x0097:
            if (r1 == 0) goto L_0x00a7
            r4.release()
            float r11 = r0.f23994K
            float r0 = r6.a()
            int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r11 == 0) goto L_0x00a7
            goto L_0x0080
        L_0x00a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.u.draw(android.graphics.Canvas):void");
    }

    public final void e() {
        h hVar = this.f22067a;
        if (hVar != null) {
            E e9 = this.f22087v;
            int i6 = Build.VERSION.SDK_INT;
            boolean z9 = hVar.f22010o;
            int i9 = hVar.f22011p;
            int ordinal = e9.ordinal();
            boolean z10 = false;
            if (ordinal != 1 && (ordinal == 2 || ((z9 && i6 < 28) || i9 > 4 || i6 <= 25))) {
                z10 = true;
            }
            this.f22088w = z10;
        }
    }

    public final void g(Canvas canvas) {
        c cVar = this.f22080o;
        h hVar = this.f22067a;
        if (cVar != null && hVar != null) {
            Matrix matrix = this.x;
            matrix.reset();
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                float width = ((float) bounds.width()) / ((float) hVar.f22006k.width());
                float height = ((float) bounds.height()) / ((float) hVar.f22006k.height());
                matrix.preTranslate((float) bounds.left, (float) bounds.top);
                matrix.preScale(width, height);
            }
            cVar.g(canvas, matrix, this.f22081p, (B1.a) null);
        }
    }

    public final int getAlpha() {
        return this.f22081p;
    }

    public final Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final int getIntrinsicHeight() {
        h hVar = this.f22067a;
        if (hVar == null) {
            return -1;
        }
        return hVar.f22006k.height();
    }

    public final int getIntrinsicWidth() {
        h hVar = this.f22067a;
        if (hVar == null) {
            return -1;
        }
        return hVar.f22006k.width();
    }

    public final int getOpacity() {
        return -3;
    }

    public final D8.a h() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f22075i == null) {
            D8.a aVar = new D8.a(getCallback());
            this.f22075i = aVar;
            String str = this.f22076k;
            if (str != null) {
                aVar.f670b = str;
            }
        }
        return this.f22075i;
    }

    public final void i() {
        this.f22072f.clear();
        e eVar = this.f22068b;
        eVar.g(true);
        Iterator it = eVar.f346c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(eVar);
        }
        if (!isVisible()) {
            this.f22066R = 1;
        }
    }

    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public final void invalidateSelf() {
        Drawable.Callback callback;
        if (!this.f22060K) {
            this.f22060K = true;
            if ((!f22047S || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
                callback.invalidateDrawable(this);
            }
        }
    }

    public final boolean isRunning() {
        e eVar = this.f22068b;
        if (eVar == null) {
            return false;
        }
        return eVar.f355m;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0092 A[LOOP:1: B:29:0x0092->B:32:0x00a4, LOOP_START, PHI: r3 
      PHI: (r3v1 u1.h) = (r3v0 u1.h), (r3v6 u1.h) binds: [B:28:0x008b, B:32:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j() {
        /*
            r7 = this;
            x1.c r0 = r7.f22080o
            if (r0 != 0) goto L_0x0010
            java.util.ArrayList r0 = r7.f22072f
            p1.s r1 = new p1.s
            r2 = 1
            r1.<init>(r7, r2)
            r0.add(r1)
            return
        L_0x0010:
            r7.e()
            android.content.Context r0 = r7.getContext()
            boolean r0 = r7.b(r0)
            r1 = 1
            B1.e r2 = r7.f22068b
            if (r0 != 0) goto L_0x0026
            int r0 = r2.getRepeatCount()
            if (r0 != 0) goto L_0x0081
        L_0x0026:
            boolean r0 = r7.isVisible()
            if (r0 == 0) goto L_0x007e
            r2.f355m = r1
            boolean r0 = r2.d()
            java.util.concurrent.CopyOnWriteArraySet r3 = r2.f345b
            java.util.Iterator r3 = r3.iterator()
        L_0x0038:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0052
            java.lang.Object r4 = r3.next()
            android.animation.Animator$AnimatorListener r4 = (android.animation.Animator.AnimatorListener) r4
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 26
            if (r5 < r6) goto L_0x004e
            r4.onAnimationStart(r2, r0)
            goto L_0x0038
        L_0x004e:
            r4.onAnimationStart(r2)
            goto L_0x0038
        L_0x0052:
            boolean r0 = r2.d()
            if (r0 == 0) goto L_0x005d
            float r0 = r2.b()
            goto L_0x0061
        L_0x005d:
            float r0 = r2.c()
        L_0x0061:
            int r0 = (int) r0
            float r0 = (float) r0
            r2.h(r0)
            r3 = 0
            r2.f349f = r3
            r0 = 0
            r2.f352i = r0
            boolean r3 = r2.f355m
            if (r3 == 0) goto L_0x007b
            r2.g(r0)
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r0.postFrameCallback(r2)
        L_0x007b:
            r7.f22066R = r1
            goto L_0x0081
        L_0x007e:
            r0 = 2
            r7.f22066R = r0
        L_0x0081:
            android.content.Context r0 = r7.getContext()
            boolean r0 = r7.b(r0)
            if (r0 != 0) goto L_0x00d5
            java.util.List r0 = f22048T
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
        L_0x0092:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x00a6
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            p1.h r4 = r7.f22067a
            u1.h r3 = r4.d(r3)
            if (r3 == 0) goto L_0x0092
        L_0x00a6:
            if (r3 == 0) goto L_0x00af
            float r0 = r3.f23447b
            int r0 = (int) r0
            r7.m(r0)
            goto L_0x00c3
        L_0x00af:
            float r0 = r2.f347d
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x00bb
            float r0 = r2.c()
            goto L_0x00bf
        L_0x00bb:
            float r0 = r2.b()
        L_0x00bf:
            int r0 = (int) r0
            r7.m(r0)
        L_0x00c3:
            r2.g(r1)
            boolean r0 = r2.d()
            r2.e(r0)
            boolean r0 = r7.isVisible()
            if (r0 != 0) goto L_0x00d5
            r7.f22066R = r1
        L_0x00d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.u.j():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(android.graphics.Canvas r11, x1.c r12) {
        /*
            r10 = this;
            p1.h r0 = r10.f22067a
            if (r0 == 0) goto L_0x01cd
            if (r12 != 0) goto L_0x0008
            goto L_0x01cd
        L_0x0008:
            android.graphics.Canvas r0 = r10.f22090z
            if (r0 == 0) goto L_0x000d
            goto L_0x0053
        L_0x000d:
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>()
            r10.f22090z = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r10.f22056G = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r10.f22057H = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r10.f22059J = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r10.f22050A = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r10.f22051B = r0
            q1.a r0 = new q1.a
            r0.<init>()
            r10.f22052C = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r10.f22053D = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r10.f22054E = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r10.f22055F = r0
        L_0x0053:
            android.graphics.Matrix r0 = r10.f22057H
            r11.getMatrix(r0)
            android.graphics.Rect r0 = r10.f22050A
            r11.getClipBounds(r0)
            android.graphics.Rect r0 = r10.f22050A
            android.graphics.RectF r1 = r10.f22051B
            int r2 = r0.left
            float r2 = (float) r2
            int r3 = r0.top
            float r3 = (float) r3
            int r4 = r0.right
            float r4 = (float) r4
            int r0 = r0.bottom
            float r0 = (float) r0
            r1.set(r2, r3, r4, r0)
            android.graphics.Matrix r0 = r10.f22057H
            android.graphics.RectF r1 = r10.f22051B
            r0.mapRect(r1)
            android.graphics.RectF r0 = r10.f22051B
            android.graphics.Rect r1 = r10.f22050A
            f(r1, r0)
            boolean r0 = r10.f22079n
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x0095
            android.graphics.RectF r0 = r10.f22056G
            int r3 = r10.getIntrinsicWidth()
            float r3 = (float) r3
            int r4 = r10.getIntrinsicHeight()
            float r4 = (float) r4
            r5 = 0
            r0.set(r5, r5, r3, r4)
            goto L_0x009a
        L_0x0095:
            android.graphics.RectF r0 = r10.f22056G
            r12.a(r0, r1, r2)
        L_0x009a:
            android.graphics.Matrix r0 = r10.f22057H
            android.graphics.RectF r3 = r10.f22056G
            r0.mapRect(r3)
            android.graphics.Rect r0 = r10.getBounds()
            int r3 = r0.width()
            float r3 = (float) r3
            int r4 = r10.getIntrinsicWidth()
            float r4 = (float) r4
            float r3 = r3 / r4
            int r0 = r0.height()
            float r0 = (float) r0
            int r4 = r10.getIntrinsicHeight()
            float r4 = (float) r4
            float r0 = r0 / r4
            android.graphics.RectF r4 = r10.f22056G
            float r5 = r4.left
            float r5 = r5 * r3
            float r6 = r4.top
            float r6 = r6 * r0
            float r7 = r4.right
            float r7 = r7 * r3
            float r8 = r4.bottom
            float r8 = r8 * r0
            r4.set(r5, r6, r7, r8)
            android.graphics.drawable.Drawable$Callback r4 = r10.getCallback()
            boolean r5 = r4 instanceof android.view.View
            r6 = 1
            if (r5 != 0) goto L_0x00db
        L_0x00d9:
            r4 = 0
            goto L_0x00ec
        L_0x00db:
            android.view.View r4 = (android.view.View) r4
            android.view.ViewParent r4 = r4.getParent()
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x00d9
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            boolean r4 = r4.getClipChildren()
            r4 = r4 ^ r6
        L_0x00ec:
            if (r4 != 0) goto L_0x0101
            android.graphics.RectF r4 = r10.f22056G
            android.graphics.Rect r5 = r10.f22050A
            int r7 = r5.left
            float r7 = (float) r7
            int r8 = r5.top
            float r8 = (float) r8
            int r9 = r5.right
            float r9 = (float) r9
            int r5 = r5.bottom
            float r5 = (float) r5
            r4.intersect(r7, r8, r9, r5)
        L_0x0101:
            android.graphics.RectF r4 = r10.f22056G
            float r4 = r4.width()
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            android.graphics.RectF r5 = r10.f22056G
            float r5 = r5.height()
            double r7 = (double) r5
            double r7 = java.lang.Math.ceil(r7)
            int r5 = (int) r7
            if (r4 <= 0) goto L_0x01cd
            if (r5 > 0) goto L_0x011f
            goto L_0x01cd
        L_0x011f:
            android.graphics.Bitmap r7 = r10.f22089y
            if (r7 == 0) goto L_0x0152
            int r7 = r7.getWidth()
            if (r7 < r4) goto L_0x0152
            android.graphics.Bitmap r7 = r10.f22089y
            int r7 = r7.getHeight()
            if (r7 >= r5) goto L_0x0132
            goto L_0x0152
        L_0x0132:
            android.graphics.Bitmap r7 = r10.f22089y
            int r7 = r7.getWidth()
            if (r7 > r4) goto L_0x0142
            android.graphics.Bitmap r7 = r10.f22089y
            int r7 = r7.getHeight()
            if (r7 <= r5) goto L_0x0161
        L_0x0142:
            android.graphics.Bitmap r7 = r10.f22089y
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r7, r2, r2, r4, r5)
            r10.f22089y = r7
            android.graphics.Canvas r8 = r10.f22090z
            r8.setBitmap(r7)
            r10.f22060K = r6
            goto L_0x0161
        L_0x0152:
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r4, r5, r7)
            r10.f22089y = r7
            android.graphics.Canvas r8 = r10.f22090z
            r8.setBitmap(r7)
            r10.f22060K = r6
        L_0x0161:
            boolean r6 = r10.f22060K
            if (r6 == 0) goto L_0x01bd
            android.graphics.Matrix r6 = r10.f22057H
            float[] r7 = r10.f22058I
            r6.getValues(r7)
            r6 = r7[r2]
            r8 = 4
            r7 = r7[r8]
            android.graphics.Matrix r8 = r10.x
            android.graphics.Matrix r9 = r10.f22057H
            r8.set(r9)
            r8.preScale(r3, r0)
            android.graphics.RectF r0 = r10.f22056G
            float r3 = r0.left
            float r3 = -r3
            float r0 = r0.top
            float r0 = -r0
            r8.postTranslate(r3, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r3 = r0 / r6
            float r0 = r0 / r7
            r8.postScale(r3, r0)
            android.graphics.Bitmap r0 = r10.f22089y
            r0.eraseColor(r2)
            android.graphics.Canvas r0 = r10.f22090z
            android.graphics.Matrix r3 = B1.m.f388a
            r0.setMatrix(r3)
            android.graphics.Canvas r0 = r10.f22090z
            r0.scale(r6, r7)
            android.graphics.Canvas r0 = r10.f22090z
            int r3 = r10.f22081p
            r12.g(r0, r8, r3, r1)
            android.graphics.Matrix r12 = r10.f22057H
            android.graphics.Matrix r0 = r10.f22059J
            r12.invert(r0)
            android.graphics.Matrix r12 = r10.f22059J
            android.graphics.RectF r0 = r10.f22055F
            android.graphics.RectF r1 = r10.f22056G
            r12.mapRect(r0, r1)
            android.graphics.RectF r12 = r10.f22055F
            android.graphics.Rect r0 = r10.f22054E
            f(r0, r12)
        L_0x01bd:
            android.graphics.Rect r12 = r10.f22053D
            r12.set(r2, r2, r4, r5)
            android.graphics.Bitmap r12 = r10.f22089y
            android.graphics.Rect r0 = r10.f22053D
            android.graphics.Rect r1 = r10.f22054E
            q1.a r2 = r10.f22052C
            r11.drawBitmap(r12, r0, r1, r2)
        L_0x01cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.u.k(android.graphics.Canvas, x1.c):void");
    }

    public final void l() {
        float f9;
        if (this.f22080o == null) {
            this.f22072f.add(new s(this, 0));
            return;
        }
        e();
        boolean b9 = b(getContext());
        e eVar = this.f22068b;
        if (b9 || eVar.getRepeatCount() == 0) {
            if (isVisible()) {
                eVar.f355m = true;
                eVar.g(false);
                Choreographer.getInstance().postFrameCallback(eVar);
                eVar.f349f = 0;
                if (eVar.d() && eVar.f351h == eVar.c()) {
                    eVar.h(eVar.b());
                } else if (!eVar.d() && eVar.f351h == eVar.b()) {
                    eVar.h(eVar.c());
                }
                Iterator it = eVar.f346c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(eVar);
                }
                this.f22066R = 1;
            } else {
                this.f22066R = 3;
            }
        }
        if (!b(getContext())) {
            if (eVar.f347d < 0.0f) {
                f9 = eVar.c();
            } else {
                f9 = eVar.b();
            }
            m((int) f9);
            eVar.g(true);
            eVar.e(eVar.d());
            if (!isVisible()) {
                this.f22066R = 1;
            }
        }
    }

    public final void m(int i6) {
        if (this.f22067a == null) {
            this.f22072f.add(new n(this, i6, 2));
        } else {
            this.f22068b.h((float) i6);
        }
    }

    public final void n(int i6) {
        if (this.f22067a == null) {
            this.f22072f.add(new n(this, i6, 0));
            return;
        }
        e eVar = this.f22068b;
        eVar.i(eVar.j, ((float) i6) + 0.99f);
    }

    public final void o(String str) {
        h hVar = this.f22067a;
        if (hVar == null) {
            this.f22072f.add(new m(this, str, 1));
            return;
        }
        C1758h d9 = hVar.d(str);
        if (d9 != null) {
            n((int) (d9.f23447b + d9.f23448c));
            return;
        }
        throw new IllegalArgumentException(A1.c.k("Cannot find marker with name ", str, "."));
    }

    public final void p(String str) {
        h hVar = this.f22067a;
        ArrayList arrayList = this.f22072f;
        if (hVar == null) {
            arrayList.add(new m(this, str, 0));
            return;
        }
        C1758h d9 = hVar.d(str);
        if (d9 != null) {
            int i6 = (int) d9.f23447b;
            int i9 = ((int) d9.f23448c) + i6;
            if (this.f22067a == null) {
                arrayList.add(new q(this, i6, i9));
                return;
            }
            this.f22068b.i((float) i6, ((float) i9) + 0.99f);
            return;
        }
        throw new IllegalArgumentException(A1.c.k("Cannot find marker with name ", str, "."));
    }

    public final void q(int i6) {
        if (this.f22067a == null) {
            this.f22072f.add(new n(this, i6, 1));
            return;
        }
        e eVar = this.f22068b;
        eVar.i((float) i6, (float) ((int) eVar.f353k));
    }

    public final void r(String str) {
        h hVar = this.f22067a;
        if (hVar == null) {
            this.f22072f.add(new m(this, str, 2));
            return;
        }
        C1758h d9 = hVar.d(str);
        if (d9 != null) {
            q((int) d9.f23447b);
            return;
        }
        throw new IllegalArgumentException(A1.c.k("Cannot find marker with name ", str, "."));
    }

    public final void s(float f9) {
        h hVar = this.f22067a;
        if (hVar == null) {
            this.f22072f.add(new p(this, f9, 2));
            return;
        }
        this.f22068b.h(g.f(hVar.f22007l, hVar.f22008m, f9));
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j5);
        }
    }

    public final void setAlpha(int i6) {
        this.f22081p = i6;
        invalidateSelf();
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        B1.c.b("Use addColorFilter instead.");
    }

    public final boolean setVisible(boolean z9, boolean z10) {
        boolean isVisible = isVisible();
        boolean visible = super.setVisible(z9, z10);
        if (z9) {
            int i6 = this.f22066R;
            if (i6 == 2) {
                j();
            } else if (i6 == 3) {
                l();
            }
        } else if (this.f22068b.f355m) {
            i();
            this.f22066R = 3;
        } else if (isVisible) {
            this.f22066R = 1;
        }
        return visible;
    }

    public final void start() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View) || !((View) callback).isInEditMode()) {
            j();
        }
    }

    public final void stop() {
        this.f22072f.clear();
        e eVar = this.f22068b;
        eVar.g(true);
        eVar.e(eVar.d());
        if (!isVisible()) {
            this.f22066R = 1;
        }
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
