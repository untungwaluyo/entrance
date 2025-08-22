package io.sentry.android.replay.gestures;

import I7.n;
import android.support.v4.media.session.i;
import android.view.View;
import android.view.Window;
import io.sentry.C1245q;
import io.sentry.S1;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.e;
import io.sentry.android.replay.y;
import io.sentry.m2;
import io.sentry.util.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;

public final class b implements e {

    /* renamed from: a  reason: collision with root package name */
    public final m2 f18737a;

    /* renamed from: b  reason: collision with root package name */
    public final ReplayIntegration f18738b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f18739c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final a f18740d = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r1v2, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public b(m2 m2Var, ReplayIntegration replayIntegration) {
        this.f18737a = m2Var;
        this.f18738b = replayIntegration;
    }

    public final void a(View view, boolean z9) {
        k.f(view, "root");
        C1245q a3 = this.f18740d.a();
        ArrayList arrayList = this.f18739c;
        if (z9) {
            try {
                arrayList.add(new WeakReference(view));
                Window e9 = O2.a.e(view);
                m2 m2Var = this.f18737a;
                if (e9 == null) {
                    m2Var.getLogger().h(S1.DEBUG, "Window is invalid, not tracking gestures", new Object[0]);
                } else {
                    Window.Callback callback = e9.getCallback();
                    if (!(callback instanceof a)) {
                        e9.setCallback(new a(m2Var, this.f18738b, callback));
                    }
                }
            } catch (Throwable th) {
                i.i(a3, th);
                throw th;
            }
        } else {
            c(view);
            n.i0(arrayList, new y(view, 1));
        }
        i.i(a3, (Throwable) null);
    }

    public final void b() {
        C1245q a3 = this.f18740d.a();
        ArrayList arrayList = this.f18739c;
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    c(view);
                }
            }
            arrayList.clear();
            i.i(a3, (Throwable) null);
        } catch (Throwable th) {
            i.i(a3, th);
            throw th;
        }
    }

    public final void c(View view) {
        Window e9 = O2.a.e(view);
        if (e9 == null) {
            this.f18737a.getLogger().h(S1.DEBUG, "Window was null in stopGestureTracking", new Object[0]);
            return;
        }
        Window.Callback callback = e9.getCallback();
        if (callback instanceof a) {
            e9.setCallback(((a) callback).f18734a);
        }
    }
}
