package E2;

import L1.d;
import android.view.View;
import b3.C0348e0;
import b3.C0373m1;
import b3.K1;
import d0.C0830d;
import d0.g;
import e3.C0868a;
import f3.C0926c;
import f3.C0937n;
import java.util.Objects;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f952a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f953b;

    public /* synthetic */ e(Object obj, int i6) {
        this.f952a = i6;
        this.f953b = obj;
    }

    private final void a() {
        synchronized (this) {
            ((g) this.f953b).f15543g = false;
        }
        do {
        } while (g.f15540r.poll() != null);
        if (!((g) this.f953b).f15545i.isAttachedToWindow()) {
            View view = ((g) this.f953b).f15545i;
            C0830d dVar = g.f15541s;
            view.removeOnAttachStateChangeListener(dVar);
            ((g) this.f953b).f15545i.addOnAttachStateChangeListener(dVar);
            return;
        }
        ((g) this.f953b).x();
    }

    private final void b() {
        C0868a aVar = (C0868a) this.f953b;
        synchronized (aVar.f15853a) {
            try {
                if (aVar.b()) {
                    String.valueOf(aVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **");
                    aVar.d();
                    if (aVar.b()) {
                        aVar.f15855c = 1;
                        aVar.e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c() {
        synchronized (((C0937n) this.f953b).f16167b) {
            try {
                C0926c cVar = (C0926c) ((C0937n) this.f953b).f16169d;
                if (cVar != null) {
                    cVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r3v26, types: [b3.F1, b3.c] */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0278, code lost:
        if (r6.T() >= 242600) goto L_0x027a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x005b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r15 = this;
            r0 = 0
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            r6 = 0
            int r7 = r15.f952a
            switch(r7) {
                case 0: goto L_0x0483;
                case 1: goto L_0x047b;
                case 2: goto L_0x044b;
                case 3: goto L_0x0443;
                case 4: goto L_0x043b;
                case 5: goto L_0x041f;
                case 6: goto L_0x040f;
                case 7: goto L_0x03f2;
                case 8: goto L_0x03e3;
                case 9: goto L_0x0350;
                case 10: goto L_0x0345;
                case 11: goto L_0x0324;
                case 12: goto L_0x030e;
                case 13: goto L_0x0304;
                case 14: goto L_0x02ed;
                case 15: goto L_0x02d1;
                case 16: goto L_0x01f4;
                case 17: goto L_0x00e3;
                case 18: goto L_0x00c6;
                case 19: goto L_0x0083;
                case 20: goto L_0x007b;
                case 21: goto L_0x0071;
                case 22: goto L_0x006d;
                case 23: goto L_0x0069;
                case 24: goto L_0x0065;
                case 25: goto L_0x002c;
                case 26: goto L_0x0024;
                case 27: goto L_0x001c;
                case 28: goto L_0x0014;
                default: goto L_0x000c;
            }
        L_0x000c:
            java.lang.Object r0 = r15.f953b
            e7.c r0 = (e7.c) r0
            r0.invoke()
            return
        L_0x0014:
            java.lang.Object r0 = r15.f953b
            e7.c r0 = (e7.c) r0
            r0.invoke()
            return
        L_0x001c:
            java.lang.Object r0 = r15.f953b
            e7.c r0 = (e7.c) r0
            r0.invoke()
            return
        L_0x0024:
            java.lang.Object r0 = r15.f953b
            e7.c r0 = (e7.c) r0
            r0.invoke()
            return
        L_0x002c:
            java.lang.Object r0 = r15.f953b
            i.E r0 = (i.C1068E) r0
            i.r r1 = r0.f17230c
            android.view.Menu r0 = r0.J()
            boolean r2 = r0 instanceof o.k
            if (r2 == 0) goto L_0x003e
            r2 = r0
            o.k r2 = (o.k) r2
            goto L_0x003f
        L_0x003e:
            r2 = r4
        L_0x003f:
            if (r2 == 0) goto L_0x0044
            r2.y()
        L_0x0044:
            r0.clear()     // Catch:{ all -> 0x0054 }
            boolean r3 = r1.onCreatePanelMenu(r6, r0)     // Catch:{ all -> 0x0054 }
            if (r3 == 0) goto L_0x0056
            boolean r1 = r1.onPreparePanel(r6, r4, r0)     // Catch:{ all -> 0x0054 }
            if (r1 != 0) goto L_0x0059
            goto L_0x0056
        L_0x0054:
            r0 = move-exception
            goto L_0x005f
        L_0x0056:
            r0.clear()     // Catch:{ all -> 0x0054 }
        L_0x0059:
            if (r2 == 0) goto L_0x005e
            r2.x()
        L_0x005e:
            return
        L_0x005f:
            if (r2 == 0) goto L_0x0064
            r2.x()
        L_0x0064:
            throw r0
        L_0x0065:
            r15.c()
            return
        L_0x0069:
            r15.b()
            return
        L_0x006d:
            r15.a()
            return
        L_0x0071:
            java.lang.Object r0 = r15.f953b
            com.bumptech.glide.m r0 = (com.bumptech.glide.m) r0
            W1.g r1 = r0.f9301c
            r1.d(r0)
            return
        L_0x007b:
            java.lang.Object r0 = r15.f953b
            c0.d r0 = (c0.d) r0
            r0.o(r6)
            return
        L_0x0083:
            java.lang.Object r0 = r15.f953b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.P1 r1 = r0.f8740i
            b3.C0389s0.j(r1)
            r1.m()
            long r3 = r1.I()
            r5 = 1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x00b9
            b3.R0 r0 = r0.f8743m
            b3.C0389s0.k(r0)
            r0.m()
            b3.J0 r1 = r0.f8336m
            if (r1 == 0) goto L_0x00a8
            r1.c()
        L_0x00a8:
            java.lang.Thread r1 = new java.lang.Thread
            b3.C0389s0.k(r0)
            b3.I0 r3 = new b3.I0
            r3.<init>(r0, r2)
            r1.<init>(r3)
            r1.start()
            goto L_0x00c5
        L_0x00b9:
            b3.Y r0 = r0.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r1 = "registerTrigger called but app not eligible"
            b3.W r0 = r0.j
            r0.a(r1)
        L_0x00c5:
            return
        L_0x00c6:
            java.lang.Object r0 = r15.f953b
            com.google.android.gms.measurement.internal.zzw r0 = (com.google.android.gms.measurement.internal.zzw) r0
            b3.s0 r0 = r0.f13760a
            b3.V0 r1 = r0.f8751u
            b3.C0389s0.i(r1)
            b3.V0 r0 = r0.f8751u
            b3.G r1 = b3.H.f8104D
            java.lang.Object r1 = r1.a(r4)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r0.q(r1)
            return
        L_0x00e3:
            java.lang.Object r2 = r15.f953b
            b3.K1 r2 = (b3.K1) r2
            b3.p0 r3 = r2.c()
            r3.m()
            b3.i0 r3 = new b3.i0
            r3.<init>(r2)
            r2.f8245k = r3
            b3.o r3 = new b3.o
            r3.<init>(r2)
            r3.o()
            r2.f8238c = r3
            b3.g r3 = r2.d0()
            b3.l0 r6 = r2.f8236a
            I2.D.g(r6)
            r3.f8561e = r6
            b3.p1 r3 = new b3.p1
            r3.<init>(r2)
            r3.o()
            r2.f8244i = r3
            b3.c r3 = new b3.c
            r3.<init>(r2)
            r3.o()
            r2.f8241f = r3
            b3.c0 r3 = new b3.c0
            r3.<init>(r2, r5)
            r3.o()
            r2.f8243h = r3
            b3.A1 r3 = new b3.A1
            r3.<init>(r2)
            r3.o()
            r2.f8240e = r3
            b3.e0 r3 = new b3.e0
            r3.<init>(r2)
            r2.f8239d = r3
            int r3 = r2.f8252r
            int r6 = r2.f8253s
            if (r3 == r6) goto L_0x0156
            b3.Y r3 = r2.a()
            int r6 = r2.f8252r
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r7 = r2.f8253s
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "Not all upload components initialized"
            b3.W r3 = r3.f8421g
            r3.c(r6, r7, r8)
        L_0x0156:
            java.util.concurrent.atomic.AtomicBoolean r3 = r2.f8247m
            r3.set(r5)
            b3.Y r3 = r2.a()
            java.lang.String r5 = "UploadController is now fully initialized"
            b3.W r3 = r3.f8428o
            r3.a(r5)
            b3.p0 r3 = r2.c()
            r3.m()
            b3.o r3 = r2.f8238c
            b3.K1.S(r3)
            r3.w()
            b3.o r3 = r2.f8238c
            b3.K1.S(r3)
            r3.m()
            r3.n()
            boolean r5 = r3.X()
            if (r5 == 0) goto L_0x01d2
            b3.G r5 = b3.H.f8200w0
            java.lang.Object r6 = r5.a(r4)
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r8 != 0) goto L_0x0197
            goto L_0x01d2
        L_0x0197:
            android.database.sqlite.SQLiteDatabase r6 = r3.d0()
            java.lang.Object r3 = r3.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            M2.a r7 = r3.f8741k
            r7.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.Object r4 = r5.a(r4)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String[] r4 = new java.lang.String[]{r7, r4}
            java.lang.String r5 = "trigger_uris"
            java.lang.String r7 = "abs(timestamp_millis - ?) > cast(? as integer)"
            int r4 = r6.delete(r5, r7, r4)
            if (r4 <= 0) goto L_0x01d2
            b3.Y r3 = r3.f8737f
            b3.C0389s0.l(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            b3.W r3 = r3.f8428o
            java.lang.String r5 = "Deleted stale trigger uris. rowsDeleted"
            r3.b(r4, r5)
        L_0x01d2:
            b3.p1 r3 = r2.f8244i
            b3.g0 r3 = r3.f8703i
            long r3 = r3.a()
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 != 0) goto L_0x01f0
            b3.p1 r0 = r2.f8244i
            b3.g0 r0 = r0.f8703i
            M2.a r1 = r2.e()
            r1.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            r0.b(r3)
        L_0x01f0:
            r2.L()
            return
        L_0x01f4:
            java.lang.Object r0 = r15.f953b
            b3.s1 r0 = (b3.C0390s1) r0
            V2.n r1 = r0.f8758c
            java.lang.Object r1 = r1.f5931c
            b3.v1 r1 = (b3.v1) r1
            r1.m()
            java.lang.Object r2 = r1.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.Y r7 = r2.f8737f
            b3.C0389s0.l(r7)
            java.lang.String r8 = "Application going to the background"
            b3.W r7 = r7.f8427n
            r7.a(r8)
            b3.h0 r7 = r2.f8736e
            b3.C0389s0.j(r7)
            b3.f0 r7 = r7.f8599t
            r7.b(r5)
            r1.m()
            r1.f8790e = r5
            b3.g r7 = r2.f8735d
            boolean r8 = r7.A()
            if (r8 != 0) goto L_0x0236
            long r8 = r0.f8757b
            b3.u1 r1 = r1.f8792g
            r1.a(r8, r6, r6)
            java.lang.Object r1 = r1.f8780c
            b3.t1 r1 = (b3.t1) r1
            r1.c()
        L_0x0236:
            b3.Y r1 = r2.f8737f
            b3.C0389s0.l(r1)
            long r8 = r0.f8756a
            java.lang.Long r0 = java.lang.Long.valueOf(r8)
            b3.W r6 = r1.f8426m
            java.lang.String r8 = "Application backgrounded at: timestamp_millis"
            r6.b(r0, r8)
            b3.R0 r0 = r2.f8743m
            b3.C0389s0.k(r0)
            r0.m()
            r0.n()
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.n1 r6 = r0.o()
            r6.m()
            r6.n()
            boolean r8 = r6.t()
            if (r8 != 0) goto L_0x0268
            goto L_0x027a
        L_0x0268:
            java.lang.Object r6 = r6.f2148b
            b3.s0 r6 = (b3.C0389s0) r6
            b3.P1 r6 = r6.f8740i
            b3.C0389s0.j(r6)
            int r6 = r6.T()
            r8 = 242600(0x3b3a8, float:3.39955E-40)
            if (r6 < r8) goto L_0x0290
        L_0x027a:
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            b3.R1 r5 = r0.C(r5)
            b3.h1 r6 = new b3.h1
            r6.<init>(r0, r5, r3)
            r0.A(r6)
        L_0x0290:
            b3.G r0 = b3.H.f8127O0
            boolean r0 = r7.w(r4, r0)
            if (r0 == 0) goto L_0x02d0
            b3.P1 r0 = r2.f8740i
            b3.C0389s0.j(r0)
            android.content.Context r3 = r2.f8732a
            java.lang.String r4 = r3.getPackageName()
            java.lang.String r5 = r7.f8560d
            boolean r0 = r0.N(r4, r5)
            if (r0 == 0) goto L_0x02ae
            r3 = 1000(0x3e8, double:4.94E-321)
            goto L_0x02b8
        L_0x02ae:
            java.lang.String r0 = r3.getPackageName()
            b3.G r3 = b3.H.f8106E
            long r3 = r7.t(r0, r3)
        L_0x02b8:
            b3.C0389s0.l(r1)
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            b3.W r1 = r1.f8428o
            java.lang.String r5 = "[sgtm] Scheduling batch upload with minimum latency in millis"
            r1.b(r0, r5)
            b3.V0 r0 = r2.f8751u
            b3.C0389s0.i(r0)
            b3.V0 r0 = r2.f8751u
            r0.q(r3)
        L_0x02d0:
            return
        L_0x02d1:
            java.lang.Object r0 = r15.f953b
            b3.k1 r0 = (b3.C0367k1) r0
            java.lang.Object r0 = r0.f8629b
            b3.m1 r0 = (b3.C0373m1) r0
            b3.n1 r0 = r0.f8654c
            java.lang.Object r1 = r0.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.p0 r1 = r1.f8738g
            b3.C0389s0.l(r1)
            b3.l1 r2 = new b3.l1
            r2.<init>(r0, r6)
            r1.v(r2)
            return
        L_0x02ed:
            java.lang.Object r0 = r15.f953b
            b3.m1 r0 = (b3.C0373m1) r0
            b3.n1 r0 = r0.f8654c
            android.content.ComponentName r1 = new android.content.ComponentName
            java.lang.Object r2 = r0.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            android.content.Context r2 = r2.f8732a
            java.lang.String r3 = "com.google.android.gms.measurement.AppMeasurementService"
            r1.<init>(r2, r3)
            r0.x(r1)
            return
        L_0x0304:
            java.lang.Object r0 = r15.f953b
            b3.e0 r0 = (b3.C0348e0) r0
            b3.K1 r0 = r0.f8548a
            r0.L()
            return
        L_0x030e:
            java.lang.Object r0 = r15.f953b
            androidx.media.a r0 = (androidx.media.a) r0
            androidx.media.MediaBrowserServiceCompat r1 = r0.f7664d
            u.e r1 = r1.f7659b
            y1.e r0 = r0.f7662b
            java.lang.Object r0 = r0.f24377b
            android.os.Messenger r0 = (android.os.Messenger) r0
            android.os.IBinder r0 = r0.getBinder()
            r1.remove(r0)
            return
        L_0x0324:
            java.lang.Object r0 = r15.f953b
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            java.lang.Object r0 = r0.f7558a
            monitor-enter(r0)
            java.lang.Object r1 = r15.f953b     // Catch:{ all -> 0x0342 }
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1     // Catch:{ all -> 0x0342 }
            java.lang.Object r1 = r1.f7563f     // Catch:{ all -> 0x0342 }
            java.lang.Object r2 = r15.f953b     // Catch:{ all -> 0x0342 }
            androidx.lifecycle.C r2 = (androidx.lifecycle.C) r2     // Catch:{ all -> 0x0342 }
            java.lang.Object r3 = androidx.lifecycle.C.f7557k     // Catch:{ all -> 0x0342 }
            r2.f7563f = r3     // Catch:{ all -> 0x0342 }
            monitor-exit(r0)     // Catch:{ all -> 0x0342 }
            java.lang.Object r0 = r15.f953b
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            r0.k(r1)
            return
        L_0x0342:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0342 }
            throw r1
        L_0x0345:
            java.lang.Object r0 = r15.f953b
            androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
            r0.setScrollState(r6)
            r0.t()
            return
        L_0x0350:
            java.lang.Object r2 = r15.f953b
            Y.e r2 = (Y.e) r2
            boolean r3 = r2.f6426o
            if (r3 != 0) goto L_0x035a
            goto L_0x03da
        L_0x035a:
            boolean r3 = r2.f6424m
            Y.a r4 = r2.f6413a
            if (r3 == 0) goto L_0x0372
            r2.f6424m = r6
            long r7 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            r4.f6407e = r7
            r9 = -1
            r4.f6409g = r9
            r4.f6408f = r7
            r3 = 1056964608(0x3f000000, float:0.5)
            r4.f6410h = r3
        L_0x0372:
            long r7 = r4.f6409g
            int r3 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r3 <= 0) goto L_0x0387
            long r7 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            long r9 = r4.f6409g
            int r3 = r4.f6411i
            long r11 = (long) r3
            long r9 = r9 + r11
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 <= 0) goto L_0x0387
            goto L_0x038d
        L_0x0387:
            boolean r3 = r2.e()
            if (r3 != 0) goto L_0x0390
        L_0x038d:
            r2.f6426o = r6
            goto L_0x03da
        L_0x0390:
            boolean r3 = r2.f6425n
            android.widget.ListView r5 = r2.f6415c
            if (r3 == 0) goto L_0x03ab
            r2.f6425n = r6
            long r9 = android.os.SystemClock.uptimeMillis()
            r13 = 0
            r14 = 0
            r11 = 3
            r12 = 0
            r7 = r9
            android.view.MotionEvent r3 = android.view.MotionEvent.obtain(r7, r9, r11, r12, r13, r14)
            r5.onTouchEvent(r3)
            r3.recycle()
        L_0x03ab:
            long r6 = r4.f6408f
            int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r3 == 0) goto L_0x03db
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            float r3 = r4.a(r0)
            r6 = -1065353216(0xffffffffc0800000, float:-4.0)
            float r6 = r6 * r3
            float r6 = r6 * r3
            r7 = 1082130432(0x40800000, float:4.0)
            float r3 = r3 * r7
            float r3 = r3 + r6
            long r6 = r4.f6408f
            long r6 = r0 - r6
            r4.f6408f = r0
            float r0 = (float) r6
            float r0 = r0 * r3
            float r1 = r4.f6406d
            float r0 = r0 * r1
            int r0 = (int) r0
            p.l0 r1 = r2.f6428q
            r1.scrollListBy(r0)
            androidx.core.view.ViewCompat.U(r5, r15)
        L_0x03da:
            return
        L_0x03db:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Cannot compute scroll delta before calling start()"
            r0.<init>(r1)
            throw r0
        L_0x03e3:
            java.lang.Object r0 = r15.f953b
            com.google.android.material.textfield.TextInputLayout r0 = (com.google.android.material.textfield.TextInputLayout) r0
            K3.p r0 = r0.f14227c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f3461g
            r0.performClick()
            r0.jumpDrawablesToCurrentState()
            return
        L_0x03f2:
            java.lang.Object r0 = r15.f953b
            I4.w r0 = (I4.w) r0
            r0.getClass()
        L_0x03f9:
            java.lang.Object r1 = r0.f2685d     // Catch:{ InterruptedException -> 0x0407 }
            java.lang.ref.ReferenceQueue r1 = (java.lang.ref.ReferenceQueue) r1     // Catch:{ InterruptedException -> 0x0407 }
            java.lang.ref.Reference r1 = r1.remove()     // Catch:{ InterruptedException -> 0x0407 }
            J1.c r1 = (J1.C0113c) r1     // Catch:{ InterruptedException -> 0x0407 }
            r0.e(r1)     // Catch:{ InterruptedException -> 0x0407 }
            goto L_0x03f9
        L_0x0407:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
            goto L_0x03f9
        L_0x040f:
            java.lang.Object r0 = r15.f953b
            H2.y r0 = (H2.y) r0
            H2.q r0 = r0.f1976n
            F2.b r1 = new F2.b
            r2 = 4
            r1.<init>(r2)
            r0.c(r1)
            return
        L_0x041f:
            java.lang.Object r0 = r15.f953b
            y1.d r0 = (y1.C1867d) r0
            java.lang.Object r0 = r0.f24375b
            H2.o r0 = (H2.o) r0
            G2.c r0 = r0.f1935h
            java.lang.Class r1 = r0.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = " disconnecting because it was signed out."
            java.lang.String r1 = r1.concat(r2)
            r0.d(r1)
            return
        L_0x043b:
            java.lang.Object r0 = r15.f953b
            H2.o r0 = (H2.o) r0
            r0.h()
            return
        L_0x0443:
            java.lang.Object r0 = r15.f953b
            androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r0
            r0.C0()
            return
        L_0x044b:
            java.lang.Object r0 = r15.f953b
            H0.v r0 = (H0.C0023v) r0
            int r1 = r0.f1800A
            android.animation.ValueAnimator r4 = r0.f1825z
            if (r1 == r5) goto L_0x0458
            if (r1 == r3) goto L_0x045b
            goto L_0x047a
        L_0x0458:
            r4.cancel()
        L_0x045b:
            r0.f1800A = r2
            java.lang.Object r0 = r4.getAnimatedValue()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            float[] r1 = new float[r3]
            r1[r6] = r0
            r0 = 0
            r1[r5] = r0
            r4.setFloatValues(r1)
            r0 = 500(0x1f4, float:7.0E-43)
            long r0 = (long) r0
            r4.setDuration(r0)
            r4.start()
        L_0x047a:
            return
        L_0x047b:
            java.lang.Object r0 = r15.f953b
            android.view.View r0 = (android.view.View) r0
            r0.setLayerType(r5, r4)
            return
        L_0x0483:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TIMEOUT"
            r0.<init>(r1)
            java.lang.Object r1 = r15.f953b
            f3.j r1 = (f3.C0933j) r1
            r1.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.e.run():void");
    }

    public e(C0348e0 e0Var, boolean z9) {
        this.f952a = 13;
        this.f953b = e0Var;
    }

    public e(C0373m1 m1Var) {
        this.f952a = 14;
        Objects.requireNonNull(m1Var);
        this.f953b = m1Var;
    }

    public e(K1 k12, d dVar) {
        this.f952a = 17;
        Objects.requireNonNull(k12);
        this.f953b = k12;
    }
}
