package com.microsoft.clarity.models.viewhierarchy;

import android.webkit.WebView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class WebViewData {
    private boolean foundInDisplayList;
    private final int hashCode;
    private final boolean masked;
    private final long renderNodeId;
    private final WeakReference<WebView> webView;

    public WebViewData(WeakReference<WebView> weakReference, int i6, long j, boolean z9, boolean z10) {
        k.f(weakReference, "webView");
        this.webView = weakReference;
        this.hashCode = i6;
        this.renderNodeId = j;
        this.masked = z9;
        this.foundInDisplayList = z10;
    }

    public final boolean getFoundInDisplayList() {
        return this.foundInDisplayList;
    }

    public final int getHashCode() {
        return this.hashCode;
    }

    public final boolean getMasked() {
        return this.masked;
    }

    public final long getRenderNodeId() {
        return this.renderNodeId;
    }

    public final WeakReference<WebView> getWebView() {
        return this.webView;
    }

    public final void setFoundInDisplayList(boolean z9) {
        this.foundInDisplayList = z9;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WebViewData(WeakReference weakReference, int i6, long j, boolean z9, boolean z10, int i9, e eVar) {
        this(weakReference, i6, j, z9, (i9 & 16) != 0 ? false : z10);
    }
}
