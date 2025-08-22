package I0;

import H7.g;
import H7.r;
import I7.w;
import L7.d;
import M7.a;
import N0.b;
import N7.j;
import V7.l;
import android.content.Intent;
import io.sentry.internal.debugmeta.c;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;
import v7.C1806a;

/* renamed from: I0.n  reason: case insensitive filesystem */
public final class C0057n {

    /* renamed from: a  reason: collision with root package name */
    public final L f2346a;

    /* renamed from: b  reason: collision with root package name */
    public final String[] f2347b;

    /* renamed from: c  reason: collision with root package name */
    public final q0 f2348c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f2349d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    public final ReentrantLock f2350e = new ReentrantLock();

    /* renamed from: f  reason: collision with root package name */
    public b f2351f;

    /* renamed from: g  reason: collision with root package name */
    public final C0050g f2352g = new C0050g(this, 0);

    /* renamed from: h  reason: collision with root package name */
    public final C0050g f2353h = new C0050g(this, 1);

    /* renamed from: i  reason: collision with root package name */
    public final c f2354i;
    public Intent j;

    /* renamed from: k  reason: collision with root package name */
    public C0064v f2355k;

    /* renamed from: l  reason: collision with root package name */
    public final Object f2356l;

    public C0057n(L l5, HashMap hashMap, HashMap hashMap2, String... strArr) {
        L l7 = l5;
        this.f2346a = l7;
        this.f2347b = strArr;
        q0 q0Var = new q0(l5, hashMap, hashMap2, strArr, l7.f2209l, new C0053j(1, this, C0057n.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, 0));
        this.f2348c = q0Var;
        this.f2354i = new c(l5);
        this.f2356l = new Object();
        q0Var.f2392k = new C0050g(this, 2);
    }

    public final boolean a(C0051h hVar) {
        A a3;
        String[] strArr = hVar.f2307a;
        q0 q0Var = this.f2348c;
        g g5 = q0Var.g(strArr);
        int[] iArr = (int[]) g5.f2048b;
        A a7 = new A(hVar, iArr, (String[]) g5.f2047a);
        ReentrantLock reentrantLock = this.f2350e;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f2349d;
        try {
            if (linkedHashMap.containsKey(hVar)) {
                a3 = (A) w.F(linkedHashMap, hVar);
            } else {
                a3 = (A) linkedHashMap.put(hVar, a7);
            }
            if (a3 != null || !q0Var.f2390h.l(iArr)) {
                return false;
            }
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final C b(String[] strArr, l lVar) {
        this.f2348c.g(strArr);
        c cVar = this.f2354i;
        cVar.getClass();
        return new C((L) cVar.f18995b, cVar, strArr, lVar);
    }

    public final C c(String[] strArr, boolean z9, Callable callable) {
        this.f2348c.g(strArr);
        c cVar = this.f2354i;
        cVar.getClass();
        return new C((L) cVar.f18995b, cVar, z9, strArr, callable);
    }

    public final void d(C0051h hVar) {
        k.f(hVar, "observer");
        ReentrantLock reentrantLock = this.f2350e;
        reentrantLock.lock();
        try {
            A a3 = (A) this.f2349d.remove(hVar);
            if (a3 != null) {
                q0 q0Var = this.f2348c;
                q0Var.getClass();
                int[] iArr = a3.f2150b;
                k.f(iArr, "tableIds");
                if (q0Var.f2390h.m(iArr)) {
                    C1806a.l(new C0054k(this, (d) null));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Object e(j jVar) {
        Object f9;
        L l5 = this.f2346a;
        boolean n5 = l5.n();
        r rVar = r.f2055a;
        if ((!n5 || l5.r()) && (f9 = this.f2348c.f(jVar)) == a.f4149a) {
            return f9;
        }
        return rVar;
    }
}
