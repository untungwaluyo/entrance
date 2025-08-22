package com.microsoft.clarity.i;

import H7.r;
import V7.a;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.ingest.BaseWebViewEvent;
import com.microsoft.clarity.models.ingest.WebViewAnalyticsEvent;
import kotlin.jvm.internal.l;

public final class C extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebViewAnalyticsEvent f14932a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ M f14933b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C(WebViewAnalyticsEvent webViewAnalyticsEvent, M m4) {
        super(0);
        this.f14932a = webViewAnalyticsEvent;
        this.f14933b = m4;
    }

    public final Object invoke() {
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        com.microsoft.clarity.q.l.b("Received web view analytics event " + this.f14932a.getType() + '.');
        M.a(this.f14933b, (BaseWebViewEvent) this.f14932a);
        return r.f2055a;
    }
}
