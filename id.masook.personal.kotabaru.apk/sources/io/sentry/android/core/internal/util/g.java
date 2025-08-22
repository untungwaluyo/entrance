package io.sentry.android.core.internal.util;

import android.view.View;
import android.view.ViewTreeObserver;

public final /* synthetic */ class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f18516a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f18517b;

    public /* synthetic */ g(h hVar, View view) {
        this.f18516a = hVar;
        this.f18517b = view;
    }

    public final void onGlobalLayout() {
        h hVar = this.f18516a;
        hVar.getClass();
        this.f18517b.getViewTreeObserver().removeOnDrawListener(hVar);
    }
}
