package com.microsoft.clarity.models.ingest;

import com.microsoft.clarity.models.observers.ScreenMetadata;
import d8.l;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import l1.C1393f;

public abstract class BaseWebViewEvent extends SessionEvent {
    private final String data;
    private final ScreenMetadata screenMetadata;
    private final EventType type;
    private final int webViewHashCode;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseWebViewEvent(long j, String str, int i6, ScreenMetadata screenMetadata2, int i9) {
        super(j);
        k.f(str, "data");
        k.f(screenMetadata2, "screenMetadata");
        this.data = str;
        this.webViewHashCode = i6;
        this.screenMetadata = screenMetadata2;
        for (EventType eventType : EventType.values()) {
            if (eventType.getCustomOrdinal() == i9) {
                this.type = eventType;
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final String copyDataWithNewTimestamp(long j) {
        String str = this.data;
        k.f(str, "event");
        return l.U(str, C1393f.x(l.K(str, '[', 0, 6) + 1, l.K(str, ',', 0, 6)), String.valueOf(j)).toString();
    }

    public abstract BaseWebViewEvent copyWithNewTimestamp(long j);

    public final String getData() {
        return this.data;
    }

    public final ScreenMetadata getScreenMetadata() {
        return this.screenMetadata;
    }

    public EventType getType() {
        return this.type;
    }

    public final int getWebViewHashCode() {
        return this.webViewHashCode;
    }

    public String serialize(long j) {
        return copyDataWithNewTimestamp(getTimestamp() - j);
    }
}
