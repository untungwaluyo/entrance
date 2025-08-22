package C0;

import I2.C0075g;
import I2.D;
import I4.G;
import I4.I;
import M4.C0130l;
import M4.O;
import M4.P;
import U4.o;
import U4.t;
import V.C0194d;
import V3.b;
import X.g;
import a.C0252a;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ViewCompat;
import b4.d;
import d8.C0857a;
import e4.C0870b;
import f3.C0924a;
import f3.C0927d;
import f3.C0929f;
import f3.C0939p;
import f8.C0969z;
import g6.V;
import h4.C1045a;
import id.masook.masookpersonal.ui.MainActivity;
import io.sentry.C1220k;
import io.sentry.C1222k1;
import io.sentry.C1237p1;
import io.sentry.E1;
import io.sentry.F2;
import io.sentry.s2;
import io.sentry.t2;
import io.sentry.util.c;
import io.sentry.w2;
import io.sentry.y2;
import j6.C1296a;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.k;
import m2.C1410e;
import y.C1857i;
import y.C1858j;

public final /* synthetic */ class a implements C1858j, C0924a, C0927d, C1410e, o, C0929f, d, B4.a, y2, C1237p1, c, C1222k1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f510a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f511b;

    public /* synthetic */ a(Object obj, int i6) {
        this.f510a = i6;
        this.f511b = obj;
    }

    public void a(V v9) {
        ((io.sentry.V) this.f511b).B(new V(4));
    }

    public Object apply(Object obj) {
        ((C0130l) this.f511b).getClass();
        String g5 = P.f3971b.g((O) obj);
        k.e(g5, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        byte[] bytes = g5.getBytes(C0857a.f15772a);
        k.e(bytes, "getBytes(...)");
        return bytes;
    }

    public Object b(C1857i iVar) {
        C0969z zVar = (C0969z) this.f511b;
        zVar.d(new b((Object) iVar, (Object) zVar, 0));
        return "Deferred.asListenableFuture";
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.util.Date} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(io.sentry.V r7) {
        /*
            r6 = this;
            int r0 = r6.f510a
            switch(r0) {
                case 20: goto L_0x00c2;
                case 21: goto L_0x00a5;
                case 22: goto L_0x0093;
                case 23: goto L_0x007d;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r6.f511b
            io.sentry.android.replay.capture.q r0 = (io.sentry.android.replay.capture.q) r0
            java.lang.String r1 = "this$0"
            kotlin.jvm.internal.k.f(r0, r1)
            java.lang.String r1 = "it"
            kotlin.jvm.internal.k.f(r7, r1)
            io.sentry.protocol.t r1 = r0.j()
            r7.g(r1)
            java.lang.String r7 = r7.n()
            if (r7 == 0) goto L_0x0027
            r1 = 46
            java.lang.String r7 = d8.l.b0(r1, r7, r7)
            goto L_0x0028
        L_0x0027:
            r7 = 0
        L_0x0028:
            b8.h[] r1 = io.sentry.android.replay.capture.d.f18678q
            r2 = 2
            r1 = r1[r2]
            io.sentry.android.replay.capture.b r0 = r0.f18689l
            r0.getClass()
            java.lang.String r2 = "property"
            kotlin.jvm.internal.k.f(r1, r2)
            java.util.concurrent.atomic.AtomicReference r1 = r0.f18673a
            java.lang.Object r1 = r1.getAndSet(r7)
            boolean r2 = kotlin.jvm.internal.k.a(r1, r7)
            if (r2 != 0) goto L_0x007c
            e7.c r2 = new e7.c
            io.sentry.android.replay.capture.d r3 = r0.f18675c
            r4 = 8
            r2.<init>(r1, r7, r3, r4)
            io.sentry.android.replay.capture.d r7 = r0.f18674b
            io.sentry.m2 r0 = r7.f18679a
            io.sentry.util.thread.a r0 = r0.getThreadChecker()
            boolean r0 = r0.c()
            io.sentry.m2 r1 = r7.f18679a
            if (r0 == 0) goto L_0x006c
            java.util.concurrent.ScheduledExecutorService r7 = io.sentry.android.replay.capture.d.h(r7)
            io.sentry.android.replay.capture.c r0 = new io.sentry.android.replay.capture.c
            r3 = 1
            r0.<init>(r2, r3)
            java.lang.String r2 = "CaptureStrategy.runInBackground"
            O3.b.s(r7, r1, r2, r0)
            goto L_0x007c
        L_0x006c:
            r2.invoke()     // Catch:{ all -> 0x0070 }
            goto L_0x007c
        L_0x0070:
            r7 = move-exception
            io.sentry.ILogger r0 = r1.getLogger()
            io.sentry.S1 r1 = io.sentry.S1.ERROR
            java.lang.String r2 = "Failed to execute task CaptureStrategy.runInBackground"
            r0.q(r1, r2, r7)
        L_0x007c:
            return
        L_0x007d:
            java.lang.String r0 = "this$0"
            java.lang.Object r1 = r6.f511b
            io.sentry.android.replay.capture.h r1 = (io.sentry.android.replay.capture.h) r1
            kotlin.jvm.internal.k.f(r1, r0)
            java.lang.String r0 = "it"
            kotlin.jvm.internal.k.f(r7, r0)
            io.sentry.protocol.t r0 = r1.j()
            r7.g(r0)
            return
        L_0x0093:
            java.lang.Object r0 = r6.f511b
            io.sentry.android.core.internal.gestures.f r0 = (io.sentry.android.core.internal.gestures.f) r0
            r0.getClass()
            I4.g r1 = new I4.g
            r2 = 14
            r1.<init>((java.lang.Object) r0, (java.lang.Object) r7, (int) r2)
            r7.p(r1)
            return
        L_0x00a5:
            io.sentry.v2 r7 = r7.u()
            if (r7 == 0) goto L_0x00c1
            java.util.Date r7 = r7.f19477a
            if (r7 != 0) goto L_0x00b1
            r7 = 0
            goto L_0x00b7
        L_0x00b1:
            java.lang.Object r7 = r7.clone()
            java.util.Date r7 = (java.util.Date) r7
        L_0x00b7:
            if (r7 == 0) goto L_0x00c1
            java.lang.Object r7 = r6.f511b
            java.util.concurrent.atomic.AtomicBoolean r7 = (java.util.concurrent.atomic.AtomicBoolean) r7
            r0 = 1
            r7.set(r0)
        L_0x00c1:
            return
        L_0x00c2:
            java.lang.Object r0 = r6.f511b
            io.sentry.android.core.M r0 = (io.sentry.android.core.M) r0
            java.util.concurrent.atomic.AtomicLong r0 = r0.f18298a
            long r1 = r0.get()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x00f8
            io.sentry.v2 r7 = r7.u()
            if (r7 == 0) goto L_0x00f8
            r1 = 0
            java.util.Date r7 = r7.f19477a
            if (r7 != 0) goto L_0x00df
            r2 = r1
            goto L_0x00e5
        L_0x00df:
            java.lang.Object r2 = r7.clone()
            java.util.Date r2 = (java.util.Date) r2
        L_0x00e5:
            if (r2 == 0) goto L_0x00f8
            if (r7 != 0) goto L_0x00ea
            goto L_0x00f1
        L_0x00ea:
            java.lang.Object r7 = r7.clone()
            r1 = r7
            java.util.Date r1 = (java.util.Date) r1
        L_0x00f1:
            long r1 = r1.getTime()
            r0.set(r1)
        L_0x00f8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.a.c(io.sentry.V):void");
    }

    public Object d() {
        Object obj = this.f511b;
        switch (this.f510a) {
            case 7:
                Constructor constructor = (Constructor) obj;
                try {
                    return constructor.newInstance(new Object[0]);
                } catch (InstantiationException e9) {
                    throw new RuntimeException("Failed to invoke constructor '" + X4.c.b(constructor) + "' with no args", e9);
                } catch (InvocationTargetException e10) {
                    throw new RuntimeException("Failed to invoke constructor '" + X4.c.b(constructor) + "' with no args", e10.getCause());
                } catch (IllegalAccessException e11) {
                    b bVar = X4.c.f6378a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e11);
                }
            default:
                Class cls = (Class) obj;
                try {
                    return t.f5624a.a(cls);
                } catch (Exception e12) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e12);
                }
        }
    }

    public void e(w2 w2Var) {
        t2 t2Var = (t2) this.f511b;
        C1220k kVar = t2Var.f19412q;
        if (kVar != null) {
            kVar.d(w2Var);
        }
        s2 s2Var = t2Var.f19402f;
        F2 f22 = t2Var.f19413r;
        if (f22.f18054h != null) {
            if (f22.f18053g) {
                ListIterator listIterator = t2Var.f19399c.listIterator();
                while (listIterator.hasNext()) {
                    w2 w2Var2 = (w2) listIterator.next();
                    if (!w2Var2.f19525f && w2Var2.f19521b == null) {
                        return;
                    }
                }
            }
            t2Var.i();
        } else if (s2Var.f19386a) {
            t2Var.p(s2Var.f19387b, (E1) null);
        }
    }

    public void f(B4.b bVar) {
        C0870b bVar2 = (C0870b) this.f511b;
        bVar2.getClass();
        Log.isLoggable("FirebaseCrashlytics", 3);
        bVar2.f15871b.set((C0870b) bVar.get());
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x0041 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object g() {
        /*
            r6 = this;
            int r0 = r6.f510a
            switch(r0) {
                case 25: goto L_0x0073;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r6.f511b
            io.sentry.cache.e r0 = (io.sentry.cache.e) r0
            io.sentry.android.core.SentryAndroidOptions r1 = r0.f18863a
            java.lang.String r2 = ".scope-cache"
            java.io.File r2 = io.sentry.cache.a.b(r1, r2)
            if (r2 != 0) goto L_0x0027
            io.sentry.ILogger r0 = r1.getLogger()
            io.sentry.S1 r1 = io.sentry.S1.INFO
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "Cache dir is not set, cannot store in scope cache"
            r0.h(r1, r3, r2)
            io.sentry.cache.tape.b r0 = new io.sentry.cache.tape.b
            r0.<init>()
            goto L_0x0072
        L_0x0027:
            java.io.File r3 = new java.io.File
            java.lang.String r4 = "breadcrumbs.json"
            r3.<init>(r2, r4)
            int r2 = r1.getMaxBreadcrumbs()     // Catch:{ IOException -> 0x0041 }
            java.io.RandomAccessFile r4 = io.sentry.cache.tape.i.a(r3)     // Catch:{ IOException -> 0x0041 }
            io.sentry.cache.tape.i r5 = new io.sentry.cache.tape.i     // Catch:{ all -> 0x003c }
            r5.<init>(r3, r4, r2)     // Catch:{ all -> 0x003c }
            goto L_0x0051
        L_0x003c:
            r2 = move-exception
            r4.close()     // Catch:{ IOException -> 0x0041 }
            throw r2     // Catch:{ IOException -> 0x0041 }
        L_0x0041:
            r3.delete()     // Catch:{ IOException -> 0x0061 }
            int r2 = r1.getMaxBreadcrumbs()     // Catch:{ IOException -> 0x0061 }
            java.io.RandomAccessFile r4 = io.sentry.cache.tape.i.a(r3)     // Catch:{ IOException -> 0x0061 }
            io.sentry.cache.tape.i r5 = new io.sentry.cache.tape.i     // Catch:{ all -> 0x005c }
            r5.<init>(r3, r4, r2)     // Catch:{ all -> 0x005c }
        L_0x0051:
            io.sentry.v1 r1 = new io.sentry.v1
            r1.<init>((java.lang.Object) r0)
            io.sentry.cache.tape.e r0 = new io.sentry.cache.tape.e
            r0.<init>(r5, r1)
            goto L_0x0072
        L_0x005c:
            r0 = move-exception
            r4.close()     // Catch:{ IOException -> 0x0061 }
            throw r0     // Catch:{ IOException -> 0x0061 }
        L_0x0061:
            r0 = move-exception
            io.sentry.ILogger r1 = r1.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.ERROR
            java.lang.String r3 = "Failed to create breadcrumbs queue"
            r1.q(r2, r3, r0)
            io.sentry.cache.tape.b r0 = new io.sentry.cache.tape.b
            r0.<init>()
        L_0x0072:
            return r0
        L_0x0073:
            java.lang.Object r0 = r6.f511b
            io.sentry.cache.b r0 = (io.sentry.cache.b) r0
            io.sentry.m2 r0 = r0.f18854a
            io.sentry.c0 r0 = r0.getSerializer()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.a.g():java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [java.lang.Object, g6.p] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:133:0x0537 */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x03d3  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x03dc  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x04f9  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0579  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object h(D8.a r50) {
        /*
            r49 = this;
            r1 = r49
            r0 = r50
            int r8 = r1.f510a
            switch(r8) {
                case 12: goto L_0x057e;
                default: goto L_0x0009;
            }
        L_0x0009:
            int r8 = com.google.firebase.crashlytics.CrashlyticsRegistrar.f14315d
            java.lang.Object r8 = r1.f511b
            com.google.firebase.crashlytics.CrashlyticsRegistrar r8 = (com.google.firebase.crashlytics.CrashlyticsRegistrar) r8
            r8.getClass()
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.Class<V3.g> r11 = V3.g.class
            java.lang.Object r11 = r0.a(r11)
            V3.g r11 = (V3.g) r11
            java.lang.Class<C4.e> r12 = C4.e.class
            java.lang.Object r12 = r0.a(r12)
            C4.e r12 = (C4.e) r12
            java.lang.Class<e4.b> r13 = e4.C0870b.class
            b4.n r13 = r0.k(r13)
            java.lang.Class<X3.a> r14 = X3.a.class
            b4.n r14 = r0.k(r14)
            java.lang.Class<L4.a> r15 = L4.a.class
            b4.n r15 = r0.k(r15)
            b4.p r2 = r8.f14316a
            java.lang.Object r2 = r0.e(r2)
            java.util.concurrent.ExecutorService r2 = (java.util.concurrent.ExecutorService) r2
            b4.p r3 = r8.f14317b
            java.lang.Object r3 = r0.e(r3)
            java.util.concurrent.ExecutorService r3 = (java.util.concurrent.ExecutorService) r3
            b4.p r8 = r8.f14318c
            java.lang.Object r0 = r0.e(r8)
            java.util.concurrent.ExecutorService r0 = (java.util.concurrent.ExecutorService) r0
            r11.a()
            android.content.Context r8 = r11.f5977a
            java.lang.String r4 = r8.getPackageName()
            i4.d r7 = new i4.d
            r7.<init>(r2, r3)
            n4.b r2 = new n4.b
            r2.<init>(r8)
            D8.a r3 = new D8.a
            r3.<init>((V3.g) r11)
            h4.y r5 = new h4.y
            r5.<init>(r8, r4, r12, r3)
            e4.b r4 = new e4.b
            r4.<init>(r13)
            H2.i r12 = new H2.i
            r12.<init>((b4.n) r14)
            h4.j r14 = new h4.j
            r14.<init>(r3, r2)
            N4.c r13 = N4.c.f4282a
            N4.d r13 = N4.d.f4284a
            N4.c r16 = N4.c.f4282a
            N4.a r6 = N4.c.a(r13)
            h4.j r1 = r6.f4273b
            r33 = r9
            r9 = 0
            if (r1 == 0) goto L_0x0091
            r13.toString()
            goto L_0x009b
        L_0x0091:
            r6.f4273b = r14
            r13.toString()
            n8.d r1 = r6.f4272a
            r1.a(r9)
        L_0x009b:
            L8.h r1 = new L8.h
            r6 = 27
            r1.<init>((java.lang.Object) r15, (int) r6)
            h4.r r6 = new h4.r
            d4.a r10 = new d4.a
            r10.<init>(r12)
            d4.a r15 = new d4.a
            r15.<init>(r12)
            r12 = r6
            r13 = r11
            r20 = r14
            r14 = r5
            r18 = r15
            r15 = r4
            r16 = r3
            r17 = r10
            r19 = r2
            r21 = r1
            r22 = r7
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            i4.d r1 = r6.f17003o
            r11.a()
            V3.i r4 = r11.f5979c
            java.lang.String r4 = r4.f5992b
            java.lang.String r10 = "com.google.firebase.crashlytics.mapping_file_id"
            java.lang.String r11 = "string"
            int r10 = h4.g.d(r8, r10, r11)
            if (r10 != 0) goto L_0x00dc
            java.lang.String r10 = "com.crashlytics.android.build_id"
            int r10 = h4.g.d(r8, r10, r11)
        L_0x00dc:
            if (r10 == 0) goto L_0x00e8
            android.content.res.Resources r11 = r8.getResources()
            java.lang.String r10 = r11.getString(r10)
            r12 = r10
            goto L_0x00e9
        L_0x00e8:
            r12 = r9
        L_0x00e9:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.String r10 = "com.google.firebase.crashlytics.build_ids_lib"
            java.lang.String r11 = "array"
            int r10 = h4.g.d(r8, r10, r11)
            java.lang.String r14 = "com.google.firebase.crashlytics.build_ids_arch"
            int r14 = h4.g.d(r8, r14, r11)
            java.lang.String r15 = "com.google.firebase.crashlytics.build_ids_build_id"
            int r11 = h4.g.d(r8, r15, r11)
            java.lang.String r15 = "FirebaseCrashlytics"
            if (r10 == 0) goto L_0x010a
            if (r14 == 0) goto L_0x010a
            if (r11 != 0) goto L_0x0115
        L_0x010a:
            r21 = r0
            r19 = r1
            r20 = r6
            r22 = r7
            r7 = 3
            goto L_0x018b
        L_0x0115:
            android.content.res.Resources r9 = r8.getResources()
            java.lang.String[] r9 = r9.getStringArray(r10)
            android.content.res.Resources r10 = r8.getResources()
            java.lang.String[] r10 = r10.getStringArray(r14)
            android.content.res.Resources r14 = r8.getResources()
            java.lang.String[] r11 = r14.getStringArray(r11)
            int r14 = r9.length
            r19 = r1
            int r1 = r11.length
            if (r14 != r1) goto L_0x0137
            int r1 = r10.length
            int r14 = r11.length
            if (r1 == r14) goto L_0x013e
        L_0x0137:
            r21 = r0
            r20 = r6
            r22 = r7
            goto L_0x0167
        L_0x013e:
            r1 = 0
        L_0x013f:
            int r14 = r11.length
            if (r1 >= r14) goto L_0x015f
            h4.d r14 = new h4.d
            r20 = r6
            r6 = r9[r1]
            r21 = r0
            r0 = r10[r1]
            r22 = r7
            r7 = r11[r1]
            r14.<init>(r6, r0, r7)
            r13.add(r14)
            r0 = 1
            int r1 = r1 + r0
            r6 = r20
            r0 = r21
            r7 = r22
            goto L_0x013f
        L_0x015f:
            r21 = r0
            r20 = r6
            r22 = r7
            r7 = 3
            goto L_0x01aa
        L_0x0167:
            int r0 = r9.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r10.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r6 = r11.length
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 3
            java.lang.Object[] r9 = new java.lang.Object[r7]
            r10 = 0
            r9[r10] = r0
            r0 = 1
            r9[r0] = r1
            r0 = 2
            r9[r0] = r6
            java.lang.String r0 = "Lengths did not match: %d %d %d"
            java.lang.String.format(r0, r9)
            android.util.Log.isLoggable(r15, r7)
            goto L_0x01aa
        L_0x018b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r9 = new java.lang.Object[r7]
            r10 = 0
            r9[r10] = r0
            r0 = 1
            r9[r0] = r1
            r0 = 2
            r9[r0] = r6
            java.lang.String r0 = "Could not find resources: %d %d %d"
            java.lang.String.format(r0, r9)
            android.util.Log.isLoggable(r15, r7)
        L_0x01aa:
            android.util.Log.isLoggable(r15, r7)
            java.util.Iterator r0 = r13.iterator()
        L_0x01b1:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01c4
            java.lang.Object r1 = r0.next()
            h4.d r1 = (h4.d) r1
            java.lang.String r1 = r1.f16937a
            android.util.Log.isLoggable(r15, r7)
            r7 = 3
            goto L_0x01b1
        L_0x01c4:
            V2.n r0 = new V2.n
            r0.<init>((android.content.Context) r8)
            java.lang.String r1 = r8.getPackageName()     // Catch:{ NameNotFoundException -> 0x0569 }
            java.lang.String r14 = r5.d()     // Catch:{ NameNotFoundException -> 0x0569 }
            android.content.pm.PackageManager r6 = r8.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0569 }
            r7 = 0
            android.content.pm.PackageInfo r6 = r6.getPackageInfo(r1, r7)     // Catch:{ NameNotFoundException -> 0x0569 }
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ NameNotFoundException -> 0x0569 }
            r9 = 28
            if (r7 < r9) goto L_0x01e9
            long r9 = r6.getLongVersionCode()     // Catch:{ NameNotFoundException -> 0x01f6 }
            java.lang.String r7 = java.lang.Long.toString(r9)     // Catch:{ NameNotFoundException -> 0x01f6 }
            goto L_0x01ef
        L_0x01e9:
            int r7 = r6.versionCode     // Catch:{ NameNotFoundException -> 0x0569 }
            java.lang.String r7 = java.lang.Integer.toString(r7)     // Catch:{ NameNotFoundException -> 0x0569 }
        L_0x01ef:
            java.lang.String r6 = r6.versionName     // Catch:{ NameNotFoundException -> 0x0569 }
            if (r6 != 0) goto L_0x01fb
            java.lang.String r6 = "0.0"
            goto L_0x01fb
        L_0x01f6:
            r1 = r15
            r2 = 0
            goto L_0x056c
        L_0x01fb:
            com.google.android.material.datepicker.c r9 = new com.google.android.material.datepicker.c     // Catch:{ NameNotFoundException -> 0x0569 }
            r10 = r9
            r11 = r4
            r46 = r9
            r9 = r15
            r15 = r1
            r16 = r7
            r17 = r6
            r18 = r0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch:{ NameNotFoundException -> 0x0567 }
            r0 = 2
            android.util.Log.isLoggable(r9, r0)
            b3.C r0 = new b3.C
            r1 = 24
            r0.<init>(r1)
            java.lang.String r1 = r5.d()
            b3.C r10 = new b3.C
            r11 = 22
            r10.<init>(r11)
            g6.w r11 = new g6.w
            r11.<init>((java.lang.Object) r10)
            io.sentry.v1 r12 = new io.sentry.v1
            r12.<init>((n4.C1444b) r2)
            java.util.Locale r2 = java.util.Locale.US
            java.lang.String r2 = "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/"
            java.lang.String r13 = "/settings"
            java.lang.String r2 = A1.c.k(r2, r4, r13)
            k8.u r13 = new k8.u
            r13.<init>((java.lang.String) r2, (b3.C) r0)
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r2 = h4.y.f17024h
            java.lang.String r14 = ""
            java.lang.String r0 = r0.replaceAll(r2, r14)
            java.lang.String r14 = android.os.Build.MODEL
            java.lang.String r15 = ""
            java.lang.String r14 = r14.replaceAll(r2, r15)
            java.lang.String r15 = "/"
            java.lang.String r25 = kotlin.jvm.internal.j.g(r0, r15, r14)
            java.lang.String r0 = android.os.Build.VERSION.INCREMENTAL
            java.lang.String r14 = ""
            java.lang.String r26 = r0.replaceAll(r2, r14)
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            java.lang.String r14 = ""
            java.lang.String r27 = r0.replaceAll(r2, r14)
            java.lang.String r0 = "com.google.firebase.crashlytics.mapping_file_id"
            java.lang.String r2 = "string"
            int r0 = h4.g.d(r8, r0, r2)
            if (r0 != 0) goto L_0x0273
            java.lang.String r0 = "com.crashlytics.android.build_id"
            int r0 = h4.g.d(r8, r0, r2)
        L_0x0273:
            if (r0 == 0) goto L_0x027e
            android.content.res.Resources r2 = r8.getResources()
            java.lang.String r0 = r2.getString(r0)
            goto L_0x027f
        L_0x027e:
            r0 = 0
        L_0x027f:
            java.lang.String[] r0 = new java.lang.String[]{r0, r4, r6, r7}
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r14 = 0
        L_0x0289:
            java.lang.String r15 = ""
            r16 = r9
            r9 = 4
            if (r14 >= r9) goto L_0x02ac
            r9 = r0[r14]
            r17 = r0
            if (r9 == 0) goto L_0x02a5
            java.lang.String r0 = "-"
            java.lang.String r0 = r9.replace(r0, r15)
            java.util.Locale r9 = java.util.Locale.US
            java.lang.String r0 = r0.toLowerCase(r9)
            r2.add(r0)
        L_0x02a5:
            r0 = 1
            int r14 = r14 + r0
            r9 = r16
            r0 = r17
            goto L_0x0289
        L_0x02ac:
            java.util.Collections.sort(r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x02b8:
            boolean r14 = r2.hasNext()
            if (r14 == 0) goto L_0x02c8
            java.lang.Object r14 = r2.next()
            java.lang.String r14 = (java.lang.String) r14
            r0.append(r14)
            goto L_0x02b8
        L_0x02c8:
            java.lang.String r0 = r0.toString()
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x02d9
            java.lang.String r0 = h4.g.h(r0)
            r29 = r0
            goto L_0x02db
        L_0x02d9:
            r29 = 0
        L_0x02db:
            if (r1 == 0) goto L_0x02de
            goto L_0x02df
        L_0x02de:
            r9 = 1
        L_0x02df:
            p4.c r0 = new p4.c
            int r32 = android.support.v4.media.session.h.e(r9)
            r23 = r0
            r24 = r4
            r28 = r5
            r30 = r6
            r31 = r7
            r23.<init>(r24, r25, r26, r27, r28, r29, r30, r31, r32)
            g6.p r1 = new g6.p
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r2.<init>()
            r1.f16687h = r2
            java.util.concurrent.atomic.AtomicReference r4 = new java.util.concurrent.atomic.AtomicReference
            f3.j r5 = new f3.j
            r5.<init>()
            r4.<init>(r5)
            r1.f16688i = r4
            r1.f16680a = r8
            r1.f16681b = r0
            r1.f16683d = r10
            r1.f16682c = r11
            r1.f16684e = r12
            r1.f16685f = r13
            r1.f16686g = r3
            p4.a r0 = b3.C0334A.e(r10)
            r2.set(r0)
            java.lang.Object r0 = r1.f16680a
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r2 = "com.google.firebase.crashlytics"
            r3 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r2, r3)
            java.lang.String r2 = "existing_instance_identifier"
            java.lang.String r0 = r0.getString(r2, r15)
            java.lang.Object r2 = r1.f16681b
            p4.c r2 = (p4.C1588c) r2
            java.lang.String r2 = r2.f22201f
            boolean r0 = r0.equals(r2)
            java.lang.Object r2 = r1.f16688i
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2
            java.lang.Object r3 = r1.f16687h
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3
            if (r0 == 0) goto L_0x035d
            r0 = 1
            p4.a r4 = r1.a(r0)
            if (r4 == 0) goto L_0x035d
            r3.set(r4)
            java.lang.Object r0 = r2.get()
            f3.j r0 = (f3.C0933j) r0
            r0.c(r4)
            r0 = 0
            f3.p r2 = a.C0252a.q(r0)
            goto L_0x0397
        L_0x035d:
            r0 = 3
            p4.a r4 = r1.a(r0)
            if (r4 == 0) goto L_0x0370
            r3.set(r4)
            java.lang.Object r0 = r2.get()
            f3.j r0 = (f3.C0933j) r0
            r0.c(r4)
        L_0x0370:
            java.lang.Object r0 = r1.f16686g
            D8.a r0 = (D8.a) r0
            java.lang.Object r2 = r0.f670b
            f3.j r2 = (f3.C0933j) r2
            f3.p r2 = r2.f16151a
            java.lang.Object r3 = r0.f672d
            monitor-enter(r3)
            java.lang.Object r0 = r0.f673e     // Catch:{ all -> 0x0564 }
            f3.j r0 = (f3.C0933j) r0     // Catch:{ all -> 0x0564 }
            f3.p r0 = r0.f16151a     // Catch:{ all -> 0x0564 }
            monitor-exit(r3)     // Catch:{ all -> 0x0564 }
            f3.p r0 = i4.C1117a.a(r2, r0)
            io.sentry.j1 r2 = new io.sentry.j1
            r3 = 14
            r4 = r22
            r2.<init>((java.lang.Object) r1, (java.lang.Object) r4, (int) r3)
            i4.b r3 = r4.f17438a
            f3.p r2 = r0.k(r3, r2)
        L_0x0397:
            X0.l r0 = new X0.l
            r3 = 7
            r0.<init>(r3)
            r3 = r21
            r2.c(r3, r0)
            r0 = r20
            n4.b r2 = r0.f16998i
            android.content.Context r3 = r0.f16990a
            if (r3 == 0) goto L_0x03d0
            android.content.res.Resources r4 = r3.getResources()
            if (r4 == 0) goto L_0x03d0
            java.lang.String r5 = "bool"
            java.lang.String r6 = "com.crashlytics.RequireBuildId"
            int r5 = h4.g.d(r3, r6, r5)
            if (r5 <= 0) goto L_0x03bf
            boolean r4 = r4.getBoolean(r5)
            goto L_0x03d1
        L_0x03bf:
            java.lang.String r4 = "string"
            int r4 = h4.g.d(r3, r6, r4)
            if (r4 <= 0) goto L_0x03d0
            java.lang.String r4 = r3.getString(r4)
            boolean r4 = java.lang.Boolean.parseBoolean(r4)
            goto L_0x03d1
        L_0x03d0:
            r4 = 1
        L_0x03d1:
            if (r4 != 0) goto L_0x03dc
            r4 = r16
            r5 = 2
            android.util.Log.isLoggable(r4, r5)
            r5 = r46
            goto L_0x03ea
        L_0x03dc:
            r4 = r16
            r5 = r46
            java.lang.Object r6 = r5.f13944b
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L_0x055c
        L_0x03ea:
            h4.e r6 = new h4.e
            r6.<init>()
            java.lang.String r6 = r6.f16942a
            V2.n r7 = new V2.n     // Catch:{ Exception -> 0x0551 }
            java.lang.String r8 = "crash_marker"
            r9 = 23
            r7.<init>(r8, r2, r9)     // Catch:{ Exception -> 0x0551 }
            r0.f16995f = r7     // Catch:{ Exception -> 0x0551 }
            V2.n r7 = new V2.n     // Catch:{ Exception -> 0x0551 }
            java.lang.String r8 = "initialization_marker"
            r7.<init>(r8, r2, r9)     // Catch:{ Exception -> 0x0551 }
            r0.f16994e = r7     // Catch:{ Exception -> 0x0551 }
            n4.b r7 = new n4.b     // Catch:{ Exception -> 0x0551 }
            r8 = r19
            r7.<init>(r6, r2, r8)     // Catch:{ Exception -> 0x0551 }
            j4.e r9 = new j4.e     // Catch:{ Exception -> 0x0551 }
            r9.<init>(r2)     // Catch:{ Exception -> 0x0551 }
            io.sentry.j1 r2 = new io.sentry.j1     // Catch:{ Exception -> 0x0551 }
            b3.z r10 = new b3.z     // Catch:{ Exception -> 0x0551 }
            r11 = 28
            r10.<init>(r11)     // Catch:{ Exception -> 0x0551 }
            r11 = 1
            q4.a[] r12 = new q4.C1612a[r11]     // Catch:{ Exception -> 0x0551 }
            r11 = 0
            r12[r11] = r10     // Catch:{ Exception -> 0x0551 }
            r2.<init>((q4.C1612a[]) r12)     // Catch:{ Exception -> 0x0551 }
            L8.h r10 = r0.f17002n     // Catch:{ Exception -> 0x0551 }
            r10.getClass()     // Catch:{ Exception -> 0x0551 }
            X0.l r11 = new X0.l     // Catch:{ Exception -> 0x0551 }
            r12 = 8
            r11.<init>(r12)     // Catch:{ Exception -> 0x0551 }
            java.lang.Object r10 = r10.f3856b     // Catch:{ Exception -> 0x0551 }
            b4.n r10 = (b4.n) r10     // Catch:{ Exception -> 0x0551 }
            r10.a(r11)     // Catch:{ Exception -> 0x0551 }
            android.content.Context r10 = r0.f16990a     // Catch:{ Exception -> 0x0551 }
            h4.y r11 = r0.f16997h     // Catch:{ Exception -> 0x0551 }
            n4.b r12 = r0.f16998i     // Catch:{ Exception -> 0x0551 }
            V2.n r13 = r0.f16992c     // Catch:{ Exception -> 0x0551 }
            h4.j r14 = r0.f17000l     // Catch:{ Exception -> 0x0551 }
            i4.d r15 = r0.f17003o     // Catch:{ Exception -> 0x0551 }
            r35 = r10
            r36 = r11
            r37 = r12
            r38 = r5
            r39 = r9
            r40 = r7
            r41 = r2
            r42 = r1
            r43 = r13
            r44 = r14
            r45 = r15
            I2.g r44 = I2.C0075g.g(r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45)     // Catch:{ Exception -> 0x0551 }
            h4.m r2 = new h4.m     // Catch:{ Exception -> 0x0551 }
            android.content.Context r10 = r0.f16990a     // Catch:{ Exception -> 0x0551 }
            h4.y r11 = r0.f16997h     // Catch:{ Exception -> 0x0551 }
            D8.a r12 = r0.f16991b     // Catch:{ Exception -> 0x0551 }
            n4.b r13 = r0.f16998i     // Catch:{ Exception -> 0x0551 }
            V2.n r14 = r0.f16995f     // Catch:{ Exception -> 0x0551 }
            e4.b r15 = r0.f17001m     // Catch:{ Exception -> 0x0551 }
            r16 = r4
            d4.a r4 = r0.f16999k     // Catch:{ Exception -> 0x054e }
            r17 = r3
            h4.j r3 = r0.f17000l     // Catch:{ Exception -> 0x054e }
            r18 = r1
            i4.d r1 = r0.f17003o     // Catch:{ Exception -> 0x054e }
            r35 = r2
            r36 = r10
            r37 = r11
            r38 = r12
            r39 = r13
            r40 = r14
            r41 = r5
            r42 = r7
            r43 = r9
            r45 = r15
            r46 = r4
            r47 = r3
            r48 = r1
            r35.<init>(r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48)     // Catch:{ Exception -> 0x054e }
            r0.f16996g = r2     // Catch:{ Exception -> 0x054e }
            V2.n r1 = r0.f16994e     // Catch:{ Exception -> 0x054e }
            java.lang.Object r2 = r1.f5930b     // Catch:{ Exception -> 0x054e }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x054e }
            java.lang.Object r1 = r1.f5931c     // Catch:{ Exception -> 0x054e }
            n4.b r1 = (n4.C1444b) r1     // Catch:{ Exception -> 0x054e }
            r1.getClass()     // Catch:{ Exception -> 0x054e }
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x054e }
            java.lang.Object r1 = r1.f20837c     // Catch:{ Exception -> 0x054e }
            java.io.File r1 = (java.io.File) r1     // Catch:{ Exception -> 0x054e }
            r3.<init>(r1, r2)     // Catch:{ Exception -> 0x054e }
            boolean r1 = r3.exists()     // Catch:{ Exception -> 0x054e }
            i4.b r2 = r8.f17438a     // Catch:{ Exception -> 0x054e }
            java.util.concurrent.ExecutorService r2 = r2.f17434a     // Catch:{ Exception -> 0x054e }
            h4.o r3 = new h4.o     // Catch:{ Exception -> 0x054e }
            r4 = 0
            r3.<init>(r0, r4)     // Catch:{ Exception -> 0x054e }
            java.util.concurrent.Future r2 = r2.submit(r3)     // Catch:{ Exception -> 0x054e }
            r3 = 3
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ Exception -> 0x04cc }
            java.lang.Object r2 = r2.get(r3, r5)     // Catch:{ Exception -> 0x04cc }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ Exception -> 0x04cc }
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x054e }
            r5.equals(r2)     // Catch:{ Exception -> 0x054e }
        L_0x04cc:
            h4.m r2 = r0.f16996g     // Catch:{ Exception -> 0x054e }
            java.lang.Thread$UncaughtExceptionHandler r5 = java.lang.Thread.getDefaultUncaughtExceptionHandler()     // Catch:{ Exception -> 0x054e }
            i4.d r7 = r2.f16968e     // Catch:{ Exception -> 0x054e }
            i4.b r7 = r7.f17438a     // Catch:{ Exception -> 0x054e }
            B5.d r9 = new B5.d     // Catch:{ Exception -> 0x054e }
            r10 = 18
            r9.<init>((java.lang.Object) r2, (java.lang.Object) r6, (int) r10)     // Catch:{ Exception -> 0x054e }
            r7.a(r9)     // Catch:{ Exception -> 0x054e }
            y1.d r6 = new y1.d     // Catch:{ Exception -> 0x054e }
            r7 = 28
            r6.<init>(r2, r7)     // Catch:{ Exception -> 0x054e }
            h4.t r7 = new h4.t     // Catch:{ Exception -> 0x054e }
            e4.b r9 = r2.j     // Catch:{ Exception -> 0x054e }
            r10 = r18
            r7.<init>(r6, r10, r5, r9)     // Catch:{ Exception -> 0x054e }
            r2.f16976n = r7     // Catch:{ Exception -> 0x054e }
            java.lang.Thread.setDefaultUncaughtExceptionHandler(r7)     // Catch:{ Exception -> 0x054e }
            i4.b r2 = r8.f17438a
            if (r1 == 0) goto L_0x051b
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            r5 = r17
            int r1 = r5.checkCallingOrSelfPermission(r1)     // Catch:{ Exception -> 0x054e }
            if (r1 != 0) goto L_0x0517
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r5.getSystemService(r1)     // Catch:{ Exception -> 0x054e }
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch:{ Exception -> 0x054e }
            android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()     // Catch:{ Exception -> 0x054e }
            if (r1 == 0) goto L_0x051b
            boolean r1 = r1.isConnectedOrConnecting()     // Catch:{ Exception -> 0x054e }
            if (r1 == 0) goto L_0x051b
        L_0x0517:
            r1 = r16
            r5 = 3
            goto L_0x051f
        L_0x051b:
            r1 = r16
            r3 = 3
            goto L_0x0541
        L_0x051f:
            android.util.Log.isLoggable(r1, r5)     // Catch:{ Exception -> 0x053f }
            java.util.concurrent.ExecutorService r2 = r2.f17434a     // Catch:{ Exception -> 0x053f }
            h4.n r6 = new h4.n     // Catch:{ Exception -> 0x053f }
            r7 = 1
            r6.<init>(r0, r10, r7)     // Catch:{ Exception -> 0x053f }
            java.util.concurrent.Future r2 = r2.submit(r6)     // Catch:{ Exception -> 0x053f }
            android.util.Log.isLoggable(r1, r5)     // Catch:{ Exception -> 0x053f }
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ InterruptedException -> 0x0537, ExecutionException | TimeoutException -> 0x0555 }
            r2.get(r3, r5)     // Catch:{ InterruptedException -> 0x0537, ExecutionException | TimeoutException -> 0x0555 }
            goto L_0x0555
        L_0x0537:
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch:{ Exception -> 0x053f }
            r2.interrupt()     // Catch:{ Exception -> 0x053f }
            goto L_0x0555
        L_0x053f:
            r2 = 0
            goto L_0x0553
        L_0x0541:
            android.util.Log.isLoggable(r1, r3)
            h4.n r3 = new h4.n
            r4 = 0
            r3.<init>(r0, r10, r4)
            r2.a(r3)
            goto L_0x0555
        L_0x054e:
            r1 = r16
            goto L_0x053f
        L_0x0551:
            r1 = r4
            goto L_0x053f
        L_0x0553:
            r0.f16996g = r2
        L_0x0555:
            d4.b r9 = new d4.b
            r0 = 0
            r9.<init>((int) r0)
            goto L_0x056d
        L_0x055c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin"
            r0.<init>(r1)
            throw r0
        L_0x0564:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0564 }
            throw r0
        L_0x0567:
            r1 = r9
            goto L_0x056a
        L_0x0569:
            r1 = r15
        L_0x056a:
            r2 = 0
        L_0x056c:
            r9 = r2
        L_0x056d:
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r33
            r4 = 16
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x057d
            r0 = 3
            android.util.Log.isLoggable(r1, r0)
        L_0x057d:
            return r9
        L_0x057e:
            java.lang.Object r0 = r1.f511b
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.a.h(D8.a):java.lang.Object");
    }

    public void i(Object obj) {
        Object obj2 = this.f511b;
        switch (this.f510a) {
            case 9:
                ((W6.b) obj2).invoke(obj);
                return;
            case 10:
                ((W6.b) obj2).invoke(obj);
                return;
            case 28:
                int i6 = MainActivity.f17631U;
                ((C1296a) obj2).invoke(obj);
                return;
            default:
                int i9 = MainActivity.f17631U;
                ((C1296a) obj2).invoke(obj);
                return;
        }
    }

    public boolean j(K4.c cVar, int i6, Bundle bundle) {
        K4.c cVar2;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 25 && (i6 & 1) != 0) {
            try {
                ((g) cVar.f3545b).g();
                Parcelable parcelable = (Parcelable) ((g) cVar.f3545b).d();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception unused) {
                return false;
            }
        }
        ClipDescription b9 = ((g) cVar.f3545b).b();
        g gVar = (g) cVar.f3545b;
        ClipData clipData = new ClipData(b9, new ClipData.Item(gVar.e()));
        if (i9 >= 31) {
            cVar2 = new K4.c(clipData, 2);
        } else {
            C0194d dVar = new C0194d();
            dVar.f5834b = clipData;
            dVar.f5835c = 2;
            cVar2 = dVar;
        }
        cVar2.q(gVar.h());
        cVar2.setExtras(bundle);
        if (ViewCompat.S((AppCompatEditText) this.f511b, cVar2.build()) == null) {
            return true;
        }
        return false;
    }

    public Object p(C0939p pVar) {
        Object obj;
        boolean z9;
        switch (this.f510a) {
            case 1:
                ((C0075g) this.f511b).getClass();
                Class<IOException> cls = IOException.class;
                synchronized (pVar.f16170a) {
                    D.i("Task is not yet complete", pVar.f16172c);
                    if (pVar.f16173d) {
                        throw new CancellationException("Task is already canceled.");
                    } else if (!cls.isInstance(pVar.f16175f)) {
                        Exception exc = pVar.f16175f;
                        if (exc == null) {
                            obj = pVar.f16174e;
                        } else {
                            throw new RuntimeException(exc);
                        }
                    } else {
                        throw cls.cast(pVar.f16175f);
                    }
                }
                Bundle bundle = (Bundle) obj;
                if (bundle != null) {
                    String string = bundle.getString("registration_id");
                    if (string != null || (string = bundle.getString("unregistered")) != null) {
                        return string;
                    }
                    String string2 = bundle.getString("error");
                    if ("RST".equals(string2)) {
                        throw new IOException("INSTANCE_ID_RESET");
                    } else if (string2 != null) {
                        throw new IOException(string2);
                    } else {
                        bundle.toString();
                        new Throwable();
                        throw new IOException("SERVICE_NOT_AVAILABLE");
                    }
                } else {
                    throw new IOException("SERVICE_NOT_AVAILABLE");
                }
            case 15:
                ((C0075g) this.f511b).getClass();
                if (pVar.j()) {
                    C1045a aVar = (C1045a) pVar.h();
                    String str = aVar.f16932b;
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    File file = aVar.f16933c;
                    if (file.delete()) {
                        file.getPath();
                        Log.isLoggable("FirebaseCrashlytics", 3);
                    } else {
                        file.getPath();
                    }
                    z9 = true;
                } else {
                    pVar.g();
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 16:
                ((CountDownLatch) this.f511b).countDown();
                return null;
            case 17:
                return (C0939p) ((h4.k) this.f511b).call();
            default:
                ((Runnable) this.f511b).run();
                return C0252a.q((Object) null);
        }
    }

    public void u(C0939p pVar) {
        switch (this.f510a) {
            case 2:
                G.b((Intent) this.f511b);
                return;
            case 3:
                ((I) this.f511b).f2610b.c((Object) null);
                return;
            default:
                ((ScheduledFuture) this.f511b).cancel(false);
                return;
        }
    }
}
