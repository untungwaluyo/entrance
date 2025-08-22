package io.sentry.android.core.internal.gestures;

import A1.c;
import D8.a;
import I4.C0093g;
import X0.l;
import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import io.sentry.A2;
import io.sentry.C1198e;
import io.sentry.C1207g0;
import io.sentry.C1255t1;
import io.sentry.E2;
import io.sentry.F;
import io.sentry.F2;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.internal.gestures.b;
import io.sentry.protocol.C;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import k4.u0;

public final class f implements GestureDetector.OnGestureListener {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f18467a;

    /* renamed from: b  reason: collision with root package name */
    public final C1255t1 f18468b;

    /* renamed from: c  reason: collision with root package name */
    public final SentryAndroidOptions f18469c;

    /* renamed from: d  reason: collision with root package name */
    public b f18470d = null;

    /* renamed from: e  reason: collision with root package name */
    public C1207g0 f18471e = null;

    /* renamed from: f  reason: collision with root package name */
    public d f18472f;

    /* renamed from: g  reason: collision with root package name */
    public final e f18473g;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, io.sentry.android.core.internal.gestures.e] */
    public f(Activity activity, C1255t1 t1Var, SentryAndroidOptions sentryAndroidOptions) {
        d dVar = d.Unknown;
        this.f18472f = dVar;
        ? obj = new Object();
        obj.f18463a = dVar;
        obj.f18465c = 0.0f;
        obj.f18466d = 0.0f;
        this.f18473g = obj;
        this.f18467a = new WeakReference(activity);
        this.f18468b = t1Var;
        this.f18469c = sentryAndroidOptions;
    }

    public static String c(d dVar) {
        int i6 = c.f18462a[dVar.ordinal()];
        if (i6 == 1) {
            return "click";
        }
        if (i6 == 2) {
            return "scroll";
        }
        if (i6 != 3) {
            return "unknown";
        }
        return "swipe";
    }

    public final void a(b bVar, d dVar, Map map, MotionEvent motionEvent) {
        if (this.f18469c.isEnableUserInteractionBreadcrumbs()) {
            String c9 = c(dVar);
            F f9 = new F();
            f9.c(motionEvent, "android:motionEvent");
            f9.c(bVar.f18997a.get(), "android:view");
            C1198e eVar = new C1198e();
            eVar.f18932e = "user";
            eVar.f18934g = "ui.".concat(c9);
            String str = bVar.f18999c;
            if (str != null) {
                eVar.b(str, "view.id");
            }
            String str2 = bVar.f18998b;
            if (str2 != null) {
                eVar.b(str2, "view.class");
            }
            for (Map.Entry entry : map.entrySet()) {
                eVar.f18933f.put((String) entry.getKey(), entry.getValue());
            }
            eVar.f18936i = S1.INFO;
            this.f18468b.c(eVar, f9);
        }
    }

    public final View b(String str) {
        Activity activity = (Activity) this.f18467a.get();
        SentryAndroidOptions sentryAndroidOptions = this.f18469c;
        if (activity == null) {
            sentryAndroidOptions.getLogger().h(S1.DEBUG, c.k("Activity is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            sentryAndroidOptions.getLogger().h(S1.DEBUG, c.k("Window is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            return decorView;
        }
        sentryAndroidOptions.getLogger().h(S1.DEBUG, c.k("DecorView is null in ", str, ". No breadcrumb captured."), new Object[0]);
        return null;
    }

    public final void d(b bVar, d dVar) {
        boolean z9;
        boolean z10;
        if (dVar != this.f18472f || !bVar.equals(this.f18470d)) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (dVar != d.Click && z9) {
            z10 = false;
        } else {
            z10 = true;
        }
        SentryAndroidOptions sentryAndroidOptions = this.f18469c;
        boolean isTracingEnabled = sentryAndroidOptions.isTracingEnabled();
        C1255t1 t1Var = this.f18468b;
        if (isTracingEnabled && sentryAndroidOptions.isEnableUserInteractionTracing()) {
            Activity activity = (Activity) this.f18467a.get();
            if (activity == null) {
                sentryAndroidOptions.getLogger().h(S1.DEBUG, "Activity is null, no transaction captured.", new Object[0]);
                return;
            }
            String str = bVar.f18999c;
            if (str == null) {
                u0.y((Object) null, "UiElement.tag can't be null");
                str = null;
            }
            C1207g0 g0Var = this.f18471e;
            if (g0Var != null) {
                if (z10 || g0Var.f()) {
                    e(A2.OK);
                } else {
                    sentryAndroidOptions.getLogger().h(S1.DEBUG, c.k("The view with id: ", str, " already has an ongoing transaction assigned. Rescheduling finish"), new Object[0]);
                    if (sentryAndroidOptions.getIdleTimeout() != null) {
                        this.f18471e.i();
                        return;
                    }
                    return;
                }
            }
            String str2 = activity.getClass().getSimpleName() + "." + str;
            String concat = "ui.action.".concat(c(dVar));
            F2 f22 = new F2();
            f22.f18053g = true;
            f22.f18055i = 30000L;
            f22.f18054h = sentryAndroidOptions.getIdleTimeout();
            f22.f907c = true;
            f22.f909e = "auto.ui.gesture_listener." + bVar.f19000d;
            C1207g0 G9 = t1Var.G(new E2(str2, C.COMPONENT, concat, (a) null), f22);
            t1Var.I(new C0093g((Object) this, (Object) G9, 13));
            this.f18471e = G9;
            this.f18470d = bVar;
            this.f18472f = dVar;
        } else if (z10) {
            if (sentryAndroidOptions.isEnableAutoTraceIdGeneration()) {
                t1Var.I(new l(24));
            }
            this.f18470d = bVar;
            this.f18472f = dVar;
        }
    }

    public final void e(A2 a22) {
        C1207g0 g0Var = this.f18471e;
        if (g0Var != null) {
            if (g0Var.m() == null) {
                this.f18471e.l(a22);
            } else {
                this.f18471e.q();
            }
        }
        this.f18468b.I(new C0.a(this, 22));
        this.f18471e = null;
        if (this.f18470d != null) {
            this.f18470d = null;
        }
        this.f18472f = d.Unknown;
    }

    public final boolean onDown(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        e eVar = this.f18473g;
        eVar.f18464b = null;
        eVar.f18463a = d.Unknown;
        eVar.f18465c = 0.0f;
        eVar.f18466d = 0.0f;
        eVar.f18465c = motionEvent.getX();
        eVar.f18466d = motionEvent.getY();
        return false;
    }

    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        this.f18473g.f18463a = d.Swipe;
        return false;
    }

    public final void onLongPress(MotionEvent motionEvent) {
    }

    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        View b9 = b("onScroll");
        if (!(b9 == null || motionEvent == null)) {
            e eVar = this.f18473g;
            if (eVar.f18463a == d.Unknown) {
                float x = motionEvent.getX();
                float y8 = motionEvent.getY();
                io.sentry.internal.gestures.a aVar = io.sentry.internal.gestures.a.SCROLLABLE;
                SentryAndroidOptions sentryAndroidOptions = this.f18469c;
                b a3 = h.a(sentryAndroidOptions, b9, x, y8, aVar);
                if (a3 == null) {
                    sentryAndroidOptions.getLogger().h(S1.DEBUG, "Unable to find scroll target. No breadcrumb captured.", new Object[0]);
                    return false;
                }
                ILogger logger = sentryAndroidOptions.getLogger();
                S1 s12 = S1.DEBUG;
                StringBuilder sb = new StringBuilder("Scroll target found: ");
                String str = a3.f18999c;
                if (str == null) {
                    u0.y((Object) null, "UiElement.tag can't be null");
                    str = null;
                }
                sb.append(str);
                logger.h(s12, sb.toString(), new Object[0]);
                eVar.f18464b = a3;
                eVar.f18463a = d.Scroll;
            }
        }
        return false;
    }

    public final void onShowPress(MotionEvent motionEvent) {
    }

    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View b9 = b("onSingleTapUp");
        if (!(b9 == null || motionEvent == null)) {
            float x = motionEvent.getX();
            float y8 = motionEvent.getY();
            io.sentry.internal.gestures.a aVar = io.sentry.internal.gestures.a.CLICKABLE;
            SentryAndroidOptions sentryAndroidOptions = this.f18469c;
            b a3 = h.a(sentryAndroidOptions, b9, x, y8, aVar);
            if (a3 == null) {
                sentryAndroidOptions.getLogger().h(S1.DEBUG, "Unable to find click target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            d dVar = d.Click;
            a(a3, dVar, Collections.emptyMap(), motionEvent);
            d(a3, dVar);
        }
        return false;
    }
}
