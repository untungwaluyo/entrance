package io.sentry.android.core;

import I2.C0075g;
import android.app.Activity;
import androidx.core.app.FrameMetricsAggregator;

/* renamed from: io.sentry.android.core.b  reason: case insensitive filesystem */
public final /* synthetic */ class C1161b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18403a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0075g f18404b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Activity f18405c;

    public /* synthetic */ C1161b(C0075g gVar, Activity activity, int i6) {
        this.f18403a = i6;
        this.f18404b = gVar;
        this.f18405c = activity;
    }

    public final void run() {
        switch (this.f18403a) {
            case 0:
                ((FrameMetricsAggregator) this.f18404b.f2499a).f7200a.f(this.f18405c);
                return;
            default:
                ((FrameMetricsAggregator) this.f18404b.f2499a).f7200a.m(this.f18405c);
                return;
        }
    }
}
