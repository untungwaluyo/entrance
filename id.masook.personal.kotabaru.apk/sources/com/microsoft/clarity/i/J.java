package com.microsoft.clarity.i;

import H7.g;
import H7.r;
import I7.w;
import V7.a;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.ingest.analytics.VariableEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.l;

public final class J extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f14946a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f14947b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public J(M m4, String str) {
        super(0);
        this.f14946a = m4;
        this.f14947b = str;
    }

    public final Object invoke() {
        ScreenMetadata screenMetadata;
        M m4 = this.f14946a;
        if (m4.f14964m == null && (screenMetadata = m4.f14972u) != null) {
            m4.b((AnalyticsEvent) new VariableEvent(m4.f14968q, screenMetadata, w.I(new g("userId", this.f14947b))));
        }
        this.f14946a.f14964m = this.f14947b;
        return r.f2055a;
    }
}
