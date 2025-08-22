package J1;

import d2.f;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: J1.c  reason: case insensitive filesystem */
public final class C0113c extends WeakReference {

    /* renamed from: a  reason: collision with root package name */
    public final s f2968a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2969b;

    /* renamed from: c  reason: collision with root package name */
    public z f2970c = null;

    public C0113c(s sVar, t tVar, ReferenceQueue referenceQueue) {
        super(tVar, referenceQueue);
        f.c(sVar, "Argument must not be null");
        this.f2968a = sVar;
        boolean z9 = tVar.f3083a;
        this.f2969b = z9;
    }
}
