package M1;

import I8.C0102b;
import U3.a;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class b implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final a f3903a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3904b;

    /* renamed from: c  reason: collision with root package name */
    public final c f3905c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3906d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicInteger f3907e = new AtomicInteger();

    public b(a aVar, String str, boolean z9) {
        c cVar = c.f3908a;
        this.f3903a = aVar;
        this.f3904b = str;
        this.f3905c = cVar;
        this.f3906d = z9;
    }

    public final Thread newThread(Runnable runnable) {
        a aVar = new a(14, this, runnable, false);
        this.f3903a.getClass();
        C0102b bVar = new C0102b((Runnable) aVar);
        bVar.setName("glide-" + this.f3904b + "-thread-" + this.f3907e.getAndIncrement());
        return bVar;
    }
}
