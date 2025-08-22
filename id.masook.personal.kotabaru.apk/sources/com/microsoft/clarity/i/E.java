package com.microsoft.clarity.i;

import H7.r;
import V7.a;
import com.microsoft.clarity.g.M;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.ingest.analytics.AppInstallReferrerEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.l;

public final class E extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f14936a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ M f14937b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public E(M m4, M m9) {
        super(0);
        this.f14936a = m4;
        this.f14937b = m9;
    }

    public final Object invoke() {
        M m4 = this.f14936a;
        long currentTimeMillis = System.currentTimeMillis();
        ScreenMetadata screenMetadata = this.f14936a.f14972u;
        if (screenMetadata == null) {
            screenMetadata = new ScreenMetadata("", "", 0);
        }
        m4.b((AnalyticsEvent) new AppInstallReferrerEvent(currentTimeMillis, screenMetadata, this.f14937b));
        return r.f2055a;
    }
}
