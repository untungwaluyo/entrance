package k8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.k;

/* renamed from: k8.c  reason: case insensitive filesystem */
public abstract class C1376c {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20273a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20274b;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Class<C1376c> cls = C1376c.class;
        Class<Object> cls2 = Object.class;
        f20273a = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_next$volatile");
        f20274b = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_prev$volatile");
    }

    public C1376c(s sVar) {
        this._prev$volatile = sVar;
    }

    public final void a() {
        f20274b.set(this, (Object) null);
    }

    public final C1376c b() {
        Object obj = f20273a.get(this);
        if (obj == C1375b.f20266a) {
            return null;
        }
        return (C1376c) obj;
    }

    public abstract boolean c();

    public final void d() {
        C1376c cVar;
        C1376c b9;
        if (b() != null) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20274b;
                C1376c cVar2 = (C1376c) atomicReferenceFieldUpdater.get(this);
                while (cVar2 != null && cVar2.c()) {
                    cVar2 = (C1376c) atomicReferenceFieldUpdater.get(cVar2);
                }
                C1376c b10 = b();
                k.c(b10);
                while (b10.c() && (b9 = b10.b()) != null) {
                    b10 = b9;
                }
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(b10);
                    if (((C1376c) obj) == null) {
                        cVar = null;
                    } else {
                        cVar = cVar2;
                    }
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(b10, obj, cVar)) {
                            break;
                        } else if (atomicReferenceFieldUpdater.get(b10) != obj) {
                        }
                    }
                }
                if (cVar2 != null) {
                    f20273a.set(cVar2, b10);
                }
                if ((!b10.c() || b10.b() == null) && (cVar2 == null || !cVar2.c())) {
                    return;
                }
            }
        }
    }
}
