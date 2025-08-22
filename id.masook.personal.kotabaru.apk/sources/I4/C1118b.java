package i4;

import C0.a;
import a.C0252a;
import f3.C0939p;
import h4.k;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: i4.b  reason: case insensitive filesystem */
public final class C1118b implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f17434a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f17435b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public C0939p f17436c = C0252a.q((Object) null);

    public C1118b(ExecutorService executorService) {
        this.f17434a = executorService;
    }

    public final C0939p a(Runnable runnable) {
        C0939p f9;
        synchronized (this.f17435b) {
            f9 = this.f17436c.f(this.f17434a, new a(runnable, 18));
            this.f17436c = f9;
        }
        return f9;
    }

    public final C0939p b(k kVar) {
        C0939p f9;
        synchronized (this.f17435b) {
            f9 = this.f17436c.f(this.f17434a, new a(kVar, 17));
            this.f17436c = f9;
        }
        return f9;
    }

    public final void execute(Runnable runnable) {
        this.f17434a.execute(runnable);
    }
}
