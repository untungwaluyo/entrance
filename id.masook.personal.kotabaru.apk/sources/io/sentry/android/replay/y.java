package io.sentry.android.replay;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class y extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f18824h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ View f18825i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(View view, int i6) {
        super(1);
        this.f18824h = i6;
        this.f18825i = view;
    }

    public final Object invoke(Object obj) {
        switch (this.f18824h) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                k.f(weakReference, "it");
                return Boolean.valueOf(k.a(weakReference.get(), this.f18825i));
            default:
                WeakReference weakReference2 = (WeakReference) obj;
                k.f(weakReference2, "it");
                return Boolean.valueOf(k.a(weakReference2.get(), this.f18825i));
        }
    }
}
