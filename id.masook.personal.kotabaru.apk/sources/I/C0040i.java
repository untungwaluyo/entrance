package I;

import android.view.FrameMetrics;
import android.view.Window;

/* renamed from: I.i  reason: case insensitive filesystem */
public final class C0040i implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0041j f2097a;

    public C0040i(C0041j jVar) {
        this.f2097a = jVar;
    }

    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i6) {
        C0041j jVar = this.f2097a;
        if ((jVar.f2100m & 1) != 0) {
            C0041j.r(jVar.f2101n[0], frameMetrics.getMetric(8));
        }
        C0041j jVar2 = this.f2097a;
        if ((jVar2.f2100m & 2) != 0) {
            C0041j.r(jVar2.f2101n[1], frameMetrics.getMetric(1));
        }
        C0041j jVar3 = this.f2097a;
        if ((jVar3.f2100m & 4) != 0) {
            C0041j.r(jVar3.f2101n[2], frameMetrics.getMetric(3));
        }
        C0041j jVar4 = this.f2097a;
        if ((jVar4.f2100m & 8) != 0) {
            C0041j.r(jVar4.f2101n[3], frameMetrics.getMetric(4));
        }
        C0041j jVar5 = this.f2097a;
        if ((jVar5.f2100m & 16) != 0) {
            C0041j.r(jVar5.f2101n[4], frameMetrics.getMetric(5));
        }
        C0041j jVar6 = this.f2097a;
        if ((jVar6.f2100m & 64) != 0) {
            C0041j.r(jVar6.f2101n[6], frameMetrics.getMetric(7));
        }
        C0041j jVar7 = this.f2097a;
        if ((jVar7.f2100m & 32) != 0) {
            C0041j.r(jVar7.f2101n[5], frameMetrics.getMetric(6));
        }
        C0041j jVar8 = this.f2097a;
        if ((jVar8.f2100m & 128) != 0) {
            C0041j.r(jVar8.f2101n[7], frameMetrics.getMetric(0));
        }
        C0041j jVar9 = this.f2097a;
        if ((jVar9.f2100m & 256) != 0) {
            C0041j.r(jVar9.f2101n[8], frameMetrics.getMetric(2));
        }
    }
}
