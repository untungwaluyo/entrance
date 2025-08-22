package io.sentry;

import com.google.android.gms.internal.measurement.A1;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.hints.e;
import io.sentry.protocol.A;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.s;
import io.sentry.protocol.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import k4.u0;

/* renamed from: io.sentry.n  reason: case insensitive filesystem */
public final class C1229n implements A {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19030a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f19031b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f19032c;

    public C1229n(m2 m2Var) {
        this.f19030a = 1;
        this.f19031b = Collections.synchronizedMap(new WeakHashMap());
        u0.y(m2Var, "options are required");
        this.f19032c = m2Var;
    }

    public final o2 a(o2 o2Var, F f9) {
        int i6 = this.f19030a;
        return o2Var;
    }

    public final A b(A a3, F f9) {
        switch (this.f19030a) {
            case 0:
            case 1:
                break;
            default:
                d(a3);
                break;
        }
        return a3;
    }

    public final M1 c(M1 m12, F f9) {
        s c9;
        String str;
        Long l5;
        Object obj = this.f19031b;
        Object obj2 = this.f19032c;
        switch (this.f19030a) {
            case 0:
                if (!G2.class.isInstance(A1.m(f9)) || (c9 = m12.c()) == null || (str = c9.f19242a) == null || (l5 = c9.f19245d) == null) {
                    return m12;
                }
                Map map = (Map) obj;
                Long l7 = (Long) map.get(str);
                if (l7 == null || l7.equals(l5)) {
                    map.put(str, l5);
                    return m12;
                }
                ((SentryAndroidOptions) obj2).getLogger().h(S1.INFO, "Event %s has been dropped due to multi-threaded deduplication", m12.f17963a);
                f9.c(e.MULTITHREADED_DEDUPLICATION, "sentry:eventDropReason");
                return null;
            case 1:
                m2 m2Var = (m2) obj2;
                if (m2Var.isEnableDeduplication()) {
                    Throwable a3 = m12.a();
                    if (a3 == null) {
                        return m12;
                    }
                    Map map2 = (Map) obj;
                    if (!map2.containsKey(a3)) {
                        ArrayList arrayList = new ArrayList();
                        for (Throwable th = a3; th.getCause() != null; th = th.getCause()) {
                            arrayList.add(th.getCause());
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (map2.containsKey(it.next())) {
                            }
                        }
                        map2.put(a3, (Object) null);
                        return m12;
                    }
                    m2Var.getLogger().h(S1.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", m12.f17963a);
                    return null;
                }
                m2Var.getLogger().h(S1.DEBUG, "Event deduplication is disabled.", new Object[0]);
                return m12;
            default:
                d(m12);
                return m12;
        }
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [io.sentry.protocol.v, java.lang.Object] */
    public void d(A1 a12) {
        C1240c cVar = a12.f17964b;
        if (cVar.g() == null) {
            cVar.r(new Object());
        }
        v g5 = cVar.g();
        if (g5 != null && g5.f19254a == null && g5.f19255b == null) {
            g5.f19254a = (String) this.f19032c;
            g5.f19255b = (String) this.f19031b;
        }
    }

    public C1229n() {
        this.f19030a = 2;
        String property = System.getProperty("java.version");
        String property2 = System.getProperty("java.vendor");
        this.f19031b = property;
        this.f19032c = property2;
    }

    public C1229n(SentryAndroidOptions sentryAndroidOptions) {
        this.f19030a = 0;
        this.f19031b = Collections.synchronizedMap(new HashMap());
        this.f19032c = sentryAndroidOptions;
    }
}
