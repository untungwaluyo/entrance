package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.core.view.GestureDetectorCompat;
import b3.C0334A;
import io.sentry.S1;
import io.sentry.internal.gestures.b;
import io.sentry.m2;
import java.util.Collections;

public final class g extends i {

    /* renamed from: b  reason: collision with root package name */
    public final Window.Callback f18474b;

    /* renamed from: c  reason: collision with root package name */
    public final f f18475c;

    /* renamed from: d  reason: collision with root package name */
    public final GestureDetectorCompat f18476d;

    /* renamed from: e  reason: collision with root package name */
    public final m2 f18477e;

    /* renamed from: f  reason: collision with root package name */
    public final C0334A f18478f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(Window.Callback callback, Activity activity, f fVar, m2 m2Var) {
        super(callback);
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(activity, fVar, new Handler(Looper.getMainLooper()));
        C0334A a3 = new C0334A(23);
        this.f18474b = callback;
        this.f18475c = fVar;
        this.f18477e = m2Var;
        this.f18476d = gestureDetectorCompat;
        this.f18478f = a3;
    }

    public final void a(MotionEvent motionEvent) {
        String str;
        this.f18476d.f7244a.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1) {
            f fVar = this.f18475c;
            View b9 = fVar.b("onUp");
            e eVar = fVar.f18473g;
            b bVar = eVar.f18464b;
            if (b9 != null && bVar != null) {
                d dVar = eVar.f18463a;
                d dVar2 = d.Unknown;
                if (dVar == dVar2) {
                    fVar.f18469c.getLogger().h(S1.DEBUG, "Unable to define scroll type. No breadcrumb captured.", new Object[0]);
                    return;
                }
                float x = motionEvent.getX() - eVar.f18465c;
                float y8 = motionEvent.getY() - eVar.f18466d;
                if (Math.abs(x) > Math.abs(y8)) {
                    if (x > 0.0f) {
                        str = "right";
                    } else {
                        str = "left";
                    }
                } else if (y8 > 0.0f) {
                    str = "down";
                } else {
                    str = "up";
                }
                fVar.a(bVar, eVar.f18463a, Collections.singletonMap("direction", str), motionEvent);
                fVar.d(bVar, eVar.f18463a);
                eVar.f18464b = null;
                eVar.f18463a = dVar2;
                eVar.f18465c = 0.0f;
                eVar.f18466d = 0.0f;
            }
        }
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            this.f18478f.getClass();
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            try {
                a(obtain);
            } catch (Throwable th) {
                obtain.recycle();
                throw th;
            }
            obtain.recycle();
        }
        return this.f18480a.dispatchTouchEvent(motionEvent);
    }
}
