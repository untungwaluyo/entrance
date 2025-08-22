package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;
import java.util.Objects;

public final class u implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f19251a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19252b;

    /* renamed from: c  reason: collision with root package name */
    public HashMap f19253c;

    public u(String str, String str2) {
        this.f19251a = str;
        this.f19252b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        if (!Objects.equals(this.f19251a, uVar.f19251a) || !Objects.equals(this.f19252b, uVar.f19252b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f19251a, this.f19252b});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("name");
        nVar.H(this.f19251a);
        nVar.p("version");
        nVar.H(this.f19252b);
        HashMap hashMap = this.f19253c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19253c, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
