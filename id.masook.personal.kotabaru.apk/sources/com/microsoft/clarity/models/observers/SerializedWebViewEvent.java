package com.microsoft.clarity.models.observers;

import H7.d;
import H7.j;
import com.microsoft.clarity.models.ingest.EventType;
import d8.l;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.json.JSONArray;

public final class SerializedWebViewEvent extends ObservedWebViewEvent {
    public static final Companion Companion = new Companion((e) null);
    private final String data;
    private final d json$delegate;
    private final ScreenMetadata screenMetadata;
    private final int webViewHashCode;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final SerializedWebViewEvent create(String str, ScreenMetadata screenMetadata, int i6) {
            k.f(str, "data");
            k.f(screenMetadata, "screenMetadata");
            return new SerializedWebViewEvent(str, Long.parseLong(l.Z(str, C1393f.x(l.K(str, '[', 0, 6) + 1, l.K(str, ',', 0, 6)))), screenMetadata, i6, (e) null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ SerializedWebViewEvent(String str, long j, ScreenMetadata screenMetadata2, int i6, e eVar) {
        this(str, j, screenMetadata2, i6);
    }

    private final JSONArray getJson() {
        return (JSONArray) this.json$delegate.getValue();
    }

    public String getData() {
        return this.data;
    }

    public String getPageUrl() {
        if (!isAnalyticsEvent()) {
            String string = getJson().getString(5);
            k.e(string, "json.getString(5)");
            return string;
        }
        throw new IllegalAccessException("Page Url is not available for analytics events!");
    }

    public ScreenMetadata getScreenMetadata() {
        return this.screenMetadata;
    }

    public int getType() {
        return getJson().getInt(1);
    }

    public int getWebViewHashCode() {
        return this.webViewHashCode;
    }

    public final boolean isAnalyticsEvent() {
        if (getType() == EventType.WebViewDiscover.getCustomOrdinal() || getType() == EventType.WebViewMutation.getCustomOrdinal() || getType() == EventType.StyleSheetAdoption.getCustomOrdinal() || getType() == EventType.StyleSheetUpdate.getCustomOrdinal()) {
            return false;
        }
        return true;
    }

    private SerializedWebViewEvent(String str, long j, ScreenMetadata screenMetadata2, int i6) {
        super(j);
        this.data = str;
        this.screenMetadata = screenMetadata2;
        this.webViewHashCode = i6;
        this.json$delegate = new j(new SerializedWebViewEvent$json$2(this));
    }
}
