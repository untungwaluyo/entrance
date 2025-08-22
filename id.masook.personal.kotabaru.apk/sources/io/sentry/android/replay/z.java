package io.sentry.android.replay;

import H7.j;
import I7.n;
import O3.b;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.support.v4.media.session.i;
import android.view.View;
import i.C1096w;
import io.sentry.C1245q;
import io.sentry.m2;
import io.sentry.util.a;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;

public final class z implements e, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final m2 f18826a;

    /* renamed from: b  reason: collision with root package name */
    public final ReplayIntegration f18827b;

    /* renamed from: c  reason: collision with root package name */
    public final ReplayIntegration f18828c;

    /* renamed from: d  reason: collision with root package name */
    public final C1096w f18829d;

    /* renamed from: e  reason: collision with root package name */
    public final ScheduledExecutorService f18830e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f18831f = new AtomicBoolean(false);

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f18832g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    public final Point f18833h = new Point();

    /* renamed from: i  reason: collision with root package name */
    public final a f18834i = new ReentrantLock();
    public u j;

    /* renamed from: k  reason: collision with root package name */
    public ScheduledFuture f18835k;

    /* renamed from: l  reason: collision with root package name */
    public final j f18836l = new j(C1185a.f18662r);

    /* JADX WARNING: type inference failed for: r2v4, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public z(m2 m2Var, ReplayIntegration replayIntegration, ReplayIntegration replayIntegration2, C1096w wVar, ScheduledExecutorService scheduledExecutorService) {
        k.f(wVar, "mainLooperHandler");
        this.f18826a = m2Var;
        this.f18827b = replayIntegration;
        this.f18828c = replayIntegration2;
        this.f18829d = wVar;
        this.f18830e = scheduledExecutorService;
    }

    public final void a(View view, boolean z9) {
        View view2;
        k.f(view, "root");
        C1245q a3 = this.f18834i.a();
        ArrayList arrayList = this.f18832g;
        if (z9) {
            try {
                arrayList.add(new WeakReference(view));
                u uVar = this.j;
                if (uVar != null) {
                    uVar.a(view);
                }
                b(view);
            } catch (Throwable th) {
                i.i(a3, th);
                throw th;
            }
        } else {
            u uVar2 = this.j;
            if (uVar2 != null) {
                uVar2.b(view);
            }
            n.i0(arrayList, new y(view, 0));
            WeakReference weakReference = (WeakReference) n.d0(arrayList);
            if (weakReference != null) {
                view2 = (View) weakReference.get();
            } else {
                view2 = null;
            }
            if (view2 != null && !view.equals(view2)) {
                u uVar3 = this.j;
                if (uVar3 != null) {
                    uVar3.a(view2);
                }
                b(view2);
            }
        }
        i.i(a3, (Throwable) null);
    }

    public final void b(View view) {
        k.f(view, "root");
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            x xVar = new x(this, view);
            if (view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
                try {
                    view.getViewTreeObserver().addOnPreDrawListener(xVar);
                } catch (IllegalStateException unused) {
                }
            }
        } else {
            int width = view.getWidth();
            Point point = this.f18833h;
            if (width != point.x && view.getHeight() != point.y) {
                point.set(view.getWidth(), view.getHeight());
                this.f18828c.w(view.getWidth(), view.getHeight());
            }
        }
    }

    public final void close() {
        reset();
        e();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f18836l.getValue();
        k.e(scheduledExecutorService, "capturer");
        b.n(scheduledExecutorService, this.f18826a);
    }

    public final void e() {
        View view;
        u uVar = this.j;
        if (uVar != null) {
            WeakReference weakReference = uVar.f18775f;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            uVar.b(view);
            WeakReference weakReference2 = uVar.f18775f;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            Bitmap bitmap = uVar.f18778i;
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            uVar.f18781m.set(false);
        }
        this.j = null;
        ScheduledFuture scheduledFuture = this.f18835k;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f18835k = null;
        this.f18831f.set(false);
    }

    public final void reset() {
        this.f18833h.set(0, 0);
        C1245q a3 = this.f18834i.a();
        ArrayList arrayList = this.f18832g;
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                u uVar = this.j;
                if (uVar != null) {
                    uVar.b((View) weakReference.get());
                }
            }
            arrayList.clear();
            i.i(a3, (Throwable) null);
        } catch (Throwable th) {
            i.i(a3, th);
            throw th;
        }
    }
}
