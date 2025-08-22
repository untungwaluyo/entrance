package io.sentry;

import java.util.Objects;
import java.util.regex.Pattern;

public final class D {

    /* renamed from: a  reason: collision with root package name */
    public final String f18031a;

    /* renamed from: b  reason: collision with root package name */
    public final Pattern f18032b;

    public D(String str) {
        Pattern pattern;
        this.f18031a = str;
        try {
            pattern = Pattern.compile(str);
        } catch (Throwable unused) {
            C1267x1.b().h().getLogger().h(S1.DEBUG, "Only using filter string for String comparison as it could not be parsed as regex: %s", str);
            pattern = null;
        }
        this.f18032b = pattern;
    }

    public final boolean equals(Object obj) {
        if (obj == null || D.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f18031a, ((D) obj).f18031a);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f18031a});
    }
}
