package com.microsoft.clarity.i;

import H7.r;
import V7.a;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.ingest.BaseWebViewEvent;
import com.microsoft.clarity.models.ingest.WebViewMutationEvent;
import kotlin.jvm.internal.l;

public final class D extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebViewMutationEvent f14934a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ M f14935b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public D(WebViewMutationEvent webViewMutationEvent, M m4) {
        super(0);
        this.f14934a = webViewMutationEvent;
        this.f14935b = m4;
    }

    public final Object invoke() {
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        com.microsoft.clarity.q.l.b("Received web view mutation event " + this.f14934a.getType() + '.');
        M.a(this.f14935b, (BaseWebViewEvent) this.f14934a);
        return r.f2055a;
    }
}
