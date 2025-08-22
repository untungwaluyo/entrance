package c8;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: c8.a  reason: case insensitive filesystem */
public final class C0464a implements f {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f9181a;

    public C0464a(f fVar) {
        this.f9181a = new AtomicReference(fVar);
    }

    public final Iterator iterator() {
        f fVar = (f) this.f9181a.getAndSet((Object) null);
        if (fVar != null) {
            return fVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
