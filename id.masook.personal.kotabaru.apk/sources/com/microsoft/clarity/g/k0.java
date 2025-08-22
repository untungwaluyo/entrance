package com.microsoft.clarity.g;

import V7.a;
import com.microsoft.clarity.models.ingest.WebViewMutationEvent;
import java.net.URL;
import kotlin.jvm.internal.l;

public final class k0 extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebViewMutationEvent f14866a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k0(WebViewMutationEvent webViewMutationEvent) {
        super(0);
        this.f14866a = webViewMutationEvent;
    }

    public final Object invoke() {
        return new URL(this.f14866a.getPageUrl());
    }
}
