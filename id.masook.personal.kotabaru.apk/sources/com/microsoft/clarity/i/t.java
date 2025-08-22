package com.microsoft.clarity.i;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.microsoft.clarity.SessionStartedCallback;
import com.microsoft.clarity.g.C0740q;
import com.microsoft.clarity.g.C0741s;
import com.microsoft.clarity.g.b0;
import com.microsoft.clarity.g.r;
import com.microsoft.clarity.k.C0767f;
import com.microsoft.clarity.k.n;
import com.microsoft.clarity.l.b;
import com.microsoft.clarity.models.telemetry.ErrorType;
import com.microsoft.clarity.q.l;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;

public final class t implements b {

    /* renamed from: a  reason: collision with root package name */
    public final r f15042a;

    /* renamed from: b  reason: collision with root package name */
    public final M f15043b;

    /* renamed from: c  reason: collision with root package name */
    public final b0 f15044c;

    public t(Context context, r rVar, M m4, b0 b0Var, C0767f fVar) {
        k.f(context, "context");
        k.f(rVar, "captureManager");
        k.f(m4, "sessionManager");
        k.f(b0Var, "telemetryTracker");
        k.f(fVar, "lifecycleObserver");
        this.f15042a = rVar;
        this.f15043b = m4;
        this.f15044c = b0Var;
        l.d("Register callback.");
        ((n) fVar).f15115b.add(this);
        s sVar = new s(this);
        l.b("Register a callback.");
        rVar.f15028m.add(sVar);
    }

    public final void a(Exception exc, ErrorType errorType) {
        k.f(exc, "exception");
        k.f(errorType, "errorType");
    }

    public final void b(View view) {
        k.f(view, "view");
        r rVar = this.f15042a;
        C0741s sVar = rVar.f15029n;
        sVar.getClass();
        I7.n.h0(sVar.f14895g, new r(view));
        sVar.f14896h.add(new WeakReference(view));
        rVar.a(true);
    }

    public final void onActivityDestroyed(Activity activity) {
        k.f(activity, "activity");
    }

    public final void onActivityPaused(Activity activity) {
        k.f(activity, "activity");
        this.f15044c.a();
    }

    public final void onActivityResumed(Activity activity) {
        k.f(activity, "activity");
    }

    public final void a(View view) {
        k.f(view, "view");
        r rVar = this.f15042a;
        C0741s sVar = rVar.f15029n;
        sVar.getClass();
        I7.n.h0(sVar.f14896h, new C0740q(view));
        sVar.f14895g.add(new WeakReference(view));
        rVar.a(true);
    }

    public final void a(SessionStartedCallback sessionStartedCallback) {
        String a3;
        k.f(sessionStartedCallback, "callback");
        M m4 = this.f15043b;
        synchronized (m4.f14963l) {
            try {
                if (m4.f14962k == null && (a3 = u.a(m4)) != null) {
                    sessionStartedCallback.invoke(a3);
                    m4.f14963l = a3;
                }
                m4.f14962k = sessionStartedCallback;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
