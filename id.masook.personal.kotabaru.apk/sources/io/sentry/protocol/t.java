package io.sentry.protocol;

import I4.C0093g;
import U4.a;
import V2.n;
import X0.l;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import io.sentry.util.d;

public final class t implements C1269y0 {

    /* renamed from: b  reason: collision with root package name */
    public static final t f19249b = new t("00000000-0000-0000-0000-000000000000".replace("-", ""));

    /* renamed from: a  reason: collision with root package name */
    public final d f19250a;

    public t() {
        this.f19250a = new d(new l(23));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        return ((String) this.f19250a.a()).equals(((t) obj).f19250a.a());
    }

    public final int hashCode() {
        return ((String) this.f19250a.a()).hashCode();
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).H(toString());
    }

    public final String toString() {
        return (String) this.f19250a.a();
    }

    public t(String str) {
        String str2 = str.equals("0000-0000") ? "00000000-0000-0000-0000-000000000000" : str;
        if (str2.length() != 32 && str2.length() != 36) {
            throw new IllegalArgumentException("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: ".concat(str));
        } else if (str2.length() == 36) {
            this.f19250a = new d(new C0093g((Object) this, (Object) str2, 15));
        } else {
            this.f19250a = new d(new a(str2, 4));
        }
    }
}
