package q4;

import R.b;
import V7.l;
import android.hardware.Camera;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Z;
import androidx.lifecycle.a0;
import b3.C;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import r8.C1682d;
import r8.C1683e;
import s0.C1692H;
import s0.C1698f;
import s0.C1709q;
import s0.K;
import s0.P;
import s7.C1731i;
import u8.o;
import x7.a;

/* renamed from: q4.b  reason: case insensitive filesystem */
public final class C1613b implements b {

    /* renamed from: a  reason: collision with root package name */
    public Object f22361a;

    /* renamed from: b  reason: collision with root package name */
    public Object f22362b;

    /* renamed from: c  reason: collision with root package name */
    public Object f22363c;

    /* renamed from: d  reason: collision with root package name */
    public Object f22364d;

    public /* synthetic */ C1613b(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f22361a = obj;
        this.f22362b = obj2;
        this.f22363c = obj3;
        this.f22364d = obj4;
    }

    public static final void a(C1613b bVar, byte[] bArr) {
        C1731i iVar = (C1731i) bVar.f22362b;
        if (iVar != null) {
            a aVar = new a(iVar, bArr, ((S0.b) bVar.f22363c).f5257a);
            for (l invoke : (LinkedHashSet) bVar.f22361a) {
                invoke.invoke(aVar);
            }
            ((Camera) bVar.f22364d).addCallbackBuffer(aVar.f24193b);
            return;
        }
        throw new IllegalStateException("previewSize is null. Frame was not added?");
    }

    public void b(C1709q qVar) {
        if (!((ArrayList) this.f22361a).contains(qVar)) {
            synchronized (((ArrayList) this.f22361a)) {
                ((ArrayList) this.f22361a).add(qVar);
            }
            qVar.f23099l = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + qVar);
    }

    public void c() {
        View view = (View) this.f22361a;
        view.clearAnimation();
        ((ViewGroup) this.f22362b).endViewTransition(view);
        ((C1698f) this.f22363c).d();
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString((P) this.f22364d);
        }
    }

    public void d(l lVar) {
        synchronized (((LinkedHashSet) this.f22361a)) {
            ((LinkedHashSet) this.f22361a).add(lVar);
        }
    }

    public synchronized ExecutorService e() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (((ThreadPoolExecutor) this.f22361a) == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                SynchronousQueue synchronousQueue = new SynchronousQueue();
                String str = C1683e.f22888b + " Dispatcher";
                k.f(str, "name");
                this.f22361a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, timeUnit, synchronousQueue, new C1682d(str, false));
            }
            threadPoolExecutor = (ThreadPoolExecutor) this.f22361a;
            k.c(threadPoolExecutor);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return threadPoolExecutor;
    }

    public C1709q f(String str) {
        K k2 = (K) ((HashMap) this.f22362b).get(str);
        if (k2 != null) {
            return k2.f22961c;
        }
        return null;
    }

    public u8.l g(String str) {
        Iterator it = ((ArrayDeque) this.f22363c).iterator();
        k.e(it, "iterator(...)");
        while (it.hasNext()) {
            u8.l lVar = (u8.l) it.next();
            if (k.a(lVar.f23544c.f23548b.f22450a.f22626d, str)) {
                return lVar;
            }
        }
        Iterator it2 = ((ArrayDeque) this.f22362b).iterator();
        k.e(it2, "iterator(...)");
        while (it2.hasNext()) {
            u8.l lVar2 = (u8.l) it2.next();
            if (k.a(lVar2.f23544c.f23548b.f22450a.f22626d, str)) {
                return lVar2;
            }
        }
        return null;
    }

    public C1709q h(String str) {
        for (K k2 : ((HashMap) this.f22362b).values()) {
            if (k2 != null) {
                C1709q qVar = k2.f22961c;
                if (!str.equals(qVar.f23094f)) {
                    qVar = qVar.f23108u.f22910c.h(str);
                }
                if (qVar != null) {
                    return qVar;
                }
            }
        }
        return null;
    }

    public void i(u8.l lVar) {
        lVar.f23543b.decrementAndGet();
        ArrayDeque arrayDeque = (ArrayDeque) this.f22363c;
        synchronized (this) {
            if (!arrayDeque.remove(lVar)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        p();
    }

    public ArrayList j() {
        ArrayList arrayList = new ArrayList();
        for (K k2 : ((HashMap) this.f22362b).values()) {
            if (k2 != null) {
                arrayList.add(k2);
            }
        }
        return arrayList;
    }

    public ArrayList k() {
        ArrayList arrayList = new ArrayList();
        for (K k2 : ((HashMap) this.f22362b).values()) {
            if (k2 != null) {
                arrayList.add(k2.f22961c);
            } else {
                arrayList.add((Object) null);
            }
        }
        return arrayList;
    }

    public List l() {
        ArrayList arrayList;
        if (((ArrayList) this.f22361a).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f22361a)) {
            arrayList = new ArrayList((ArrayList) this.f22361a);
        }
        return arrayList;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:17|18) */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:19|20) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r5 = r2.c(com.google.android.gms.internal.measurement.A1.k(r5), r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r5 = r2.a(com.google.android.gms.internal.measurement.A1.k(r5));
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0063 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.lifecycle.X m(kotlin.jvm.internal.d r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.k.f(r6, r0)
            java.lang.Object r0 = r4.f22364d
            b3.C r0 = (b3.C) r0
            monitor-enter(r0)
            java.lang.Object r1 = r4.f22361a     // Catch:{ all -> 0x003c }
            androidx.lifecycle.a0 r1 = (androidx.lifecycle.a0) r1     // Catch:{ all -> 0x003c }
            r1.getClass()     // Catch:{ all -> 0x003c }
            java.util.LinkedHashMap r1 = r1.f7613a     // Catch:{ all -> 0x003c }
            java.lang.Object r1 = r1.get(r6)     // Catch:{ all -> 0x003c }
            androidx.lifecycle.X r1 = (androidx.lifecycle.X) r1     // Catch:{ all -> 0x003c }
            boolean r2 = r5.e(r1)     // Catch:{ all -> 0x003c }
            if (r2 == 0) goto L_0x0044
            java.lang.Object r5 = r4.f22362b     // Catch:{ all -> 0x003c }
            androidx.lifecycle.Z r5 = (androidx.lifecycle.Z) r5     // Catch:{ all -> 0x003c }
            boolean r6 = r5 instanceof androidx.lifecycle.U     // Catch:{ all -> 0x003c }
            if (r6 == 0) goto L_0x003e
            androidx.lifecycle.U r5 = (androidx.lifecycle.U) r5     // Catch:{ all -> 0x003c }
            kotlin.jvm.internal.k.c(r1)     // Catch:{ all -> 0x003c }
            r5.getClass()     // Catch:{ all -> 0x003c }
            androidx.lifecycle.x r6 = r5.f7602d     // Catch:{ all -> 0x003c }
            if (r6 == 0) goto L_0x003e
            K5.h r5 = r5.f7603e     // Catch:{ all -> 0x003c }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ all -> 0x003c }
            androidx.lifecycle.Q.a(r1, r5, r6)     // Catch:{ all -> 0x003c }
            goto L_0x003e
        L_0x003c:
            r5 = move-exception
            goto L_0x0090
        L_0x003e:
            java.lang.String r5 = "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel"
            kotlin.jvm.internal.k.d(r1, r5)     // Catch:{ all -> 0x003c }
            goto L_0x008e
        L_0x0044:
            w0.c r1 = new w0.c     // Catch:{ all -> 0x003c }
            java.lang.Object r2 = r4.f22363c     // Catch:{ all -> 0x003c }
            w0.b r2 = (w0.b) r2     // Catch:{ all -> 0x003c }
            r1.<init>((w0.b) r2)     // Catch:{ all -> 0x003c }
            z4.d r2 = androidx.lifecycle.Q.f7593e     // Catch:{ all -> 0x003c }
            java.util.LinkedHashMap r3 = r1.f23803a     // Catch:{ all -> 0x003c }
            r3.put(r2, r6)     // Catch:{ all -> 0x003c }
            java.lang.Object r2 = r4.f22362b     // Catch:{ all -> 0x003c }
            androidx.lifecycle.Z r2 = (androidx.lifecycle.Z) r2     // Catch:{ all -> 0x003c }
            java.lang.String r3 = "factory"
            kotlin.jvm.internal.k.f(r2, r3)     // Catch:{ all -> 0x003c }
            androidx.lifecycle.X r5 = r2.b(r5, r1)     // Catch:{ AbstractMethodError -> 0x0063 }
        L_0x0061:
            r1 = r5
            goto L_0x0075
        L_0x0063:
            java.lang.Class r3 = com.google.android.gms.internal.measurement.A1.k(r5)     // Catch:{ AbstractMethodError -> 0x006c }
            androidx.lifecycle.X r5 = r2.c(r3, r1)     // Catch:{ AbstractMethodError -> 0x006c }
            goto L_0x0061
        L_0x006c:
            java.lang.Class r5 = com.google.android.gms.internal.measurement.A1.k(r5)     // Catch:{ all -> 0x003c }
            androidx.lifecycle.X r5 = r2.a(r5)     // Catch:{ all -> 0x003c }
            goto L_0x0061
        L_0x0075:
            java.lang.Object r5 = r4.f22361a     // Catch:{ all -> 0x003c }
            androidx.lifecycle.a0 r5 = (androidx.lifecycle.a0) r5     // Catch:{ all -> 0x003c }
            r5.getClass()     // Catch:{ all -> 0x003c }
            java.lang.String r2 = "viewModel"
            kotlin.jvm.internal.k.f(r1, r2)     // Catch:{ all -> 0x003c }
            java.util.LinkedHashMap r5 = r5.f7613a     // Catch:{ all -> 0x003c }
            java.lang.Object r5 = r5.put(r6, r1)     // Catch:{ all -> 0x003c }
            androidx.lifecycle.X r5 = (androidx.lifecycle.X) r5     // Catch:{ all -> 0x003c }
            if (r5 == 0) goto L_0x008e
            r5.b()     // Catch:{ all -> 0x003c }
        L_0x008e:
            monitor-exit(r0)
            return r1
        L_0x0090:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.C1613b.m(kotlin.jvm.internal.d, java.lang.String):androidx.lifecycle.X");
    }

    public void n(K k2) {
        C1709q qVar = k2.f22961c;
        String str = qVar.f23094f;
        HashMap hashMap = (HashMap) this.f22362b;
        if (hashMap.get(str) == null) {
            hashMap.put(qVar.f23094f, k2);
            if (Log.isLoggable("FragmentManager", 2)) {
                qVar.toString();
            }
        }
    }

    public void o(K k2) {
        C1709q qVar = k2.f22961c;
        if (qVar.f23071B) {
            ((C1692H) this.f22364d).f(qVar);
        }
        if (((K) ((HashMap) this.f22362b).put(qVar.f23094f, (Object) null)) != null && Log.isLoggable("FragmentManager", 2)) {
            qVar.toString();
        }
    }

    public void p() {
        TimeZone timeZone = C1683e.f22887a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.f22362b).iterator();
                k.e(it, "iterator(...)");
                while (it.hasNext()) {
                    u8.l lVar = (u8.l) it.next();
                    if (((ArrayDeque) this.f22363c).size() >= 64) {
                        break;
                    } else if (lVar.f23543b.get() < 5) {
                        it.remove();
                        lVar.f23543b.incrementAndGet();
                        arrayList.add(lVar);
                        ((ArrayDeque) this.f22363c).add(lVar);
                    }
                }
                q();
            } finally {
            }
        }
        int i6 = 0;
        if (((ThreadPoolExecutor) e()).isShutdown()) {
            int size = arrayList.size();
            while (i6 < size) {
                u8.l lVar2 = (u8.l) arrayList.get(i6);
                lVar2.f23543b.decrementAndGet();
                synchronized (this) {
                    ((ArrayDeque) this.f22363c).remove(lVar2);
                }
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause((Throwable) null);
                o oVar = lVar2.f23544c;
                oVar.g(interruptedIOException);
                lVar2.f23542a.c(oVar, interruptedIOException);
                i6++;
            }
            return;
        }
        int size2 = arrayList.size();
        while (i6 < size2) {
            u8.l lVar3 = (u8.l) arrayList.get(i6);
            ExecutorService e9 = e();
            lVar3.getClass();
            o oVar2 = lVar3.f23544c;
            k.f(oVar2.f23547a.f22417a, "<this>");
            try {
                ((ThreadPoolExecutor) e9).execute(lVar3);
            } catch (RejectedExecutionException e10) {
                InterruptedIOException interruptedIOException2 = new InterruptedIOException("executor rejected");
                interruptedIOException2.initCause(e10);
                o oVar3 = lVar3.f23544c;
                oVar3.g(interruptedIOException2);
                lVar3.f23542a.c(oVar3, interruptedIOException2);
                oVar2.f23547a.f22417a.i(lVar3);
            } catch (Throwable th) {
                oVar2.f23547a.f22417a.i(lVar3);
                throw th;
            }
            i6++;
        }
    }

    public synchronized int q() {
        return ((ArrayDeque) this.f22363c).size() + ((ArrayDeque) this.f22364d).size();
    }

    public C1613b(a0 a0Var, Z z9, w0.b bVar) {
        k.f(a0Var, "store");
        k.f(z9, "factory");
        k.f(bVar, "defaultExtras");
        this.f22361a = a0Var;
        this.f22362b = z9;
        this.f22363c = bVar;
        this.f22364d = new C(29);
    }

    public C1613b(int i6) {
        switch (i6) {
            case 3:
                this.f22361a = new ArrayList();
                this.f22362b = new HashMap();
                this.f22363c = new HashMap();
                return;
            default:
                this.f22362b = new ArrayDeque();
                this.f22363c = new ArrayDeque();
                this.f22364d = new ArrayDeque();
                return;
        }
    }
}
