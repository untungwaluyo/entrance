package io.sentry;

import U4.a;
import V2.n;
import X0.l;
import io.sentry.util.d;
import java.util.Objects;

public final class z2 implements C1269y0 {

    /* renamed from: b  reason: collision with root package name */
    public static final z2 f19575b = new z2("00000000-0000-0000-0000-000000000000".replace("-", "").substring(0, 16));

    /* renamed from: a  reason: collision with root package name */
    public final d f19576a;

    public z2(String str) {
        Objects.requireNonNull(str, "value is required");
        this.f19576a = new d(new a(str, 4));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z2.class != obj.getClass()) {
            return false;
        }
        return ((String) this.f19576a.a()).equals(((z2) obj).f19576a.a());
    }

    public final int hashCode() {
        return ((String) this.f19576a.a()).hashCode();
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).H((String) this.f19576a.a());
    }

    public final String toString() {
        return (String) this.f19576a.a();
    }

    public z2() {
        this.f19576a = new d(new l(12));
    }
}
