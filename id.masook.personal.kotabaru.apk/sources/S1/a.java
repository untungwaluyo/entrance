package S1;

import H1.j;
import J1.z;
import K1.f;
import K5.h;
import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import d2.b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public final class a implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5263a;

    /* renamed from: b  reason: collision with root package name */
    public final h f5264b;

    public /* synthetic */ a(h hVar, int i6) {
        this.f5263a = i6;
        this.f5264b = hVar;
    }

    public final z a(Object obj, int i6, int i9, H1.h hVar) {
        switch (this.f5263a) {
            case 0:
                return h.s(ImageDecoder.createSource((ByteBuffer) obj), i6, i9, hVar);
            default:
                return h.s(ImageDecoder.createSource(b.b((InputStream) obj)), i6, i9, hVar);
        }
    }

    public final boolean b(Object obj, H1.h hVar) {
        switch (this.f5263a) {
            case 0:
                ImageHeaderParser$ImageType x = V3.b.x((ArrayList) this.f5264b.f3555b, (ByteBuffer) obj);
                if (x == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && x == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                    return true;
                }
                return false;
            default:
                h hVar2 = this.f5264b;
                ImageHeaderParser$ImageType w7 = V3.b.w((ArrayList) hVar2.f3555b, (InputStream) obj, (f) hVar2.f3556c);
                if (w7 == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && w7 == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                    return true;
                }
                return false;
        }
    }
}
