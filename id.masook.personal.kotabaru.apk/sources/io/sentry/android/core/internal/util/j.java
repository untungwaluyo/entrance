package io.sentry.android.core.internal.util;

import B5.d;
import Q2.e;
import V3.b;
import android.view.PixelCopy;
import android.view.View;
import io.sentry.S1;
import io.sentry.android.replay.u;
import io.sentry.android.replay.viewhierarchy.f;
import io.sentry.m2;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

public final /* synthetic */ class j implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18528a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f18529b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f18530c;

    public /* synthetic */ j(Object obj, Object obj2, int i6) {
        this.f18528a = i6;
        this.f18529b = obj;
        this.f18530c = obj2;
    }

    public final void onPixelCopyFinished(int i6) {
        boolean z9 = true;
        switch (this.f18528a) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f18529b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f18530c;
                if (i6 != 0) {
                    z9 = false;
                }
                atomicBoolean.set(z9);
                countDownLatch.countDown();
                return;
            default:
                u uVar = (u) this.f18529b;
                View view = (View) this.f18530c;
                k.f(uVar, "this$0");
                AtomicBoolean atomicBoolean2 = uVar.f18782n;
                m2 m2Var = uVar.f18771b;
                if (i6 != 0) {
                    m2Var.getLogger().h(S1.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i6));
                    atomicBoolean2.set(false);
                    return;
                } else if (uVar.f18780l.get()) {
                    m2Var.getLogger().h(S1.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
                    atomicBoolean2.set(false);
                    return;
                } else {
                    f l5 = b.l(view, (f) null, m2Var);
                    e.C(view, l5, m2Var);
                    O3.b.s(uVar.f18773d, m2Var, "screenshot_recorder.mask", new d(uVar, l5, view));
                    return;
                }
        }
    }
}
