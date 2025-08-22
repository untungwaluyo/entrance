package com.microsoft.clarity.g;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class r extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f14888a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r(View view) {
        super(1);
        this.f14888a = view;
    }

    public final Object invoke(Object obj) {
        WeakReference weakReference = (WeakReference) obj;
        k.f(weakReference, "it");
        return Boolean.valueOf(k.a(weakReference.get(), this.f14888a));
    }
}
