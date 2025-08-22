package f8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: f8.p  reason: case insensitive filesystem */
public class C0960p {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16263b = AtomicIntegerFieldUpdater.newUpdater(C0960p.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f16264a;

    public C0960p(Throwable th, boolean z9) {
        this.f16264a = th;
        this._handled$volatile = z9 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f16264a + ']';
    }
}
