package x0;

import L7.i;
import f8.C0964u;
import f8.C0966w;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;

/* renamed from: x0.a  reason: case insensitive filesystem */
public final class C1835a implements AutoCloseable, C0964u {

    /* renamed from: a  reason: collision with root package name */
    public final i f23954a;

    public C1835a(i iVar) {
        k.f(iVar, "coroutineContext");
        this.f23954a = iVar;
    }

    public final void close() {
        C0966w.f(this.f23954a, (CancellationException) null);
    }

    public final i n() {
        return this.f23954a;
    }
}
