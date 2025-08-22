package com.facetec.sdk;

import java.util.LinkedHashSet;
import java.util.Set;

public final class pd {

    /* renamed from: d  reason: collision with root package name */
    public static int f12453d;

    /* renamed from: e  reason: collision with root package name */
    public static int f12454e;

    /* renamed from: c  reason: collision with root package name */
    private final Set<ol> f12455c = new LinkedHashSet();

    public final synchronized void b(ol olVar) {
        this.f12455c.add(olVar);
    }

    public final synchronized void c(ol olVar) {
        this.f12455c.remove(olVar);
    }

    public final synchronized boolean e(ol olVar) {
        return this.f12455c.contains(olVar);
    }

    public static int e() {
        int i6 = f12454e;
        int i9 = i6 % 8849433;
        f12454e = i6 + 1;
        if (i9 != 0) {
            return f12453d;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f12453d = i10;
        return i10;
    }
}
