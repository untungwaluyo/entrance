package k8;

import L7.g;
import L7.h;
import L7.i;
import L7.j;
import Q2.e;
import V7.p;

public final class w implements g {

    /* renamed from: a  reason: collision with root package name */
    public final Object f20311a;

    /* renamed from: b  reason: collision with root package name */
    public final ThreadLocal f20312b;

    /* renamed from: c  reason: collision with root package name */
    public final x f20313c;

    public w(Object obj, ThreadLocal threadLocal) {
        this.f20311a = obj;
        this.f20312b = threadLocal;
        this.f20313c = new x(threadLocal);
    }

    public final void e(Object obj) {
        this.f20312b.set(obj);
    }

    public final Object f(i iVar) {
        ThreadLocal threadLocal = this.f20312b;
        Object obj = threadLocal.get();
        threadLocal.set(this.f20311a);
        return obj;
    }

    public final h getKey() {
        return this.f20313c;
    }

    public final i o(i iVar) {
        return e.w(this, iVar);
    }

    public final i r(h hVar) {
        if (this.f20313c.equals(hVar)) {
            return j.f3822a;
        }
        return this;
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f20311a + ", threadLocal = " + this.f20312b + ')';
    }

    public final g u(h hVar) {
        if (this.f20313c.equals(hVar)) {
            return this;
        }
        return null;
    }

    public final Object w(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }
}
