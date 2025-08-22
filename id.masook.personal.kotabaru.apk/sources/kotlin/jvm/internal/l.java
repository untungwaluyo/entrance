package kotlin.jvm.internal;

import java.io.Serializable;

public abstract class l implements g, Serializable {
    private final int arity;

    public l(int i6) {
        this.arity = i6;
    }

    public int getArity() {
        return this.arity;
    }

    public String toString() {
        u.f20331a.getClass();
        String a3 = v.a(this);
        k.e(a3, "renderLambdaToString(...)");
        return a3;
    }
}
