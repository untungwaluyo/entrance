package k8;

import L7.h;
import kotlin.jvm.internal.k;

public final class x implements h {

    /* renamed from: a  reason: collision with root package name */
    public final ThreadLocal f20314a;

    public x(ThreadLocal threadLocal) {
        this.f20314a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof x) && k.a(this.f20314a, ((x) obj).f20314a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20314a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f20314a + ')';
    }
}
