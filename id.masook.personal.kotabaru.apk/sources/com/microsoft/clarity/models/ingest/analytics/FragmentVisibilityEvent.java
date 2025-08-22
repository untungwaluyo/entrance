package com.microsoft.clarity.models.ingest.analytics;

import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import d8.s;
import kotlin.jvm.internal.k;

public final class FragmentVisibilityEvent extends VisibilityEvent {
    private final String fragmentName;
    private final EventType type = EventType.FragmentVisibility;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentVisibilityEvent(long j, ScreenMetadata screenMetadata, String str, String str2) {
        super(j, screenMetadata, str);
        k.f(screenMetadata, "screenMetadata");
        k.f(str, "state");
        k.f(str2, "fragmentName");
        this.fragmentName = str2;
    }

    public EventType getType() {
        return this.type;
    }

    public String serialize(long j) {
        String str = this.fragmentName;
        k.f(str, "string");
        String y8 = s.y(s.y(s.y(s.y(str, "\\", "\\\\"), "\"", "\\\""), "\r\n", " "), "\n", " ");
        return "[" + relativeTimestamp(j) + ',' + getType().getCustomOrdinal() + ",\"" + y8 + "\",\"" + getState() + "\"]";
    }
}
