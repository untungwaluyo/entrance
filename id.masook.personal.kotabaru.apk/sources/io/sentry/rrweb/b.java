package io.sentry.rrweb;

import java.util.Arrays;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public c f19330a;

    /* renamed from: b  reason: collision with root package name */
    public long f19331b = System.currentTimeMillis();

    public b(c cVar) {
        this.f19330a = cVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f19331b == bVar.f19331b && this.f19330a == bVar.f19330a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19330a, Long.valueOf(this.f19331b)});
    }
}
