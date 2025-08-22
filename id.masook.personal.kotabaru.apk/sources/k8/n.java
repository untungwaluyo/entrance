package k8;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class n {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20295e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f20296f;

    /* renamed from: g  reason: collision with root package name */
    public static final u f20297g = new u("REMOVE_FROZEN", 0);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a  reason: collision with root package name */
    public final int f20298a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f20299b;

    /* renamed from: c  reason: collision with root package name */
    public final int f20300c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f20301d;

    static {
        Class<n> cls = n.class;
        f20295e = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "_next$volatile");
        f20296f = AtomicLongFieldUpdater.newUpdater(cls, "_state$volatile");
    }

    public n(int i6, boolean z9) {
        this.f20298a = i6;
        this.f20299b = z9;
        int i9 = i6 - 1;
        this.f20300c = i9;
        this.f20301d = new AtomicReferenceArray(i6);
        if (i9 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        } else if ((i6 & i9) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f20296f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) == 0) {
                int i6 = (int) (1073741823 & j);
                int i9 = (int) ((1152921503533105152L & j) >> 30);
                int i10 = this.f20300c;
                if (((i9 + 2) & i10) == (i6 & i10)) {
                    return 1;
                }
                AtomicReferenceArray atomicReferenceArray = this.f20301d;
                if (this.f20299b || atomicReferenceArray.get(i9 & i10) == null) {
                    if (atomicLongFieldUpdater.compareAndSet(this, j, (-1152921503533105153L & j) | (((long) ((i9 + 1) & 1073741823)) << 30))) {
                        atomicReferenceArray.set(i9 & i10, runnable);
                        n nVar = this;
                        while ((atomicLongFieldUpdater.get(nVar) & 1152921504606846976L) != 0) {
                            nVar = nVar.c();
                            AtomicReferenceArray atomicReferenceArray2 = nVar.f20301d;
                            int i11 = nVar.f20300c & i9;
                            Object obj = atomicReferenceArray2.get(i11);
                            if (!(obj instanceof m) || ((m) obj).f20294a != i9) {
                                nVar = null;
                                continue;
                            } else {
                                atomicReferenceArray2.set(i11, runnable);
                                continue;
                            }
                            if (nVar == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                } else {
                    int i12 = this.f20298a;
                    if (i12 < 1024 || ((i9 - i6) & 1073741823) > (i12 >> 1)) {
                        return 1;
                    }
                }
            } else if ((2305843009213693952L & j) != 0) {
                return 2;
            } else {
                return 1;
            }
        }
        return 1;
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        do {
            atomicLongFieldUpdater = f20296f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, 2305843009213693952L | j));
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006a A[LOOP:3: B:16:0x006a->B:19:0x0076, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final k8.n c() {
        /*
            r10 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = f20296f
            long r2 = r6.get(r10)
            r0 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r4 = r2 & r0
            r7 = 0
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 == 0) goto L_0x0011
            goto L_0x001d
        L_0x0011:
            long r7 = r2 | r0
            r0 = r6
            r1 = r10
            r4 = r7
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L_0x0000
            r2 = r7
        L_0x001d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f20295e
            java.lang.Object r1 = r0.get(r10)
            k8.n r1 = (k8.n) r1
            if (r1 == 0) goto L_0x0028
            return r1
        L_0x0028:
            k8.n r1 = new k8.n
            int r4 = r10.f20298a
            int r4 = r4 * 2
            boolean r5 = r10.f20299b
            r1.<init>(r4, r5)
            r4 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r4 & r2
            int r5 = (int) r4
            r7 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r7 = r7 & r2
            r4 = 30
            long r7 = r7 >> r4
            int r4 = (int) r7
        L_0x0042:
            int r7 = r10.f20300c
            r8 = r5 & r7
            r7 = r7 & r4
            if (r8 == r7) goto L_0x0061
            java.util.concurrent.atomic.AtomicReferenceArray r7 = r10.f20301d
            java.lang.Object r7 = r7.get(r8)
            if (r7 != 0) goto L_0x0056
            k8.m r7 = new k8.m
            r7.<init>(r5)
        L_0x0056:
            java.util.concurrent.atomic.AtomicReferenceArray r8 = r1.f20301d
            int r9 = r1.f20300c
            r9 = r9 & r5
            r8.set(r9, r7)
            int r5 = r5 + 1
            goto L_0x0042
        L_0x0061:
            r4 = -1152921504606846977(0xefffffffffffffff, double:-3.1050361846014175E231)
            long r4 = r4 & r2
            r6.set(r1, r4)
        L_0x006a:
            r4 = 0
            boolean r4 = r0.compareAndSet(r10, r4, r1)
            if (r4 == 0) goto L_0x0072
            goto L_0x001d
        L_0x0072:
            java.lang.Object r4 = r0.get(r10)
            if (r4 == 0) goto L_0x006a
            goto L_0x001d
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.n.c():k8.n");
    }

    public final Object d() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f20296f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                return f20297g;
            }
            int i6 = (int) (j & 1073741823);
            int i9 = (int) ((1152921503533105152L & j) >> 30);
            int i10 = this.f20300c;
            int i11 = i6 & i10;
            if ((i9 & i10) == i11) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.f20301d;
            Object obj = atomicReferenceArray.get(i11);
            boolean z9 = this.f20299b;
            if (obj == null) {
                if (z9) {
                    return null;
                }
            } else if (obj instanceof m) {
                return null;
            } else {
                long j5 = (long) ((i6 + 1) & 1073741823);
                Object obj2 = obj;
                boolean z10 = z9;
                if (atomicLongFieldUpdater.compareAndSet(this, j, (j & -1073741824) | j5)) {
                    atomicReferenceArray.set(i11, (Object) null);
                    return obj2;
                } else if (z10) {
                    n nVar = this;
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f20296f;
                        long j9 = atomicLongFieldUpdater2.get(nVar);
                        int i12 = (int) (j9 & 1073741823);
                        if ((j9 & 1152921504606846976L) != 0) {
                            nVar = nVar.c();
                        } else {
                            if (atomicLongFieldUpdater2.compareAndSet(nVar, j9, (j9 & -1073741824) | j5)) {
                                nVar.f20301d.set(nVar.f20300c & i12, (Object) null);
                                nVar = null;
                            } else {
                                continue;
                            }
                        }
                        if (nVar == null) {
                            return obj2;
                        }
                    }
                }
            }
        }
    }
}
