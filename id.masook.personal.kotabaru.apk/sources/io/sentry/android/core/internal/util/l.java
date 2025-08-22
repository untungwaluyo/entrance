package io.sentry.android.core.internal.util;

import android.os.Build;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.Window;
import io.sentry.android.core.D;
import java.lang.reflect.Field;

public final /* synthetic */ class l implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18531a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ D f18532b;

    public /* synthetic */ l(o oVar, D d9) {
        this.f18531a = oVar;
        this.f18532b = d9;
    }

    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i6) {
        float f9;
        long j;
        boolean z9;
        Field field;
        o oVar = this.f18531a;
        D d9 = this.f18532b;
        oVar.getClass();
        long nanoTime = System.nanoTime();
        d9.getClass();
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 30) {
            f9 = window.getContext().getDisplay().getRefreshRate();
        } else {
            f9 = window.getWindowManager().getDefaultDisplay().getRefreshRate();
        }
        float f10 = (float) o.f18534n;
        long s3 = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        long max = Math.max(0, s3 - ((long) (f10 / f9)));
        oVar.f18537a.getClass();
        if (i9 >= 26) {
            j = frameMetrics.getMetric(10);
        } else {
            Choreographer choreographer = oVar.j;
            if (!(choreographer == null || (field = oVar.f18546k) == null)) {
                try {
                    Long l5 = (Long) field.get(choreographer);
                    if (l5 != null) {
                        j = l5.longValue();
                    }
                } catch (IllegalAccessException unused) {
                }
            }
            j = -1;
        }
        if (j < 0) {
            j = nanoTime - s3;
        }
        long max2 = Math.max(j, oVar.f18548m);
        if (max2 != oVar.f18547l) {
            oVar.f18547l = max2;
            oVar.f18548m = max2 + s3;
            boolean z10 = true;
            if (s3 > ((long) (f10 / (f9 - 1.0f)))) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (!z9 || s3 <= o.f18535o) {
                z10 = false;
            }
            for (n c9 : oVar.f18542f.values()) {
                c9.c(max2, oVar.f18548m, s3, max, z9, z10, f9);
            }
        }
    }
}
