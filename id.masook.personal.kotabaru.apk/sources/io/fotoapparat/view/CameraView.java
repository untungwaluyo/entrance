package io.fotoapparat.view;

import B7.b;
import F7.a;
import F7.c;
import F7.d;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.widget.FrameLayout;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.k;
import n7.C1467a;
import s7.C1731i;
import s7.j;

public final class CameraView extends FrameLayout implements a {

    /* renamed from: a  reason: collision with root package name */
    public final CountDownLatch f17955a = new CountDownLatch(1);

    /* renamed from: b  reason: collision with root package name */
    public C1731i f17956b;

    /* renamed from: c  reason: collision with root package name */
    public j f17957c;

    /* renamed from: d  reason: collision with root package name */
    public SurfaceTexture f17958d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        k.g(context, "context");
        TextureView textureView = new TextureView(context);
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture == null) {
            textureView.setSurfaceTextureListener(new d(new b(this, 3)));
            surfaceTexture = null;
        }
        this.f17958d = surfaceTexture;
        addView(textureView);
    }

    private final F7.b getPreviewAfterLatch() {
        this.f17955a.await();
        SurfaceTexture surfaceTexture = this.f17958d;
        if (surfaceTexture != null) {
            return new F7.b(surfaceTexture);
        }
        throw new C1467a((RuntimeException) null, "No preview surface became available before CameraView got detached from window. Camera didn't start. You may ignore this exception.");
    }

    public c getPreview() {
        SurfaceTexture surfaceTexture = this.f17958d;
        if (surfaceTexture != null) {
            return new F7.b(surfaceTexture);
        }
        return getPreviewAfterLatch();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f17955a.countDown();
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        C1731i iVar;
        j jVar;
        if (isInEditMode() || (iVar = this.f17956b) == null || (jVar = this.f17957c) == null) {
            super.onLayout(z9, i6, i9, i10, i11);
            return;
        }
        int ordinal = jVar.ordinal();
        int i12 = iVar.f23251b;
        int i13 = iVar.f23250a;
        if (ordinal == 0) {
            float f9 = (float) i13;
            float f10 = (float) i12;
            float max = Math.max(((float) getMeasuredWidth()) / f9, ((float) getMeasuredHeight()) / f10);
            int i14 = (int) (f9 * max);
            int i15 = (int) (f10 * max);
            int max2 = Math.max(0, i14 - getMeasuredWidth());
            int max3 = Math.max(0, i15 - getMeasuredHeight());
            O2.a.i(this, new Rect((-max2) / 2, (-max3) / 2, i14 - (max2 / 2), i15 - (max3 / 2)));
        } else if (ordinal == 1) {
            float f11 = (float) i13;
            float f12 = (float) i12;
            float min = Math.min(((float) getMeasuredWidth()) / f11, ((float) getMeasuredHeight()) / f12);
            int i16 = (int) (f11 * min);
            int i17 = (int) (f12 * min);
            int max4 = Math.max(0, getMeasuredWidth() - i16) / 2;
            int max5 = Math.max(0, getMeasuredHeight() - i17) / 2;
            O2.a.i(this, new Rect(max4, max5, i16 + max4, i17 + max5));
        }
    }

    public void setPreviewResolution(C1731i iVar) {
        k.g(iVar, "resolution");
        post(new U3.a((Object) this, (Object) iVar, 3));
    }

    public void setScaleType(j jVar) {
        k.g(jVar, "scaleType");
        this.f17957c = jVar;
    }
}
