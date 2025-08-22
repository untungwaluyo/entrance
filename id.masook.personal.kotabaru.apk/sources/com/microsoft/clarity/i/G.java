package com.microsoft.clarity.i;

import H7.r;
import V7.a;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.ingest.analytics.CustomEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class G extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f14939a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f14940b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public G(M m4, String str) {
        super(0);
        this.f14939a = m4;
        this.f14940b = str;
    }

    public final Object invoke() {
        M m4 = this.f14939a;
        if (m4.f14972u == null) {
            m4.f14951C.add(this.f14940b);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            ScreenMetadata screenMetadata = this.f14939a.f14972u;
            k.c(screenMetadata);
            m4.a((AnalyticsEvent) new CustomEvent(currentTimeMillis, screenMetadata, this.f14940b));
        }
        return r.f2055a;
    }
}
