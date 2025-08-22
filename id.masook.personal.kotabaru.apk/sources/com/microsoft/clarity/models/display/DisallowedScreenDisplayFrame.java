package com.microsoft.clarity.models.display;

import com.microsoft.clarity.models.observers.ObservedEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.k;

public final class DisallowedScreenDisplayFrame extends ObservedEvent implements IDisplayFrame {
    private final ScreenMetadata screenMetadata;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DisallowedScreenDisplayFrame(long j, ScreenMetadata screenMetadata2) {
        super(j);
        k.f(screenMetadata2, "screenMetadata");
        this.screenMetadata = screenMetadata2;
    }

    public ScreenMetadata getScreenMetadata() {
        return this.screenMetadata;
    }
}
