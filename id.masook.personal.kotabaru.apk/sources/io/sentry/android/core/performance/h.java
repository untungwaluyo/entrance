package io.sentry.android.core.performance;

import android.view.Window;
import d1.g;
import io.sentry.android.core.internal.gestures.i;

public final class h extends i {

    /* renamed from: b  reason: collision with root package name */
    public final g f18597b;

    public h(Window.Callback callback, g gVar) {
        super(callback);
        this.f18597b = gVar;
    }

    public final void onContentChanged() {
        super.onContentChanged();
        this.f18597b.run();
    }
}
