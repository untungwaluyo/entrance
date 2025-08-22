package com.microsoft.clarity.models.observers;

import android.webkit.WebView;
import com.microsoft.clarity.models.ingest.EventType;
import kotlin.jvm.internal.k;

public final class WebViewStatusEvent extends ObservedWebViewEvent {
    private final String data;
    private final ScreenMetadata screenMetadata;
    private final EventType type;
    private final String url;
    private final int webViewHashCode;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebViewStatusEvent(WebView webView, long j, ScreenMetadata screenMetadata2, String str, WebViewStatus webViewStatus) {
        super(j);
        k.f(webView, "webView");
        k.f(screenMetadata2, "screenMetadata");
        k.f(str, "url");
        k.f(webViewStatus, "status");
        this.screenMetadata = screenMetadata2;
        this.url = str;
        EventType eventType = EventType.WebViewStatus;
        this.type = eventType;
        this.data = "[" + j + ',' + eventType.getCustomOrdinal() + ',' + webView.getId() + ',' + webView.getUniqueDrawingId() + ",\"page-url\",\"" + str + "\"," + webViewStatus.ordinal() + ']';
        this.webViewHashCode = webView.hashCode();
    }

    public String getData() {
        return this.data;
    }

    public String getPageUrl() {
        return this.url;
    }

    public ScreenMetadata getScreenMetadata() {
        return this.screenMetadata;
    }

    /* renamed from: getType  reason: collision with other method in class */
    public final EventType m11getType() {
        return this.type;
    }

    public int getWebViewHashCode() {
        return this.webViewHashCode;
    }

    public int getType() {
        return this.type.getCustomOrdinal();
    }
}
