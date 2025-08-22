package I0;

import B5.d;
import b3.C0367k1;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.k;

public final class Y implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2251a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2252b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayDeque f2253c;

    /* renamed from: d  reason: collision with root package name */
    public Runnable f2254d;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f2255e;

    public Y(Executor executor) {
        this.f2251a = 0;
        k.f(executor, "executor");
        this.f2255e = executor;
        this.f2253c = new ArrayDeque();
        this.f2252b = new Object();
    }

    private final void a(Runnable runnable) {
        k.f(runnable, "command");
        synchronized (this.f2252b) {
            this.f2253c.offer(new d((Object) runnable, (Object) this, 2));
            if (this.f2254d == null) {
                d();
            }
        }
    }

    private final void b(Runnable runnable) {
        synchronized (this.f2252b) {
            try {
                this.f2253c.add(new d((Object) this, (Object) runnable, 19));
                if (this.f2254d == null) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void e() {
        synchronized (this.f2252b) {
            try {
                Runnable runnable = (Runnable) this.f2253c.poll();
                this.f2254d = runnable;
                if (runnable != null) {
                    ((V2.d) this.f2255e).execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c() {
        boolean z9;
        synchronized (this.f2252b) {
            z9 = !this.f2253c.isEmpty();
        }
        return z9;
    }

    public final void d() {
        switch (this.f2251a) {
            case 0:
                synchronized (this.f2252b) {
                    Object poll = this.f2253c.poll();
                    Runnable runnable = (Runnable) poll;
                    this.f2254d = runnable;
                    if (poll != null) {
                        this.f2255e.execute(runnable);
                    }
                }
                return;
            case 1:
                e();
                return;
            default:
                Runnable runnable2 = (Runnable) this.f2253c.poll();
                this.f2254d = runnable2;
                if (runnable2 != null) {
                    ((ExecutorService) this.f2255e).execute(runnable2);
                    return;
                }
                return;
        }
    }

    public final void execute(Runnable runnable) {
        switch (this.f2251a) {
            case 0:
                a(runnable);
                return;
            case 1:
                b(runnable);
                return;
            default:
                synchronized (this.f2252b) {
                    try {
                        this.f2253c.add(new C0367k1(19, this, runnable, false));
                        if (this.f2254d == null) {
                            d();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    public Y(ExecutorService executorService) {
        this.f2251a = 2;
        this.f2255e = executorService;
        this.f2253c = new ArrayDeque();
        this.f2252b = new Object();
    }

    public Y(V2.d dVar) {
        this.f2251a = 1;
        this.f2252b = new Object();
        this.f2253c = new ArrayDeque();
        this.f2255e = dVar;
    }
}
