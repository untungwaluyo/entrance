package f8;

import L7.i;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.k;

/* renamed from: f8.c  reason: case insensitive filesystem */
public final class C0947c extends C0945a {

    /* renamed from: d  reason: collision with root package name */
    public final Thread f16227d;

    /* renamed from: e  reason: collision with root package name */
    public final O f16228e;

    public C0947c(i iVar, Thread thread, O o5) {
        super(iVar, true);
        this.f16227d = thread;
        this.f16228e = o5;
    }

    public final void v(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f16227d;
        if (!k.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
