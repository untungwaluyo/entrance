package io.sentry.transport;

import M6.h;
import io.sentry.C1226m;
import io.sentry.C1245q;
import io.sentry.m2;
import io.sentry.util.a;
import java.io.Closeable;
import java.util.Date;
import java.util.Iterator;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import w2.d;

public final class o implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19444a = 1;

    /* renamed from: b  reason: collision with root package name */
    public Object f19445b;

    /* renamed from: c  reason: collision with root package name */
    public Object f19446c;

    /* renamed from: d  reason: collision with root package name */
    public Object f19447d;

    /* renamed from: e  reason: collision with root package name */
    public Object f19448e;

    /* renamed from: f  reason: collision with root package name */
    public Object f19449f;

    /* renamed from: g  reason: collision with root package name */
    public Object f19450g;

    public /* synthetic */ o() {
    }

    public void a(C1226m mVar, Date date) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f19447d;
        Date date2 = (Date) concurrentHashMap.get(mVar);
        if (date2 == null || date.after(date2)) {
            concurrentHashMap.put(mVar, date);
            Iterator it = ((CopyOnWriteArrayList) this.f19448e).iterator();
            while (it.hasNext()) {
                ((n) it.next()).d(this);
            }
            C1245q a3 = ((a) this.f19450g).a();
            try {
                if (((Timer) this.f19449f) == null) {
                    this.f19449f = new Timer(true);
                }
                ((Timer) this.f19449f).schedule(new h(this, 7), date);
                a3.close();
                return;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            return;
        }
        throw th;
    }

    public boolean b(C1226m mVar) {
        Date date;
        ((d) this.f19445b).getClass();
        Date date2 = new Date(System.currentTimeMillis());
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f19447d;
        Date date3 = (Date) concurrentHashMap.get(C1226m.All);
        if (date3 != null && !date2.after(date3)) {
            return true;
        }
        if (!C1226m.Unknown.equals(mVar) && (date = (Date) concurrentHashMap.get(mVar)) != null) {
            return !date2.after(date);
        }
        return false;
    }

    public final void close() {
        switch (this.f19444a) {
            case 0:
                C1245q a3 = ((a) this.f19450g).a();
                try {
                    Timer timer = (Timer) this.f19449f;
                    if (timer != null) {
                        timer.cancel();
                        this.f19449f = null;
                    }
                    a3.close();
                    ((CopyOnWriteArrayList) this.f19448e).clear();
                    return;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                    break;
                }
            default:
                ((w2.h) ((d) ((G7.a) this.f19449f).get())).close();
                return;
        }
        throw th;
    }

    public o(m2 m2Var) {
        d dVar = d.f19428a;
        this.f19447d = new ConcurrentHashMap();
        this.f19448e = new CopyOnWriteArrayList();
        this.f19449f = null;
        this.f19450g = new ReentrantLock();
        this.f19445b = dVar;
        this.f19446c = m2Var;
    }
}
