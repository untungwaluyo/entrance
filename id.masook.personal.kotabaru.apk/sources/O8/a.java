package O8;

import Q8.t;
import org.joda.time.base.BaseDateTime;

public abstract class a extends c {
    public final int e() {
        BaseDateTime baseDateTime = (BaseDateTime) this;
        return baseDateTime.a().f().c(baseDateTime.b());
    }

    public final int f() {
        BaseDateTime baseDateTime = (BaseDateTime) this;
        return baseDateTime.a().z().c(baseDateTime.b());
    }

    public final String g(String str) {
        return org.joda.time.format.a.a(str).c(this);
    }

    public final String toString() {
        return t.f4950E.c(this);
    }
}
