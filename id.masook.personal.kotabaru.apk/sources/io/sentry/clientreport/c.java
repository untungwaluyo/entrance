package io.sentry.clientreport;

import java.util.Arrays;
import k4.u0;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final String f18891a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18892b;

    public c(String str, String str2) {
        this.f18891a = str;
        this.f18892b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!u0.d(this.f18891a, cVar.f18891a) || !u0.d(this.f18892b, cVar.f18892b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18891a, this.f18892b});
    }
}
