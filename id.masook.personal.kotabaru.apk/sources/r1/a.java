package R1;

import Q1.l;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.f;
import com.bumptech.glide.load.data.g;
import com.bumptech.glide.load.data.h;
import java.nio.ByteBuffer;

public final class a implements f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5018a;

    public /* synthetic */ a(int i6) {
        this.f5018a = i6;
    }

    public final Class a() {
        switch (this.f5018a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    public final g b(Object obj) {
        switch (this.f5018a) {
            case 0:
                return new l((ByteBuffer) obj);
            case 1:
                return new h(obj);
            default:
                return new h((ParcelFileDescriptor) obj);
        }
    }
}
