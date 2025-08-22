package com.microsoft.clarity.models.ingest;

import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.k;

public final class WebViewAnalyticsEvent extends BaseWebViewEvent {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebViewAnalyticsEvent(long j, String str, int i6, ScreenMetadata screenMetadata, int i9) {
        super(j, str, i6, screenMetadata, i9);
        k.f(str, "event");
        k.f(screenMetadata, "screenMetadata");
    }

    public WebViewAnalyticsEvent copyWithNewTimestamp(long j) {
        if (j == getTimestamp()) {
            return this;
        }
        return new WebViewAnalyticsEvent(j, copyDataWithNewTimestamp(j), getWebViewHashCode(), getScreenMetadata(), getType().getCustomOrdinal());
    }
}
