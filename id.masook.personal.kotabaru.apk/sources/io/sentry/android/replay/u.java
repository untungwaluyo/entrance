package io.sentry.android.replay;

import Q2.e;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewTreeObserver;
import c1.K;
import i.C1096w;
import io.sentry.S1;
import io.sentry.android.replay.util.a;
import io.sentry.m2;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

public final class u implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final v f18770a;

    /* renamed from: b  reason: collision with root package name */
    public final m2 f18771b;

    /* renamed from: c  reason: collision with root package name */
    public final C1096w f18772c;

    /* renamed from: d  reason: collision with root package name */
    public final ScheduledExecutorService f18773d;

    /* renamed from: e  reason: collision with root package name */
    public final ReplayIntegration f18774e;

    /* renamed from: f  reason: collision with root package name */
    public WeakReference f18775f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f18776g = K.q(C1185a.f18657m);

    /* renamed from: h  reason: collision with root package name */
    public final Object f18777h = K.q(C1185a.f18658n);

    /* renamed from: i  reason: collision with root package name */
    public final Bitmap f18778i;
    public final Object j;

    /* renamed from: k  reason: collision with root package name */
    public final Object f18779k;

    /* renamed from: l  reason: collision with root package name */
    public final AtomicBoolean f18780l;

    /* renamed from: m  reason: collision with root package name */
    public final AtomicBoolean f18781m;

    /* renamed from: n  reason: collision with root package name */
    public final AtomicBoolean f18782n;

    public u(v vVar, m2 m2Var, C1096w wVar, ScheduledExecutorService scheduledExecutorService, ReplayIntegration replayIntegration) {
        k.f(wVar, "mainLooperHandler");
        this.f18770a = vVar;
        this.f18771b = m2Var;
        this.f18772c = wVar;
        this.f18773d = scheduledExecutorService;
        this.f18774e = replayIntegration;
        Bitmap createBitmap = Bitmap.createBitmap(vVar.f18789a, vVar.f18790b, Bitmap.Config.ARGB_8888);
        k.e(createBitmap, "createBitmap(config.reco… Bitmap.Config.ARGB_8888)");
        this.f18778i = createBitmap;
        this.j = K.q(new t(this, 1));
        this.f18779k = K.q(new t(this, 0));
        this.f18780l = new AtomicBoolean(false);
        this.f18781m = new AtomicBoolean(true);
        this.f18782n = new AtomicBoolean(false);
        new a();
    }

    public final void a(View view) {
        View view2;
        k.f(view, "root");
        WeakReference weakReference = this.f18775f;
        if (weakReference != null) {
            view2 = (View) weakReference.get();
        } else {
            view2 = null;
        }
        b(view2);
        WeakReference weakReference2 = this.f18775f;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.f18775f = new WeakReference(view);
        e.a(view, this);
        this.f18780l.set(true);
    }

    public final void b(View view) {
        this.f18771b.getReplayController().getClass();
        if (view != null && view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().removeOnDrawListener(this);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public final void onDraw() {
        View view;
        if (this.f18781m.get()) {
            WeakReference weakReference = this.f18775f;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
                this.f18771b.getLogger().h(S1.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            } else {
                this.f18780l.set(true);
            }
        }
    }
}
