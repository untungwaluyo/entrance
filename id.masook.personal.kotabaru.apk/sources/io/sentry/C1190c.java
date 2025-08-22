package io.sentry;

import B1.l;
import io.sentry.protocol.C;
import io.sentry.protocol.t;
import io.sentry.util.a;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import l1.C1393f;

/* renamed from: io.sentry.c  reason: case insensitive filesystem */
public final class C1190c {

    /* renamed from: f  reason: collision with root package name */
    public static final l f18846f = new l(7);

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f18847a;

    /* renamed from: b  reason: collision with root package name */
    public final a f18848b = new ReentrantLock();

    /* renamed from: c  reason: collision with root package name */
    public Double f18849c;

    /* renamed from: d  reason: collision with root package name */
    public Double f18850d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f18851e;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public C1190c() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f18847a = concurrentHashMap;
        this.f18849c = null;
        this.f18850d = null;
        this.f18851e = true;
    }

    public final String a(String str) {
        return (String) this.f18847a.get(str);
    }

    public final void b(String str, String str2) {
        if (this.f18851e) {
            ConcurrentHashMap concurrentHashMap = this.f18847a;
            if (str2 == null) {
                concurrentHashMap.remove(str);
            } else {
                concurrentHashMap.put(str, str2);
            }
        }
    }

    public final void c(t tVar, t tVar2, m2 m2Var, D8.a aVar, String str, C c9) {
        Double d9;
        Boolean bool;
        String str2;
        b("sentry-trace_id", tVar.toString());
        b("sentry-public_key", m2Var.retrieveParsedDsn().f19531b);
        b("sentry-release", m2Var.getRelease());
        b("sentry-environment", m2Var.getEnvironment());
        Double d10 = null;
        if (c9 == null || C.URL.equals(c9)) {
            str = null;
        }
        b("sentry-transaction", str);
        if (tVar2 != null && !t.f19249b.equals(tVar2)) {
            b("sentry-replay_id", tVar2.toString());
        }
        if (aVar == null) {
            d9 = null;
        } else {
            d9 = (Double) aVar.f672d;
        }
        if (this.f18851e) {
            this.f18849c = d9;
        }
        if (aVar == null) {
            bool = null;
        } else {
            bool = (Boolean) aVar.f671c;
        }
        if (bool == null) {
            str2 = null;
        } else {
            str2 = bool.toString();
        }
        b("sentry-sampled", str2);
        if (aVar != null) {
            d10 = (Double) aVar.f673e;
        }
        if (this.f18851e) {
            this.f18850d = d10;
        }
    }

    public final C2 d() {
        String str;
        t tVar;
        String str2;
        String a3 = a("sentry-trace_id");
        String a7 = a("sentry-replay_id");
        String a9 = a("sentry-public_key");
        if (a3 == null || a9 == null) {
            return null;
        }
        t tVar2 = new t(a3);
        String a10 = a("sentry-release");
        String a11 = a("sentry-environment");
        String a12 = a("sentry-user_id");
        String a13 = a("sentry-transaction");
        Double d9 = this.f18849c;
        boolean p5 = C1393f.p(d9, false);
        l lVar = f18846f;
        if (!p5) {
            str = null;
        } else {
            str = ((DecimalFormat) lVar.get()).format(d9);
        }
        String a14 = a("sentry-sampled");
        if (a7 == null) {
            tVar = null;
        } else {
            tVar = new t(a7);
        }
        Double d10 = this.f18850d;
        if (!C1393f.p(d10, false)) {
            str2 = null;
        } else {
            str2 = ((DecimalFormat) lVar.get()).format(d10);
        }
        C2 c22 = new C2(tVar2, a9, a10, a11, a12, a13, str, a14, tVar, str2);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        C1245q a15 = this.f18848b.a();
        try {
            for (Map.Entry entry : this.f18847a.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                if (!C1186b.f18837a.contains(str3) && str4 != null) {
                    concurrentHashMap.put(str3.replaceFirst("sentry-", ""), str4);
                }
            }
            a15.close();
            c22.f18030k = concurrentHashMap;
            return c22;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
