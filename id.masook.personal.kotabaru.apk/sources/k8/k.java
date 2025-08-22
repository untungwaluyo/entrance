package k8;

import f8.C0966w;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.p;

public class k {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20290a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20291b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20292c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Class<k> cls = k.class;
        Class<Object> cls2 = Object.class;
        f20290a = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_next$volatile");
        f20291b = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_prev$volatile");
        f20292c = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_removedRef$volatile");
    }

    public final boolean d(k kVar, int i6) {
        while (true) {
            k e9 = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20291b;
            if (e9 == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    e9 = (k) obj;
                    if (!e9.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(e9);
                }
            }
            if (!(e9 instanceof i)) {
                atomicReferenceFieldUpdater.set(kVar, e9);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f20290a;
                atomicReferenceFieldUpdater2.set(kVar, this);
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(e9, this, kVar)) {
                        kVar.f(this);
                        return true;
                    } else if (atomicReferenceFieldUpdater2.get(e9) != this) {
                    }
                }
            } else if ((((i) e9).f20289d & i6) != 0 || !e9.d(kVar, i6)) {
                return false;
            } else {
                return true;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: k8.k} */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0031, code lost:
        r6 = ((k8.p) r6).f20303a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0039, code lost:
        if (r5.compareAndSet(r4, r3, r6) == false) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0041, code lost:
        if (r5.get(r4) == r3) goto L_0x0035;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final k8.k e() {
        /*
            r9 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f20291b
            java.lang.Object r1 = r0.get(r9)
            k8.k r1 = (k8.k) r1
            r2 = 0
            r3 = r1
        L_0x000a:
            r4 = r2
        L_0x000b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = f20290a
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L_0x0024
            if (r1 != r3) goto L_0x0016
            return r3
        L_0x0016:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L_0x001d
            return r3
        L_0x001d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L_0x0016
            goto L_0x0000
        L_0x0024:
            boolean r7 = r9.h()
            if (r7 == 0) goto L_0x002b
            return r2
        L_0x002b:
            boolean r7 = r6 instanceof k8.p
            if (r7 == 0) goto L_0x004b
            if (r4 == 0) goto L_0x0044
            k8.p r6 = (k8.p) r6
            k8.k r6 = r6.f20303a
        L_0x0035:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L_0x003d
            r3 = r4
            goto L_0x000a
        L_0x003d:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L_0x0035
            goto L_0x0000
        L_0x0044:
            java.lang.Object r3 = r0.get(r3)
            k8.k r3 = (k8.k) r3
            goto L_0x000b
        L_0x004b:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.k.d(r6, r4)
            r4 = r6
            k8.k r4 = (k8.k) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto L_0x000b
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.k.e():k8.k");
    }

    public final void f(k kVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20291b;
            k kVar2 = (k) atomicReferenceFieldUpdater.get(kVar);
            if (f20290a.get(this) == kVar) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(kVar, kVar2, this)) {
                        if (h()) {
                            kVar.e();
                            return;
                        }
                        return;
                    } else if (atomicReferenceFieldUpdater.get(kVar) != kVar2) {
                    }
                }
            } else {
                return;
            }
        }
    }

    public final k g() {
        p pVar;
        k kVar;
        Object obj = f20290a.get(this);
        if (obj instanceof p) {
            pVar = (p) obj;
        } else {
            pVar = null;
        }
        if (pVar != null && (kVar = pVar.f20303a) != null) {
            return kVar;
        }
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (k) obj;
    }

    public boolean h() {
        return f20290a.get(this) instanceof p;
    }

    public String toString() {
        return new p(this, C0966w.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + C0966w.l(this);
    }
}
