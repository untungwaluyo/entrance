package com.microsoft.clarity.models.ingest;

import com.microsoft.clarity.models.observers.ScreenMetadata;
import d8.l;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class WebViewMutationEvent extends BaseWebViewEvent {
    private final String pageUrl;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebViewMutationEvent(long j, String str, int i6, ScreenMetadata screenMetadata, int i9, String str2) {
        super(j, str, i6, screenMetadata, i9);
        k.f(str, "event");
        k.f(screenMetadata, "screenMetadata");
        k.f(str2, "pageUrl");
        this.pageUrl = str2;
    }

    public final WebViewMutationEvent copyWithNewData(long j, String str) {
        k.f(str, "data");
        if (j == getTimestamp() && str.equals(getData())) {
            return this;
        }
        if (Long.parseLong(l.Z(str, C1393f.x(l.K(str, '[', 0, 6) + 1, l.K(str, ',', 0, 6)))) == j) {
            return new WebViewMutationEvent(j, str, getWebViewHashCode(), getScreenMetadata(), getType().getCustomOrdinal(), this.pageUrl);
        }
        throw new IllegalArgumentException("timestamp value must match the one encoded in the data value");
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public WebViewMutationEvent copyWithNewTimestamp(long j) {
        if (j == getTimestamp()) {
            return this;
        }
        return new WebViewMutationEvent(j, copyDataWithNewTimestamp(j), getWebViewHashCode(), getScreenMetadata(), getType().getCustomOrdinal(), this.pageUrl);
    }
}
