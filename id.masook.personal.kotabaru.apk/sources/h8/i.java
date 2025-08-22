package h8;

import A1.c;
import H7.r;
import L7.d;
import M7.a;
import V7.l;
import V7.q;
import c1.K;
import f8.C0950f;
import f8.C0952h;
import f8.s0;
import j8.n;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.C1375b;
import k8.s;
import k8.u;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;

public class i implements m {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f17173b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f17174c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f17175d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f17176e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f17177f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f17178g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f17179h;

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f17180i;
    public static final /* synthetic */ AtomicReferenceFieldUpdater j;
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* renamed from: a  reason: collision with root package name */
    public final int f17181a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Class<i> cls = i.class;
        f17173b = AtomicLongFieldUpdater.newUpdater(cls, "sendersAndCloseStatus$volatile");
        f17174c = AtomicLongFieldUpdater.newUpdater(cls, "receivers$volatile");
        f17175d = AtomicLongFieldUpdater.newUpdater(cls, "bufferEnd$volatile");
        f17176e = AtomicLongFieldUpdater.newUpdater(cls, "completedExpandBuffersAndPauseFlag$volatile");
        Class<Object> cls2 = Object.class;
        f17177f = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "sendSegment$volatile");
        f17178g = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "receiveSegment$volatile");
        f17179h = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "bufferEndSegment$volatile");
        f17180i = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_closeCause$volatile");
        j = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "closeHandler$volatile");
    }

    public i(int i6) {
        long j5;
        this.f17181a = i6;
        if (i6 >= 0) {
            q qVar = k.f17183a;
            if (i6 == 0) {
                j5 = 0;
            } else if (i6 != Integer.MAX_VALUE) {
                j5 = (long) i6;
            } else {
                j5 = Long.MAX_VALUE;
            }
            this.bufferEnd$volatile = j5;
            this.completedExpandBuffersAndPauseFlag$volatile = f17175d.get(this);
            q qVar2 = new q(0, (q) null, this, 3);
            this.sendSegment$volatile = qVar2;
            this.receiveSegment$volatile = qVar2;
            if (B()) {
                qVar2 = k.f17183a;
                k.d(qVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            this.bufferEndSegment$volatile = qVar2;
            this._closeCause$volatile = k.f17200s;
            return;
        }
        throw new IllegalArgumentException(c.g(i6, "Invalid channel capacity: ", ", should be >=0").toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object E(h8.i r13, N7.c r14) {
        /*
            boolean r0 = r14 instanceof h8.g
            if (r0 == 0) goto L_0x0014
            r0 = r14
            h8.g r0 = (h8.g) r0
            int r1 = r0.f17169f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.f17169f = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            h8.g r0 = new h8.g
            r0.<init>(r13, r14)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r14 = r6.f17167d
            M7.a r0 = M7.a.f4149a
            int r1 = r6.f17169f
            r2 = 1
            if (r1 == 0) goto L_0x0036
            if (r1 != r2) goto L_0x002e
            com.bumptech.glide.c.p(r14)
            h8.p r14 = (h8.p) r14
            java.lang.Object r13 = r14.f17206a
            goto L_0x0099
        L_0x002e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0036:
            com.bumptech.glide.c.p(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = f17178g
            java.lang.Object r14 = r14.get(r13)
            h8.q r14 = (h8.q) r14
        L_0x0041:
            boolean r1 = r13.z()
            if (r1 == 0) goto L_0x0051
            java.lang.Throwable r13 = r13.s()
            h8.n r14 = new h8.n
            r14.<init>(r13)
            goto L_0x009f
        L_0x0051:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = f17174c
            long r4 = r1.getAndIncrement(r13)
            int r1 = h8.k.f17184b
            long r7 = (long) r1
            long r9 = r4 / r7
            long r7 = r4 % r7
            int r3 = (int) r7
            long r7 = r14.f20306c
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x006d
            h8.q r1 = r13.r(r9, r14)
            if (r1 != 0) goto L_0x006c
            goto L_0x0041
        L_0x006c:
            r14 = r1
        L_0x006d:
            r12 = 0
            r7 = r13
            r8 = r14
            r9 = r3
            r10 = r4
            java.lang.Object r1 = r7.L(r8, r9, r10, r12)
            k8.u r7 = h8.k.f17194m
            if (r1 == r7) goto L_0x00a0
            k8.u r7 = h8.k.f17196o
            if (r1 != r7) goto L_0x008a
            long r7 = r13.v()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L_0x0041
            r14.a()
            goto L_0x0041
        L_0x008a:
            k8.u r7 = h8.k.f17195n
            if (r1 != r7) goto L_0x009b
            r6.f17169f = r2
            r1 = r13
            r2 = r14
            java.lang.Object r13 = r1.F(r2, r3, r4, r6)
            if (r13 != r0) goto L_0x0099
            return r0
        L_0x0099:
            r14 = r13
            goto L_0x009f
        L_0x009b:
            r14.a()
            r14 = r1
        L_0x009f:
            return r14
        L_0x00a0:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.i.E(h8.i, N7.c):java.lang.Object");
    }

    public static boolean K(Object obj) {
        if (obj instanceof C0950f) {
            k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return k.a((C0950f) obj, r.f2055a, (q) null);
        } else if (obj instanceof f) {
            return k.a(((f) obj).f17166b, Boolean.TRUE, (q) null);
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
    }

    public static final q b(i iVar, long j5, q qVar) {
        Object b9;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j9;
        long j10;
        iVar.getClass();
        q qVar2 = k.f17183a;
        j jVar = j.f17182a;
        loop0:
        while (true) {
            b9 = C1375b.b(qVar, j5, jVar);
            if (C1375b.e(b9)) {
                break;
            }
            s c9 = C1375b.c(b9);
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17177f;
                s sVar = (s) atomicReferenceFieldUpdater.get(iVar);
                if (sVar.f20306c >= c9.f20306c) {
                    break loop0;
                } else if (c9.i()) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(iVar, sVar, c9)) {
                        if (atomicReferenceFieldUpdater.get(iVar) != sVar) {
                            if (c9.e()) {
                                c9.d();
                            }
                        }
                    }
                    if (sVar.e()) {
                        sVar.d();
                    }
                }
            }
        }
        boolean e9 = C1375b.e(b9);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f17174c;
        if (e9) {
            iVar.m();
            if (qVar.f20306c * ((long) k.f17184b) >= atomicLongFieldUpdater2.get(iVar)) {
                return null;
            }
            qVar.a();
            return null;
        }
        q qVar3 = (q) C1375b.c(b9);
        long j11 = qVar3.f20306c;
        if (j11 <= j5) {
            return qVar3;
        }
        long j12 = ((long) k.f17184b) * j11;
        do {
            atomicLongFieldUpdater = f17173b;
            j9 = atomicLongFieldUpdater.get(iVar);
            j10 = 1152921504606846975L & j9;
            if (j10 >= j12) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(iVar, j9, j10 + (((long) ((int) (j9 >> 60))) << 60)));
        if (j11 * ((long) k.f17184b) >= atomicLongFieldUpdater2.get(iVar)) {
            return null;
        }
        qVar3.a();
        return null;
    }

    public static final void c(i iVar, Object obj, C0952h hVar) {
        iVar.getClass();
        hVar.h(com.bumptech.glide.c.f(iVar.u()));
    }

    public static final void d(i iVar, s0 s0Var, q qVar, int i6) {
        iVar.getClass();
        s0Var.a(qVar, i6 + k.f17184b);
    }

    public static final int e(i iVar, q qVar, int i6, Object obj, long j5, Object obj2, boolean z9) {
        iVar.getClass();
        qVar.m(i6, obj);
        if (z9) {
            return iVar.M(qVar, i6, obj, j5, obj2, z9);
        }
        Object k2 = qVar.k(i6);
        if (k2 == null) {
            if (iVar.h(j5)) {
                if (qVar.j((Object) null, k.f17186d, i6)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (qVar.j((Object) null, obj2, i6)) {
                    return 2;
                }
            }
        } else if (k2 instanceof s0) {
            qVar.m(i6, (Object) null);
            if (iVar.J(k2, obj)) {
                qVar.n(i6, k.f17191i);
                return 0;
            }
            u uVar = k.f17192k;
            if (qVar.f17208f.getAndSet((i6 * 2) + 1, uVar) != uVar) {
                qVar.l(i6, true);
            }
            return 5;
        }
        return iVar.M(qVar, i6, obj, j5, obj2, z9);
    }

    public static void x(i iVar) {
        iVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17176e;
        if ((atomicLongFieldUpdater.addAndGet(iVar, 1) & 4611686018427387904L) != 0) {
            do {
            } while ((atomicLongFieldUpdater.get(iVar) & 4611686018427387904L) != 0);
        }
    }

    public boolean A() {
        return false;
    }

    public final boolean B() {
        long j5 = f17175d.get(this);
        if (j5 == 0 || j5 == Long.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final void C(long j5, q qVar) {
        q qVar2;
        q qVar3;
        while (qVar.f20306c < j5 && (qVar3 = (q) qVar.b()) != null) {
            qVar = qVar3;
        }
        while (true) {
            if (!qVar.c() || (qVar2 = (q) qVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17179h;
                    s sVar = (s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f20306c < qVar.f20306c) {
                        if (!qVar.i()) {
                            continue;
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, qVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != sVar) {
                                if (qVar.e()) {
                                    qVar.d();
                                }
                            }
                        }
                        if (sVar.e()) {
                            sVar.d();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            qVar = qVar2;
        }
    }

    public final Object D(d dVar, Object obj) {
        C0952h hVar = new C0952h(1, K.p(dVar));
        hVar.u();
        hVar.h(com.bumptech.glide.c.f(u()));
        Object t2 = hVar.t();
        if (t2 == a.f4149a) {
            return t2;
        }
        return r.f2055a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object F(h8.q r10, int r11, long r12, N7.c r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof h8.h
            if (r0 == 0) goto L_0x0013
            r0 = r14
            h8.h r0 = (h8.h) r0
            int r1 = r0.f17172f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f17172f = r1
            goto L_0x0018
        L_0x0013:
            h8.h r0 = new h8.h
            r0.<init>(r9, r14)
        L_0x0018:
            java.lang.Object r14 = r0.f17170d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17172f
            r3 = 1
            if (r2 == 0) goto L_0x0030
            if (r2 != r3) goto L_0x0028
            com.bumptech.glide.c.p(r14)
            goto L_0x00ed
        L_0x0028:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0030:
            com.bumptech.glide.c.p(r14)
            r0.f17172f = r3
            L7.d r14 = c1.K.p(r0)
            f8.h r14 = f8.C0966w.m(r14)
            h8.x r0 = new h8.x     // Catch:{ all -> 0x0065 }
            r0.<init>(r14)     // Catch:{ all -> 0x0065 }
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r7 = r0
            java.lang.Object r2 = r2.L(r3, r4, r5, r7)     // Catch:{ all -> 0x0065 }
            k8.u r3 = h8.k.f17194m     // Catch:{ all -> 0x0065 }
            if (r2 != r3) goto L_0x0054
            r0.a(r10, r11)     // Catch:{ all -> 0x0065 }
            goto L_0x00e6
        L_0x0054:
            k8.u r11 = h8.k.f17196o     // Catch:{ all -> 0x0065 }
            r8 = 0
            if (r2 != r11) goto L_0x00dd
            long r2 = r9.v()     // Catch:{ all -> 0x0065 }
            int r11 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r11 >= 0) goto L_0x0068
            r10.a()     // Catch:{ all -> 0x0065 }
            goto L_0x0068
        L_0x0065:
            r10 = move-exception
            goto L_0x00f2
        L_0x0068:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = f17178g     // Catch:{ all -> 0x0065 }
            java.lang.Object r10 = r10.get(r9)     // Catch:{ all -> 0x0065 }
            h8.q r10 = (h8.q) r10     // Catch:{ all -> 0x0065 }
        L_0x0070:
            boolean r11 = r9.z()     // Catch:{ all -> 0x0065 }
            if (r11 == 0) goto L_0x0088
            java.lang.Throwable r10 = r9.s()     // Catch:{ all -> 0x0065 }
            h8.n r11 = new h8.n     // Catch:{ all -> 0x0065 }
            r11.<init>(r10)     // Catch:{ all -> 0x0065 }
            h8.p r10 = new h8.p     // Catch:{ all -> 0x0065 }
            r10.<init>(r11)     // Catch:{ all -> 0x0065 }
            r14.h(r10)     // Catch:{ all -> 0x0065 }
            goto L_0x00e6
        L_0x0088:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r11 = f17174c     // Catch:{ all -> 0x0065 }
            long r11 = r11.getAndIncrement(r9)     // Catch:{ all -> 0x0065 }
            int r13 = h8.k.f17184b     // Catch:{ all -> 0x0065 }
            long r2 = (long) r13     // Catch:{ all -> 0x0065 }
            long r4 = r11 / r2
            long r2 = r11 % r2
            int r13 = (int) r2     // Catch:{ all -> 0x0065 }
            long r2 = r10.f20306c     // Catch:{ all -> 0x0065 }
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x00a4
            h8.q r2 = r9.r(r4, r10)     // Catch:{ all -> 0x0065 }
            if (r2 != 0) goto L_0x00a3
            goto L_0x0070
        L_0x00a3:
            r10 = r2
        L_0x00a4:
            r2 = r9
            r3 = r10
            r4 = r13
            r5 = r11
            r7 = r0
            java.lang.Object r2 = r2.L(r3, r4, r5, r7)     // Catch:{ all -> 0x0065 }
            k8.u r3 = h8.k.f17194m     // Catch:{ all -> 0x0065 }
            if (r2 != r3) goto L_0x00b5
            r0.a(r10, r13)     // Catch:{ all -> 0x0065 }
            goto L_0x00e6
        L_0x00b5:
            k8.u r13 = h8.k.f17196o     // Catch:{ all -> 0x0065 }
            if (r2 != r13) goto L_0x00c5
            long r2 = r9.v()     // Catch:{ all -> 0x0065 }
            int r13 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r13 >= 0) goto L_0x0070
            r10.a()     // Catch:{ all -> 0x0065 }
            goto L_0x0070
        L_0x00c5:
            k8.u r11 = h8.k.f17195n     // Catch:{ all -> 0x0065 }
            if (r2 == r11) goto L_0x00d5
            r10.a()     // Catch:{ all -> 0x0065 }
            h8.p r10 = new h8.p     // Catch:{ all -> 0x0065 }
            r10.<init>(r2)     // Catch:{ all -> 0x0065 }
        L_0x00d1:
            r14.q(r10, r8)     // Catch:{ all -> 0x0065 }
            goto L_0x00e6
        L_0x00d5:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0065 }
            java.lang.String r11 = "unexpected"
            r10.<init>(r11)     // Catch:{ all -> 0x0065 }
            throw r10     // Catch:{ all -> 0x0065 }
        L_0x00dd:
            r10.a()     // Catch:{ all -> 0x0065 }
            h8.p r10 = new h8.p     // Catch:{ all -> 0x0065 }
            r10.<init>(r2)     // Catch:{ all -> 0x0065 }
            goto L_0x00d1
        L_0x00e6:
            java.lang.Object r14 = r14.t()
            if (r14 != r1) goto L_0x00ed
            return r1
        L_0x00ed:
            h8.p r14 = (h8.p) r14
            java.lang.Object r10 = r14.f17206a
            return r10
        L_0x00f2:
            r14.B()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.i.F(h8.q, int, long, N7.c):java.lang.Object");
    }

    public final void G(s0 s0Var, boolean z9) {
        Throwable th;
        if (s0Var instanceof f) {
            ((f) s0Var).f17166b.h(Boolean.FALSE);
        } else if (s0Var instanceof C0950f) {
            d dVar = (d) s0Var;
            if (z9) {
                th = t();
            } else {
                th = u();
            }
            dVar.h(com.bumptech.glide.c.f(th));
        } else if (s0Var instanceof x) {
            ((x) s0Var).f17216a.h(new p(new n(s())));
        } else if (s0Var instanceof e) {
            e eVar = (e) s0Var;
            C0952h hVar = eVar.f17163b;
            k.c(hVar);
            eVar.f17163b = null;
            eVar.f17162a = k.f17193l;
            Throwable s3 = eVar.f17164c.s();
            if (s3 == null) {
                hVar.h(Boolean.FALSE);
            } else {
                hVar.h(com.bumptech.glide.c.f(s3));
            }
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + s0Var).toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0044, code lost:
        r9.h(java.lang.Boolean.FALSE);
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object H(java.lang.Object r17, h8.C1063a r18) {
        /*
            r16 = this;
            r8 = r16
            f8.h r9 = new f8.h
            L7.d r0 = c1.K.p(r18)
            r10 = 1
            r9.<init>(r10, r0)
            r9.u()
            h8.f r11 = new h8.f
            r11.<init>(r9)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f17177f
            java.lang.Object r0 = r0.get(r8)
            h8.q r0 = (h8.q) r0
        L_0x001c:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = f17173b
            long r1 = r1.getAndIncrement(r8)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r12 = r1 & r3
            r3 = 0
            boolean r14 = r8.y(r3, r1)
            int r1 = h8.k.f17184b
            long r1 = (long) r1
            long r3 = r12 / r1
            long r1 = r12 % r1
            int r15 = (int) r1
            long r1 = r0.f20306c
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x004d
            h8.q r1 = b(r8, r3, r0)
            if (r1 != 0) goto L_0x004b
            if (r14 == 0) goto L_0x001c
        L_0x0044:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r9.h(r0)
            goto L_0x00a2
        L_0x004b:
            r7 = r1
            goto L_0x004e
        L_0x004d:
            r7 = r0
        L_0x004e:
            r0 = r16
            r1 = r7
            r2 = r15
            r3 = r17
            r4 = r12
            r6 = r11
            r18 = r7
            r7 = r14
            int r0 = e(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto L_0x009c
            if (r0 == r10) goto L_0x0096
            r1 = 2
            if (r0 == r1) goto L_0x008a
            r1 = 3
            if (r0 == r1) goto L_0x0082
            r1 = 4
            if (r0 == r1) goto L_0x0074
            r1 = 5
            if (r0 == r1) goto L_0x006e
            goto L_0x0071
        L_0x006e:
            r18.a()
        L_0x0071:
            r0 = r18
            goto L_0x001c
        L_0x0074:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f17174c
            long r0 = r0.get(r8)
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 >= 0) goto L_0x0044
            r18.a()
            goto L_0x0044
        L_0x0082:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected"
            r0.<init>(r1)
            throw r0
        L_0x008a:
            if (r14 == 0) goto L_0x0090
            r18.h()
            goto L_0x0044
        L_0x0090:
            r0 = r18
            d(r8, r11, r0, r15)
            goto L_0x00a2
        L_0x0096:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r9.h(r0)
            goto L_0x00a2
        L_0x009c:
            r0 = r18
            r0.a()
            goto L_0x0096
        L_0x00a2:
            java.lang.Object r0 = r9.t()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.i.H(java.lang.Object, h8.a):java.lang.Object");
    }

    public boolean I() {
        long j5 = f17173b.get(this);
        if (y(false, j5)) {
            return false;
        }
        return !h(j5 & 1152921504606846975L);
    }

    public final boolean J(Object obj, Object obj2) {
        if (obj instanceof x) {
            k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return k.a(((x) obj).f17216a, new p(obj2), (q) null);
        } else if (obj instanceof e) {
            k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            e eVar = (e) obj;
            C0952h hVar = eVar.f17163b;
            k.c(hVar);
            eVar.f17163b = null;
            eVar.f17162a = obj2;
            Boolean bool = Boolean.TRUE;
            eVar.f17164c.getClass();
            return k.a(hVar, bool, (q) null);
        } else if (obj instanceof C0950f) {
            k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            return k.a((C0950f) obj, obj2, (q) null);
        } else {
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
    }

    public final Object L(q qVar, int i6, long j5, Object obj) {
        Object k2 = qVar.k(i6);
        AtomicReferenceArray atomicReferenceArray = qVar.f17208f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17173b;
        if (k2 == null) {
            if (j5 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return k.f17195n;
                }
                if (qVar.j(k2, obj, i6)) {
                    q();
                    return k.f17194m;
                }
            }
        } else if (k2 == k.f17186d && qVar.j(k2, k.f17191i, i6)) {
            q();
            Object obj2 = atomicReferenceArray.get(i6 * 2);
            qVar.m(i6, (Object) null);
            return obj2;
        }
        while (true) {
            Object k5 = qVar.k(i6);
            if (k5 == null || k5 == k.f17187e) {
                if (j5 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (qVar.j(k5, k.f17190h, i6)) {
                        q();
                        return k.f17196o;
                    }
                } else if (obj == null) {
                    return k.f17195n;
                } else {
                    if (qVar.j(k5, obj, i6)) {
                        q();
                        return k.f17194m;
                    }
                }
            } else if (k5 != k.f17186d) {
                u uVar = k.j;
                if (k5 == uVar) {
                    return k.f17196o;
                }
                if (k5 == k.f17190h) {
                    return k.f17196o;
                }
                if (k5 == k.f17193l) {
                    q();
                    return k.f17196o;
                } else if (k5 != k.f17189g && qVar.j(k5, k.f17188f, i6)) {
                    boolean z9 = k5 instanceof A;
                    if (z9) {
                        k5 = ((A) k5).f17146a;
                    }
                    if (K(k5)) {
                        qVar.n(i6, k.f17191i);
                        q();
                        Object obj3 = atomicReferenceArray.get(i6 * 2);
                        qVar.m(i6, (Object) null);
                        return obj3;
                    }
                    qVar.n(i6, uVar);
                    qVar.h();
                    if (z9) {
                        q();
                    }
                    return k.f17196o;
                }
            } else if (qVar.j(k5, k.f17191i, i6)) {
                q();
                Object obj4 = atomicReferenceArray.get(i6 * 2);
                qVar.m(i6, (Object) null);
                return obj4;
            }
        }
    }

    public final int M(q qVar, int i6, Object obj, long j5, Object obj2, boolean z9) {
        while (true) {
            Object k2 = qVar.k(i6);
            if (k2 == null) {
                if (!h(j5) || z9) {
                    if (z9) {
                        if (qVar.j((Object) null, k.j, i6)) {
                            qVar.h();
                            return 4;
                        }
                    } else if (obj2 == null) {
                        return 3;
                    } else {
                        if (qVar.j((Object) null, obj2, i6)) {
                            return 2;
                        }
                    }
                } else if (qVar.j((Object) null, k.f17186d, i6)) {
                    return 1;
                }
            } else if (k2 != k.f17187e) {
                u uVar = k.f17192k;
                if (k2 == uVar) {
                    qVar.m(i6, (Object) null);
                    return 5;
                } else if (k2 == k.f17190h) {
                    qVar.m(i6, (Object) null);
                    return 5;
                } else if (k2 == k.f17193l) {
                    qVar.m(i6, (Object) null);
                    m();
                    return 4;
                } else {
                    qVar.m(i6, (Object) null);
                    if (k2 instanceof A) {
                        k2 = ((A) k2).f17146a;
                    }
                    if (J(k2, obj)) {
                        qVar.n(i6, k.f17191i);
                        return 0;
                    } else if (qVar.f17208f.getAndSet((i6 * 2) + 1, uVar) == uVar) {
                        return 5;
                    } else {
                        qVar.l(i6, true);
                        return 5;
                    }
                }
            } else if (qVar.j(k2, k.f17186d, i6)) {
                return 1;
            }
        }
    }

    public final void N(long j5) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j9;
        boolean z9;
        long j10;
        if (!B()) {
            do {
                atomicLongFieldUpdater = f17175d;
            } while (atomicLongFieldUpdater.get(this) <= j5);
            int i6 = k.f17185c;
            int i9 = 0;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f17176e;
                if (i9 < i6) {
                    long j11 = atomicLongFieldUpdater.get(this);
                    if (j11 != (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) || j11 != atomicLongFieldUpdater.get(this)) {
                        i9++;
                    } else {
                        return;
                    }
                } else {
                    do {
                        j9 = atomicLongFieldUpdater2.get(this);
                    } while (!atomicLongFieldUpdater2.compareAndSet(this, j9, 4611686018427387904L + (j9 & 4611686018427387903L)));
                    while (true) {
                        long j12 = atomicLongFieldUpdater.get(this);
                        long j13 = atomicLongFieldUpdater2.get(this);
                        long j14 = j13 & 4611686018427387903L;
                        if ((j13 & 4611686018427387904L) != 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (j12 == j14 && j12 == atomicLongFieldUpdater.get(this)) {
                            break;
                        } else if (!z9) {
                            atomicLongFieldUpdater2.compareAndSet(this, j13, j14 + 4611686018427387904L);
                        }
                    }
                    do {
                        j10 = atomicLongFieldUpdater2.get(this);
                    } while (!atomicLongFieldUpdater2.compareAndSet(this, j10, j10 & 4611686018427387903L));
                    return;
                }
            }
        }
    }

    public final void a(CancellationException cancellationException) {
        l(cancellationException);
    }

    public boolean f(Throwable th) {
        return n(th, false);
    }

    public final Object g(n nVar) {
        return E(this, nVar);
    }

    public final boolean h(long j5) {
        if (j5 < f17175d.get(this) || j5 < f17174c.get(this) + ((long) this.f17181a)) {
            return true;
        }
        return false;
    }

    public final Object i() {
        s0 s0Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17174c;
        long j5 = atomicLongFieldUpdater.get(this);
        long j9 = f17173b.get(this);
        if (y(true, j9)) {
            return new n(s());
        }
        Object obj = p.f17205b;
        if (j5 >= (j9 & 1152921504606846975L)) {
            return obj;
        }
        u uVar = k.f17192k;
        q qVar = (q) f17178g.get(this);
        while (!z()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = (long) k.f17184b;
            long j11 = andIncrement / j10;
            int i6 = (int) (andIncrement % j10);
            if (qVar.f20306c != j11) {
                q r7 = r(j11, qVar);
                if (r7 == null) {
                    continue;
                } else {
                    qVar = r7;
                }
            }
            Object L9 = L(qVar, i6, andIncrement, uVar);
            if (L9 == k.f17194m) {
                if (uVar instanceof s0) {
                    s0Var = (s0) uVar;
                } else {
                    s0Var = null;
                }
                if (s0Var != null) {
                    s0Var.a(qVar, i6);
                }
                N(andIncrement);
                qVar.h();
            } else if (L9 == k.f17196o) {
                if (andIncrement < v()) {
                    qVar.a();
                }
            } else if (L9 != k.f17195n) {
                qVar.a();
                obj = L9;
            } else {
                throw new IllegalStateException("unexpected");
            }
            return obj;
        }
        return new n(s());
    }

    public final e iterator() {
        return new e(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: f8.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: f8.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: h8.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v26, resolved type: f8.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v36, resolved type: f8.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v41, resolved type: h8.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v43, resolved type: f8.h} */
    /* JADX WARNING: type inference failed for: r2v42 */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008b, code lost:
        r3 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ee, code lost:
        r7 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        c(r9, r27, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00f5, code lost:
        r2 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00fa, code lost:
        r0 = th;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x017a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0127 A[Catch:{ all -> 0x013d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object j(L7.d r26, java.lang.Object r27) {
        /*
            r25 = this;
            r9 = r25
            r0 = r27
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = f17177f
            java.lang.Object r1 = r10.get(r9)
            h8.q r1 = (h8.q) r1
        L_0x000c:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r11 = f17173b
            long r2 = r11.getAndIncrement(r9)
            r12 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r14 = r2 & r12
            r8 = 0
            boolean r16 = r9.y(r8, r2)
            int r2 = h8.k.f17184b
            long r2 = (long) r2
            long r4 = r14 / r2
            long r2 = r14 % r2
            int r7 = (int) r2
            long r2 = r1.f20306c
            H7.r r6 = H7.r.f2055a
            M7.a r12 = M7.a.f4149a
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 == 0) goto L_0x0046
            h8.q r2 = b(r9, r4, r1)
            if (r2 != 0) goto L_0x0044
            if (r16 == 0) goto L_0x000c
            java.lang.Object r0 = r25.D(r26, r27)
            if (r0 != r12) goto L_0x0041
            r6 = r0
            goto L_0x01e9
        L_0x0041:
            r3 = r6
            goto L_0x01e8
        L_0x0044:
            r13 = r2
            goto L_0x0047
        L_0x0046:
            r13 = r1
        L_0x0047:
            r19 = 0
            r1 = r25
            r2 = r13
            r3 = r7
            r4 = r27
            r20 = r6
            r5 = r14
            r21 = r7
            r7 = r19
            r0 = 0
            r8 = r16
            int r1 = e(r1, r2, r3, r4, r5, r7, r8)
            if (r1 == 0) goto L_0x01e3
            r8 = 1
            if (r1 == r8) goto L_0x008b
            r7 = 2
            if (r1 == r7) goto L_0x01d3
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = f17174c
            r6 = 5
            r4 = 4
            r3 = 3
            if (r1 == r3) goto L_0x008f
            if (r1 == r4) goto L_0x0078
            if (r1 == r6) goto L_0x0071
            goto L_0x0074
        L_0x0071:
            r13.a()
        L_0x0074:
            r0 = r27
            r1 = r13
            goto L_0x000c
        L_0x0078:
            long r0 = r5.get(r9)
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 >= 0) goto L_0x0083
            r13.a()
        L_0x0083:
            java.lang.Object r6 = r25.D(r26, r27)
            if (r6 != r12) goto L_0x008b
            goto L_0x01e9
        L_0x008b:
            r3 = r20
            goto L_0x01e8
        L_0x008f:
            L7.d r1 = c1.K.p(r26)
            f8.h r2 = f8.C0966w.m(r1)
            r16 = 0
            r1 = r25
            r26 = r2
            r2 = r13
            r3 = r21
            r0 = 4
            r4 = r27
            r22 = r5
            r5 = r14
            r0 = 2
            r7 = r26
            r0 = 1
            r8 = r16
            int r1 = e(r1, r2, r3, r4, r5, r7, r8)     // Catch:{ all -> 0x0187 }
            if (r1 == 0) goto L_0x01bc
            if (r1 == r0) goto L_0x01b4
            r2 = 2
            if (r1 == r2) goto L_0x01aa
            r2 = 4
            if (r1 == r2) goto L_0x0193
            java.lang.String r14 = "unexpected"
            r15 = 5
            if (r1 != r15) goto L_0x018b
            r13.a()     // Catch:{ all -> 0x0187 }
            java.lang.Object r1 = r10.get(r9)     // Catch:{ all -> 0x0187 }
            h8.q r1 = (h8.q) r1     // Catch:{ all -> 0x0187 }
        L_0x00c8:
            long r2 = r11.getAndIncrement(r9)     // Catch:{ all -> 0x0187 }
            r16 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r23 = r2 & r16
            r4 = 0
            boolean r10 = r9.y(r4, r2)     // Catch:{ all -> 0x0187 }
            int r2 = h8.k.f17184b     // Catch:{ all -> 0x0187 }
            long r2 = (long) r2     // Catch:{ all -> 0x0187 }
            long r5 = r23 / r2
            long r2 = r23 % r2
            int r13 = (int) r2     // Catch:{ all -> 0x0187 }
            long r2 = r1.f20306c     // Catch:{ all -> 0x0187 }
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x010d
            h8.q r2 = b(r9, r5, r1)     // Catch:{ all -> 0x0109 }
            if (r2 != 0) goto L_0x0101
            if (r10 == 0) goto L_0x00fe
            r7 = r26
            r8 = r27
            c(r9, r8, r7)     // Catch:{ all -> 0x00fa }
            r2 = r7
        L_0x00f6:
            r3 = r20
            goto L_0x01c4
        L_0x00fa:
            r0 = move-exception
        L_0x00fb:
            r2 = r7
            goto L_0x01cf
        L_0x00fe:
            r8 = r27
            goto L_0x00c8
        L_0x0101:
            r7 = r26
            r8 = r27
            r18 = 0
            r5 = r2
            goto L_0x0114
        L_0x0109:
            r0 = move-exception
            r7 = r26
            goto L_0x00fb
        L_0x010d:
            r7 = r26
            r8 = r27
            r18 = 0
            r5 = r1
        L_0x0114:
            r1 = r25
            r2 = r5
            r3 = r13
            r4 = r27
            r26 = r5
            r5 = r23
            r19 = r7
            r8 = r10
            int r1 = e(r1, r2, r3, r4, r5, r7, r8)     // Catch:{ all -> 0x013d }
            if (r1 == 0) goto L_0x017a
            if (r1 == r0) goto L_0x0172
            r2 = 2
            if (r1 == r2) goto L_0x0162
            r3 = 3
            if (r1 == r3) goto L_0x0157
            r4 = 4
            if (r1 == r4) goto L_0x0142
            if (r1 == r15) goto L_0x0135
            goto L_0x0138
        L_0x0135:
            r26.a()     // Catch:{ all -> 0x013d }
        L_0x0138:
            r1 = r26
            r26 = r19
            goto L_0x00c8
        L_0x013d:
            r0 = move-exception
            r2 = r19
            goto L_0x01cf
        L_0x0142:
            r0 = r22
            long r0 = r0.get(r9)     // Catch:{ all -> 0x013d }
            int r2 = (r23 > r0 ? 1 : (r23 == r0 ? 0 : -1))
            if (r2 >= 0) goto L_0x014f
            r26.a()     // Catch:{ all -> 0x013d }
        L_0x014f:
            r1 = r27
            r2 = r19
        L_0x0153:
            c(r9, r1, r2)     // Catch:{ all -> 0x015f }
            goto L_0x00f6
        L_0x0157:
            r2 = r19
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x015f }
            r0.<init>(r14)     // Catch:{ all -> 0x015f }
            throw r0     // Catch:{ all -> 0x015f }
        L_0x015f:
            r0 = move-exception
            goto L_0x01cf
        L_0x0162:
            r1 = r27
            r2 = r19
            if (r10 == 0) goto L_0x016c
            r26.h()     // Catch:{ all -> 0x015f }
            goto L_0x0153
        L_0x016c:
            r1 = r26
            d(r9, r2, r1, r13)     // Catch:{ all -> 0x015f }
            goto L_0x00f6
        L_0x0172:
            r2 = r19
            r3 = r20
            r2.h(r3)     // Catch:{ all -> 0x015f }
            goto L_0x01c4
        L_0x017a:
            r1 = r26
            r2 = r19
            r3 = r20
            r1.a()     // Catch:{ all -> 0x015f }
        L_0x0183:
            r2.h(r3)     // Catch:{ all -> 0x015f }
            goto L_0x01c4
        L_0x0187:
            r0 = move-exception
            r2 = r26
            goto L_0x01cf
        L_0x018b:
            r2 = r26
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x015f }
            r0.<init>(r14)     // Catch:{ all -> 0x015f }
            throw r0     // Catch:{ all -> 0x015f }
        L_0x0193:
            r2 = r26
            r1 = r27
            r3 = r20
            r0 = r22
            long r4 = r0.get(r9)     // Catch:{ all -> 0x015f }
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x01a6
            r13.a()     // Catch:{ all -> 0x015f }
        L_0x01a6:
            c(r9, r1, r2)     // Catch:{ all -> 0x015f }
            goto L_0x01c4
        L_0x01aa:
            r2 = r26
            r3 = r20
            r0 = r21
            d(r9, r2, r13, r0)     // Catch:{ all -> 0x015f }
            goto L_0x01c4
        L_0x01b4:
            r2 = r26
            r3 = r20
            r2.h(r3)     // Catch:{ all -> 0x015f }
            goto L_0x01c4
        L_0x01bc:
            r2 = r26
            r3 = r20
            r13.a()     // Catch:{ all -> 0x015f }
            goto L_0x0183
        L_0x01c4:
            java.lang.Object r6 = r2.t()
            if (r6 != r12) goto L_0x01cb
            goto L_0x01cc
        L_0x01cb:
            r6 = r3
        L_0x01cc:
            if (r6 != r12) goto L_0x01e8
            goto L_0x01e9
        L_0x01cf:
            r2.B()
            throw r0
        L_0x01d3:
            r1 = r27
            r3 = r20
            if (r16 == 0) goto L_0x01e8
            r13.h()
            java.lang.Object r6 = r25.D(r26, r27)
            if (r6 != r12) goto L_0x01e8
            goto L_0x01e9
        L_0x01e3:
            r3 = r20
            r13.a()
        L_0x01e8:
            r6 = r3
        L_0x01e9:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.i.j(L7.d, java.lang.Object):java.lang.Object");
    }

    public Object k(Object obj) {
        boolean z9;
        q qVar;
        r rVar;
        s0 s0Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17173b;
        long j5 = atomicLongFieldUpdater.get(this);
        boolean z10 = false;
        if (y(false, j5)) {
            z9 = false;
        } else {
            z9 = !h(j5 & 1152921504606846975L);
        }
        o oVar = p.f17205b;
        if (z9) {
            return oVar;
        }
        u uVar = k.j;
        q qVar2 = (q) f17177f.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j9 = andIncrement & 1152921504606846975L;
            boolean y8 = y(z10, andIncrement);
            long j10 = (long) k.f17184b;
            long j11 = j9 / j10;
            int i6 = (int) (j9 % j10);
            if (qVar2.f20306c != j11) {
                q b9 = b(this, j11, qVar2);
                if (b9 != null) {
                    qVar = b9;
                } else if (y8) {
                    return new n(u());
                }
            } else {
                qVar = qVar2;
            }
            q qVar3 = qVar;
            int i9 = i6;
            int e9 = e(this, qVar, i6, obj, j9, uVar, y8);
            rVar = r.f2055a;
            if (e9 != 0) {
                if (e9 == 1) {
                    break;
                } else if (e9 != 2) {
                    if (e9 == 3) {
                        throw new IllegalStateException("unexpected");
                    } else if (e9 != 4) {
                        if (e9 == 5) {
                            qVar3.a();
                        }
                        qVar2 = qVar3;
                        z10 = false;
                    } else {
                        if (j9 < f17174c.get(this)) {
                            qVar3.a();
                        }
                        return new n(u());
                    }
                } else if (y8) {
                    qVar3.h();
                    return new n(u());
                } else {
                    if (uVar instanceof s0) {
                        s0Var = (s0) uVar;
                    } else {
                        s0Var = null;
                    }
                    q qVar4 = qVar3;
                    if (s0Var != null) {
                        d(this, s0Var, qVar4, i9);
                    }
                    qVar4.h();
                    return oVar;
                }
            } else {
                qVar3.a();
                break;
            }
        }
        return rVar;
    }

    public boolean l(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        return n(cancellationException, true);
    }

    public boolean m() {
        return y(false, f17173b.get(this));
    }

    public final boolean n(Throwable th, boolean z9) {
        boolean z10;
        Object obj;
        u uVar;
        long j5;
        long j9;
        long j10;
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17173b;
        if (z9) {
            do {
                j12 = atomicLongFieldUpdater.get(this);
                if (((int) (j12 >> 60)) != 0) {
                    break;
                }
                q qVar = k.f17183a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j12, (((long) 1) << 60) + (j12 & 1152921504606846975L)));
        }
        u uVar2 = k.f17200s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17180i;
            if (!atomicReferenceFieldUpdater.compareAndSet(this, uVar2, th)) {
                if (atomicReferenceFieldUpdater.get(this) != uVar2) {
                    z10 = false;
                    break;
                }
            } else {
                z10 = true;
                break;
            }
        }
        if (z9) {
            do {
                j11 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j11, (((long) 3) << 60) + (j11 & 1152921504606846975L)));
        } else {
            do {
                j5 = atomicLongFieldUpdater.get(this);
                int i6 = (int) (j5 >> 60);
                if (i6 == 0) {
                    j9 = j5 & 1152921504606846975L;
                    j10 = (long) 2;
                } else if (i6 != 1) {
                    break;
                } else {
                    j9 = j5 & 1152921504606846975L;
                    j10 = (long) 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (j10 << 60) + j9));
        }
        m();
        if (z10) {
            loop4:
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
                obj = atomicReferenceFieldUpdater2.get(this);
                if (obj == null) {
                    uVar = k.f17198q;
                } else {
                    uVar = k.f17199r;
                }
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, uVar)) {
                        break loop4;
                    } else if (atomicReferenceFieldUpdater2.get(this) != obj) {
                    }
                }
            }
            if (obj != null) {
                w.b(1, obj);
                ((l) obj).invoke(s());
            }
        }
        return z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0070, code lost:
        r10 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0090, code lost:
        r1 = (h8.q) ((k8.C1376c) k8.C1376c.f20274b.get(r1));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final h8.q o(long r14) {
        /*
            r13 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f17179h
            java.lang.Object r0 = r0.get(r13)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f17177f
            java.lang.Object r1 = r1.get(r13)
            h8.q r1 = (h8.q) r1
            long r2 = r1.f20306c
            r4 = r0
            h8.q r4 = (h8.q) r4
            long r4 = r4.f20306c
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x001a
            r0 = r1
        L_0x001a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f17178g
            java.lang.Object r1 = r1.get(r13)
            h8.q r1 = (h8.q) r1
            long r2 = r1.f20306c
            r4 = r0
            h8.q r4 = (h8.q) r4
            long r4 = r4.f20306c
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x002e
            r0 = r1
        L_0x002e:
            k8.c r0 = (k8.C1376c) r0
        L_0x0030:
            r0.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = k8.C1376c.f20273a
            java.lang.Object r1 = r1.get(r0)
            k8.u r2 = k8.C1375b.f20266a
            r3 = 0
            if (r1 != r2) goto L_0x003f
            goto L_0x004b
        L_0x003f:
            k8.c r1 = (k8.C1376c) r1
            if (r1 != 0) goto L_0x0133
        L_0x0043:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = k8.C1376c.f20273a
            boolean r4 = r1.compareAndSet(r0, r3, r2)
            if (r4 == 0) goto L_0x012b
        L_0x004b:
            h8.q r0 = (h8.q) r0
            boolean r1 = r13.A()
            r2 = -1
            r4 = 1
            if (r1 == 0) goto L_0x00a4
            r1 = r0
        L_0x0056:
            int r5 = h8.k.f17184b
            int r5 = r5 - r4
        L_0x0059:
            r6 = -1
            if (r2 >= r5) goto L_0x0090
            int r8 = h8.k.f17184b
            long r8 = (long) r8
            long r10 = r1.f20306c
            long r10 = r10 * r8
            long r8 = (long) r5
            long r10 = r10 + r8
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = f17174c
            long r8 = r8.get(r13)
            int r12 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r12 >= 0) goto L_0x0072
        L_0x0070:
            r10 = r6
            goto L_0x009d
        L_0x0072:
            java.lang.Object r8 = r1.k(r5)
            if (r8 == 0) goto L_0x0082
            k8.u r9 = h8.k.f17187e
            if (r8 != r9) goto L_0x007d
            goto L_0x0082
        L_0x007d:
            k8.u r9 = h8.k.f17186d
            if (r8 != r9) goto L_0x008d
            goto L_0x009d
        L_0x0082:
            k8.u r9 = h8.k.f17193l
            boolean r8 = r1.j(r8, r9, r5)
            if (r8 == 0) goto L_0x0072
            r1.h()
        L_0x008d:
            int r5 = r5 + -1
            goto L_0x0059
        L_0x0090:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = k8.C1376c.f20274b
            java.lang.Object r1 = r5.get(r1)
            k8.c r1 = (k8.C1376c) r1
            h8.q r1 = (h8.q) r1
            if (r1 != 0) goto L_0x0056
            goto L_0x0070
        L_0x009d:
            int r1 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r1 == 0) goto L_0x00a4
            r13.p(r10)
        L_0x00a4:
            r1 = r0
        L_0x00a5:
            if (r1 == 0) goto L_0x0109
            int r5 = h8.k.f17184b
            int r5 = r5 - r4
        L_0x00aa:
            if (r2 >= r5) goto L_0x00fe
            int r6 = h8.k.f17184b
            long r6 = (long) r6
            long r8 = r1.f20306c
            long r8 = r8 * r6
            long r6 = (long) r5
            long r8 = r8 + r6
            int r6 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r6 < 0) goto L_0x0109
        L_0x00b9:
            java.lang.Object r6 = r1.k(r5)
            if (r6 == 0) goto L_0x00f0
            k8.u r7 = h8.k.f17187e
            if (r6 != r7) goto L_0x00c4
            goto L_0x00f0
        L_0x00c4:
            boolean r7 = r6 instanceof h8.A
            if (r7 == 0) goto L_0x00dc
            k8.u r7 = h8.k.f17193l
            boolean r7 = r1.j(r6, r7, r5)
            if (r7 == 0) goto L_0x00b9
            h8.A r6 = (h8.A) r6
            f8.s0 r6 = r6.f17146a
            java.lang.Object r3 = k8.C1375b.f(r3, r6)
            r1.l(r5, r4)
            goto L_0x00fb
        L_0x00dc:
            boolean r7 = r6 instanceof f8.s0
            if (r7 == 0) goto L_0x00fb
            k8.u r7 = h8.k.f17193l
            boolean r7 = r1.j(r6, r7, r5)
            if (r7 == 0) goto L_0x00b9
            java.lang.Object r3 = k8.C1375b.f(r3, r6)
            r1.l(r5, r4)
            goto L_0x00fb
        L_0x00f0:
            k8.u r7 = h8.k.f17193l
            boolean r6 = r1.j(r6, r7, r5)
            if (r6 == 0) goto L_0x00b9
            r1.h()
        L_0x00fb:
            int r5 = r5 + -1
            goto L_0x00aa
        L_0x00fe:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = k8.C1376c.f20274b
            java.lang.Object r1 = r5.get(r1)
            k8.c r1 = (k8.C1376c) r1
            h8.q r1 = (h8.q) r1
            goto L_0x00a5
        L_0x0109:
            if (r3 == 0) goto L_0x012a
            boolean r14 = r3 instanceof java.util.ArrayList
            if (r14 != 0) goto L_0x0115
            f8.s0 r3 = (f8.s0) r3
            r13.G(r3, r4)
            goto L_0x012a
        L_0x0115:
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r14 = r3.size()
            int r14 = r14 - r4
        L_0x011c:
            if (r2 >= r14) goto L_0x012a
            java.lang.Object r15 = r3.get(r14)
            f8.s0 r15 = (f8.s0) r15
            r13.G(r15, r4)
            int r14 = r14 + -1
            goto L_0x011c
        L_0x012a:
            return r0
        L_0x012b:
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L_0x0043
            goto L_0x0030
        L_0x0133:
            r0 = r1
            goto L_0x0030
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.i.o(long):h8.q");
    }

    public final void p(long j5) {
        q qVar = (q) f17178g.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f17174c;
            long j9 = atomicLongFieldUpdater.get(this);
            if (j5 >= Math.max(((long) this.f17181a) + j9, f17175d.get(this))) {
                if (atomicLongFieldUpdater.compareAndSet(this, j9, j9 + 1)) {
                    long j10 = (long) k.f17184b;
                    long j11 = j9 / j10;
                    int i6 = (int) (j9 % j10);
                    if (qVar.f20306c != j11) {
                        q r7 = r(j11, qVar);
                        if (r7 != null) {
                            qVar = r7;
                        }
                    }
                    if (L(qVar, i6, j9, (Object) null) != k.f17196o) {
                        qVar.a();
                    } else if (j9 < v()) {
                        qVar.a();
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void q() {
        Object b9;
        if (!B()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17179h;
            q qVar = (q) atomicReferenceFieldUpdater.get(this);
            loop0:
            while (true) {
                long andIncrement = f17175d.getAndIncrement(this);
                long j5 = andIncrement / ((long) k.f17184b);
                if (v() <= andIncrement) {
                    if (qVar.f20306c < j5 && qVar.b() != null) {
                        C(j5, qVar);
                    }
                    x(this);
                    return;
                }
                if (qVar.f20306c != j5) {
                    j jVar = j.f17182a;
                    while (true) {
                        b9 = C1375b.b(qVar, j5, jVar);
                        if (C1375b.e(b9)) {
                            break;
                        }
                        s c9 = C1375b.c(b9);
                        while (true) {
                            s sVar = (s) atomicReferenceFieldUpdater.get(this);
                            if (sVar.f20306c >= c9.f20306c) {
                                break;
                            } else if (c9.i()) {
                                while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, c9)) {
                                    if (atomicReferenceFieldUpdater.get(this) != sVar) {
                                        if (c9.e()) {
                                            c9.d();
                                        }
                                    }
                                }
                                if (sVar.e()) {
                                    sVar.d();
                                }
                            }
                        }
                    }
                    q qVar2 = null;
                    if (C1375b.e(b9)) {
                        m();
                        C(j5, qVar);
                        x(this);
                    } else {
                        q qVar3 = (q) C1375b.c(b9);
                        long j9 = qVar3.f20306c;
                        if (j9 > j5) {
                            long j10 = j9 * ((long) k.f17184b);
                            if (f17175d.compareAndSet(this, andIncrement + 1, j10)) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater = f17176e;
                                if ((atomicLongFieldUpdater.addAndGet(this, j10 - andIncrement) & 4611686018427387904L) != 0) {
                                    do {
                                    } while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0);
                                }
                            } else {
                                x(this);
                            }
                        } else {
                            qVar2 = qVar3;
                        }
                    }
                    if (qVar2 == null) {
                        continue;
                    } else {
                        qVar = qVar2;
                    }
                }
                int i6 = (int) (andIncrement % ((long) k.f17184b));
                Object k2 = qVar.k(i6);
                boolean z9 = k2 instanceof s0;
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f17174c;
                if (!z9 || andIncrement < atomicLongFieldUpdater2.get(this) || !qVar.j(k2, k.f17189g, i6)) {
                    while (true) {
                        Object k5 = qVar.k(i6);
                        if (!(k5 instanceof s0)) {
                            if (k5 != k.j) {
                                if (k5 != null) {
                                    if (k5 == k.f17186d || k5 == k.f17190h || k5 == k.f17191i || k5 == k.f17192k || k5 == k.f17193l) {
                                        break loop0;
                                    } else if (k5 != k.f17188f) {
                                        throw new IllegalStateException(("Unexpected cell state: " + k5).toString());
                                    }
                                } else if (qVar.j(k5, k.f17187e, i6)) {
                                    break loop0;
                                }
                            } else {
                                break;
                            }
                        } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (qVar.j(k5, new A((s0) k5), i6)) {
                                break loop0;
                            }
                        } else if (qVar.j(k5, k.f17189g, i6)) {
                            if (K(k5)) {
                                qVar.n(i6, k.f17186d);
                                break;
                            } else {
                                qVar.n(i6, k.j);
                                qVar.h();
                            }
                        }
                    }
                } else if (K(k2)) {
                    qVar.n(i6, k.f17186d);
                    break;
                } else {
                    qVar.n(i6, k.j);
                    qVar.h();
                }
                x(this);
            }
            x(this);
        }
    }

    public final q r(long j5, q qVar) {
        Object b9;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j9;
        q qVar2 = k.f17183a;
        j jVar = j.f17182a;
        loop0:
        while (true) {
            b9 = C1375b.b(qVar, j5, jVar);
            if (C1375b.e(b9)) {
                break;
            }
            s c9 = C1375b.c(b9);
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17178g;
                s sVar = (s) atomicReferenceFieldUpdater.get(this);
                if (sVar.f20306c >= c9.f20306c) {
                    break loop0;
                } else if (c9.i()) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, c9)) {
                        if (atomicReferenceFieldUpdater.get(this) != sVar) {
                            if (c9.e()) {
                                c9.d();
                            }
                        }
                    }
                    if (sVar.e()) {
                        sVar.d();
                    }
                }
            }
        }
        if (C1375b.e(b9)) {
            m();
            if (qVar.f20306c * ((long) k.f17184b) >= v()) {
                return null;
            }
            qVar.a();
            return null;
        }
        q qVar3 = (q) C1375b.c(b9);
        boolean B9 = B();
        long j10 = qVar3.f20306c;
        if (!B9 && j5 <= f17175d.get(this) / ((long) k.f17184b)) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f17179h;
                s sVar2 = (s) atomicReferenceFieldUpdater2.get(this);
                if (sVar2.f20306c >= j10 || !qVar3.i()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, sVar2, qVar3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != sVar2) {
                        if (qVar3.e()) {
                            qVar3.d();
                        }
                    }
                }
                if (sVar2.e()) {
                    sVar2.d();
                }
            }
        }
        if (j10 <= j5) {
            return qVar3;
        }
        long j11 = ((long) k.f17184b) * j10;
        do {
            atomicLongFieldUpdater = f17174c;
            j9 = atomicLongFieldUpdater.get(this);
            if (j9 >= j11 || atomicLongFieldUpdater.compareAndSet(this, j9, j11)) {
            }
            atomicLongFieldUpdater = f17174c;
            j9 = atomicLongFieldUpdater.get(this);
            break;
        } while (atomicLongFieldUpdater.compareAndSet(this, j9, j11));
        if (j10 * ((long) k.f17184b) >= v()) {
            return null;
        }
        qVar3.a();
        return null;
    }

    public final Throwable s() {
        return (Throwable) f17180i.get(this);
    }

    public final Throwable t() {
        Throwable s3 = s();
        if (s3 == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return s3;
    }

    /* JADX WARNING: type inference failed for: r2v9, types: [k8.c] */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x019e, code lost:
        r3 = r3.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01a5, code lost:
        if (r3 != null) goto L_0x01c6;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r16 = this;
            r0 = r16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = f17173b
            long r2 = r2.get(r0)
            r4 = 60
            long r2 = r2 >> r4
            int r3 = (int) r2
            r2 = 2
            r4 = 3
            if (r3 == r2) goto L_0x001e
            if (r3 == r4) goto L_0x0018
            goto L_0x0023
        L_0x0018:
            java.lang.String r3 = "cancelled,"
            r1.append(r3)
            goto L_0x0023
        L_0x001e:
            java.lang.String r3 = "closed,"
            r1.append(r3)
        L_0x0023:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "capacity="
            r3.<init>(r5)
            int r5 = r0.f17181a
            r3.append(r5)
            r5 = 44
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r1.append(r3)
            java.lang.String r3 = "data=["
            r1.append(r3)
            h8.q[] r3 = new h8.q[r4]
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f17178g
            java.lang.Object r4 = r4.get(r0)
            r6 = 0
            r3[r6] = r4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f17177f
            java.lang.Object r4 = r4.get(r0)
            r7 = 1
            r3[r7] = r4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f17179h
            java.lang.Object r4 = r4.get(r0)
            r3[r2] = r4
            java.util.List r2 = V3.b.G(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0069:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x007e
            java.lang.Object r4 = r2.next()
            r8 = r4
            h8.q r8 = (h8.q) r8
            h8.q r9 = h8.k.f17183a
            if (r8 == r9) goto L_0x0069
            r3.add(r4)
            goto L_0x0069
        L_0x007e:
            java.util.Iterator r2 = r3.iterator()
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x01ca
            java.lang.Object r3 = r2.next()
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L_0x0093
            goto L_0x00ad
        L_0x0093:
            r4 = r3
            h8.q r4 = (h8.q) r4
            long r8 = r4.f20306c
        L_0x0098:
            java.lang.Object r4 = r2.next()
            r10 = r4
            h8.q r10 = (h8.q) r10
            long r10 = r10.f20306c
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 <= 0) goto L_0x00a7
            r3 = r4
            r8 = r10
        L_0x00a7:
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L_0x0098
        L_0x00ad:
            h8.q r3 = (h8.q) r3
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = f17174c
            long r10 = r2.get(r0)
            long r12 = r16.v()
        L_0x00b9:
            int r2 = h8.k.f17184b
            r4 = 0
        L_0x00bc:
            if (r4 >= r2) goto L_0x019e
            long r8 = r3.f20306c
            int r14 = h8.k.f17184b
            long r14 = (long) r14
            long r8 = r8 * r14
            long r14 = (long) r4
            long r8 = r8 + r14
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r14 < 0) goto L_0x00cf
            int r15 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r15 >= 0) goto L_0x01a7
        L_0x00cf:
            java.lang.Object r15 = r3.k(r4)
            java.util.concurrent.atomic.AtomicReferenceArray r6 = r3.f17208f
            int r7 = r4 * 2
            java.lang.Object r6 = r6.get(r7)
            boolean r7 = r15 instanceof f8.C0950f
            if (r7 == 0) goto L_0x00f5
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x00e9
            if (r14 < 0) goto L_0x00e9
            java.lang.String r7 = "receive"
            goto L_0x0167
        L_0x00e9:
            if (r14 >= 0) goto L_0x00f1
            if (r7 < 0) goto L_0x00f1
            java.lang.String r7 = "send"
            goto L_0x0167
        L_0x00f1:
            java.lang.String r7 = "cont"
            goto L_0x0167
        L_0x00f5:
            boolean r7 = r15 instanceof h8.x
            if (r7 == 0) goto L_0x00fd
            java.lang.String r7 = "receiveCatching"
            goto L_0x0167
        L_0x00fd:
            boolean r7 = r15 instanceof h8.f
            if (r7 == 0) goto L_0x0104
            java.lang.String r7 = "sendBroadcast"
            goto L_0x0167
        L_0x0104:
            boolean r7 = r15 instanceof h8.A
            if (r7 == 0) goto L_0x011c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "EB("
            r7.<init>(r8)
            r7.append(r15)
            r8 = 41
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            goto L_0x0167
        L_0x011c:
            k8.u r7 = h8.k.f17188f
            boolean r7 = kotlin.jvm.internal.k.a(r15, r7)
            if (r7 != 0) goto L_0x0165
            k8.u r7 = h8.k.f17189g
            boolean r7 = kotlin.jvm.internal.k.a(r15, r7)
            if (r7 == 0) goto L_0x012d
            goto L_0x0165
        L_0x012d:
            if (r15 == 0) goto L_0x0198
            k8.u r7 = h8.k.f17187e
            boolean r7 = r15.equals(r7)
            if (r7 != 0) goto L_0x0198
            k8.u r7 = h8.k.f17191i
            boolean r7 = r15.equals(r7)
            if (r7 != 0) goto L_0x0198
            k8.u r7 = h8.k.f17190h
            boolean r7 = r15.equals(r7)
            if (r7 != 0) goto L_0x0198
            k8.u r7 = h8.k.f17192k
            boolean r7 = r15.equals(r7)
            if (r7 != 0) goto L_0x0198
            k8.u r7 = h8.k.j
            boolean r7 = r15.equals(r7)
            if (r7 != 0) goto L_0x0198
            k8.u r7 = h8.k.f17193l
            boolean r7 = r15.equals(r7)
            if (r7 == 0) goto L_0x0160
            goto L_0x0198
        L_0x0160:
            java.lang.String r7 = r15.toString()
            goto L_0x0167
        L_0x0165:
            java.lang.String r7 = "resuming_sender"
        L_0x0167:
            if (r6 == 0) goto L_0x0186
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "("
            r8.<init>(r9)
            r8.append(r7)
            r8.append(r5)
            r8.append(r6)
            java.lang.String r6 = "),"
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r1.append(r6)
            goto L_0x0198
        L_0x0186:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            r1.append(r6)
        L_0x0198:
            int r4 = r4 + 1
            r6 = 0
            r7 = 1
            goto L_0x00bc
        L_0x019e:
            k8.c r2 = r3.b()
            r3 = r2
            h8.q r3 = (h8.q) r3
            if (r3 != 0) goto L_0x01c6
        L_0x01a7:
            char r2 = d8.l.O(r1)
            if (r2 != r5) goto L_0x01bc
            int r2 = r1.length()
            r4 = 1
            int r2 = r2 - r4
            java.lang.StringBuilder r2 = r1.deleteCharAt(r2)
            java.lang.String r3 = "deleteCharAt(...)"
            kotlin.jvm.internal.k.e(r2, r3)
        L_0x01bc:
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L_0x01c6:
            r6 = 0
            r7 = 1
            goto L_0x00b9
        L_0x01ca:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.i.toString():java.lang.String");
    }

    public final Throwable u() {
        Throwable s3 = s();
        if (s3 == null) {
            return new IllegalStateException("Channel was closed");
        }
        return s3;
    }

    public final long v() {
        return f17173b.get(this) & 1152921504606846975L;
    }

    public final boolean w() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17178g;
            q qVar = (q) atomicReferenceFieldUpdater.get(this);
            AtomicLongFieldUpdater atomicLongFieldUpdater = f17174c;
            long j5 = atomicLongFieldUpdater.get(this);
            if (v() <= j5) {
                return false;
            }
            int i6 = k.f17184b;
            long j9 = j5 / ((long) i6);
            if (qVar.f20306c == j9 || (qVar = r(j9, qVar)) != null) {
                qVar.a();
                int i9 = (int) (j5 % ((long) i6));
                while (true) {
                    Object k2 = qVar.k(i9);
                    if (k2 == null || k2 == k.f17187e) {
                        if (qVar.j(k2, k.f17190h, i9)) {
                            q();
                            break;
                        }
                    } else if (k2 == k.f17186d) {
                        return true;
                    } else {
                        if (k2 != k.j && k2 != k.f17193l && k2 != k.f17191i && k2 != k.f17190h) {
                            if (k2 == k.f17189g) {
                                return true;
                            }
                            if (k2 != k.f17188f && j5 == atomicLongFieldUpdater.get(this)) {
                                return true;
                            }
                        }
                    }
                }
                f17174c.compareAndSet(this, j5, j5 + 1);
            } else if (((q) atomicReferenceFieldUpdater.get(this)).f20306c < j9) {
                return false;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00a5, code lost:
        r11 = (h8.q) ((k8.C1376c) k8.C1376c.f20274b.get(r11));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean y(boolean r11, long r12) {
        /*
            r10 = this;
            r0 = 60
            long r0 = r12 >> r0
            int r1 = (int) r0
            r0 = 0
            if (r1 == 0) goto L_0x00f1
            r2 = 1
            if (r1 == r2) goto L_0x00f1
            r3 = 2
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r1 == r3) goto L_0x00e4
            r11 = 3
            if (r1 != r11) goto L_0x00d4
            long r11 = r12 & r4
            h8.q r11 = r10.o(r11)
            r12 = 0
            r13 = r12
        L_0x001e:
            int r1 = h8.k.f17184b
            int r1 = r1 - r2
        L_0x0021:
            r3 = -1
            if (r3 >= r1) goto L_0x00a5
            int r4 = h8.k.f17184b
            long r4 = (long) r4
            long r6 = r11.f20306c
            long r6 = r6 * r4
            long r4 = (long) r1
            long r6 = r6 + r4
        L_0x002d:
            java.lang.Object r4 = r11.k(r1)
            k8.u r5 = h8.k.f17191i
            if (r4 == r5) goto L_0x00b1
            k8.u r5 = h8.k.f17186d
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = f17174c
            if (r4 != r5) goto L_0x0052
            long r8 = r8.get(r10)
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 < 0) goto L_0x00b1
            k8.u r5 = h8.k.f17193l
            boolean r4 = r11.j(r4, r5, r1)
            if (r4 == 0) goto L_0x002d
            r11.m(r1, r12)
            r11.h()
            goto L_0x00a1
        L_0x0052:
            k8.u r5 = h8.k.f17187e
            if (r4 == r5) goto L_0x0096
            if (r4 != 0) goto L_0x0059
            goto L_0x0096
        L_0x0059:
            boolean r5 = r4 instanceof f8.s0
            if (r5 != 0) goto L_0x006e
            boolean r5 = r4 instanceof h8.A
            if (r5 == 0) goto L_0x0062
            goto L_0x006e
        L_0x0062:
            k8.u r5 = h8.k.f17189g
            if (r4 == r5) goto L_0x00b1
            k8.u r8 = h8.k.f17188f
            if (r4 != r8) goto L_0x006b
            goto L_0x00b1
        L_0x006b:
            if (r4 == r5) goto L_0x002d
            goto L_0x00a1
        L_0x006e:
            long r8 = r8.get(r10)
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 < 0) goto L_0x00b1
            boolean r5 = r4 instanceof h8.A
            if (r5 == 0) goto L_0x0080
            r5 = r4
            h8.A r5 = (h8.A) r5
            f8.s0 r5 = r5.f17146a
            goto L_0x0083
        L_0x0080:
            r5 = r4
            f8.s0 r5 = (f8.s0) r5
        L_0x0083:
            k8.u r8 = h8.k.f17193l
            boolean r4 = r11.j(r4, r8, r1)
            if (r4 == 0) goto L_0x002d
            java.lang.Object r13 = k8.C1375b.f(r13, r5)
            r11.m(r1, r12)
            r11.h()
            goto L_0x00a1
        L_0x0096:
            k8.u r5 = h8.k.f17193l
            boolean r4 = r11.j(r4, r5, r1)
            if (r4 == 0) goto L_0x002d
            r11.h()
        L_0x00a1:
            int r1 = r1 + -1
            goto L_0x0021
        L_0x00a5:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = k8.C1376c.f20274b
            java.lang.Object r11 = r1.get(r11)
            k8.c r11 = (k8.C1376c) r11
            h8.q r11 = (h8.q) r11
            if (r11 != 0) goto L_0x001e
        L_0x00b1:
            if (r13 == 0) goto L_0x00d2
            boolean r11 = r13 instanceof java.util.ArrayList
            if (r11 != 0) goto L_0x00bd
            f8.s0 r13 = (f8.s0) r13
            r10.G(r13, r0)
            goto L_0x00d2
        L_0x00bd:
            java.util.ArrayList r13 = (java.util.ArrayList) r13
            int r11 = r13.size()
            int r11 = r11 - r2
        L_0x00c4:
            if (r3 >= r11) goto L_0x00d2
            java.lang.Object r12 = r13.get(r11)
            f8.s0 r12 = (f8.s0) r12
            r10.G(r12, r0)
            int r11 = r11 + -1
            goto L_0x00c4
        L_0x00d2:
            r0 = 1
            goto L_0x00f1
        L_0x00d4:
            java.lang.String r11 = "unexpected close status: "
            java.lang.String r11 = kotlin.jvm.internal.j.e(r1, r11)
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L_0x00e4:
            long r12 = r12 & r4
            r10.o(r12)
            if (r11 == 0) goto L_0x00d2
            boolean r11 = r10.w()
            if (r11 != 0) goto L_0x00f1
            goto L_0x00d2
        L_0x00f1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.i.y(boolean, long):boolean");
    }

    public final boolean z() {
        return y(true, f17173b.get(this));
    }
}
