package com.microsoft.clarity.g;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.g.n  reason: case insensitive filesystem */
public final class C0737n extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public static final C0737n f14886a = new C0737n();

    public C0737n() {
        super(1);
    }

    public final Object invoke(Object obj) {
        boolean z9;
        WeakReference weakReference = (WeakReference) obj;
        k.f(weakReference, "r");
        if (weakReference.get() == null) {
            z9 = true;
        } else {
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }
}
