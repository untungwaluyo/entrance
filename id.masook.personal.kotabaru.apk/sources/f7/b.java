package F7;

import android.graphics.SurfaceTexture;
import kotlin.jvm.internal.k;

public final class b extends c {

    /* renamed from: a  reason: collision with root package name */
    public final SurfaceTexture f1356a;

    public b(SurfaceTexture surfaceTexture) {
        k.g(surfaceTexture, "surfaceTexture");
        this.f1356a = surfaceTexture;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b) || !k.a(this.f1356a, ((b) obj).f1356a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        SurfaceTexture surfaceTexture = this.f1356a;
        if (surfaceTexture != null) {
            return surfaceTexture.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "Texture(surfaceTexture=" + this.f1356a + ")";
    }
}
