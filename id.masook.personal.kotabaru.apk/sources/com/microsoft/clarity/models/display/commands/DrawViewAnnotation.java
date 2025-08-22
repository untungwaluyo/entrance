package com.microsoft.clarity.models.display.commands;

import kotlin.jvm.internal.e;

public abstract class DrawViewAnnotation extends DisplayCommand {

    /* renamed from: id  reason: collision with root package name */
    private final int f15202id;
    private final boolean isClipRectSource;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DrawViewAnnotation(int i6, boolean z9, int i9, e eVar) {
        this(i6, (i9 & 2) != 0 ? true : z9);
    }

    public final int getId() {
        return this.f15202id;
    }

    public final boolean isClipRectSource() {
        return this.isClipRectSource;
    }

    public DrawViewAnnotation(int i6, boolean z9) {
        this.f15202id = i6;
        this.isClipRectSource = z9;
    }
}
