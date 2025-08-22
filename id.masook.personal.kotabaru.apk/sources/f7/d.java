package F7;

import B7.b;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import kotlin.jvm.internal.k;

public final class d implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    public final b f1357a;

    public d(b bVar) {
        this.f1357a = bVar;
    }

    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i6, int i9) {
        k.g(surfaceTexture, "surface");
        this.f1357a.invoke(surfaceTexture);
    }

    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        k.g(surfaceTexture, "surface");
        return true;
    }

    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i6, int i9) {
        k.g(surfaceTexture, "surface");
    }

    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        k.g(surfaceTexture, "surface");
    }
}
