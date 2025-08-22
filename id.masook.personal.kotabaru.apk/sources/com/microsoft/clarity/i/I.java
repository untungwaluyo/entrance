package com.microsoft.clarity.i;

import H7.g;
import H7.r;
import I7.w;
import V7.a;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.ingest.analytics.VariableEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.l;

public final class I extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f14943a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f14944b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f14945c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I(M m4, String str, String str2) {
        super(0);
        this.f14943a = m4;
        this.f14944b = str;
        this.f14945c = str2;
    }

    public final Object invoke() {
        M m4 = this.f14943a;
        ScreenMetadata screenMetadata = m4.f14972u;
        if (screenMetadata != null) {
            m4.b((AnalyticsEvent) new VariableEvent(m4.f14968q, screenMetadata, w.I(new g(this.f14944b, this.f14945c))));
        }
        this.f14943a.f14950B.put(this.f14944b, this.f14945c);
        return r.f2055a;
    }
}
