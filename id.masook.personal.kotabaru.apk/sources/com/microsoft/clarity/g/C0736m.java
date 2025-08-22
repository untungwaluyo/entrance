package com.microsoft.clarity.g;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.g.m  reason: case insensitive filesystem */
public final class C0736m extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public static final C0736m f14876a = new C0736m();

    public C0736m() {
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
