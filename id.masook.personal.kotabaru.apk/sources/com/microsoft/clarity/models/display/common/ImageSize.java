package com.microsoft.clarity.models.display.common;

import kotlin.jvm.internal.e;

public final class ImageSize {
    private final int height;
    private final int width;

    public /* synthetic */ ImageSize(int i6, int i9, e eVar) {
        this(i6, i9);
    }

    /* renamed from: getHeight-pVg5ArA  reason: not valid java name */
    public final int m5getHeightpVg5ArA() {
        return this.height;
    }

    /* renamed from: getWidth-pVg5ArA  reason: not valid java name */
    public final int m6getWidthpVg5ArA() {
        return this.width;
    }

    private ImageSize(int i6, int i9) {
        this.width = i6;
        this.height = i9;
    }
}
