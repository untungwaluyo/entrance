package io.sentry.android.core;

import A1.c;
import B8.g;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import c1.D;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.A;
import io.sentry.C1156a;
import io.sentry.F;
import io.sentry.ILogger;
import io.sentry.M1;
import io.sentry.S1;
import io.sentry.android.core.internal.gestures.h;
import io.sentry.android.core.internal.util.f;
import io.sentry.o2;
import io.sentry.protocol.G;
import io.sentry.util.thread.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import k4.u0;

public final class ViewHierarchyEventProcessor implements A {

    /* renamed from: a  reason: collision with root package name */
    public final SentryAndroidOptions f18368a;

    /* renamed from: b  reason: collision with root package name */
    public final f f18369b = new f(3, 2000);

    public ViewHierarchyEventProcessor(SentryAndroidOptions sentryAndroidOptions) {
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18368a = sentryAndroidOptions;
        if (sentryAndroidOptions.isAttachViewHierarchy()) {
            C0540e2.d("ViewHierarchy");
        }
    }

    public static void d(View view, G g5, List list) {
        if (view instanceof ViewGroup) {
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                if (childCount != 0) {
                    ArrayList arrayList = new ArrayList(childCount);
                    for (int i6 = 0; i6 < childCount; i6++) {
                        View childAt = viewGroup.getChildAt(i6);
                        if (childAt != null) {
                            G e9 = e(childAt);
                            arrayList.add(e9);
                            d(childAt, e9, list);
                        }
                    }
                    g5.f19114k = arrayList;
                    return;
                }
                return;
            }
            throw c.f(it);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, io.sentry.protocol.G] */
    public static G e(View view) {
        ? obj = new Object();
        obj.f19106b = g.h(view);
        try {
            obj.f19107c = h.b(view);
        } catch (Throwable unused) {
        }
        obj.f19111g = Double.valueOf((double) view.getX());
        obj.f19112h = Double.valueOf((double) view.getY());
        obj.f19109e = Double.valueOf((double) view.getWidth());
        obj.f19110f = Double.valueOf((double) view.getHeight());
        obj.j = Double.valueOf((double) view.getAlpha());
        int visibility = view.getVisibility();
        if (visibility == 0) {
            obj.f19113i = "visible";
        } else if (visibility == 4) {
            obj.f19113i = "invisible";
        } else if (visibility == 8) {
            obj.f19113i = "gone";
        }
        return obj;
    }

    public final o2 a(o2 o2Var, F f9) {
        return o2Var;
    }

    public final io.sentry.protocol.A b(io.sentry.protocol.A a3, F f9) {
        return a3;
    }

    public final M1 c(M1 m12, F f9) {
        Activity activity;
        if (!m12.d()) {
            return m12;
        }
        SentryAndroidOptions sentryAndroidOptions = this.f18368a;
        if (!sentryAndroidOptions.isAttachViewHierarchy()) {
            sentryAndroidOptions.getLogger().h(S1.DEBUG, "attachViewHierarchy is disabled.", new Object[0]);
            return m12;
        } else if (A1.q(f9)) {
            return m12;
        } else {
            boolean a3 = this.f18369b.a();
            sentryAndroidOptions.getBeforeViewHierarchyCaptureCallback();
            if (a3) {
                return m12;
            }
            WeakReference weakReference = (WeakReference) D.f18265b.f18266a;
            io.sentry.protocol.F f10 = null;
            if (weakReference != null) {
                activity = (Activity) weakReference.get();
            } else {
                activity = null;
            }
            List<Object> viewHierarchyExporters = sentryAndroidOptions.getViewHierarchyExporters();
            a threadChecker = sentryAndroidOptions.getThreadChecker();
            ILogger logger = sentryAndroidOptions.getLogger();
            if (activity == null) {
                logger.h(S1.INFO, "Missing activity for view hierarchy snapshot.", new Object[0]);
            } else {
                Window window = activity.getWindow();
                if (window == null) {
                    logger.h(S1.INFO, "Missing window for view hierarchy snapshot.", new Object[0]);
                } else {
                    View peekDecorView = window.peekDecorView();
                    if (peekDecorView == null) {
                        logger.h(S1.INFO, "Missing decor view for view hierarchy snapshot.", new Object[0]);
                    } else {
                        try {
                            if (threadChecker.c()) {
                                ArrayList arrayList = new ArrayList(1);
                                io.sentry.protocol.F f11 = new io.sentry.protocol.F("android_view_system", arrayList);
                                G e9 = e(peekDecorView);
                                arrayList.add(e9);
                                d(peekDecorView, e9, viewHierarchyExporters);
                                f10 = f11;
                            } else {
                                CountDownLatch countDownLatch = new CountDownLatch(1);
                                AtomicReference atomicReference = new AtomicReference((Object) null);
                                activity.runOnUiThread(new D(atomicReference, peekDecorView, viewHierarchyExporters, countDownLatch, logger, 1));
                                if (countDownLatch.await(1000, TimeUnit.MILLISECONDS)) {
                                    f10 = (io.sentry.protocol.F) atomicReference.get();
                                }
                            }
                        } catch (Throwable th) {
                            logger.q(S1.ERROR, "Failed to process view hierarchy.", th);
                        }
                    }
                }
            }
            if (f10 != null) {
                f9.f18049e = new C1156a(f10);
            }
            return m12;
        }
    }
}
