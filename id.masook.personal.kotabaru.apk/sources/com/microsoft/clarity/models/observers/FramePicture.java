package com.microsoft.clarity.models.observers;

import V7.l;
import android.graphics.Picture;
import android.view.Window;
import com.microsoft.clarity.models.viewhierarchy.ViewHierarchy;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.k;

public final class FramePicture extends ObservedEvent {
    private final float density;
    private final l forceStartNewSessionCallback;
    private final boolean isForceStartNewSessionFirstFrame;
    private final boolean isKeyFrame;
    private final boolean isNewPageFirstFrame;
    private final int keyboardHeight;
    private final Picture picture;
    private int screenHeight;
    private final ScreenMetadata screenMetadata;
    private int screenWidth;
    private final int systemBackgroundColor;
    private final ViewHierarchy viewHierarchy;
    private final List<WeakReference<Window>> windows;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FramePicture(Picture picture2, ViewHierarchy viewHierarchy2, boolean z9, boolean z10, l lVar, boolean z11, long j, ScreenMetadata screenMetadata2, int i6, int i9, int i10, int i11, float f9, List<? extends WeakReference<Window>> list) {
        super(j);
        ScreenMetadata screenMetadata3 = screenMetadata2;
        List<? extends WeakReference<Window>> list2 = list;
        k.f(picture2, "picture");
        k.f(viewHierarchy2, "viewHierarchy");
        k.f(screenMetadata3, "screenMetadata");
        k.f(list2, "windows");
        long j5 = j;
        this.picture = picture2;
        this.viewHierarchy = viewHierarchy2;
        this.isKeyFrame = z9;
        this.isForceStartNewSessionFirstFrame = z10;
        this.forceStartNewSessionCallback = lVar;
        this.isNewPageFirstFrame = z11;
        this.screenMetadata = screenMetadata3;
        this.screenWidth = i6;
        this.screenHeight = i9;
        this.keyboardHeight = i10;
        this.systemBackgroundColor = i11;
        this.density = f9;
        this.windows = list2;
    }

    public final float getDensity() {
        return this.density;
    }

    public final l getForceStartNewSessionCallback() {
        return this.forceStartNewSessionCallback;
    }

    public final int getKeyboardHeight() {
        return this.keyboardHeight;
    }

    public final Picture getPicture() {
        return this.picture;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final ScreenMetadata getScreenMetadata() {
        return this.screenMetadata;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final int getSystemBackgroundColor() {
        return this.systemBackgroundColor;
    }

    public final ViewHierarchy getViewHierarchy() {
        return this.viewHierarchy;
    }

    public final List<WeakReference<Window>> getWindows() {
        return this.windows;
    }

    public final boolean isForceStartNewSessionFirstFrame() {
        return this.isForceStartNewSessionFirstFrame;
    }

    public final boolean isKeyFrame() {
        return this.isKeyFrame;
    }

    public final boolean isNewPageFirstFrame() {
        return this.isNewPageFirstFrame;
    }

    public final void setScreenHeight(int i6) {
        this.screenHeight = i6;
    }

    public final void setScreenWidth(int i6) {
        this.screenWidth = i6;
    }
}
