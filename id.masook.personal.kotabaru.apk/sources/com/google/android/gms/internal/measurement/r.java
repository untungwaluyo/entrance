package com.google.android.gms.internal.measurement;

import I4.w;
import java.util.ArrayList;
import java.util.Iterator;

public final class r implements C0582n {
    public final Boolean a() {
        return Boolean.FALSE;
    }

    public final String b() {
        return "undefined";
    }

    public final Double c() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof r;
    }

    public final Iterator f() {
        return null;
    }

    public final C0582n j(String str, w wVar, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    public final C0582n k() {
        return C0582n.f13587f0;
    }
}
