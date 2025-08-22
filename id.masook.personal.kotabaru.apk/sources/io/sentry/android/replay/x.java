package io.sentry.android.replay;

import I7.n;
import Q2.e;
import android.graphics.Point;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;

public final class x implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f18822a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f18823b;

    public x(z zVar, View view) {
        this.f18822a = zVar;
        this.f18823b = view;
    }

    public final boolean onPreDraw() {
        View view;
        z zVar = this.f18822a;
        WeakReference weakReference = (WeakReference) n.d0(zVar.f18832g);
        if (weakReference != null) {
            view = (View) weakReference.get();
        } else {
            view = null;
        }
        View view2 = this.f18823b;
        if (!k.a(view2, view)) {
            e.x(view2, this);
            return true;
        }
        k.f(view2, "<this>");
        if (!(view2.getWidth() == 0 || view2.getHeight() == 0)) {
            e.x(view2, this);
            if (view2.getWidth() != zVar.f18833h.x) {
                int height = view2.getHeight();
                Point point = zVar.f18833h;
                if (height != point.y) {
                    point.set(view2.getWidth(), view2.getHeight());
                    zVar.f18828c.w(view2.getWidth(), view2.getHeight());
                }
            }
        }
        return true;
    }
}
