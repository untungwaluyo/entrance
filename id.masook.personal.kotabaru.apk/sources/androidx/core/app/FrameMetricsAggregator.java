package androidx.core.app;

import I.C0041j;
import android.os.Build;
import d4.C0846b;

public class FrameMetricsAggregator {

    /* renamed from: a  reason: collision with root package name */
    public final C0846b f7200a;

    public FrameMetricsAggregator() {
        this(1);
    }

    public FrameMetricsAggregator(int i6) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f7200a = new C0041j(i6);
        } else {
            this.f7200a = new C0846b(4);
        }
    }
}
