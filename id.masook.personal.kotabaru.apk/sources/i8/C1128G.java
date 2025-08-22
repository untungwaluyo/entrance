package i8;

import L7.d;
import j8.C1304b;
import j8.C1305c;
import j8.C1306d;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: i8.G  reason: case insensitive filesystem */
public final class C1128G extends C1306d {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f17478a = new AtomicReference((Object) null);

    public final boolean a(C1304b bVar) {
        C1127F f9 = (C1127F) bVar;
        AtomicReference atomicReference = this.f17478a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(C1124C.f17465b);
        return true;
    }

    public final d[] b(C1304b bVar) {
        C1127F f9 = (C1127F) bVar;
        this.f17478a.set((Object) null);
        return C1305c.f19736a;
    }
}
