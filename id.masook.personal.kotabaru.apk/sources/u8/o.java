package u8;

import A8.h;
import E1.c;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import q4.C1613b;
import q8.C1619C;
import q8.C1621E;
import q8.C1635a;
import q8.C1643i;
import r8.C1683e;
import v8.d;

public final class o implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final C1619C f23547a;

    /* renamed from: b  reason: collision with root package name */
    public final C1621E f23548b;

    /* renamed from: c  reason: collision with root package name */
    public final q f23549c;

    /* renamed from: d  reason: collision with root package name */
    public final n f23550d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f23551e = new AtomicBoolean();

    /* renamed from: f  reason: collision with root package name */
    public Object f23552f;

    /* renamed from: g  reason: collision with root package name */
    public i f23553g;

    /* renamed from: h  reason: collision with root package name */
    public p f23554h;

    /* renamed from: i  reason: collision with root package name */
    public c f23555i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f23556k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f23557l = true;

    /* renamed from: m  reason: collision with root package name */
    public volatile boolean f23558m;

    /* renamed from: n  reason: collision with root package name */
    public volatile c f23559n;

    /* renamed from: o  reason: collision with root package name */
    public final CopyOnWriteArrayList f23560o = new CopyOnWriteArrayList();

    public o(C1619C c9, C1621E e9) {
        k.f(c9, "client");
        this.f23547a = c9;
        this.f23548b = e9;
        this.f23549c = (q) c9.f22416B.f19476a;
        c9.f22420d.getClass();
        n nVar = new n(this);
        nVar.g((long) 0, TimeUnit.MILLISECONDS);
        this.f23550d = nVar;
    }

    public static final String a(o oVar) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (oVar.f23558m) {
            str = "canceled ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("call");
        sb.append(" to ");
        sb.append(oVar.f23548b.f22450a.i());
        return sb.toString();
    }

    public final IOException b(IOException iOException) {
        IOException iOException2;
        Socket h5;
        TimeZone timeZone = C1683e.f22887a;
        p pVar = this.f23554h;
        if (pVar != null) {
            synchronized (pVar) {
                h5 = h();
            }
            if (this.f23554h == null) {
                if (h5 != null) {
                    C1683e.c(h5);
                }
            } else if (h5 != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.f23550d.i()) {
            iOException2 = iOException;
        } else {
            iOException2 = new InterruptedIOException("timeout");
            if (iOException != null) {
                iOException2.initCause(iOException);
            }
        }
        if (iOException != null) {
            k.c(iOException2);
        }
        return iOException2;
    }

    public final void c(C1643i iVar) {
        if (this.f23551e.compareAndSet(false, true)) {
            h hVar = h.f160a;
            this.f23552f = h.f160a.h();
            C1613b bVar = this.f23547a.f22417a;
            l lVar = new l(this, iVar);
            bVar.getClass();
            synchronized (bVar) {
                ((ArrayDeque) bVar.f22362b).add(lVar);
                l g5 = bVar.g(this.f23548b.f22450a.f22626d);
                if (g5 != null) {
                    lVar.f23543b = g5.f23543b;
                }
            }
            bVar.p();
            return;
        }
        throw new IllegalStateException("Already Executed");
    }

    public final void cancel() {
        if (!this.f23558m) {
            this.f23558m = true;
            c cVar = this.f23559n;
            if (cVar != null) {
                ((d) cVar.f909e).cancel();
            }
            Iterator it = this.f23560o.iterator();
            k.e(it, "iterator(...)");
            while (it.hasNext()) {
                ((u) it.next()).cancel();
            }
        }
    }

    public final Object clone() {
        return new o(this.f23547a, this.f23548b);
    }

    public final void d(boolean z9) {
        c cVar;
        synchronized (this) {
            if (!this.f23557l) {
                throw new IllegalStateException("released");
            }
        }
        if (z9 && (cVar = this.f23559n) != null) {
            ((d) cVar.f909e).cancel();
            ((o) cVar.f908d).f(cVar, true, true, (IOException) null);
        }
        this.f23555i = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0084  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final q8.C1628L e() {
        /*
            r10 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            q8.C r0 = r10.f23547a
            java.util.List r0 = r0.f22418b
            I7.n.R(r0, r2)
            O5.a r0 = new O5.a
            q8.C r1 = r10.f23547a
            r0.<init>((q8.C1619C) r1)
            r2.add(r0)
            O5.a r0 = new O5.a
            q8.C r1 = r10.f23547a
            q8.q r1 = r1.j
            r0.<init>((q8.C1651q) r1)
            r2.add(r0)
            O5.a r0 = new O5.a
            q8.C r1 = r10.f23547a
            q8.f r1 = r1.f22426k
            r3 = 1
            r0.<init>(r1, r3)
            r2.add(r0)
            u8.b r0 = u8.b.f23500a
            r2.add(r0)
            q8.C r0 = r10.f23547a
            java.util.List r0 = r0.f22419c
            I7.n.R(r0, r2)
            v8.a r0 = new v8.a
            r0.<init>()
            r2.add(r0)
            v8.f r9 = new v8.f
            q8.E r5 = r10.f23548b
            q8.C r0 = r10.f23547a
            int r6 = r0.f22438w
            int r7 = r0.x
            int r8 = r0.f22439y
            r3 = 0
            r4 = 0
            r0 = r9
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            r1 = 0
            q8.E r2 = r10.f23548b     // Catch:{ IOException -> 0x0073, all -> 0x0071 }
            q8.L r2 = r9.b(r2)     // Catch:{ IOException -> 0x0073, all -> 0x0071 }
            boolean r3 = r10.f23558m     // Catch:{ IOException -> 0x0073, all -> 0x0071 }
            if (r3 != 0) goto L_0x0066
            r10.g(r0)
            return r2
        L_0x0066:
            r8.C1681c.b(r2)     // Catch:{ IOException -> 0x0073, all -> 0x0071 }
            java.io.IOException r2 = new java.io.IOException     // Catch:{ IOException -> 0x0073, all -> 0x0071 }
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch:{ IOException -> 0x0073, all -> 0x0071 }
            throw r2     // Catch:{ IOException -> 0x0073, all -> 0x0071 }
        L_0x0071:
            r2 = move-exception
            goto L_0x0082
        L_0x0073:
            r1 = move-exception
            r2 = 1
            java.io.IOException r1 = r10.g(r1)     // Catch:{ all -> 0x007f }
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Throwable"
            kotlin.jvm.internal.k.d(r1, r3)     // Catch:{ all -> 0x007f }
            throw r1     // Catch:{ all -> 0x007f }
        L_0x007f:
            r1 = move-exception
            r2 = r1
            r1 = 1
        L_0x0082:
            if (r1 != 0) goto L_0x0087
            r10.g(r0)
        L_0x0087:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: u8.o.e():q8.L");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0021 A[Catch:{ all -> 0x0017 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0025 A[Catch:{ all -> 0x0017 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0030 A[Catch:{ all -> 0x0017 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0032 A[Catch:{ all -> 0x0017 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.IOException f(E1.c r2, boolean r3, boolean r4, java.io.IOException r5) {
        /*
            r1 = this;
            java.lang.String r0 = "exchange"
            kotlin.jvm.internal.k.f(r2, r0)
            E1.c r0 = r1.f23559n
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x000e
            return r5
        L_0x000e:
            monitor-enter(r1)
            r2 = 0
            if (r3 == 0) goto L_0x0019
            boolean r0 = r1.j     // Catch:{ all -> 0x0017 }
            if (r0 != 0) goto L_0x001f
            goto L_0x0019
        L_0x0017:
            r2 = move-exception
            goto L_0x0041
        L_0x0019:
            if (r4 == 0) goto L_0x0043
            boolean r0 = r1.f23556k     // Catch:{ all -> 0x0017 }
            if (r0 == 0) goto L_0x0043
        L_0x001f:
            if (r3 == 0) goto L_0x0023
            r1.j = r2     // Catch:{ all -> 0x0017 }
        L_0x0023:
            if (r4 == 0) goto L_0x0027
            r1.f23556k = r2     // Catch:{ all -> 0x0017 }
        L_0x0027:
            boolean r3 = r1.j     // Catch:{ all -> 0x0017 }
            r4 = 1
            if (r3 != 0) goto L_0x0032
            boolean r0 = r1.f23556k     // Catch:{ all -> 0x0017 }
            if (r0 != 0) goto L_0x0032
            r0 = 1
            goto L_0x0033
        L_0x0032:
            r0 = 0
        L_0x0033:
            if (r3 != 0) goto L_0x003e
            boolean r3 = r1.f23556k     // Catch:{ all -> 0x0017 }
            if (r3 != 0) goto L_0x003e
            boolean r3 = r1.f23557l     // Catch:{ all -> 0x0017 }
            if (r3 != 0) goto L_0x003e
            r2 = 1
        L_0x003e:
            r3 = r2
            r2 = r0
            goto L_0x0044
        L_0x0041:
            monitor-exit(r1)
            throw r2
        L_0x0043:
            r3 = 0
        L_0x0044:
            monitor-exit(r1)
            if (r2 == 0) goto L_0x0051
            r2 = 0
            r1.f23559n = r2
            u8.p r2 = r1.f23554h
            if (r2 == 0) goto L_0x0051
            r2.f()
        L_0x0051:
            if (r3 == 0) goto L_0x0058
            java.io.IOException r2 = r1.b(r5)
            return r2
        L_0x0058:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: u8.o.f(E1.c, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final IOException g(IOException iOException) {
        boolean z9;
        synchronized (this) {
            z9 = false;
            if (this.f23557l) {
                this.f23557l = false;
                if (!this.j && !this.f23556k) {
                    z9 = true;
                }
            }
        }
        if (z9) {
            return b(iOException);
        }
        return iOException;
    }

    public final Socket h() {
        p pVar = this.f23554h;
        k.c(pVar);
        TimeZone timeZone = C1683e.f22887a;
        ArrayList arrayList = pVar.f23577s;
        Iterator it = arrayList.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            } else if (k.a(((Reference) it.next()).get(), this)) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 != -1) {
            arrayList.remove(i6);
            this.f23554h = null;
            if (arrayList.isEmpty()) {
                pVar.f23578t = System.nanoTime();
                q qVar = this.f23549c;
                qVar.getClass();
                TimeZone timeZone2 = C1683e.f22887a;
                if (!pVar.f23571m) {
                    qVar.f23582d.d(qVar.f23583e, 0);
                } else {
                    pVar.f23571m = true;
                    ConcurrentLinkedQueue concurrentLinkedQueue = qVar.f23584f;
                    concurrentLinkedQueue.remove(pVar);
                    if (concurrentLinkedQueue.isEmpty()) {
                        qVar.f23582d.a();
                    }
                    C1635a aVar = pVar.f23563d.f22500a;
                    k.f(aVar, "address");
                    if (qVar.f23581c.get(aVar) == null) {
                        return pVar.f23565f;
                    }
                    throw new ClassCastException();
                }
            }
            return null;
        }
        throw new IllegalStateException("Check failed.");
    }
}
