package k8;

import L7.b;
import L7.i;
import V7.p;
import d8.s;
import f8.B;
import f8.r;
import g8.C1012b;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;

/* renamed from: k8.b  reason: case insensitive filesystem */
public abstract class C1375b {

    /* renamed from: a  reason: collision with root package name */
    public static final u f20266a = new u("CLOSED", 0);

    /* renamed from: b  reason: collision with root package name */
    public static final u f20267b = new u("UNDEFINED", 0);

    /* renamed from: c  reason: collision with root package name */
    public static final u f20268c = new u("REUSABLE_CLAIMED", 0);

    /* renamed from: d  reason: collision with root package name */
    public static final u f20269d = new u("NO_THREAD_ELEMENTS", 0);

    /* renamed from: e  reason: collision with root package name */
    public static final b f20270e = new b(6);

    /* renamed from: f  reason: collision with root package name */
    public static final b f20271f = new b(7);

    /* renamed from: g  reason: collision with root package name */
    public static final b f20272g = new b(8);

    public static final void a(int i6) {
        if (i6 < 1) {
            throw new IllegalArgumentException(j.e(i6, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object b(s sVar, long j, p pVar) {
        while (true) {
            if (sVar.f20306c >= j && !sVar.c()) {
                return sVar;
            }
            Object obj = C1376c.f20273a.get(sVar);
            u uVar = f20266a;
            if (obj == uVar) {
                return uVar;
            }
            s sVar2 = (s) ((C1376c) obj);
            if (sVar2 == null) {
                sVar2 = (s) pVar.invoke(Long.valueOf(sVar.f20306c + 1), sVar);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1376c.f20273a;
                    if (!atomicReferenceFieldUpdater.compareAndSet(sVar, (Object) null, sVar2)) {
                        if (atomicReferenceFieldUpdater.get(sVar) != null) {
                            break;
                        }
                    } else if (sVar.c()) {
                        sVar.d();
                    }
                }
            }
            sVar = sVar2;
        }
    }

    public static final s c(Object obj) {
        if (obj != f20266a) {
            return (s) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(i iVar, Throwable th) {
        Throwable th2;
        for (C1012b x : C1378e.f20276a) {
            try {
                x.x(th);
            } catch (Throwable th3) {
                if (th == th3) {
                    th2 = th;
                } else {
                    th2 = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    android.support.v4.media.session.i.a(th2, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
            }
        }
        try {
            android.support.v4.media.session.i.a(th, new C1379f(iVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final boolean e(Object obj) {
        if (obj == f20266a) {
            return true;
        }
        return false;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(i iVar, Object obj) {
        if (obj != f20269d) {
            if (obj instanceof z) {
                z zVar = (z) obj;
                w[] wVarArr = zVar.f20319c;
                int length = wVarArr.length - 1;
                if (length >= 0) {
                    while (true) {
                        int i6 = length - 1;
                        w wVar = wVarArr[length];
                        k.c(wVar);
                        wVar.e(zVar.f20318b[length]);
                        if (i6 >= 0) {
                            length = i6;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                Object w7 = iVar.w((Object) null, f20271f);
                k.d(w7, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
                ((w) w7).e(obj);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0084, code lost:
        if (r5.i0() != false) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009a, code lost:
        if (r5.i0() != false) goto L_0x009c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void h(L7.d r6, java.lang.Object r7) {
        /*
            boolean r0 = r6 instanceof k8.g
            if (r0 == 0) goto L_0x00a9
            k8.g r6 = (k8.g) r6
            java.lang.Throwable r0 = H7.i.a(r7)
            if (r0 != 0) goto L_0x000e
            r1 = r7
            goto L_0x0014
        L_0x000e:
            f8.p r1 = new f8.p
            r2 = 0
            r1.<init>(r0, r2)
        L_0x0014:
            f8.r r0 = r6.f20279d
            N7.c r2 = r6.f20280e
            L7.i r3 = r2.getContext()
            boolean r3 = j(r0, r3)
            r4 = 1
            if (r3 == 0) goto L_0x0030
            r6.f20281f = r1
            r6.f16197c = r4
            L7.i r7 = r2.getContext()
            i(r0, r7, r6)
            goto L_0x00ac
        L_0x0030:
            f8.O r0 = f8.m0.a()
            boolean r3 = r0.u0()
            if (r3 == 0) goto L_0x0042
            r6.f20281f = r1
            r6.f16197c = r4
            r0.r0(r6)
            goto L_0x00ac
        L_0x0042:
            r0.t0(r4)
            L7.i r1 = r2.getContext()     // Catch:{ all -> 0x0065 }
            f8.s r3 = f8.C0962s.f16272b     // Catch:{ all -> 0x0065 }
            L7.g r1 = r1.u(r3)     // Catch:{ all -> 0x0065 }
            f8.X r1 = (f8.X) r1     // Catch:{ all -> 0x0065 }
            if (r1 == 0) goto L_0x0067
            boolean r3 = r1.b()     // Catch:{ all -> 0x0065 }
            if (r3 != 0) goto L_0x0067
            java.util.concurrent.CancellationException r7 = r1.t()     // Catch:{ all -> 0x0065 }
            H7.h r7 = com.bumptech.glide.c.f(r7)     // Catch:{ all -> 0x0065 }
            r6.h(r7)     // Catch:{ all -> 0x0065 }
            goto L_0x0089
        L_0x0065:
            r7 = move-exception
            goto L_0x00a0
        L_0x0067:
            java.lang.Object r1 = r6.f20282g     // Catch:{ all -> 0x0065 }
            L7.i r3 = r2.getContext()     // Catch:{ all -> 0x0065 }
            java.lang.Object r1 = n(r3, r1)     // Catch:{ all -> 0x0065 }
            k8.u r5 = f20269d     // Catch:{ all -> 0x0065 }
            if (r1 == r5) goto L_0x007a
            f8.q0 r5 = f8.C0966w.y(r2, r3, r1)     // Catch:{ all -> 0x0065 }
            goto L_0x007b
        L_0x007a:
            r5 = 0
        L_0x007b:
            r2.h(r7)     // Catch:{ all -> 0x0093 }
            if (r5 == 0) goto L_0x0086
            boolean r7 = r5.i0()     // Catch:{ all -> 0x0065 }
            if (r7 == 0) goto L_0x0089
        L_0x0086:
            g(r3, r1)     // Catch:{ all -> 0x0065 }
        L_0x0089:
            boolean r7 = r0.w0()     // Catch:{ all -> 0x0065 }
            if (r7 != 0) goto L_0x0089
        L_0x008f:
            r0.q0(r4)
            goto L_0x00ac
        L_0x0093:
            r7 = move-exception
            if (r5 == 0) goto L_0x009c
            boolean r2 = r5.i0()     // Catch:{ all -> 0x0065 }
            if (r2 == 0) goto L_0x009f
        L_0x009c:
            g(r3, r1)     // Catch:{ all -> 0x0065 }
        L_0x009f:
            throw r7     // Catch:{ all -> 0x0065 }
        L_0x00a0:
            r6.g(r7)     // Catch:{ all -> 0x00a4 }
            goto L_0x008f
        L_0x00a4:
            r6 = move-exception
            r0.q0(r4)
            throw r6
        L_0x00a9:
            r6.h(r7)
        L_0x00ac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.C1375b.h(L7.d, java.lang.Object):void");
    }

    public static final void i(r rVar, i iVar, Runnable runnable) {
        try {
            rVar.x(iVar, runnable);
        } catch (Throwable th) {
            throw new B(th, rVar, iVar);
        }
    }

    public static final boolean j(r rVar, i iVar) {
        try {
            return rVar.n0(iVar);
        } catch (Throwable th) {
            throw new B(th, rVar, iVar);
        }
    }

    public static final long k(String str, long j, long j5, long j9) {
        String str2;
        int i6 = v.f20310a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        Long C2 = s.C(str2);
        if (C2 != null) {
            long longValue = C2.longValue();
            if (j5 <= longValue && longValue <= j9) {
                return longValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j5 + ".." + j9 + ", but is '" + longValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
    }

    public static int l(String str, int i6, int i9) {
        int i10;
        if ((i9 & 8) != 0) {
            i10 = Integer.MAX_VALUE;
        } else {
            i10 = 2097150;
        }
        return (int) k(str, (long) i6, (long) 1, (long) i10);
    }

    public static final Object m(i iVar) {
        Object w7 = iVar.w(0, f20270e);
        k.c(w7);
        return w7;
    }

    public static final Object n(i iVar, Object obj) {
        if (obj == null) {
            obj = m(iVar);
        }
        if (obj == 0) {
            return f20269d;
        }
        if (obj instanceof Integer) {
            return iVar.w(new z(((Number) obj).intValue(), iVar), f20272g);
        }
        return ((w) obj).f(iVar);
    }
}
