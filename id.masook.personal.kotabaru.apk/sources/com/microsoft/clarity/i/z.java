package com.microsoft.clarity.i;

import H7.r;
import V7.a;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class z extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsEvent f15048a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ M f15049b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(AnalyticsEvent analyticsEvent, M m4) {
        super(0);
        this.f15048a = analyticsEvent;
        this.f15049b = m4;
    }

    public final Object invoke() {
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        com.microsoft.clarity.q.l.b("New analytics event " + this.f15048a.getType() + " received for screen " + this.f15048a.getScreenMetadata().getName() + '#' + this.f15048a.getScreenMetadata().getActivityHashCode() + '.');
        if (this.f15049b.f14966o != null) {
            long timestamp = this.f15048a.getTimestamp();
            M m4 = this.f15049b;
            if (timestamp >= m4.f14968q && k.a(m4.f14972u, this.f15048a.getScreenMetadata())) {
                if (this.f15049b.e()) {
                    com.microsoft.clarity.q.l.b("Dropping Analytics Event because current page payload count limit has been exceeded");
                } else {
                    this.f15049b.b(this.f15048a);
                }
                return r.f2055a;
            }
        }
        com.microsoft.clarity.q.l.b("Skipping residual analytics event from another page.");
        return r.f2055a;
    }
}
