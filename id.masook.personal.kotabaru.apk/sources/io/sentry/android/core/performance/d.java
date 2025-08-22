package io.sentry.android.core.performance;

import android.os.Handler;
import android.os.Looper;
import io.sentry.android.core.C1167h;
import io.sentry.android.core.r;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18575a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f18576b;

    public /* synthetic */ d(f fVar, int i6) {
        this.f18575a = i6;
        this.f18576b = fVar;
    }

    public final void run() {
        switch (this.f18575a) {
            case 0:
                this.f18576b.e();
                return;
            case 1:
                this.f18576b.e();
                return;
            case 2:
                f fVar = this.f18576b;
                fVar.getClass();
                new Handler(Looper.getMainLooper()).post(new d(fVar, 3));
                return;
            default:
                f fVar2 = this.f18576b;
                if (fVar2.f18591m.get() == 0) {
                    fVar2.f18581b = false;
                    r rVar = fVar2.f18587h;
                    if (rVar != null && rVar.isRunning()) {
                        fVar2.f18587h.close();
                        fVar2.f18587h = null;
                    }
                    C1167h hVar = fVar2.f18588i;
                    if (hVar != null && hVar.f18438i) {
                        hVar.f(true);
                        fVar2.f18588i = null;
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
