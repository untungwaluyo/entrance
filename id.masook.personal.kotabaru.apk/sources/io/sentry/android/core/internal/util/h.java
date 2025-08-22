package io.sentry.android.core.internal.util;

import K3.n;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import io.sentry.android.core.D;
import java.util.concurrent.atomic.AtomicReference;

public final class h implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final Handler f18518a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference f18519b;

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f18520c;

    public h(View view, Runnable runnable) {
        this.f18519b = new AtomicReference(view);
        this.f18520c = runnable;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: android.view.Window$Callback} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: android.view.Window$Callback} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: android.view.Window$Callback} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.app.Activity r9, java.lang.Runnable r10, io.sentry.android.core.D r11) {
        /*
            android.view.Window r9 = r9.getWindow()
            if (r9 == 0) goto L_0x0030
            android.view.View r0 = r9.peekDecorView()
            if (r0 == 0) goto L_0x0010
            b(r0, r10, r11)
            goto L_0x0030
        L_0x0010:
            android.view.Window$Callback r2 = r9.getCallback()
            io.sentry.android.core.performance.h r6 = new io.sentry.android.core.performance.h
            if (r2 == 0) goto L_0x001a
            r7 = r2
            goto L_0x0020
        L_0x001a:
            io.sentry.android.core.internal.gestures.b r0 = new io.sentry.android.core.internal.gestures.b
            r0.<init>()
            r7 = r0
        L_0x0020:
            d1.g r8 = new d1.g
            r5 = 1
            r0 = r8
            r1 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r6.<init>(r7, r8)
            r9.setCallback(r6)
        L_0x0030:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.util.h.a(android.app.Activity, java.lang.Runnable, io.sentry.android.core.D):void");
    }

    public static void b(View view, Runnable runnable, D d9) {
        h hVar = new h(view, runnable);
        d9.getClass();
        if (Build.VERSION.SDK_INT >= 26 || (view.getViewTreeObserver().isAlive() && view.isAttachedToWindow())) {
            view.getViewTreeObserver().addOnDrawListener(hVar);
        } else {
            view.addOnAttachStateChangeListener(new n(hVar, 1));
        }
    }

    public final void onDraw() {
        View view = (View) this.f18519b.getAndSet((Object) null);
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new g(this, view));
            this.f18518a.postAtFrontOfQueue(this.f18520c);
        }
    }
}
