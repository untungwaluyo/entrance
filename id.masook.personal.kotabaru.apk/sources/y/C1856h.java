package y;

import U3.b;
import com.bumptech.glide.d;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.j;

/* renamed from: y.h  reason: case insensitive filesystem */
public abstract class C1856h implements b {

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f24350d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e  reason: collision with root package name */
    public static final Logger f24351e;

    /* renamed from: f  reason: collision with root package name */
    public static final d f24352f;

    /* renamed from: g  reason: collision with root package name */
    public static final Object f24353g = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f24354a;

    /* renamed from: b  reason: collision with root package name */
    public volatile C1852d f24355b;

    /* renamed from: c  reason: collision with root package name */
    public volatile C1855g f24356c;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: y.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: y.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: y.e} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.String r0 = "b"
            java.lang.String r1 = "a"
            java.lang.Class<y.g> r2 = y.C1855g.class
            java.lang.String r3 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r4 = "false"
            java.lang.String r3 = java.lang.System.getProperty(r3, r4)
            boolean r3 = java.lang.Boolean.parseBoolean(r3)
            f24350d = r3
            java.lang.Class<y.h> r3 = y.C1856h.class
            java.lang.String r4 = r3.getName()
            java.util.logging.Logger r4 = java.util.logging.Logger.getLogger(r4)
            f24351e = r4
            y.e r4 = new y.e     // Catch:{ all -> 0x0044 }
            java.lang.Class<java.lang.Thread> r5 = java.lang.Thread.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r5, r1)     // Catch:{ all -> 0x0044 }
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r2, r0)     // Catch:{ all -> 0x0044 }
            java.lang.String r5 = "c"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r5)     // Catch:{ all -> 0x0044 }
            java.lang.Class<y.d> r2 = y.C1852d.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r0)     // Catch:{ all -> 0x0044 }
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r0, r1)     // Catch:{ all -> 0x0044 }
            r5 = r4
            r5.<init>(r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0044 }
            r0 = 0
            goto L_0x004a
        L_0x0044:
            r0 = move-exception
            y.f r4 = new y.f
            r4.<init>()
        L_0x004a:
            f24352f = r4
            if (r0 == 0) goto L_0x0057
            java.util.logging.Logger r1 = f24351e
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "SafeAtomicHelper is broken!"
            r1.log(r2, r3, r0)
        L_0x0057:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            f24353g = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y.C1856h.<clinit>():void");
    }

    public static void d(C1856h hVar) {
        C1855g gVar;
        C1852d dVar;
        C1852d dVar2;
        C1852d dVar3;
        do {
            gVar = hVar.f24356c;
        } while (!f24352f.e(hVar, gVar, C1855g.f24347c));
        while (true) {
            dVar = null;
            if (gVar == null) {
                break;
            }
            Thread thread = gVar.f24348a;
            if (thread != null) {
                gVar.f24348a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f24349b;
        }
        hVar.c();
        do {
            dVar2 = hVar.f24355b;
        } while (!f24352f.c(hVar, dVar2, C1852d.f24339d));
        while (true) {
            dVar3 = dVar;
            dVar = dVar2;
            if (dVar == null) {
                break;
            }
            dVar2 = dVar.f24342c;
            dVar.f24342c = dVar3;
        }
        while (dVar3 != null) {
            C1852d dVar4 = dVar3.f24342c;
            e(dVar3.f24340a, dVar3.f24341b);
            dVar3 = dVar4;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e9) {
            Level level = Level.SEVERE;
            f24351e.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, e9);
        }
    }

    public static Object f(Object obj) {
        if (obj instanceof C1849a) {
            CancellationException cancellationException = ((C1849a) obj).f24336b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        } else if (obj instanceof C1851c) {
            throw new ExecutionException(((C1851c) obj).f24338a);
        } else if (obj == f24353g) {
            return null;
        } else {
            return obj;
        }
    }

    public static Object g(Future future) {
        Object obj;
        boolean z9 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z9 = true;
            } catch (Throwable th) {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        String str;
        try {
            Object g5 = g(this);
            sb.append("SUCCESS, result=[");
            if (g5 == this) {
                str = "this future";
            } else {
                str = String.valueOf(g5);
            }
            sb.append(str);
            sb.append("]");
        } catch (ExecutionException e9) {
            sb.append("FAILURE, cause=[");
            sb.append(e9.getCause());
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e10.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public final void b(Runnable runnable, Executor executor) {
        executor.getClass();
        C1852d dVar = this.f24355b;
        C1852d dVar2 = C1852d.f24339d;
        if (dVar != dVar2) {
            C1852d dVar3 = new C1852d(runnable, executor);
            do {
                dVar3.f24342c = dVar;
                if (!f24352f.c(this, dVar, dVar3)) {
                    dVar = this.f24355b;
                } else {
                    return;
                }
            } while (dVar != dVar2);
        }
        e(runnable, executor);
    }

    public final boolean cancel(boolean z9) {
        C1849a aVar;
        Object obj = this.f24354a;
        if (obj != null) {
            return false;
        }
        if (f24350d) {
            aVar = new C1849a(z9, new CancellationException("Future.cancel() was called."));
        } else if (z9) {
            aVar = C1849a.f24333c;
        } else {
            aVar = C1849a.f24334d;
        }
        if (!f24352f.d(this, obj, aVar)) {
            return false;
        }
        d(this);
        return true;
    }

    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.f24354a;
            if (obj != null) {
                return f(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0;
            if (nanos >= 1000) {
                C1855g gVar = this.f24356c;
                C1855g gVar2 = C1855g.f24347c;
                if (gVar != gVar2) {
                    C1855g gVar3 = new C1855g();
                    do {
                        d dVar = f24352f;
                        dVar.w(gVar3, gVar);
                        if (dVar.e(this, gVar, gVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f24354a;
                                    if (obj2 != null) {
                                        return f(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    i(gVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            i(gVar3);
                        } else {
                            gVar = this.f24356c;
                        }
                    } while (gVar != gVar2);
                }
                return f(this.f24354a);
            }
            while (nanos > 0) {
                Object obj3 = this.f24354a;
                if (obj3 != null) {
                    return f(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String hVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String f9 = j.f(str, " (plus ");
                long j5 = -nanos;
                long convert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
                long nanos2 = j5 - timeUnit.toNanos(convert);
                int i6 = (convert > 0 ? 1 : (convert == 0 ? 0 : -1));
                boolean z9 = i6 == 0 || nanos2 > 1000;
                if (i6 > 0) {
                    String str2 = f9 + convert + " " + lowerCase;
                    if (z9) {
                        str2 = j.f(str2, ",");
                    }
                    f9 = j.f(str2, " ");
                }
                if (z9) {
                    f9 = f9 + nanos2 + " nanoseconds ";
                }
                str = j.f(f9, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(j.f(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(j.g(str, " for ", hVar));
        }
        throw new InterruptedException();
    }

    public String h() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void i(C1855g gVar) {
        gVar.f24348a = null;
        while (true) {
            C1855g gVar2 = this.f24356c;
            if (gVar2 != C1855g.f24347c) {
                C1855g gVar3 = null;
                while (gVar2 != null) {
                    C1855g gVar4 = gVar2.f24349b;
                    if (gVar2.f24348a != null) {
                        gVar3 = gVar2;
                    } else if (gVar3 != null) {
                        gVar3.f24349b = gVar4;
                        if (gVar3.f24348a == null) {
                        }
                    } else if (!f24352f.e(this, gVar2, gVar4)) {
                    }
                    gVar2 = gVar4;
                }
                return;
            }
            return;
        }
    }

    public final boolean isCancelled() {
        return this.f24354a instanceof C1849a;
    }

    public final boolean isDone() {
        if (this.f24354a != null) {
            return true;
        }
        return false;
    }

    public boolean j(Object obj) {
        if (obj == null) {
            obj = f24353g;
        }
        if (!f24352f.d(this, (Object) null, obj)) {
            return false;
        }
        d(this);
        return true;
    }

    public boolean k(Throwable th) {
        th.getClass();
        if (!f24352f.d(this, (Object) null, new C1851c(th))) {
            return false;
        }
        d(this);
        return true;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f24354a instanceof C1849a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                str = h();
            } catch (RuntimeException e9) {
                str = "Exception thrown from implementation: " + e9.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void c() {
    }

    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f24354a;
            if (obj2 != null) {
                return f(obj2);
            }
            C1855g gVar = this.f24356c;
            C1855g gVar2 = C1855g.f24347c;
            if (gVar != gVar2) {
                C1855g gVar3 = new C1855g();
                do {
                    d dVar = f24352f;
                    dVar.w(gVar3, gVar);
                    if (dVar.e(this, gVar, gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f24354a;
                            } else {
                                i(gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return f(obj);
                    }
                    gVar = this.f24356c;
                } while (gVar != gVar2);
            }
            return f(this.f24354a);
        }
        throw new InterruptedException();
    }
}
