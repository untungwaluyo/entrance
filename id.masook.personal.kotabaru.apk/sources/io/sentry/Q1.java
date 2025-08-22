package io.sentry;

import io.sentry.protocol.u;
import io.sentry.util.a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;

public final class Q1 {

    /* renamed from: c  reason: collision with root package name */
    public static volatile Q1 f18140c;

    /* renamed from: d  reason: collision with root package name */
    public static final a f18141d = new ReentrantLock();

    /* renamed from: e  reason: collision with root package name */
    public static volatile Boolean f18142e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final a f18143f = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArraySet f18144a = new CopyOnWriteArraySet();

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArraySet f18145b = new CopyOnWriteArraySet();

    public static Q1 c() {
        if (f18140c == null) {
            C1245q a3 = f18141d.a();
            try {
                if (f18140c == null) {
                    f18140c = new Q1();
                }
                a3.close();
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        return f18140c;
        throw th;
    }

    public final void a(String str, String str2) {
        this.f18145b.add(new u(str, str2));
        C1245q a3 = f18143f.a();
        try {
            f18142e = null;
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean b(ILogger iLogger) {
        Boolean bool = f18142e;
        if (bool != null) {
            return bool.booleanValue();
        }
        C1245q a3 = f18143f.a();
        try {
            Iterator it = this.f18145b.iterator();
            boolean z9 = false;
            while (it.hasNext()) {
                u uVar = (u) it.next();
                if (uVar.f19251a.startsWith("maven:io.sentry:") && !"8.16.0".equalsIgnoreCase(uVar.f19252b)) {
                    iLogger.h(S1.ERROR, "The Sentry SDK has been configured with mixed versions. Expected %s to match core SDK version %s but was %s", uVar.f19251a, "8.16.0", uVar.f19252b);
                    z9 = true;
                }
            }
            if (z9) {
                S1 s12 = S1.ERROR;
                iLogger.h(s12, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.h(s12, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.h(s12, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.h(s12, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
            }
            f18142e = Boolean.valueOf(z9);
            a3.close();
            return z9;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
